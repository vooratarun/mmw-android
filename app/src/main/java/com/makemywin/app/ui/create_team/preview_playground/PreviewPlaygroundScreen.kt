package com.makemywin.app.ui.create_team.preview_playground

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavController
import com.makemywin.app.custom.sharedViewModel
import com.makemywin.app.ui.DestinationGroups
import com.makemywin.app.ui.create_team.CreateTeamViewModel
import com.makemywin.app.ui.create_team.utils.getSelectedTeamInfo
import com.ramcosta.composedestinations.annotation.Destination

@Suppress("UNUSED_PARAMETER")
@Destination(route = "preview-playground")
@Composable
fun PreviewPlayGroundScreen(
    matchId: String,
    teamId: String,
    tempTeam: Boolean,
    navController: NavController,
) {
    val viewModel = sharedViewModel<CreateTeamViewModel>(
        destinationGroup = DestinationGroups.teamCreation,
        navController = navController
    )

    val selectedPlayersState = viewModel.temporarySelectedPlayerState
    val matchInfoState = viewModel.matchInfoFlow.collectAsState()

    PreviewPlayGroundScreenUI(
        matchInfo = matchInfoState,
        selectedTeamInfo = selectedPlayersState.getSelectedTeamInfo(),
        playerMap = selectedPlayersState.allPlayersMap,
        playerTeamMap = selectedPlayersState.playersTeamMap,
        creditsLeft = selectedPlayersState.remainingCredits,
        playingPlayers = viewModel.playingPlayersFlow.collectAsState()
    )
}
