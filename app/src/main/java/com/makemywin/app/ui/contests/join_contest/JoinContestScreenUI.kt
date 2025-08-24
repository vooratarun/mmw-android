package com.makemywin.app.ui.contests.join_contest

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedButton
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.*
import com.makemywin.app.models.SortAndFilters.Filters
import com.makemywin.app.models.SortAndFilters.HighRisk
import com.makemywin.app.models.SortAndFilters.LowRisk
import com.makemywin.app.models.SortAndFilters.Mega
import com.makemywin.app.models.SortAndFilters.Sort
import com.makemywin.app.models.SortOption.Relevance
import com.makemywin.app.preview.sampleCGFiltersResponse
import com.makemywin.app.preview.sampleMatchContestsResponse
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonBottomSheetScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.getTimeCountDownWithSec
import com.makemywin.app.ui.common.rememberCommonBottomSheetScaffoldState
import com.makemywin.app.ui.contests.join_contest.components.JoinContestCard
import com.makemywin.app.ui.contests.join_contest.components.RankDistributionUI
import com.makemywin.app.ui.sort_and_filters.FilterBottomSheet
import com.makemywin.app.ui.sort_and_filters.SelectedFilterState
import com.makemywin.app.ui.sort_and_filters.SortUI
import com.makemywin.app.ui.sort_and_filters.applyFilters
import com.makemywin.app.ui.sort_and_filters.applySorting
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import com.makemywin.app.utils.safeParse
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import me.onebone.toolbar.ExperimentalToolbarApi

@OptIn(ExperimentalToolbarApi::class, ExperimentalMaterialApi::class)
@Composable
fun JoinContestScreenUI(
    matchContests: State<TaskState<List<ContestGroup>>>,
    matchInfoState: State<TaskState<MatchInfo>>,
    sortAndFilters: MutableState<SortsAndFilters>,
    balanceInfo: State<TaskState<CashInfo>>,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    onSortSelected: (SortOption) -> Unit,
    showSortOptions: State<Boolean>,
    selectedSortOption: State<SortOption>,
    onJoinClick: suspend (ContestGroup) -> Unit,
    onClickSortAndFilter: (SortAndFilters, Boolean) -> Unit,
    modifier: Modifier = Modifier,
    showFilterOptions: MutableState<Boolean>,
    updateFilters: (SelectedFilterState, Boolean) -> Unit,
    selectedFilterState: SelectedFilterState,
    cgFilters: State<TaskState<CGFiltersResponse>>,
) {
    val commonScaffoldState = rememberCommonBottomSheetScaffoldState()

   CommonBottomSheetScaffold(
        modifier = modifier,
        commonBottomSheetScaffoldState = commonScaffoldState,
        appBar = {
            AppBar(
                balanceInfo = balanceInfo,
                matchInfoState = matchInfoState,
            )
        },
       sheetPeekHeight = 0.dp,
        appBarExtra = {
            Column {
                matchContests.Render {
                    LaunchedEffect(Unit) {
                        delay(500)
                        commonScaffoldState.collapsingToolbarScaffoldState.toolbarState.expand()
                    }
                }
            }
        },
        bottomSheetContent = {
            if(showSortOptions.value || showFilterOptions.value) {
                cgFilters.Render { filtersResponse ->
                    FooterUI(
                        selectedSortOption = selectedSortOption.value,
                        onSortSelected = onSortSelected,
                        updateFilters = updateFilters,
                        cgFilters = filtersResponse,
                        showFilterOptions = showFilterOptions,
                        showSortOptions = showSortOptions,
                        selectedFilterState = selectedFilterState,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        },
        body = {
            SwipeRefresh(
                state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
                onRefresh = onRefresh
            ) {
                matchContests.Render { matchContestResp ->
                    matchContestResp.filter { it.active }
                    val filteredResponse = matchContestResp.applyFilters(selectedFilterState, sortAndFilters)
                    val sortedResponse = filteredResponse.applySorting(selectedSortOption)
                    FrontLayer(
                        contests = if(isRefreshing.value) emptyList() else sortedResponse ,
                        sortAndFilters = sortAndFilters,
                        onClickContest = onJoinClick,
                        onClickSortAndFilter = onClickSortAndFilter
                    )
                }
            }
        }
    )
}

@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    matchInfoState: State<TaskState<MatchInfo>>,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        modifier = modifier,
        backgroundColor = MaterialTheme.colors.primary,
        elevation = Dimens._0,
        navigationIcon = {
            BackIcon()
        },
        title = {
            Column {
                Text(
                    text = stringResource(string.join_contest),
                    style = AppTypography._16.semiBold(),
                    modifier = Modifier.padding(bottom = Dimens._4)
                )

                matchInfoState.Render {
                    val countDownText = remember(it.startTime) {
                        DateFormats.ServerDateTimeFormat
                            .safeParse(it.startTime)
                            ?.getTimeCountDownWithSec()
                    }?.collectAsState(initial = null)?.value ?: "-"

                    Text(
                        text = stringResource(id = string.starts_in_countdown, countDownText),
                        style = AppTypography._14.medium(color = MaterialTheme.colors.secondary)
                    )
                }
            }
        },
        actions = {
            BalanceCardUI(
                balanceInfoState = balanceInfo,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .padding(end = Dimens.marginScreen),
            )
        }
    )
}

@Composable
private fun FrontLayer(
    contests: List<ContestGroup>,
    onClickContest: suspend (ContestGroup) -> Unit,
    onClickSortAndFilter: (SortAndFilters, Boolean) -> Unit,
    modifier: Modifier = Modifier,
    sortAndFilters: MutableState<SortsAndFilters>,
) {
    val rankList = rememberMutableState(value = emptyList<Rank>())
    val showRankList = rememberMutableState(value = false)
    val coroutineScope = rememberCoroutineScope()
    if(rankList.value.isNotEmpty()) {
        RankDistributionUI(
            show = showRankList.value,
            rankDistribution = rankList.value,
            onDismissRequest = {
                showRankList.value = false
            }
        )
    }
    Column {
        SortAndFiltersUI(sortAndFilters = sortAndFilters, onClickSortAndFilter = onClickSortAndFilter)
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = Dimens._16,
                bottom = Dimens._100,
                start = Dimens.marginScreen,
                end = Dimens.marginScreen,
            ),
            verticalArrangement = Arrangement.spacedBy(Dimens._12),
        ) {
            items(
                count = contests.size,
                key = {
                    contests[it].contestGroupId
                }
            ) { index ->
                val contest = contests[index]
                JoinContestCard(
                    contestGroup = contest,
                    onClick = {
                        if(!contest.active)
                            showToast("Coming soon!")
                        else {
                            coroutineScope.launch {
                                onClickContest(contest)
                            }
                        }
                    },
                    onPriceDistributionClicked = {
                        rankList.value = it
                        showRankList.value = true
                    }
                )
            }
        }
    }
}

@Composable
private fun SortAndFiltersUI(onClickSortAndFilter: (SortAndFilters, Boolean) -> Unit, sortAndFilters: MutableState<SortsAndFilters>) {
        Row(
            modifier = Modifier
                .padding(horizontal = Dimens._16)
                .padding(top = Dimens._8),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(
                onClick = {
                    onClickSortAndFilter(Sort,false)
                },
                modifier = Modifier.weight(1f),
                border = BorderStroke(Dimens._1, AppColors.Gray10),
                contentPadding = ButtonDefaults.TextButtonContentPadding,
                colors = ButtonDefaults.outlinedButtonColors(backgroundColor = AppColors.Transparent)
            ) {
                Text(
                    text = "Sort",
                    style = AppTypography._10.medium()
                )
                Spacer(modifier = Modifier.width(Dimens._4))
                AppImage(
                    model = R.drawable.sort_icon,
                    modifier = Modifier.size(Dimens._12)
                )
            }
            Spacer(modifier = Modifier
                .width(Dimens._4)
                .weight(0.1f))
            OutlinedButton(
                onClick = {
                    onClickSortAndFilter(Mega,!sortAndFilters.value.MegaSelected)
                },
                modifier = Modifier.weight(1f),
                border = BorderStroke(Dimens._1, if(sortAndFilters.value.MegaSelected) AppColors.Green40 else AppColors.Gray10),
                contentPadding = ButtonDefaults.TextButtonContentPadding,
                colors = ButtonDefaults.outlinedButtonColors(backgroundColor = if(sortAndFilters.value.MegaSelected) AppColors.Green40.copy(alpha = 0.15f) else AppColors.Transparent)
            ) {
                Text(
                    text = "Mega",
                    style = AppTypography._10.medium()
                )
            }
            Spacer(modifier = Modifier
                .width(Dimens._4)
                .weight(0.1f))
            OutlinedButton(
                onClick = {
                    onClickSortAndFilter(LowRisk, !sortAndFilters.value.LowRiskSelected)
                },
                modifier = Modifier.weight(1f),
                border = BorderStroke(Dimens._1, if(sortAndFilters.value.LowRiskSelected) AppColors.Green40 else AppColors.Gray10),
                contentPadding = ButtonDefaults.TextButtonContentPadding,
                colors = ButtonDefaults.outlinedButtonColors(backgroundColor = if(sortAndFilters.value.LowRiskSelected) AppColors.Green40.copy(alpha = 0.15f) else AppColors.Transparent)
            ) {
                Text(
                    text = "Low Risk",
                    style = AppTypography._10.medium()
                )
            }
            Spacer(modifier = Modifier
                .width(Dimens._4)
                .weight(0.1f))
            OutlinedButton(
                onClick = {
                    onClickSortAndFilter(HighRisk, !sortAndFilters.value.HighRiskSelected)
                },
                modifier = Modifier.weight(1f),
                border = BorderStroke(Dimens._1, if(sortAndFilters.value.HighRiskSelected) AppColors.Green40 else AppColors.Gray10),
                contentPadding = ButtonDefaults.TextButtonContentPadding,
                colors = ButtonDefaults.outlinedButtonColors(backgroundColor = if(sortAndFilters.value.HighRiskSelected) AppColors.Green40.copy(alpha = 0.15f) else AppColors.Transparent)
            ) {
                Text(
                    text = "High Risk",
                    style = AppTypography._10.medium()
                )
            }
            Spacer(modifier = Modifier
                .width(Dimens._4)
                .weight(0.1f))
            OutlinedButton(
                onClick = {
                    onClickSortAndFilter(Filters, false)
                },
                modifier = Modifier.weight(1f),
                border = BorderStroke(Dimens._1, AppColors.Gray10),
                contentPadding = ButtonDefaults.TextButtonContentPadding,
                colors = ButtonDefaults.outlinedButtonColors(backgroundColor = AppColors.Transparent)
            ) {
                Text(
                    text = "Filters",
                    style = AppTypography._10.medium()
                )
                Spacer(modifier = Modifier.width(Dimens._4))
                AppImage(
                    model = R.drawable.filters,
                    modifier = Modifier.size(Dimens._12)
                )
            }
    }
}

@Composable
private fun FooterUI(
    onSortSelected: (SortOption) -> Unit,
    selectedSortOption: SortOption,
    modifier: Modifier = Modifier,
    showSortOptions: State<Boolean>,
    showFilterOptions: State<Boolean>,
    cgFilters: CGFiltersResponse,
    selectedFilterState: SelectedFilterState,
    updateFilters: (SelectedFilterState, Boolean) -> Unit,
) {
    if(showSortOptions.value) {
        SortUI(
            modifier = modifier,
            selectedSortOption = selectedSortOption,
            onSortSelected = onSortSelected
        )
    } else if(showFilterOptions.value){
        FilterBottomSheet(
            cgFiltersResponse = cgFilters,
            selectedFilterState = selectedFilterState,
            clearFiltersClick = {
                updateFilters(SelectedFilterState(), true)
            },
            applyFilterClick = {
                updateFilters(it, true)
            },
            cancelClick = {
                updateFilters(selectedFilterState, true)
            }
        )
    }
}

@SuppressLint("UnrememberedMutableState")
@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun JoinContestScreenUIPreview() {
    MakeMyWinTheme {
        JoinContestScreenUI(
            matchContests = rememberTaskStateSuccess(value = sampleMatchContestsResponse),
            matchInfoState = rememberTaskStateSuccess(value = sampleMatchInfo[0]),
            sortAndFilters = mutableStateOf(value = SortsAndFilters()),
            balanceInfo = rememberTaskStateSuccess(value = CashInfo(1000)),
            isRefreshing = rememberMutableState(value = false),
            onRefresh = {},
            onSortSelected = {},
            showSortOptions = mutableStateOf(false),
            selectedSortOption = mutableStateOf(Relevance),
            onJoinClick = {},
            onClickSortAndFilter = { _,_ ->},
            showFilterOptions = mutableStateOf(false),
            updateFilters = {_,_->},
            selectedFilterState = SelectedFilterState(),
            cgFilters = rememberTaskStateSuccess(value = sampleCGFiltersResponse)
        )
    }
}