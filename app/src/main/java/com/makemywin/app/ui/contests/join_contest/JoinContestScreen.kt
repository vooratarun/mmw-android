package com.makemywin.app.ui.contests.join_contest

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.makemywin.app.analytics.AnalyticsHelper
import com.makemywin.app.analytics.models.EventName.JOIN_CONTEST
import com.makemywin.app.analytics.models.EventName.SINGLE_CONTEST_SELECTED
import com.makemywin.app.analytics.models.EventParameters.CONTEST_ID
import com.makemywin.app.analytics.models.EventParameters.MATCH_ID
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.models.SortAndFilters.Filters
import com.makemywin.app.models.SortAndFilters.HighRisk
import com.makemywin.app.models.SortAndFilters.LowRisk
import com.makemywin.app.models.SortAndFilters.Mega
import com.makemywin.app.models.SortAndFilters.Sort
import com.makemywin.app.models.SortOption.Relevance
import com.makemywin.app.ui.deposit.DepositActivity
import com.makemywin.app.ui.destinations.JoinContestConfirmScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.LifecycleLaunchedEffect
import com.makemywin.app.utils.getDataOrNull
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.math.BigDecimal

@Suppress("UNUSED_PARAMETER")
@Destination(route = "join-contest")
@Composable
fun JoinContestScreen(
    matchId: String,
    teamId: String,
    sportsId: Int,
    navigator: DestinationsNavigator,
    navController: NavController,
) {
    val joinContestViewModel: JoinContestViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()
    LifecycleLaunchedEffect(walletViewModel) {
        walletViewModel.refresh()
    }
    val context = LocalContext.current
    val balanceState = walletViewModel.balanceFlow.collectAsState()
    val analytics = AnalyticsHelper.getAppAnalytics()
    val showSortOptions = remember {
        mutableStateOf(false)
    }
    val showFilterOptions = remember {
        mutableStateOf(false)
    }
    val selectedSortOption = remember {
        mutableStateOf(Relevance)
    }
    val showResponse = rememberMutableState(value = true)
    val response = rememberMutableState(value = joinContestViewModel.joinContestInfoFlow.collectAsState())
    val scope = rememberCoroutineScope()
    JoinContestScreenUI(
        matchContests = if(showResponse.value) response.value else rememberTaskStateSuccess(value = emptyList()),
        matchInfoState = joinContestViewModel.matchInfoState.collectAsState(),
        balanceInfo = balanceState,
        cgFilters = joinContestViewModel.cgFilters.collectAsState(),
        isRefreshing = joinContestViewModel.isRefreshingFlow.collectAsState(),
        sortAndFilters = joinContestViewModel.sortAndFilters,
        showSortOptions = showSortOptions,
        showFilterOptions = showFilterOptions,
        selectedFilterState = joinContestViewModel.selectedFilterState.value,
        onRefresh = {
            walletViewModel.refresh()
            joinContestViewModel.refresh()
        },
        selectedSortOption = selectedSortOption,
        onSortSelected = {
            scope.launch {
                showResponse.value = false
            }.invokeOnCompletion {_->
                joinContestViewModel.sortContestsBy(it)
            }
            showSortOptions.value = false
            selectedSortOption.value = it
            scope.launch {
                delay(200)
                showResponse.value = true
            }

        },
        onJoinClick = { contest ->
            analytics.sendEventForAnalytics(
                USER_CLICK,
                SINGLE_CONTEST_SELECTED
            )
            analytics.sendEventForAnalytics(
                USER_CLICK,
                JOIN_CONTEST,
                mapOf(
                    MATCH_ID.name to matchId,
                    CONTEST_ID.name to contest.contestId
                )
            )
            val amount = contest.entryFee.amount
            if (amount > (balanceState.value.getDataOrNull()?.amount ?: BigDecimal.ZERO)) {
                val depositAmount = amount.intValueExact() - (balanceState.value.getDataOrNull()?.amount?.intValueExact()?:0)
                DepositActivity.launch(context = context, depositAmount = depositAmount)
            } else {
                navigator.navigate(
                    JoinContestConfirmScreenDestination(
                        matchId = matchId,
                        teamId = teamId,
                        contestId = contest.contestId,
                        contestGroupId = contest.contestGroupId,
                        amountToPay = amount.toInt(),
                        sportsId = sportsId
                    )
                )
            }
        },
        updateFilters = { it, close ->
            if(close)
                showFilterOptions.value = false
            scope.launch {
                showResponse.value = false
            }.invokeOnCompletion {_->
                joinContestViewModel.updateFilters(it)
            }
            scope.launch {
                delay(200)
                showResponse.value = true
            }
        },
        onClickSortAndFilter = { it, value ->
            when(it){
                Sort -> {
                    if(showFilterOptions.value)
                        showFilterOptions.value = false
                    showSortOptions.value = true
                }
                Mega -> {
                    joinContestViewModel.updateQuickFilters(joinContestViewModel.sortAndFilters.value.copy(MegaSelected = value))
                }
                LowRisk -> {
                    if(joinContestViewModel.sortAndFilters.value.HighRiskSelected){
                        joinContestViewModel.updateQuickFilters(joinContestViewModel.sortAndFilters.value.copy(HighRiskSelected = false))
                    }
                    joinContestViewModel.updateQuickFilters(joinContestViewModel.sortAndFilters.value.copy(LowRiskSelected = value))
                }
                HighRisk -> {
                    if(joinContestViewModel.sortAndFilters.value.LowRiskSelected){
                        joinContestViewModel.updateQuickFilters(joinContestViewModel.sortAndFilters.value.copy(LowRiskSelected = false))
                    }
                    joinContestViewModel.updateQuickFilters(joinContestViewModel.sortAndFilters.value.copy(HighRiskSelected = value))
                }
                Filters -> {
                    if(showSortOptions.value)
                        showSortOptions.value = false
                    showFilterOptions.value = true
                }
            }
        }
    )
}


