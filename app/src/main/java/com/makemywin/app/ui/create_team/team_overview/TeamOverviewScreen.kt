package com.makemywin.app.ui.create_team.team_overview

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.navigation.NavController
import com.makemywin.app.analytics.AnalyticsHelper
import com.makemywin.app.analytics.models.EventName.AUTO_CREATE_TEAM
import com.makemywin.app.analytics.models.EventName.EDIT_TEAM
import com.makemywin.app.analytics.models.EventName.SAVE_TEAM
import com.makemywin.app.analytics.models.EventName.SET_CAPTAIN
import com.makemywin.app.analytics.models.EventName.SET_VICE_CAPTAIN
import com.makemywin.app.analytics.models.EventParameters.MATCH_ID
import com.makemywin.app.analytics.models.EventParameters.PLAYER_ID
import com.makemywin.app.analytics.models.EventParameters.TEAM_CREATE_MODE
import com.makemywin.app.analytics.models.EventParameters.TEAM_ID
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.custom.sharedViewModel
import com.makemywin.app.ui.DestinationGroups
import com.makemywin.app.ui.contests.join_contest.confirmation.teamCreationScreens
import com.makemywin.app.ui.create_team.CreateTeamViewModel
import com.makemywin.app.ui.create_team.TeamCreateMode
import com.makemywin.app.ui.create_team.TeamCreateMode.EditTeam
import com.makemywin.app.ui.create_team.TeamCreateMode.JoinContest
import com.makemywin.app.ui.create_team.model.SelectedPlayersState
import com.makemywin.app.ui.destinations.SelectPlayerScreenDestination
import com.makemywin.app.ui.utils.showToast
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch

@Destination(route = "team-overview")
@Composable
fun TeamOverviewScreen(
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
        navController = navController
    )
    val selectedPlayersState = viewModel.selectedPlayersState
    val analytics = AnalyticsHelper.getAppAnalytics()
    val scope = rememberCoroutineScope()

    TeamOverviewScreenUI(
        matchInfoState = viewModel.matchInfoFlow.collectAsState(),
        isRefreshing = viewModel.isRefreshingFlow.collectAsState(),
        onRefresh = viewModel::refresh,
        mode = mode,
        playersTeamMap = selectedPlayersState.playersTeamMap,
        onCaptainChanged = selectedPlayersState::setCaptain.apply {
            analytics.sendEventForAnalytics(
                USER_CLICK,
                SET_CAPTAIN,
                mapOf(
                    TEAM_CREATE_MODE.name to AUTO_CREATE_TEAM.name,
                    MATCH_ID.name to matchId,
                    PLAYER_ID.name to selectedPlayersState.captain.value
                )
            )
        },
        onViceCaptainChanged = selectedPlayersState::setViceCaptain.apply {
            AnalyticsHelper.getAppAnalytics().sendEventForAnalytics(USER_CLICK,
                SET_VICE_CAPTAIN,
                mapOf(
                    TEAM_CREATE_MODE.name to AUTO_CREATE_TEAM.name,
                    MATCH_ID.name to matchId,
                    PLAYER_ID.name to selectedPlayersState.captain.value
                )
            )
        },
        players = selectedPlayersState.getAllSelectedPlayers(),
        percentageInfos = viewModel.squadPercentagesMap,
        captainId = selectedPlayersState.captain,
        vcId = selectedPlayersState.viceCaptain,
        onJoinClick = {
            val savedTeamId = viewModel.saveTeam(checkRules = checkRules)

            when (mode) {
                JoinContest -> {
                    analytics.sendEventForAnalytics(USER_CLICK, SAVE_TEAM)
//
                    /**
                     * SAVE TEAM
                     */
                    scope.launch {
                        val response = viewModel.saveTeam(checkRules)
                        if (response.isNotEmpty()){
                            showToast("Team saved")
                        }
                    }
                    navigator.popBackStack(
                        route = getLastTeamCreationRoute(navController), inclusive = false
                    )
                }
                EditTeam -> {
                    analytics.sendEventForAnalytics(
                        USER_CLICK,
                        EDIT_TEAM,
                        mapOf(MATCH_ID.name to matchId, TEAM_ID.name to savedTeamId)
                    )
                    navigator.popBackStack(
                        route = getLastTeamCreationRoute(navController), inclusive = false
                    )
                }
            }

        },
        onEditClick = {
            moveToSelectPlayerScreen(
                viewModel = viewModel,
                navigator = navigator,
                navController = navController,
                checkRules = checkRules,
                matchId = matchId,
                teamId = teamId,
                tempTeam = tempTeam,
                mode = mode
            )
        },
    )
}

private fun getLastTeamCreationRoute(navController: NavController): String {
    return navController.backQueue.find {
        teamCreationScreens.contains(it.destination.route)
    }?.destination?.route!!
}

private suspend fun moveToSelectPlayerScreen(
    viewModel: CreateTeamViewModel,
    navigator: DestinationsNavigator,
    navController: NavController,
    checkRules: Boolean,
    matchId: String,
    teamId: String,
    tempTeam: Boolean,
    mode: TeamCreateMode,
) {
    viewModel.copyToTemporaryPlayerState()
    // checking if select-player is the previous screen
    if (navController.previousBackStackEntry?.destination?.route ==
        SelectPlayerScreenDestination.route
    ) {
        navigator.popBackStack()
    } else {
        navigator.navigate(
            SelectPlayerScreenDestination(
                matchId = matchId,
                teamId = teamId,
                tempTeam = tempTeam,
                checkRules = checkRules,
                mode = mode,
            )
        )
    }
}

@Composable
private fun SelectedPlayersState.getAllSelectedPlayers() = remember(this) {
    val selectedPlayersState = this
    snapshotFlow {
        val allPlayersMap = selectedPlayersState.allPlayersMap
        if (allPlayersMap.isEmpty()) {
            return@snapshotFlow listOf()
        }

        selectedPlayersState.selectedPlayerIds
            .toList()
            .map { (playerId) ->
                allPlayersMap[playerId]!!
            }.sortedBy {
                it.role
            }
    }.flowOn(Dispatchers.Default)

}.collectAsState(initial = listOf())
