package com.makemywin.app.ui.create_team.select_players

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import com.makemywin.app.custom.sharedViewModel
import com.makemywin.app.ui.DestinationGroups
import com.makemywin.app.ui.common.TeamCreationProgress
import com.makemywin.app.ui.create_team.CreateTeamViewModel
import com.makemywin.app.ui.create_team.TeamCreateMode
import com.makemywin.app.ui.create_team.TeamCreateMode.JoinContest
import com.makemywin.app.ui.destinations.PreviewPlayGroundScreenDestination
import com.makemywin.app.ui.destinations.TeamOverviewScreenDestination
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination(route = "select-players")
@Composable
fun SelectPlayerScreen(
    matchId: String,
    teamId: String,
    tempTeam: Boolean,
    checkRules: Boolean,
    mode: TeamCreateMode = JoinContest,
    navController: NavController,
    navigator: DestinationsNavigator,
) {
    val viewModel = sharedViewModel<CreateTeamViewModel>(
        destinationGroup = DestinationGroups.teamCreation,
        navController = navController,
    )
    val temporarySelectedPlayerState = viewModel.temporarySelectedPlayerState

    val teamCreationProgress =
        if (viewModel.selectedPlayersState.selectedPlayerIds.size == 11)
            TeamCreationProgress.SelectCaptain else TeamCreationProgress.CreateTeam

    val showTeamRulesWarning = remember { mutableStateOf(!checkRules && !viewModel.alreadyShownWarning.value) }

    SelectPlayerScreenUI(
        matchInfoState = viewModel.matchInfoFlow.collectAsState(),
        playingPlayersState = viewModel.playingPlayersFlow.collectAsState(),
        selectedPlayersState = temporarySelectedPlayerState,
        teamCreationProgress = teamCreationProgress,
        checkRules = checkRules,
        playersMapState = viewModel.playersByRoleMapFlow.collectAsState(),
        percentageInfos = viewModel.squadPercentagesMap,
        showTeamRulesWarning = showTeamRulesWarning,
        onAcknowledgeRules = {
            showTeamRulesWarning.value = false
            viewModel.alreadyShownWarning.value = true
        },
        mode = mode,
        applyChanges = {
            moveToTeamOverview(
                viewModel = viewModel,
                navController = navController,
                navigator = navigator,
                matchId = matchId,
                teamId = teamId,
                tempTeam = tempTeam,
                mode = mode,
                checkRules = checkRules
            )
        },
        onPreviewClick = {
            navigator.navigate(
                PreviewPlayGroundScreenDestination(
                    matchId = matchId,
                    teamId = teamId,
                    tempTeam = tempTeam
                )
            )
        },
        popBackStack = navigator::popBackStack
    )
}

private suspend fun moveToTeamOverview(
    viewModel: CreateTeamViewModel,
    navController: NavController,
    navigator: DestinationsNavigator,
    checkRules: Boolean,
    matchId: String,
    teamId: String,
    tempTeam: Boolean,
    mode: TeamCreateMode,
) {
    viewModel.saveTempTeam(checkRules = checkRules)
    // checking if select-player is the previous screen
    if (navController.previousBackStackEntry?.destination?.route ==
        TeamOverviewScreenDestination.route
    ) {
        navigator.popBackStack()
    } else {
        navigator.navigate(
            TeamOverviewScreenDestination(
                matchId = matchId,
                teamId = teamId,
                tempTeam = tempTeam,
                checkRules = checkRules,
                mode = mode,
            )
        )
    }
}
