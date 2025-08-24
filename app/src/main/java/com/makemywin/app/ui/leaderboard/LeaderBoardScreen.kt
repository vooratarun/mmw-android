package com.makemywin.app.ui.leaderboard

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.models.MatchStatus.live
import com.makemywin.app.models.MatchStatus.upcoming
import com.makemywin.app.ui.destinations.PlaygroundScreenDestination
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Composable
@Destination(route = "match/leaderboard")
fun LeaderBoardScreen(
    matchId: String,
    contestId: String,
    teamId: String,
    isUpcoming: Boolean,
    navigator: DestinationsNavigator,
) {

    val viewModel = hiltViewModel<LeaderBoardViewModel>()
    val walletViewModel: WalletViewModel = activityViewModel()

    LeaderBoardScreenUI(
        leaderBoardState = viewModel.leaderBoardState.collectAsState(),
        teamId = viewModel.teamId,
        onRefresh = viewModel::onRefresh,
        onLeaderBoardItemClicked = {
            if(!viewModel.isUpcoming) {
                navigateToTeamPreview(viewModel.matchId, it.first, it.second, false, live, navigator = navigator)
            }else if(it.third){
                navigateToTeamPreview(viewModel.matchId, it.first, it.second,true, upcoming, navigator = navigator)
            }else{
                showToast("Please wait till the match starts to view other teams")
            }
        },
        isRefreshing = viewModel.isRefreshing.collectAsState(),
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
    )
}
fun navigateToTeamPreview(
    matchId: String,
    teamId: String,
    userName: String,
    isMyTeam: Boolean,
    matchStatus: MatchStatus,
    navigator: DestinationsNavigator,
) {
    val destination = PlaygroundScreenDestination(
        title = userName,
        matchId = matchId,
        teamId = teamId,
        isMyTeam = isMyTeam,
        matchStatus = matchStatus
    )
    navigator.navigate(destination)
}