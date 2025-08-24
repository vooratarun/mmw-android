package com.makemywin.app.ui.playground

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.ui.create_team.TeamCreateMode.EditTeam
import com.makemywin.app.ui.destinations.JoinContestScreenDestination
import com.makemywin.app.ui.destinations.SelectPlayerScreenDestination
import com.makemywin.app.utils.LifecycleLaunchedEffect
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Suppress("UNUSED_PARAMETER")
@Destination(route = "playground")
@Composable
fun PlaygroundScreen(
    title: String,
    matchId: String,
    teamId: String,
    matchStatus: MatchStatus,
    checkRules: Boolean = false, /*todo : check rules */
    navigator: DestinationsNavigator,
    isMyTeam: Boolean = true,
) {
    val viewModel = hiltViewModel<PlaygroundViewModel>()

    LifecycleLaunchedEffect {
        viewModel.refresh()
    }
    PlaygroundScreenUI(
        title = title,
        matchStatus = matchStatus,
        checkRules = checkRules,
        matchInfo = viewModel.matchInfoFlow.collectAsState(),
        selectedTeamInfoState = viewModel.selectedTeamInfoFlow.collectAsState(),
        playerMap = viewModel.allPlayersMap,
        playerTeamMap = viewModel.playerTeamInfoMap,
        playerPointsMap = viewModel.playerPointsMap,
        playingPlayers = viewModel.playingPlayersFlow.collectAsState(),
        isRefreshing = viewModel.isRefreshingFlow.collectAsState(),
        onRefresh = viewModel::refresh,
        isMyTeam = isMyTeam,
        openJoinContest = {
            navigator.navigate(JoinContestScreenDestination(matchId = matchId, teamId = teamId, sportsId = viewModel.sportsId.value))
        },
        openEditTeam = {
            navigator.navigate(
                SelectPlayerScreenDestination(matchId = matchId, teamId = teamId, checkRules = checkRules, tempTeam = false, mode = EditTeam)
            )
        }
    )
}