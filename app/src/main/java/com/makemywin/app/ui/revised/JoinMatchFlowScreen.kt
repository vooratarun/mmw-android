package com.makemywin.app.ui.revised

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.analytics.models.EventName.PROFILE_PICTURE
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.models.MatchStatus.upcoming
import com.makemywin.app.models.Rank
import com.makemywin.app.ui.contests.join_contest.components.RankDistributionUI
import com.makemywin.app.ui.create_team.TeamCreateMethod.AutoCreate
import com.makemywin.app.ui.create_team.TeamCreateMethod.ManualCreate
import com.makemywin.app.ui.create_team.TeamCreateMode.JoinContest
import com.makemywin.app.ui.destinations.AutoCreateLoadingScreenDestination
import com.makemywin.app.ui.destinations.LeaderBoardScreenDestination
import com.makemywin.app.ui.destinations.PlaygroundScreenDestination
import com.makemywin.app.ui.destinations.ProfileScreenDestination
import com.makemywin.app.ui.destinations.SelectPlayerScreenDestination
import com.makemywin.app.ui.destinations.SelectTeamScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.LifecycleLaunchedEffect
import com.makemywin.app.utils.rememberMutableState
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("StateFlowValueCalledInComposition")
@Destination(route = "join-match-flow")
@Composable
fun JoinMatchFlowScreen(
    matchId: String,
    navigator: DestinationsNavigator,
) {
    val joinMatchFlowViewModel: JoinMatchFlowViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()
    val analytics = getAppAnalytics()

    LifecycleLaunchedEffect(walletViewModel) {
        walletViewModel.refresh()
        joinMatchFlowViewModel.refreshAll()
    }
    val coroutineScope = rememberCoroutineScope()
    val showSortOptions = remember {
        mutableStateOf(false)
    }
    val showFilterOptions = remember {
        mutableStateOf(false)
    }

    val rankList = rememberMutableState(value = emptyList<Rank>())
    val showRankList = rememberMutableState(value = false)
    if(rankList.value.isNotEmpty()) {
        RankDistributionUI(
            show = showRankList.value,
            rankDistribution = rankList.value,
            onDismissRequest = {
                showRankList.value = false
            }
        )
    }
    val showResponse = rememberMutableState(value = true)

    JoinMatchFlowScreenUI(
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
        allContestsFlow = joinMatchFlowViewModel.allContestsFlow.collectAsState(),
        matchInfoState = joinMatchFlowViewModel.matchInfoState.collectAsState(),
        myContestsState = joinMatchFlowViewModel.myContestsState.collectAsState(),
        cgFilters = joinMatchFlowViewModel.cgFilters.collectAsState(),
        isRefreshingFlow = joinMatchFlowViewModel.isRefreshingFlow.collectAsState(),
        myTeamsFlow = joinMatchFlowViewModel.myTeamsState.collectAsState(),
        myTeamsCount = joinMatchFlowViewModel.myTeamsCount,
        myContestCount = joinMatchFlowViewModel.myContestsCount,
        onUserIconClick = {
            analytics.sendEventForAnalytics(USER_CLICK, PROFILE_PICTURE)
            onUserIconClick(navigator)
        },
        onTabSelected = { selectedTab ->
            joinMatchFlowViewModel.refresh(selectedTab)
        },
        onRefresh = { tab ->
            joinMatchFlowViewModel.refresh(tab)
        },
        showResponse = showResponse,
        sortAndFilters = joinMatchFlowViewModel.sortAndFilters,
        showSortOptions = showSortOptions,
        showFilterOptions = showFilterOptions,
        selectedFilterState = joinMatchFlowViewModel.selectedFilterState,
        sortContestsBy = { sortOption -> joinMatchFlowViewModel.sortContestsBy(sortOption) },
        updateFilters = { selectedFilterState, close ->
            if(close)
                showFilterOptions.value = false
            coroutineScope.launch {
                showResponse.value = false
            }.invokeOnCompletion {_->
                joinMatchFlowViewModel.updateFilters(selectedFilterState)
            }
            coroutineScope.launch {
                delay(200)
                showResponse.value = true
            }

        },
        updateQuickFilters = { sortsAndFilters-> joinMatchFlowViewModel.updateQuickFilters(sortsAndFilters)},
        onContestClicked = {
            /**
             * team count == 0 , then open create team flow (default : manual create)
             * team count >= 1 , open select team screen and continue with join contest flow
             */
            when(joinMatchFlowViewModel.myTeamsCount.value){
                0 -> {
                    // TODO: move to MY TEAMS tab
                    openManualCreateFlow(matchId = joinMatchFlowViewModel.matchId.value, checkRules = joinMatchFlowViewModel.teamCreateRules.value, navigator = navigator)
                }
                else -> {
                    openSelectTeamScreen(
                        matchId = joinMatchFlowViewModel.matchId.value,
                        amount = it.entryFee.getDisplayAmount().toInt(),
                        contestId = it.contestId,
                        contestGroupId = it.contestGroupId,
                        sportsId = joinMatchFlowViewModel.sportsId.value,
                        navigator = navigator
                    )
                }
            }
        },
        onCreateTeamClicked = { teamCreateMethod, teamCreateRules ->
            when(teamCreateMethod){
                ManualCreate -> { openManualCreateFlow(matchId = joinMatchFlowViewModel.matchId.value, checkRules = teamCreateRules, navigator = navigator) }
                AutoCreate   -> { openAutoCreateFlow(matchId = joinMatchFlowViewModel.matchId.value, checkRules = teamCreateRules, navigator = navigator) }
            }
        },
        onMyTeamClicked = {
            navigateToTeamPreview(
                matchId = matchId,
                teamId = it.teamId,
                teamName = it.name,
                navigator = navigator,
                checkRules = joinMatchFlowViewModel.teamCreateRules.value
            )
        },
        openJoinContest = {
            /**
             * Q1. should there be any join more option?
             */
            // TODO: open join contest
        },
        onPriceDistributionClicked = {
            rankList.value = it
            showRankList.value = true
        },
        openLeaderboard = { teamId, contestId ->
            navigateToLeaderBoardScreen(
                matchId = matchId,
                contestId = contestId,
                teamId = teamId,
                navigator = navigator
            )
        },
        openTeamPreview = { teamId, teamName ->
            navigateToTeamPreview(
                matchId = matchId,
                teamId = teamId,
                teamName = teamName,
                navigator = navigator,
                checkRules = joinMatchFlowViewModel.teamCreateRules.value
            )
        },
    )
}

private fun onUserIconClick(navigator: DestinationsNavigator) {
    navigator.navigate(ProfileScreenDestination)
}
private fun openSelectTeamScreen(
    matchId: String,
    navigator: DestinationsNavigator,
    amount: Int,
    contestId: String,
    sportsId: Int,
    contestGroupId: String
){
    navigator.navigate(SelectTeamScreenDestination(matchId = matchId, amount = amount, contestId = contestId, contestGroupId = contestGroupId, sportsId = sportsId))
}

private fun openAutoCreateFlow(matchId: String, checkRules: Boolean, navigator: DestinationsNavigator){
    navigator.navigate(AutoCreateLoadingScreenDestination(matchId = matchId, checkRules = checkRules))
}

private fun openManualCreateFlow(matchId: String, checkRules: Boolean, navigator: DestinationsNavigator){
    navigator.navigate(SelectPlayerScreenDestination(matchId = matchId, checkRules = checkRules, teamId = "", tempTeam = true, mode = JoinContest))
}

private fun navigateToTeamPreview(
    matchId: String,
    teamId: String,
    teamName: String,
    checkRules: Boolean,
    navigator: DestinationsNavigator,
) {
    val destination = PlaygroundScreenDestination(
        title = "My Team ($teamName)",
        matchId = matchId,
        teamId = teamId,
        matchStatus = upcoming,
        checkRules = checkRules
    )
    navigator.navigate(destination)
}

private fun navigateToLeaderBoardScreen(
    matchId: String, contestId: String, teamId: String, navigator: DestinationsNavigator,
) {
    val leaderBoardNavigator = LeaderBoardScreenDestination(
        matchId = matchId,
        contestId = contestId,
        teamId = teamId,
        isUpcoming = true
    )
    navigator.navigate(leaderBoardNavigator)
}