package com.makemywin.app.ui.withdraw

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.models.VerifyUPIResponse
import com.makemywin.app.repo.WalletRepo
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.utils.DisplayException
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class WithdrawViewModel @Inject constructor(
    private val withdrawRepo: WalletRepo,
) : ViewModel() {

    private val _amountFlow = MutableStateFlow("50")
    val amountFlow = _amountFlow.asStateFlow()

    private val _upiIdFlow = MutableStateFlow("")
    val upiIdFlow = _upiIdFlow.asStateFlow()

    private val _withdrawCheckPassed = MutableStateFlow(value = false)
    val withdrawCheckPassed = _withdrawCheckPassed.asStateFlow()

    private val _upiVerificationFlow = MutableStateFlow(VerifyUPIResponse())
    val upiVerificationFlow = _upiVerificationFlow.asStateFlow()

    fun updateAmount(amount: String) {
        _amountFlow.value = amount
    }

    fun updateUpiId(upi: String) {
        _upiIdFlow.value = upi
        _upiVerificationFlow.value = VerifyUPIResponse()
    }

    private val _withdrawTask = Task { withdrawRepo.fetchWithdrawInfo() }
    val withdrawFlow = _withdrawTask.taskStateFlow.stateIn(viewModelScope)

    suspend fun verifyUPI() {
        val isVerified = withdrawRepo.verifyUPI(upiIdFlow.value)
        _upiVerificationFlow.value = isVerified
    }

    suspend fun createWithdrawOrder() = withdrawRepo.createOrder(amountFlow.value)
    suspend fun createWithdrawOrderChecks(){
        try {
            val response = withdrawRepo.createWithdrawOrderChecks(amountFlow.value)
            if(response.isWithdrawAllowed)
                _withdrawCheckPassed.value = true
        } catch (e: DisplayException){
            e.localizedMessage?.let { showToast(it) }
            _withdrawCheckPassed.value = false
        }
    }

}