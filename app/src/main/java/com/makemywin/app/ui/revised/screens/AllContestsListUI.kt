package com.makemywin.app.ui.revised.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.OutlinedButton
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R.drawable
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.CGFiltersResponse
import com.makemywin.app.models.ContestGroup
import com.makemywin.app.models.Rank
import com.makemywin.app.models.SortAndFilters
import com.makemywin.app.models.SortAndFilters.Filters
import com.makemywin.app.models.SortAndFilters.HighRisk
import com.makemywin.app.models.SortAndFilters.LowRisk
import com.makemywin.app.models.SortAndFilters.Mega
import com.makemywin.app.models.SortAndFilters.Sort
import com.makemywin.app.models.SortOption
import com.makemywin.app.models.SortsAndFilters
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.contests.join_contest.components.JoinContestCard
import com.makemywin.app.ui.contests.join_contest.components.RankDistributionUI
import com.makemywin.app.ui.sort_and_filters.FilterBottomSheet
import com.makemywin.app.ui.sort_and_filters.SelectedFilterState
import com.makemywin.app.ui.sort_and_filters.SortUI
import com.makemywin.app.ui.sort_and_filters.applyFilters
import com.makemywin.app.ui.sort_and_filters.applySorting
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState

@Composable
fun AllContestsListUI(
    matchContests: State<TaskState<List<ContestGroup>>>,
    sortAndFilters: MutableState<SortsAndFilters>,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    onContestClicked: (ContestGroup) -> Unit,
    selectedSortOption: State<SortOption>,
    onClickSortAndFilter: (SortAndFilters, Boolean) -> Unit,
    selectedFilterState: SelectedFilterState,
) {
    SwipeRefresh(
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh
    ) {
        matchContests.Render { matchContestResp ->

            val filteredResponse = matchContestResp.applyFilters(selectedFilterState, sortAndFilters)
            val sortedResponse = filteredResponse.applySorting(selectedSortOption)
            FrontLayer(
                contests = if(isRefreshing.value) emptyList() else sortedResponse ,
                sortAndFilters = sortAndFilters,
                onContestClicked = onContestClicked,
                onClickSortAndFilter = onClickSortAndFilter
            )
        }
    }
}

@Composable
private fun FrontLayer(
    contests: List<ContestGroup>,
    onContestClicked: (ContestGroup) -> Unit,
    onClickSortAndFilter: (SortAndFilters, Boolean) -> Unit,
    modifier: Modifier = Modifier,
    sortAndFilters: MutableState<SortsAndFilters>,
) {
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
    Column {
        SortAndFiltersUI(
            sortAndFilters = sortAndFilters,
            onClickSortAndFilter = onClickSortAndFilter
        )
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                bottom = Dimens.marginScreen,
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
                        else
                            onContestClicked(contest)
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
                model = drawable.sort_icon,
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
                model = drawable.filters,
                modifier = Modifier.size(Dimens._12)
            )
        }
    }
}

@Composable
fun FooterUI(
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



//@SuppressLint("UnrememberedMutableState")
//@Preview(showBackground = true, backgroundColor = 0xfff)
//@Composable
//private fun AllContestsListUIPreview() {
//    MakeMyWinTheme {
//        AllContestsListUI(
//            matchContests = rememberTaskStateSuccess(value = sampleMatchContestsResponse),
//            matchInfoState = rememberTaskStateSuccess(value = sampleMatchInfo[0]),
//            sortAndFilters = mutableStateOf(value = SortsAndFilters()),
//            balanceInfo = rememberTaskStateSuccess(value = CashInfo(1000)),
//            isRefreshing = rememberMutableState(value = false),
//            onRefresh = {},
//            onSortSelected = {},
//            showSortOptions = mutableStateOf(false),
//            selectedSortOption = mutableStateOf(Relevance),
//            onJoinClick = {},
//            onClickSortAndFilter = { _,_ ->},
//            showFilterOptions = mutableStateOf(false),
//            updateFilters = {_,_->},
//            selectedFilterState = SelectedFilterState(),
//            cgFilters = rememberTaskStateSuccess(value = sampleCGFiltersResponse),
//            selectedContests = rememberTaskStateSuccess(value = mapOf())
//        )
//    }
//}