package com.makemywin.app.ui.deposit

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.models.CFDepositOrderInfo
import com.makemywin.app.models.CreateCFOrderIdRequest
import com.makemywin.app.models.PaymentsResponse
import com.makemywin.app.repo.PaymentsRepo
import com.makemywin.app.ui.deposit.models.PaymentState
import com.makemywin.app.ui.deposit.models.PaymentState.EnterAmount
import com.makemywin.app.ui.deposit.models.PaymentState.Failed
import com.makemywin.app.ui.deposit.models.PaymentState.Loading
import com.makemywin.app.ui.deposit.models.PaymentState.PaymentInfoState
import com.makemywin.app.ui.deposit.models.PaymentState.Pending
import com.makemywin.app.ui.deposit.models.PaymentState.Processing
import com.makemywin.app.ui.deposit.models.PaymentState.SelectPaymentMode
import com.makemywin.app.ui.deposit.models.PaymentState.Success
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DepositViewModel @Inject constructor(
    private val paymentsRepo: PaymentsRepo,
    private val analytics: AppAnalytics,
) : ViewModel() {

    private val _paymentStateFlow = MutableStateFlow<PaymentState>(EnterAmount)
    val paymentStateFlow = _paymentStateFlow
        .onEach(::sendDepositScreenEvents)
        .stateIn(viewModelScope, SharingStarted.Lazily, EnterAmount)

    val upiAppsMap: ArrayList<String> = ArrayList()
    val transactionId = mutableStateOf("")
    val notifyUrl = mutableStateOf("")
    val depositAmount = mutableStateOf(0)

    suspend fun fetchCFDepositOrder(amount: Int, cashbackId: String): CFDepositOrderInfo {
        val response =
            paymentsRepo.getCFToken(cfOrderIdRequest = CreateCFOrderIdRequest(amount = amount, cashbackId = cashbackId))
        transactionId.value = response.txnId
        notifyUrl.value = response.notifyUrl
        return response
    }

    fun resetToEnterAmountScreen() {
        _paymentStateFlow.value = EnterAmount
    }

    fun updatePaymentState(state: PaymentState) {
        _paymentStateFlow.value = state
    }

    fun moveToSelectPaymentModeScreen(amount: Int, cashbackId: String) {
        _paymentStateFlow.value = SelectPaymentMode(amount = amount, cashbackId = cashbackId)
    }

    suspend fun verifyPayment(paymentResponse: PaymentsResponse) {
        paymentsRepo.verifyCFDeposit(paymentResponse)
        updatePaymentState(Success(paymentResponse.orderId, depositAmount.value))
    }

    private fun sendDepositScreenEvents(
        paymentState: PaymentState,
    ) {
        val screenName = when (paymentState) {
            is EnterAmount -> "deposit-enter-amount"
            is Failed -> "deposit-failed"
            is Loading -> "deposit-loading"
            is Processing, is Pending -> "deposit-processing"
            is Success -> "deposit-success"
            else -> ""
        }

        if (screenName.isNotBlank()) {
            analytics.sendScreenVisitedEvent(
                screenName = screenName,
                screenClass = screenName,
                parameters = buildMap {
                    if (paymentState is PaymentInfoState) {
                        put("amount", paymentState.amount)
                        put("orderId", paymentState.orderId)
                    }
                }
            )
        }
    }

}