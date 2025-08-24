package com.makemywin.app.ui.on_boarding

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.ui.NavGraphs
import com.makemywin.app.ui.destinations.OnBoardingScreenDestination
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination(route = "on-boarding")
@Composable
fun OnBoardingScreen(
    navigator: DestinationsNavigator,
) {
    val viewModel = hiltViewModel<OnBoardingViewModel>()
    Surface(
        color = MaterialTheme.colors.primary,
    ) {
        OnBoardingScreenUI(
            navigateToLogin = {
                navigateToLogin(viewModel = viewModel, navigator = navigator)
            }
        )
    }
}

private suspend fun navigateToLogin(
    viewModel: OnBoardingViewModel,
    navigator: DestinationsNavigator,
) {
    viewModel.setOnBoardingCompleted()
    navigator.navigate(NavGraphs.login) {
        popUpTo(OnBoardingScreenDestination.route) {
            this.inclusive = true
        }
    }
}
