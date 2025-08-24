package com.makemywin.app.ui.contests.join_contest.confirmation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavOptionsBuilder
import com.makemywin.app.analytics.AnalyticsHelper
import com.makemywin.app.analytics.models.EventName.CONFIRM_JOIN_CONTEST
import com.makemywin.app.analytics.models.EventName.CONTEST
import com.makemywin.app.analytics.models.EventParameters.AMOUNT
import com.makemywin.app.analytics.models.EventType.MONEY_INVESTED
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.ui.deposit.DepositActivity
import com.makemywin.app.ui.destinations.JoinContestConfirmScreenDestination
import com.makemywin.app.ui.destinations.JoinContestSuccessScreenDestination
import com.makemywin.app.ui.destinations.JoinMatchFlowScreenDestination
import com.makemywin.app.ui.destinations.MyUpcomingMatchScreenDestination
import com.makemywin.app.ui.destinations.PreviewPlayGroundScreenDestination
import com.makemywin.app.ui.destinations.SelectTeamScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.LifecycleLaunchedEffect
import com.makemywin.app.utils.getDataOrNull
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.math.BigDecimal

@Destination(route = "join-contest-confirm")
@Composable
fun JoinContestConfirmScreen(
    matchId: String,
    teamId: String,
    contestId: String,
    contestGroupId: String,
    sportsId: Int,
    amountToPay: Int,
    navigator: DestinationsNavigator,
    navController: NavController,
) {
    val joinContestViewModel: JoinContestConfirmationViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()
    LifecycleLaunchedEffect(walletViewModel) {
        walletViewModel.refresh()
    }

    val context = LocalContext.current
    val balanceState = walletViewModel.balanceFlow.collectAsState()

    val amount = BigDecimal(amountToPay)
    val analytics = AnalyticsHelper.getAppAnalytics()
    val coroutineScope = rememberCoroutineScope()
    JoinConfirmationScreenUI(
        amountToPay = amount.times(joinContestViewModel.teamCount.toBigDecimal()),
        contestCount = 1,
        balanceInfo = balanceState,
        onJoinClick = {
            analytics.sendEventForAnalytics(USER_CLICK, CONFIRM_JOIN_CONTEST)
            analytics.sendEventForAnalytics(
                MONEY_INVESTED,
                CONTEST,
                mapOf(AMOUNT.name to amount.toString())
            )
            val walletBalance = balanceState.value.getDataOrNull()?.amount ?: BigDecimal.ZERO
            if (amount > walletBalance) {
                DepositActivity.launch(context = context, depositAmount = amount.intValueExact()-walletBalance.intValueExact())
            } else {
                val first  = (400..600).random().toLong()
                val second = (600..1500).random().toLong()
                val finalRandom = (first..second).random()
                coroutineScope.launch { delay(finalRandom) }
                joinContestViewModel.joinContest()
                val options: NavOptionsBuilder.() -> Unit = {
                    popUpTo(getLastTeamCreationRoute(navController)) {
                        inclusive = false
                    }
                }
                navigator.navigate(direction = JoinContestSuccessScreenDestination(), builder = options)
            }
        }
    )
}

val teamCreationScreens = setOf(
    JoinMatchFlowScreenDestination.route,
    MyUpcomingMatchScreenDestination.route,
    SelectTeamScreenDestination.route,
    PreviewPlayGroundScreenDestination.route,
    JoinContestConfirmScreenDestination.route,
)

private fun getLastTeamCreationRoute(navController: NavController): String {
    return navController.backQueue.find {
        teamCreationScreens.contains(it.destination.route)
    }?.destination?.route!!
}
