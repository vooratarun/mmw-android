package com.makemywin.app.ui.splash

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavOptionsBuilder
import com.makemywin.app.ui.NavGraphs
import com.makemywin.app.ui.destinations.BasicInfoScreenDestination
import com.makemywin.app.ui.destinations.HomeScreenDestination
import com.makemywin.app.ui.destinations.SplashScreenDestination
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.launch

@Destination(route = "splash", start = true)
@Composable
fun SplashScreen(
    navigator: DestinationsNavigator,
) {
    val splashViewModel = hiltViewModel<SplashViewModel>()
    val coroutineScope = rememberCoroutineScope()

    SplashScreenUI {
        coroutineScope.launch {
            launchNextScreen(
                viewModel = splashViewModel,
                navigator = navigator
            )
        }

    }
}

private suspend fun launchNextScreen(
    viewModel: SplashViewModel,
    navigator: DestinationsNavigator,
) {
    val options: NavOptionsBuilder.() -> Unit = {
        popUpTo(SplashScreenDestination.route) {
            inclusive = true
        }
    }
    when {
//        !viewModel.isOnBoardingCompleted() ->
//            navigator.navigate(direction = OnBoardingScreenDestination, builder = options)
        !viewModel.isLoggedIn() ->
            navigator.navigate(direction = NavGraphs.login, builder = options)
        !viewModel.isBasicInfoSaved() ->
            navigator.navigate(direction = BasicInfoScreenDestination(), builder = options)
        else ->
            navigator.navigate(direction = HomeScreenDestination, builder = options)
    }
}


