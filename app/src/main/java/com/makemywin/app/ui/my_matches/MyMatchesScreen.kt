package com.makemywin.app.ui.my_matches

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.analytics.models.EventName.MATCH_PREVIEW
import com.makemywin.app.analytics.models.EventParameters.MATCH_ID
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.models.CompletedMatch
import com.makemywin.app.models.LiveMatch
import com.makemywin.app.models.MatchItem
import com.makemywin.app.models.UpComingMatch
import com.makemywin.app.ui.destinations.MyCompletedMatchScreenDestination
import com.makemywin.app.ui.destinations.MyLiveClassMatchScreenDestination
import com.makemywin.app.ui.destinations.MyUpcomingMatchScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.LifecycleLaunchedEffect
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination(route = "my_matches")
@Composable
fun MyMatchesScreen(
    navigator: DestinationsNavigator,
) {

    val viewModel: MyMatchesViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()
    val analytics = getAppAnalytics()
    LifecycleLaunchedEffect(walletViewModel) {
        walletViewModel.refresh()
        viewModel.refresh()
    }

    MyMatchesScreenUI(
        liveMatchListState = viewModel.liveMatchesFlow.collectAsState(),
        completedMatchListState = viewModel.completedMatchFlow.collectAsLazyPagingItems(),
        upcomingMatchListState = viewModel.upComingMatchesFlow.collectAsState(),
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
        onTabSelected = viewModel::onTabSelected,
        onMatchClicked = {
            val matchId = when(it){
                is LiveMatch -> it.matchInfo.matchId
                is CompletedMatch -> it.matchInfo.matchId
                is UpComingMatch -> it.matchInfo.matchId
            }
            analytics.sendEventForAnalytics(USER_CLICK, MATCH_PREVIEW, mapOf(MATCH_ID.name to matchId))
            onMatchClicked(
                matchItem = it,
                navigator = navigator
            )
        },
        isRefreshing = viewModel.isRefreshingFlow.collectAsState(),
        onRefresh = {
            viewModel.refresh()
            walletViewModel.refresh()
        },
        onSportsSelected = {
            when(it){
                0 -> viewModel.setFilter("all")
                1 -> viewModel.setFilter("cricket")
                2 -> viewModel.setFilter("football")
            }
        }
    )
}

private fun onMatchClicked(
    matchItem: MatchItem,
    navigator: DestinationsNavigator,
) {
    when (matchItem) {
        is LiveMatch -> {
            val myLiveMatchScreenNavigator = MyLiveClassMatchScreenDestination(
                matchId = matchItem.matchInfo.matchId
            )
            navigator.navigate(myLiveMatchScreenNavigator)
        }
        is CompletedMatch -> {

            val myCompletedMatchScreenNavigator = MyCompletedMatchScreenDestination(
                matchId = matchItem.matchInfo.matchId
            )
            navigator.navigate(myCompletedMatchScreenNavigator)

        }
        is UpComingMatch -> {
            val myCompingMatchScreenNavigator = MyUpcomingMatchScreenDestination(
                matchId = matchItem.matchInfo.matchId
            )
            navigator.navigate(myCompingMatchScreenNavigator)
        }
    }
}