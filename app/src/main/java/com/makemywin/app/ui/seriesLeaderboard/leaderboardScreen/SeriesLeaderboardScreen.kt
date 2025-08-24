package com.makemywin.app.ui.seriesLeaderboard.leaderboardScreen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.models.TournamentLeaderboardItem
import com.makemywin.app.ui.destinations.ProfileScreenDestination
import com.makemywin.app.ui.destinations.TournamentLeaderboardDetailScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination("series-leaderboard")
@Composable
fun SeriesLeaderboardScreen(
    navigator: DestinationsNavigator,
) {
    val viewModel: SeriesLeaderboardViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()

    SeriesLeaderboardScreenUI(
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
        tournamentInfoState = viewModel.tournamentInfoFlow.collectAsState(),
        isRefreshing = viewModel.isRefreshingFlow.collectAsState(),
        selectedTournamentName = viewModel.selectedTournamentName,
        tournamentLeaderboardState = viewModel.tournamentLeaderboardFlow.collectAsState(),
        onUserIconClick = { onUserIconClick(navigator = navigator) },
        modifier = Modifier,
        onClickTournamentItem = { item ->
            openTournamentDetails(item, viewModel.selectedTournamentId.value, viewModel.selectedTournamentName.value, navigator)
        },
        onClickTournament = {
            viewModel.selectedTournamentId.value = it.tournamentId
            viewModel.selectedTournamentName.value = it.name
            viewModel.refresh()
        }
    )
}

private fun onUserIconClick(navigator: DestinationsNavigator) {
    navigator.navigate(ProfileScreenDestination)
}

private fun openTournamentDetails(item: TournamentLeaderboardItem, tId: String, tournamentName: String , navigator: DestinationsNavigator) {
    navigator.navigate(TournamentLeaderboardDetailScreenDestination(tournamentId = tId, tournamentName = tournamentName, rank = item.rank, points = item.totalPoints, username = item.username, userId = item.userId))
}
