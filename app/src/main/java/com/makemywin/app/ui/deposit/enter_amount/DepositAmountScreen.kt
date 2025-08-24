package com.makemywin.app.ui.deposit.enter_amount

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.analytics.models.EventName.CASHBACK_CARD
import com.makemywin.app.analytics.models.EventName.DEPOSIT
import com.makemywin.app.analytics.models.EventParameters.AMOUNT
import com.makemywin.app.analytics.models.EventParameters.CASHBACK_ID
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.LifecycleLaunchedEffect
import com.makemywin.app.utils.getDataOrNull
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun DepositAmountScreen(
    selectPaymentMode: (amount: Int, cashbackId: String) -> Unit,
    isLoadingState: State<Boolean>,
    depositAmount: String,
) {
    val viewModel = viewModel<DepositAmountViewModel>()
    val balanceViewModel = activityViewModel<WalletViewModel>()
    val analytics = getAppAnalytics()
    LifecycleLaunchedEffect(balanceViewModel) {
        balanceViewModel.refresh()
    }
    DepositScreenUI(
        cashbackListState = viewModel.cashbackListFlow.collectAsState(),
        totalBalanceState = balanceViewModel.balanceFlow.collectAsState(),
        loadingState = isLoadingState,
        amount = depositAmount,
        startDeposit = { amount ->
            val cashbackId = withContext(Dispatchers.Default) {
                viewModel.cashbackListFlow.value.getDataOrNull()?.find {
                    it.amount.amount.toInt() == amount
                }?.cashbackId
            }
            analytics.sendEventForAnalytics(
                USER_CLICK,
                DEPOSIT,
                mapOf(AMOUNT.name to amount.toString())
            )
            analytics.sendEventForAnalytics(
                USER_CLICK,
                CASHBACK_CARD,
                mapOf(CASHBACK_ID.name to amount.toString())
            )
            selectPaymentMode(amount, cashbackId ?: "")
        }
    )
}