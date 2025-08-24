package com.makemywin.app.ui.home

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.analytics.models.EventName.AUTO_CREATE_TEAM
import com.makemywin.app.analytics.models.EventName.MANUAL_CREATE_TEAM
import com.makemywin.app.analytics.models.EventName.PROFILE_PICTURE
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.ui.destinations.AutoCreateLoadingScreenDestination
import com.makemywin.app.ui.destinations.JoinMatchFlowScreenDestination
import com.makemywin.app.ui.destinations.ProfileScreenDestination
import com.makemywin.app.ui.destinations.SelectPlayerScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.LifecycleLaunchedEffect
import com.makemywin.app.utils.getDataOrNull
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@SuppressLint("StateFlowValueCalledInComposition")
@Destination(route = "home")
@Composable
fun HomeScreen(
    navigator: DestinationsNavigator,
) {
    val homeViewModel: HomeViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()
    val analytics = getAppAnalytics()

    LifecycleLaunchedEffect {
        walletViewModel.refresh()
    }
    val expandedCardId = remember(homeViewModel.matchInfoFlow.value) {
        mutableStateOf(homeViewModel.matchInfoFlow.value.getDataOrNull()?.firstOrNull()?.matchId ?: "")
    }
    HomeScreenUI(
        bannerUrlsState = homeViewModel.bannersFlow.collectAsState(),
        matchInfoState = homeViewModel.matchInfoFlow.collectAsState(),
        isRefreshing = homeViewModel.isRefreshingFlow.collectAsState(),
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
        onRefresh = {
            homeViewModel.refresh()
            walletViewModel.refresh()
        },
        onSportsSelected = {
            expandedCardId.value = ""
            when(it){
                0 -> homeViewModel.setFilter("all")
                1 -> homeViewModel.setFilter("cricket")
                2 -> homeViewModel.setFilter("football")
            }
        },
        expandedCardId = expandedCardId,
        onUserIconClick = {
            analytics.sendEventForAnalytics(USER_CLICK, PROFILE_PICTURE)
            onUserIconClick(navigator)
        },
        onCardClicked = { matchId ->
            navigateToJoinMatchFlow(matchId, navigator)
        },
        manualTeamCreate = { matchId, checkRules ->
            analytics.sendEventForAnalytics(USER_CLICK, MANUAL_CREATE_TEAM)
            openSelectPlayers(
                matchId = matchId,
                checkRules = checkRules,
                navigator = navigator
            )
        },
        autoTeamCreate = { matchId, checkRules ->
            analytics.sendEventForAnalytics(USER_CLICK, AUTO_CREATE_TEAM)
            openTeamOverview(
                matchId = matchId,
                checkRules = checkRules,
                navigator = navigator
            )
        }
    )
}

private fun openTeamOverview(
    matchId: String,
    checkRules: Boolean,
    navigator: DestinationsNavigator,
) {
    navigator.navigate(
        AutoCreateLoadingScreenDestination(
            matchId = matchId,
            checkRules = checkRules,
        )
    )
}

private fun navigateToJoinMatchFlow(
    matchId: String,
    navigator: DestinationsNavigator,
){
    navigator.navigate(
        JoinMatchFlowScreenDestination(
            matchId = matchId,
        )
    )
}

private fun openSelectPlayers(
    matchId: String,
    checkRules: Boolean,
    navigator: DestinationsNavigator,
) {
    navigator.navigate(
        SelectPlayerScreenDestination(
            matchId = matchId,
            checkRules = checkRules,
            teamId = "",
            tempTeam = true,
        )
    )
}

private fun onUserIconClick(navigator: DestinationsNavigator) {
    navigator.navigate(ProfileScreenDestination)
}
