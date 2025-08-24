package com.makemywin.app.ui.revised.selectTeam

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavController
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.custom.sharedViewModel
import com.makemywin.app.ui.DestinationGroups
import com.makemywin.app.ui.create_team.TeamCreateMethod.AutoCreate
import com.makemywin.app.ui.create_team.TeamCreateMethod.ManualCreate
import com.makemywin.app.ui.destinations.AutoCreateLoadingScreenDestination
import com.makemywin.app.ui.destinations.JoinContestConfirmScreenDestination
import com.makemywin.app.ui.destinations.SelectPlayerScreenDestination
import com.makemywin.app.ui.revised.JoinMatchFlowViewModel
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@SuppressLint("StateFlowValueCalledInComposition")
@Destination(route = "select-team")
@Composable
fun SelectTeamScreen(
    matchId: String,
    amount: Int,
    contestId: String,
    sportsId: Int,
    contestGroupId: String,
    navController: NavController,
    navigator: DestinationsNavigator,
) {
    val joinMatchFlowViewModel = sharedViewModel<JoinMatchFlowViewModel>(
        destinationGroup = DestinationGroups.joinMatchFlow,
        navController = navController
    )
    val walletViewModel: WalletViewModel = activityViewModel()
    val analytics = getAppAnalytics()

    LaunchedEffect(key1 = walletViewModel){
        walletViewModel.refresh()
        joinMatchFlowViewModel.selectedTeams.clear()
        joinMatchFlowViewModel.contestId.value = contestId
        joinMatchFlowViewModel.refreshMyContestTeams()
    }

    SelectTeamScreenUI(
        matchInfoState = joinMatchFlowViewModel.matchInfoState.collectAsState(),
        isRefreshingFlow = joinMatchFlowViewModel.isRefreshingFlow.collectAsState(),
        myTeamsFlow = joinMatchFlowViewModel.myTeamsForContestsState.collectAsState(),
        selectedTeams = joinMatchFlowViewModel.selectedTeams,
        maxEntriesAllowed = joinMatchFlowViewModel.maxEntriesAllowed,
        toggleSelection = {
            // if team is already there, remove it.
            if(joinMatchFlowViewModel.selectedTeams.contains(it.teamId)){
                joinMatchFlowViewModel.selectedTeams.remove(it.teamId)
            } else if(joinMatchFlowViewModel.maxEntriesAllowed.value==1){
                // Clear the current list if only 1 team can be selected
                joinMatchFlowViewModel.selectedTeams.clear()
                joinMatchFlowViewModel.selectedTeams.add(it.teamId)
            } else {
                // if max entries is greater than the current selected teams size, add the team.
                if(joinMatchFlowViewModel.maxEntriesAllowed.value > joinMatchFlowViewModel.selectedTeams.size){
                    joinMatchFlowViewModel.selectedTeams.add(it.teamId)
                } else {
                    showToast("Can't select more than ${joinMatchFlowViewModel.maxEntriesAllowed.value} teams")
                }
            }
        },
        onRefresh = { joinMatchFlowViewModel.refreshMyContestTeams() },
        onCreateTeamClicked = { teamCreateMethod, teamCreateRules ->
            when(teamCreateMethod){
                ManualCreate -> { openManualCreateFlow(matchId = joinMatchFlowViewModel.matchId.value, checkRules = teamCreateRules, navigator = navigator) }
                AutoCreate   -> { openAutoCreateFlow(matchId = joinMatchFlowViewModel.matchId.value, checkRules = teamCreateRules, navigator = navigator) }
            }
        },
        onNextClicked = {
            openJoinContestConfirmationScreen(
                matchId = matchId,
                teamId = joinMatchFlowViewModel.selectedTeams.joinToString( ";" ),
                amount = amount,
                contestId = contestId,
                contestGroupId = contestGroupId,
                navigator = navigator,
                sportsId = sportsId
            )
        }
    )

}

private fun openJoinContestConfirmationScreen(matchId: String, teamId: String, amount: Int, contestId: String, contestGroupId: String, sportsId: Int, navigator: DestinationsNavigator){
    navigator.navigate(JoinContestConfirmScreenDestination(matchId = matchId, teamId = teamId, contestId = contestId, contestGroupId = contestGroupId, amountToPay = amount, sportsId = sportsId))
}

private fun openAutoCreateFlow(matchId: String, checkRules: Boolean, navigator: DestinationsNavigator){
    navigator.navigate(AutoCreateLoadingScreenDestination(matchId = matchId, checkRules = checkRules))
}

private fun openManualCreateFlow(matchId: String, checkRules: Boolean, navigator: DestinationsNavigator){
    navigator.navigate(SelectPlayerScreenDestination(matchId = matchId, checkRules = checkRules, teamId = "", tempTeam = true))
}