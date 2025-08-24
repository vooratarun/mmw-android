package com.makemywin.app.ui.revised

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.makemywin.app.BuildConfig
import com.makemywin.app.R.drawable
import com.makemywin.app.animationUtils.slideInFromBottom
import com.makemywin.app.animationUtils.slideOutToBottom
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.*
import com.makemywin.app.models.SortAndFilters.Filters
import com.makemywin.app.models.SortAndFilters.HighRisk
import com.makemywin.app.models.SortAndFilters.LowRisk
import com.makemywin.app.models.SortAndFilters.Mega
import com.makemywin.app.models.SortAndFilters.Sort
import com.makemywin.app.models.SortOption.Relevance
import com.makemywin.app.ui.common.AppTabRow
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonBottomSheetScaffold
import com.makemywin.app.ui.common.ContestStatus.completed
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.create_team.TeamCreateMethod
import com.makemywin.app.ui.create_team.TeamCreateMethod.AutoCreate
import com.makemywin.app.ui.create_team.TeamCreateMethod.ManualCreate
import com.makemywin.app.ui.my_contests.MyContestsUI
import com.makemywin.app.ui.my_upcoming_match.UpComingMatchWithTimer
import com.makemywin.app.ui.profile.components.UserProfileImage
import com.makemywin.app.ui.revised.models.MatchFlowTabs
import com.makemywin.app.ui.revised.models.MatchFlowTabs.Contests
import com.makemywin.app.ui.revised.models.MatchFlowTabs.MyContests
import com.makemywin.app.ui.revised.models.MatchFlowTabs.MyTeams
import com.makemywin.app.ui.revised.screens.AllContestsListUI
import com.makemywin.app.ui.revised.screens.FooterUI
import com.makemywin.app.ui.revised.screens.MyTeamsListUI
import com.makemywin.app.ui.sort_and_filters.SelectedFilterState
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberTaskStateSuccess
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun JoinMatchFlowScreenUI(
    balanceInfo: State<TaskState<CashInfo>>,
    onUserIconClick: () -> Unit,
    myContestCount: MutableState<Int>,
    myTeamsCount: MutableState<Int>,
    onTabSelected: (MatchFlowTabs) -> Unit,
    modifier: Modifier = Modifier,
    matchInfoState: State<TaskState<MatchInfo>>,
    cgFilters: State<TaskState<CGFiltersResponse>>,
    selectedFilterState: MutableState<SelectedFilterState>,
    showFilterOptions: MutableState<Boolean>,
    showSortOptions: MutableState<Boolean>,
    sortAndFilters: MutableState<SortsAndFilters>,
    isRefreshingFlow: State<Boolean>,
    onRefresh: (MatchFlowTabs) -> Unit,
    sortContestsBy: (SortOption) -> Unit,
    onCreateTeamClicked: (TeamCreateMethod, Boolean) -> Unit, // manual/auto-create : teamCreateRules
    onMyTeamClicked: (MyTeamDisplayItem) -> Unit,
    onContestClicked: (ContestGroup) -> Unit,
    updateFilters: (SelectedFilterState, Boolean) -> Unit,
    openLeaderboard: (String, String) -> Unit, // teamId, contestId
    openTeamPreview: (String, String) -> Unit, // teamId, teamName
    openJoinContest: (String) -> Unit,         // teamId
    onPriceDistributionClicked: (List<Rank>) -> Unit, // list of ranks
    updateQuickFilters: (SortsAndFilters) -> Unit,
    allContestsFlow: State<TaskState<List<ContestGroup>>>,
    showResponse: MutableState<Boolean>,
    myTeamsFlow: State<TaskState<List<MyTeamDisplayItem>>>,
    myContestsState: State<TaskState<List<MyContest>>>,
) {

    val selectedSortOption = remember {
        mutableStateOf(Relevance)
    }
    val coroutineScope = rememberCoroutineScope()
    val pagerState = rememberPagerState()
    Box(modifier = Modifier.fillMaxSize()){

        CommonBottomSheetScaffold(
            appBar = {
                AppBar(
                    balanceInfo = balanceInfo,
                    onUserIconClick = onUserIconClick
                )
            },
            appBarExtra = {
                matchInfoState.Render() { matchInfo ->
                    UpComingMatchWithTimer(
                        matchInfo = matchInfo,
                        modifier = Modifier.padding(vertical = Dimens._12)
                    )
                }
            },
            sheetPeekHeight = 0.dp,
            bottomSheetContent = {
                cgFilters.Render { filtersResponse ->
                    FooterUI(
                        selectedSortOption = selectedSortOption.value,
                        onSortSelected = {
                            coroutineScope.launch {
                                showResponse.value = false
                            }.invokeOnCompletion {_->
                                sortContestsBy(it)
                            }
                            showSortOptions.value = false
                            selectedSortOption.value = it
                            coroutineScope.launch {
                                delay(200)
                                showResponse.value = true
                            }
                        },
                        updateFilters = updateFilters,
                        cgFilters = filtersResponse,
                        showFilterOptions = showFilterOptions,
                        showSortOptions = showSortOptions,
                        selectedFilterState = selectedFilterState.value,
                        modifier = modifier.fillMaxWidth()
                    )
                }
            }
        ){
            onTabSelected(matchFlowTabsList[pagerState.currentPage])

            Column(modifier = Modifier) {
                val tabsNames = listOf(
                    "Contests",
                    "My Contests ${if(myContestCount.value!=0) "(${myContestCount.value})" else ""}",
                    "My Teams ${if(myTeamsCount.value!=0) "(${myTeamsCount.value})" else ""}"
                )
                AppTabRow(
                    selectedTabIndex = pagerState.currentPage,
                    tabTextList = tabsNames,
                    onTabSelected = { index ->
                        onTabSelected(matchFlowTabsList[index])
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }},
                    modifier = Modifier
                        .padding(horizontal = Dimens.marginScreen)
                        .padding(top = Dimens.marginScreen)
                )
                HorizontalPager(
                    count = tabsNames.size,
                    state = pagerState,
                    key = { tabsNames[it] },
                    modifier = Modifier.fillMaxSize()
                ) { index ->
                    when (index) {
                        0 -> {
                            AllContestsListUI(
                                matchContests = if(showResponse.value) allContestsFlow else rememberTaskStateSuccess(value = emptyList()),
                                isRefreshing = isRefreshingFlow,
                                sortAndFilters = sortAndFilters,
                                selectedFilterState = selectedFilterState.value,
                                onRefresh = { onRefresh(Contests) },
                                selectedSortOption = selectedSortOption,
                                onClickSortAndFilter = { it, value ->
                                    when(it){
                                        Sort -> {
                                            if(showFilterOptions.value)
                                                showFilterOptions.value = false
                                            showSortOptions.value = true
                                        }
                                        Mega -> {
                                            updateQuickFilters(sortAndFilters.value.copy(MegaSelected = value))
                                        }
                                        LowRisk -> {
                                            if(sortAndFilters.value.HighRiskSelected){
                                                updateQuickFilters(sortAndFilters.value.copy(HighRiskSelected = false))
                                            }
                                            updateQuickFilters(sortAndFilters.value.copy(LowRiskSelected = value))
                                        }
                                        HighRisk -> {
                                            if(sortAndFilters.value.LowRiskSelected){
                                                updateQuickFilters(sortAndFilters.value.copy(LowRiskSelected = false))
                                            }
                                            updateQuickFilters(sortAndFilters.value.copy(HighRiskSelected = value))
                                        }
                                        Filters -> {
                                            if(showSortOptions.value)
                                                showSortOptions.value = false
                                            showFilterOptions.value = true
                                        }
                                    }
                                },
                                onContestClicked = {
                                    if(myTeamsCount.value == 0){
                                        coroutineScope.launch { pagerState.animateScrollToPage(2) }
                                        showToast("Create a team!")
                                    } else {
                                        onContestClicked(it)
                                    }
                                }
                            )
                        }
                        1 -> {
                            MyContestsUI(
                                myContestsList = myContestsState,
                                contestStatus = completed,
                                openJoinContest = openJoinContest,
                                openLeaderboard = openLeaderboard,
                                openTeamPreview = openTeamPreview,
                                isRefreshing = isRefreshingFlow,
                                onRefresh = { onRefresh(MyContests) },
                                modifier = Modifier
                                    .padding(horizontal = Dimens.marginScreen),
                                onPriceDistributionClicked = onPriceDistributionClicked
                            )
                        }
                        2 -> {
                            MyTeamsListUI(
                                myTeamDisplayItems = myTeamsFlow,
                                isMyTeamsRefreshing = isRefreshingFlow,
                                onRefresh = { onRefresh(MyTeams) },
                                onMyTeamClicked = onMyTeamClicked
                            )
                        }
                    }
                }
            }
        }


        AnimatedVisibility(
            visible = pagerState.currentPage==2,
            enter = slideInFromBottom,
            exit = slideOutToBottom
        ) {
            Box(Modifier.fillMaxSize()){
                matchInfoState.Render() { matchInfo ->
                    Row(
                        modifier = modifier
                            .align(Alignment.BottomCenter)
                            .padding(horizontal = Dimens.marginScreen)
                    ) {
                        Button(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(Dimens._32),
                            onClick = { onCreateTeamClicked(ManualCreate, matchInfo.teamCreateRules) },
                        ) {
                            Text(text = "Manual Create")
                        }
                        if (matchInfo.playing11Announced || BuildConfig.DEBUG) {
                            Spacer(modifier = Modifier.width(Dimens.marginScreen))
                            Button(
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(Dimens._32),
                                onClick = { onCreateTeamClicked(AutoCreate, matchInfo.teamCreateRules) }
                            ) {
                                Text(text = "Auto-Create")
                            }
                        }
                    }
                }
            }
        }
    }
}
private val matchFlowTabsList = listOf(
    Contests,
    MyContests,
    MyTeams,
)
@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    onUserIconClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column {
        TopAppBar(
            modifier = modifier,
            backgroundColor = MaterialTheme.colors.primary,
            elevation = Dimens._0,
            navigationIcon = { BackIcon() },
            title = {
                AppImage(
                    model = painterResource(id = drawable.logo_home),
                    contentDescription = "Logo"
                )
            },
            actions = {
                BalanceCardUI(
                    balanceInfoState = balanceInfo,
                    modifier = Modifier.align(Alignment.CenterVertically),
                )
                Spacer(modifier = Modifier.width(Dimens._12))
                Box {
                    UserProfileImage(
                        imageUrl = "",
                        modifier = Modifier
                            .size(Dimens._32)
                            .clip(CircleShape)
                            .clickable(onClick = onUserIconClick)
                    )
                    Image(
                        painter = painterResource(id = drawable.ic_profile),
                        contentDescription = "",
                        modifier = Modifier
                            .size(Dimens._12)
                            .align(Alignment.BottomStart)
                    )
                }
                Spacer(modifier = Modifier.width(Dimens.marginScreen))
            }
        )
    }
}

//@Preview(showBackground = true, backgroundColor = 0xfff)
//@Composable
//private fun HomeScreenUIPreview() {
//    MakeMyWinTheme {
//        JoinMatchFlowScreenUI(
//            matchId = rememberMutableState(value = ""),
//            balanceInfo = rememberTaskStateSuccess(value = CashInfo(10000)),
//            onUserIconClick = {},
//            myContestCount = rememberMutableState(value = 0),
//            myTeamsCount = rememberMutableState(value = 2),
//            onTabSelected = {},
//        )
//    }
//}