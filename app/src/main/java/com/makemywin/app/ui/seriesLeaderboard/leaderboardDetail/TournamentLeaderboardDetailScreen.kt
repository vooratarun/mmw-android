package com.makemywin.app.ui.seriesLeaderboard.leaderboardDetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.models.MatchStatus.completed
import com.makemywin.app.ui.destinations.PlaygroundScreenDestination
import com.makemywin.app.ui.destinations.ProfileScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination("tournament-leaderboard")
@Composable
fun TournamentLeaderboardDetailScreen(
    tournamentId: String,
    tournamentName: String,
    userId: String,
    rank: Int,
    points: Float,
    username: String,
    navigator: DestinationsNavigator,
) {
    val viewModel: TournamentLeaderboardDetailViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()

    TournamentLeaderboardDetailUI(
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
        username = username,
        rank = rank,
        points = points,
        tournamentName = tournamentName,
        leaderboardUserPointsState = viewModel.leaderboardUserPointsFlow.collectAsState(),
        onUserIconClick = { onUserIconClick(navigator = navigator) },
        modifier = Modifier,
        onTeamClicked = { matchId, teamId ->
            openTeamPreview(matchId = matchId, teamId = teamId, navigator = navigator)
        }
    )
}

private fun onUserIconClick(navigator: DestinationsNavigator) {
    navigator.navigate(ProfileScreenDestination)
}

private fun openTeamPreview(matchId: String, teamId: String,navigator: DestinationsNavigator) {
    navigator.navigate(PlaygroundScreenDestination(title = "Preview", matchId = matchId, teamId = teamId, matchStatus = completed, checkRules = false, isMyTeam = false))
}
