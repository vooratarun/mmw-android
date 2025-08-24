package com.makemywin.app.ui.my_teams

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.models.MyTeamDisplayItem
import com.makemywin.app.ui.destinations.PlaygroundScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Composable
@Destination("myteams")
fun MyTeamsScreen(
    matchId: String,
    matchStatus: MatchStatus,
    destinationsNavigator: DestinationsNavigator,
) {
    val viewModel = hiltViewModel<MyTeamsScreenViewModel>()
    val walletViewModel: WalletViewModel = activityViewModel()

    MyTeamsScreenUI(
        myTeamDisplayItems = viewModel.myTeamsState.collectAsState(),
        onMyTeamClicked = {
            navigateToMyTeamScreen(
                matchId = matchId,
                matchStatus = matchStatus,
                myTeamDisplayItem = it,
                navigator = destinationsNavigator
            )
        },
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
        isRefreshing = viewModel.isRefreshingFlow.collectAsState(),
        onRefresh = viewModel::refresh
    )
}

private fun navigateToMyTeamScreen(
    matchId: String,
    matchStatus: MatchStatus,
    myTeamDisplayItem: MyTeamDisplayItem,
    navigator: DestinationsNavigator,
) {
    navigator.navigate(
        PlaygroundScreenDestination(
            title = "My Team (${myTeamDisplayItem.name})",
            matchId = matchId,
            teamId = myTeamDisplayItem.teamId,
            matchStatus = matchStatus
        )
    )
}