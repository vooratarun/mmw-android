package com.makemywin.app.ui.create_team.auto_create_loading

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.ui.destinations.JoinMatchFlowScreenDestination
import com.makemywin.app.ui.destinations.TeamOverviewScreenDestination
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.utils.safeTry
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.first

@Destination("auto-create-loading")
@Composable
fun AutoCreateLoadingScreen(
    matchId: String,
    checkRules: Boolean,
    navigator: DestinationsNavigator,
) {
    val viewModel = hiltViewModel<AutoCreateViewModel>()
    val isCompletedFlow = remember {
        MutableSharedFlow<Unit>(1)
    }

    AutoCreateLoadingScreenUI({
        isCompletedFlow.tryEmit(Unit)
    })

    LaunchedEffect(Unit) {
        safeTry(catch = {
            navigator.popBackStack()
            showToast(it.message ?: "Something went wrong")
        }) {
            val generateTeamAsync = async {
                viewModel.generateTeam(matchId, listOf())
            }
            isCompletedFlow.first()
            launchTeamOverviewScreen(matchId, checkRules, generateTeamAsync.await(), navigator)
        }

    }
}

private fun launchTeamOverviewScreen(matchId: String, checkRules: Boolean, teamId: String, navigator: DestinationsNavigator) {
    navigator.navigate(
        direction = TeamOverviewScreenDestination(
            matchId = matchId,
            checkRules = checkRules,
            teamId = teamId,
            tempTeam = true
        ),
        builder = {
            popUpTo(JoinMatchFlowScreenDestination.route) {
                inclusive = false
            }
        }
    )
}
