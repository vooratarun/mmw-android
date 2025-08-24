package com.makemywin.app.ui.my_upcoming_match

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.models.MatchStatus.upcoming
import com.makemywin.app.models.Rank
import com.makemywin.app.ui.contests.join_contest.components.RankDistributionUI
import com.makemywin.app.ui.destinations.JoinContestScreenDestination
import com.makemywin.app.ui.destinations.LeaderBoardScreenDestination
import com.makemywin.app.ui.destinations.PlaygroundScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.rememberMutableState
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination(route = "my_upcoming_matches")
@Composable
fun MyUpcomingMatchScreen(
    matchId: String,
    navigator: DestinationsNavigator,
) {
    val walletViewModel: WalletViewModel = activityViewModel()
    val viewModel = hiltViewModel<MyUpComingMatchViewModel>()

    val rankList = rememberMutableState(value = emptyList<Rank>())
    val showRankList = rememberMutableState(value = false)
    if(rankList.value.isNotEmpty()) {
        RankDistributionUI(
            show = showRankList.value,
            rankDistribution = rankList.value,
            onDismissRequest = {
                showRankList.value = false
            }
        )
    }

    MyUpcomingMatchScreenUI(
        matchInfoState = viewModel.matchInfoState.collectAsState(),
        myContestsState = viewModel.myContestsState.collectAsState(),
        myTeamsState = viewModel.myTeamsState.collectAsState(),
        openJoinContest = { teamId ->
            navigateToJoinContestScreen(
                matchId = matchId,
                teamId = teamId,
                sportsId = viewModel.sportsId.value,
                navigator = navigator,
            )
        },
        openLeaderboard = { teamId, contestId ->
            navigateToLeaderBoardScreen(
                matchId = matchId,
                contestId = contestId,
                teamId = teamId,
                navigator = navigator
            )
        },
        openTeamPreview = { teamId, teamName ->
            navigateToPlaygroundScreen(
                matchId = matchId,
                teamId = teamId,
                teamName = teamName,
                navigator = navigator
            )
        },
        isRefreshing = viewModel.isRefreshing.collectAsState(),
        onRefresh = {
            walletViewModel.refresh()
            viewModel.onRefresh(it)
        },
        onPriceDistributionClicked = {
            rankList.value = it
            showRankList.value = true
        },
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
    )
}

private fun navigateToLeaderBoardScreen(
    matchId: String, contestId: String, teamId: String, navigator: DestinationsNavigator,
) {
    val leaderBoardNavigator = LeaderBoardScreenDestination(
        matchId = matchId,
        contestId = contestId,
        teamId = teamId,
        isUpcoming = true
    )
    navigator.navigate(leaderBoardNavigator)
}

private fun navigateToJoinContestScreen(
    matchId: String, teamId: String, sportsId: Int, navigator: DestinationsNavigator,
) {
    navigator.navigate(JoinContestScreenDestination(matchId = matchId, teamId = teamId, sportsId = sportsId))
}

private fun navigateToPlaygroundScreen(
    matchId: String,
    teamId: String,
    teamName: String,
    navigator: DestinationsNavigator,
) {
    navigator.navigate(
        PlaygroundScreenDestination(
            title = "My Team ($teamName)",
            matchId = matchId,
            teamId = teamId,
            matchStatus = upcoming,
        )
    )
}
