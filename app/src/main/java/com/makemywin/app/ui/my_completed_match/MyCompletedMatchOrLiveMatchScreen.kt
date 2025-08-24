package com.makemywin.app.ui.my_completed_match

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.models.Rank
import com.makemywin.app.ui.contests.join_contest.components.RankDistributionUI
import com.makemywin.app.ui.destinations.JoinContestScreenDestination
import com.makemywin.app.ui.destinations.LeaderBoardScreenDestination
import com.makemywin.app.ui.destinations.MyTeamsScreenDestination
import com.makemywin.app.ui.destinations.PlaygroundScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.rememberMutableState
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Composable
fun MyCompletedMatchOrLiveMatchScreen(
    matchId: String,
    matchStatus: MatchStatus,
    navigator: DestinationsNavigator,
) {

    val walletViewModel: WalletViewModel = activityViewModel()
    val viewModel = hiltViewModel<MyCompletedOrLiveMatchViewModel>()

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

    LaunchedEffect(Unit) {
        viewModel.updateMatchStatus(matchStatus)
    }

    MyCompletedOrLiveMatchScreenUI(
        miniScoreCardInfoState = viewModel.miniScoreCardTaskInfoState.collectAsState(),
        myContestsState = viewModel.myContestsState.collectAsState(),
        fullScoreCardDetailsState = viewModel.fullScoreCardDetails.collectAsState(),
        matchStatsState = viewModel.statsState.collectAsState(),
        matchStatus = matchStatus,
        openJoinContest = { teamId ->
            navigateToJoinContest(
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
        openMyTeams = {
            navigateToMyTeamsScreen(
                matchId = matchId,
                matchStatus = matchStatus,
                navigator = navigator
            )
        },
        openTeamPreview = { teamId, teamName ->
            navigateToTeamPreview(
                matchId = matchId,
                teamId = teamId,
                teamName = teamName,
                matchStatus = matchStatus,
                navigator = navigator
            )
        },
        onPriceDistributionClicked = {
            rankList.value = it
            showRankList.value = true
        },
        isRefreshing = viewModel.isRefreshingFlow.collectAsState(),
        onRefresh = viewModel::onRefresh,
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
    )

}

private fun navigateToTeamPreview(
    matchId: String,
    teamId: String,
    teamName: String,
    matchStatus: MatchStatus,
    navigator: DestinationsNavigator,
) {
    val destination = PlaygroundScreenDestination(
        title = "My Team ($teamName)",
        matchId = matchId,
        teamId = teamId,
        matchStatus = matchStatus
    )
    navigator.navigate(destination)
}

private fun navigateToMyTeamsScreen(
    matchId: String,
    matchStatus: MatchStatus,
    navigator: DestinationsNavigator,
) {
    val leaderBoardNavigator = MyTeamsScreenDestination(
        matchId = matchId, matchStatus = matchStatus
    )
    navigator.navigate(leaderBoardNavigator)
}

private fun navigateToLeaderBoardScreen(
    matchId: String, contestId: String, teamId: String, navigator: DestinationsNavigator,
) {
    val leaderBoardNavigator = LeaderBoardScreenDestination(matchId, contestId, teamId, false)
    navigator.navigate(leaderBoardNavigator)
}

private fun navigateToJoinContest(
    matchId: String,
    teamId: String,
    sportsId: Int,
    navigator: DestinationsNavigator,
) {
    navigator.navigate(JoinContestScreenDestination(matchId, teamId, sportsId = sportsId ))
}
