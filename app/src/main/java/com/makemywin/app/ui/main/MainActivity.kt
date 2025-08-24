package com.makemywin.app.ui.main

import android.content.Intent
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavOptions
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.makemywin.app.R
import com.makemywin.app.analytics.AnalyticsHelper
import com.makemywin.app.base.ComposeActivity
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.ui.NavGraphs
import com.makemywin.app.ui.destinations.*
import com.makemywin.app.ui.main.dialogs.app_update.AppUpdateBottomSheet
import com.makemywin.app.ui.main.models.BottomNavItem
import com.makemywin.app.ui.utils.collectCurrentRouteAsState
import com.makemywin.app.utils.toMutableMap
import com.ramcosta.composedestinations.DestinationsNavHost
import com.ramcosta.composedestinations.rememberNavHostEngine
import com.ramcosta.composedestinations.utils.findDestination
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComposeActivity() {

    @Inject
    lateinit var baseUrlRepo: BaseUrlRepo

    @Composable
    override fun Content() {
        SetStatusBarColor()
        MainScreen()
    }

    @Composable
    private fun SetStatusBarColor() {
        val controller = rememberSystemUiController()
        val primary = MaterialTheme.colors.primary
        LaunchedEffect(controller) {
            controller.setStatusBarColor(primary)
        }
    }

    private val bottomNavItems = listOf(
        BottomNavItem(
            name = "Home",
            selectedRes = R.drawable.nav_home_selected,
            unselectedRes = R.drawable.nav_home_unselected,
            destination = HomeScreenDestination,
        ),
        BottomNavItem(
            name = "My Matches",
            selectedRes = R.drawable.nav_matches_selected,
            unselectedRes = R.drawable.nav_matches_unselected,
            destination = MyMatchesScreenDestination,
        ),
        BottomNavItem(
            name = "Leaderboard",
            selectedRes = R.drawable.leaderboard_menu,
            unselectedRes = R.drawable.leaderboard_menu,
            destination = SeriesLeaderboardScreenDestination,
        ),
        BottomNavItem(
            name = "Referral",
            selectedRes = R.drawable.nav_referral_selected,
            unselectedRes = R.drawable.nav_referral_unselected,
            destination = ReferralScreenDestination,
        ),
        BottomNavItem(
            name = "Winnings",
            selectedRes = R.drawable.nav_winnings_selected,
            unselectedRes = R.drawable.nav_winnings_unselected,
            destination = WinningsScreenDestination,
        ),
    )

    @Composable
    private fun MainScreen() {
        val navHostEngine = rememberNavHostEngine()
        val navController = navHostEngine.rememberNavController()
        val currentRouteState = navController.collectCurrentRouteAsState()
        MainScreenUI(
            bottomNavItems = bottomNavItems,
            currentRoute = currentRouteState,
            onItemSelected = {
                onBottomNavItemClicked(
                    currentScreenRoute = currentRouteState.value,
                    selectedScreenRoute = it.destination.route,
                    navController = navController
                )
            },
        ) {
            DestinationsNavHost(
                engine = navHostEngine,
                navController = navController,
                navGraph = NavGraphs.root,
            )
        }
        AppUpdateBottomSheet()
        LaunchLoginListener(navController)
        LaunchScreenEventCapture(navController)
    }

    private val nonAuthScreens = setOf(
        NavGraphs.root.route,
        NavGraphs.login.route,
        SplashScreenDestination.route,
        EnterNumberScreenDestination.route,
        VerifyOtpScreenDestination.route,
        OnBoardingScreenDestination.route
    )

    @Composable
    private fun LaunchLoginListener(navController: NavController) {
        val viewModel = viewModel<MainActivityViewModel>()
        val context = LocalContext.current
        LaunchedEffect(navController) {
            viewModel.isLoggedInFlow.collect { isLoggedIn ->
                if (!isLoggedIn) {
                    // if not logged in & route is not in nonAuthScreens then reset
                    val shouldReset = navController.backQueue.any {
                        !nonAuthScreens.contains(it.destination.route)
                    }
                    if (shouldReset) {
                        context.startActivity(
                            Intent(context, MainActivity::class.java).apply {
                                addFlags(
                                    Intent.FLAG_ACTIVITY_NEW_TASK
                                        or
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK
                                )
                            }
                        )
                    }
                }
            }
        }
    }

    @Composable
    private fun LaunchScreenEventCapture(
        navController: NavController,
    ) {
        val appAnalytics = AnalyticsHelper.getAppAnalytics()
        LaunchedEffect(navController) {
            navController.currentBackStackEntryFlow.collect {
                val routeName = NavGraphs.root.findDestination(it.destination.route ?: "")?.routeId ?: return@collect
                appAnalytics.sendScreenVisitedEvent(
                    screenName = routeName,
                    screenClass = routeName,
                    parameters = it.arguments?.toMutableMap().apply {
                        this?.remove("android-support-nav:controller:deepLinkIntent")
                    } ?: mapOf()
                )
            }
        }
    }

    private fun onBottomNavItemClicked(
        currentScreenRoute: String,
        selectedScreenRoute: String,
        navController: NavController,
    ) {
        if (currentScreenRoute == selectedScreenRoute) return

        // popping up to first screen
        if (selectedScreenRoute == bottomNavItems.first().destination.route) {
            navController.popBackStack(
                route = selectedScreenRoute,
                inclusive = false
            )
        } else {
            navController.navigate(
                route = selectedScreenRoute,
                navOptions = NavOptions.Builder()
                    .setPopUpTo(bottomNavItems.first().destination.route, inclusive = false)
                    .build()
            )
        }
    }

    @Preview(showBackground = true, backgroundColor = 0xfff)
    @Composable
    private fun MainScreenPreview() {
        MainScreen()
    }

}
