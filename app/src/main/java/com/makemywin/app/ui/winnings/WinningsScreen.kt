package com.makemywin.app.ui.winnings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.analytics.models.EventName.ADD_CASH
import com.makemywin.app.analytics.models.EventName.ALL_TRANSACTIONS
import com.makemywin.app.analytics.models.EventName.EARN_BONUS
import com.makemywin.app.analytics.models.EventName.WITHDRAW
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.ui.deposit.DepositActivity
import com.makemywin.app.ui.destinations.ReferralScreenDestination
import com.makemywin.app.ui.destinations.TransactionsScreenDestination
import com.makemywin.app.ui.destinations.WithdrawScreenDestination
import com.makemywin.app.ui.profile.ProfileViewModel
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination("winnings")
@Composable
fun WinningsScreen(
    navigator: DestinationsNavigator,
) {
    val walletVieModel: WalletViewModel = activityViewModel()
    val profileViewModel: ProfileViewModel = hiltViewModel()
    val analytics = getAppAnalytics()
    val userNameState = remember {
        profileViewModel.username
    }
    val context = LocalContext.current
    WinningsScreenUI(
        userName = userNameState,
        walletData = walletVieModel.walletFlow.collectAsState(),
        onWithdrawClick = {
            analytics.sendEventForAnalytics(USER_CLICK, WITHDRAW)
            onWithdrawClick(navigator)
        },
        earnBonusClicked = {
            analytics.sendEventForAnalytics(USER_CLICK, EARN_BONUS)
            earnBonusClicked(navigator)
        },
        onAddCashClicked = {
            analytics.sendEventForAnalytics(USER_CLICK, ADD_CASH)
            DepositActivity.launch(context = context, depositAmount = 0)
        },
        onAllTransactionsClicked = {
            analytics.sendEventForAnalytics(USER_CLICK, ALL_TRANSACTIONS)
            onAllTransactionsClicked(navigator)
        }
    )
}

private fun onWithdrawClick(navigator: DestinationsNavigator) {
    navigator.navigate(direction = WithdrawScreenDestination)
}

private fun earnBonusClicked(navigator: DestinationsNavigator) {
    navigator.navigate(direction = ReferralScreenDestination)
}

private fun onAllTransactionsClicked(navigator: DestinationsNavigator) {
    navigator.navigate(direction = TransactionsScreenDestination)
}