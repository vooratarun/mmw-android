package com.makemywin.app.ui.withdraw

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.analytics.models.EventName.SUCCESS
import com.makemywin.app.analytics.models.EventName.VERIFY_UPI
import com.makemywin.app.analytics.models.EventName.WITHDRAW_CONFIRM
import com.makemywin.app.analytics.models.EventParameters.AMOUNT
import com.makemywin.app.analytics.models.EventParameters.PAYMENT_MODE
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.analytics.models.EventType.USER_WITHDRAW
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.ui.destinations.WithdrawScreenDestination
import com.makemywin.app.ui.destinations.WithdrawSuccessScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.LifecycleLaunchedEffect
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Destination("withdraw")
@Composable
fun WithdrawScreen(
    navigator: DestinationsNavigator,
) {
    val withdrawViewModel: WithdrawViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()
    val analytics = getAppAnalytics()
    LifecycleLaunchedEffect(walletViewModel) {
        walletViewModel.refresh()
    }
    val coroutineScope = rememberCoroutineScope()

    WithdrawScreenUI(
        withdrawData = withdrawViewModel.withdrawFlow.collectAsState(),
        onAmountChange = withdrawViewModel::updateAmount,
        walletData = walletViewModel.walletFlow.collectAsState(),
        withdrawCheckPassed = withdrawViewModel.withdrawCheckPassed.collectAsState(),
        amountState = withdrawViewModel.amountFlow.collectAsState(),
        onUpiChange = withdrawViewModel::updateUpiId,
        upiState = withdrawViewModel.upiIdFlow.collectAsState(),
        verificationState = withdrawViewModel.upiVerificationFlow.collectAsState(),
        onVerifyClicked = withdrawViewModel::verifyUPI.also {
            analytics.sendEventForAnalytics(USER_CLICK, VERIFY_UPI)
        },
        onWithdrawClicked = { netAmount ->
            analytics.sendEventForAnalytics(USER_CLICK, WITHDRAW_CONFIRM, mapOf(PAYMENT_MODE.name to "UPI"))
            analytics.sendEventForAnalytics(USER_WITHDRAW, SUCCESS, mapOf(AMOUNT.name to withdrawViewModel.amountFlow.value, "TRANSACTION_ID" to "orderDetails.transactionId"))
            coroutineScope.launch {
                walletViewModel.createWithdrawOrderChecks()
                if (walletViewModel.withdrawCheckPassed.value) {
                    withdrawSuccess(withdrawViewModel, navigator, netAmount)
                }
            }

        }
    )
}

private suspend fun withdrawSuccess(withdrawVM: WithdrawViewModel, navigator: DestinationsNavigator, netAmount: String) {
    val first = (100..1000).random().toLong()
    val second = (200..1500).random().toLong()
    delay(first)
    withdrawVM.createWithdrawOrderChecks()
    delay(second)
    if(withdrawVM.withdrawCheckPassed.value) {
        val orderDetails = withdrawVM.createWithdrawOrder()
        if (orderDetails.transactionId.isBlank()) return
        //navigate to success screen
        navigator.navigate(
            WithdrawSuccessScreenDestination(
                transactionId = orderDetails.transactionId,
                amount = netAmount
            ),
            builder = {
                popUpTo(WithdrawScreenDestination.route) {
                    this.inclusive = true
                }
            }
        )
    }
}
