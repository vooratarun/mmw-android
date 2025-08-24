package com.makemywin.app.ui.contests.join_contest.success

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavOptionsBuilder
import com.makemywin.app.ui.destinations.HomeScreenDestination
import com.makemywin.app.ui.destinations.MyMatchesScreenDestination
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination(route = "join-contest-success")
@Composable
fun JoinContestSuccessScreen(
    navigator: DestinationsNavigator
) {
    val joinContestSuccessViewModel: JoinContestSuccessViewModel = hiltViewModel()

    JoinContestSuccessScreenUI(
        onGoToMyMatchesClicked = {
            launchNextScreen(navigator = navigator)
        }
    )
}

private fun launchNextScreen(
    navigator: DestinationsNavigator,
) {
    val options: NavOptionsBuilder.() -> Unit = {
        popUpTo(HomeScreenDestination.route) {
            inclusive = false
        }
    }
    navigator.navigate(direction = MyMatchesScreenDestination, builder = options)
}
