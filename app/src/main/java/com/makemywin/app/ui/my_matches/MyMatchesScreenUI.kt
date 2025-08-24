package com.makemywin.app.ui.my_matches

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.items
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.CompletedMatch
import com.makemywin.app.models.LiveMatch
import com.makemywin.app.models.MatchItem
import com.makemywin.app.models.UpComingMatch
import com.makemywin.app.preview.liveMatchList
import com.makemywin.app.preview.upComingMatchInfoList
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.AppTabRow
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.SportsTabRow
import com.makemywin.app.ui.common.itemsTaskSate
import com.makemywin.app.ui.common.onBackPressed
import com.makemywin.app.ui.my_matches.components.CompletedMatchItem
import com.makemywin.app.ui.my_matches.components.LiveMatchItem
import com.makemywin.app.ui.my_matches.components.MyMatchesPlaceHolder
import com.makemywin.app.ui.my_matches.components.UpComingMatchItem
import com.makemywin.app.ui.my_matches.models.MyMatchTab
import com.makemywin.app.ui.my_matches.models.MyMatchTab.Completed
import com.makemywin.app.ui.my_matches.models.MyMatchTab.Live
import com.makemywin.app.ui.my_matches.models.MyMatchTab.Upcoming
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

@Composable
fun MyMatchesScreenUI(
    liveMatchListState: State<TaskState<List<LiveMatch>>>,
    completedMatchListState: LazyPagingItems<CompletedMatch>,
    upcomingMatchListState: State<TaskState<List<UpComingMatch>>>,
    balanceInfo: State<TaskState<CashInfo>>,
    onTabSelected: (MyMatchTab) -> Unit,
    onMatchClicked: (MatchItem) -> Unit,
    onSportsSelected: (Int) -> Unit,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {

    CommonScaffold(
        appBar = {
            Column {
                val currentPage = rememberMutableState(value = 0)
                AppBar(
                    balanceInfo = balanceInfo,
                )
                val tabsNames = listOf(
                    "All Games",
                    "Cricket",
                    "Football"
                )
                SportsTabRow(
                    selectedTabIndex = currentPage.value,
                    tabTextList = tabsNames,
                    tabIconsList = listOf(
                        painterResource(id = drawable.ic_all),
                        painterResource(id = drawable.ic_cricket_bat),
                        painterResource(id = drawable.ic_football)
                    ),
                    onTabSelected = { index ->
                        currentPage.value = index
                        when(index){
                            0 -> onSportsSelected(0)
                            1 -> onSportsSelected(1)
                            2 -> onSportsSelected(2)
                        }
                    },
                    modifier = Modifier.padding(horizontal = Dimens.marginScreen).padding(bottom = Dimens._8)
                )
            }
        },
        modifier = modifier,
    ) {
        val coroutineScope = rememberCoroutineScope()
        val pagerState = rememberPagerState()
        onTabSelected(tabsList[pagerState.currentPage])
        Column(modifier = Modifier) {
            val tabsNames = listOf(
                stringResource(string.upcoming),
                stringResource(string.live),
                stringResource(string.completed)
            )
            AppTabRow(
                selectedTabIndex = pagerState.currentPage,
                tabTextList = tabsNames,
                onTabSelected = { index ->
                    onTabSelected(tabsList[index])
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(index)
                    }},
                modifier = Modifier.padding(all = Dimens.marginScreen)
            )
            HorizontalPager(
                count = tabsNames.size,
                state = pagerState,
                key = { tabsNames[it] },
                modifier = Modifier.fillMaxSize()
            ) { index ->
                when (index) {
                    0 -> {
                        UpcomingMatchList(
                            upcomingMatchListState = upcomingMatchListState,
                            onMatchClicked = onMatchClicked,
                            isRefreshing = isRefreshing,
                            onRefresh = onRefresh
                        )
                    }
                    1 -> {
                        LiveMatchList(
                            liveMatchListState = liveMatchListState,
                            onMatchClicked = onMatchClicked,
                            isRefreshing = isRefreshing,
                            onRefresh = onRefresh
                        )
                    }
                    2 -> {
                        CompletedMatchList(
                            completedMatchListState = completedMatchListState,
                            onMatchClicked = onMatchClicked,
                            isRefreshing = isRefreshing,
                            onRefresh = onRefresh
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LiveMatchList(
    liveMatchListState: State<TaskState<List<LiveMatch>>>,
    onMatchClicked: (MatchItem) -> Unit,
    onRefresh: () -> Unit,
    isRefreshing: State<Boolean>,
    modifier: Modifier = Modifier,
) {
    SwipeRefresh(
        modifier = modifier,
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = Dimens._100)
        ) {
            itemsTaskSate(
                taskState = liveMatchListState.value,
                emptyContent = { MyMatchesPlaceHolder(selectedTab = Completed, onClick = onBackPressed) },
                key = { it.matchInfo.matchId }
            ) { match ->
                LiveMatchItem(liveMatch = match, onMatchClicked = onMatchClicked, modifier = Modifier.padding(horizontal = Dimens.marginScreen))
            }
        }
    }
}

@Composable
private fun UpcomingMatchList(
    upcomingMatchListState: State<TaskState<List<UpComingMatch>>>,
    onMatchClicked: (MatchItem) -> Unit,
    onRefresh: () -> Unit,
    isRefreshing: State<Boolean>,
    modifier: Modifier = Modifier,
) {
    SwipeRefresh(
        modifier = modifier,
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = Dimens._100)
        ) {
            itemsTaskSate(
                taskState = upcomingMatchListState.value,
                emptyContent = { MyMatchesPlaceHolder(selectedTab = Upcoming, onClick = onBackPressed) },
                key = { it.matchInfo.matchId }
            ) { match ->
                UpComingMatchItem(upComingMatch = match, onMatchClicked = onMatchClicked, modifier = Modifier.padding(horizontal = Dimens.marginScreen))
            }
        }
    }
}

@Composable
private fun CompletedMatchList(
    completedMatchListState: LazyPagingItems<CompletedMatch>,
    onMatchClicked: (MatchItem) -> Unit,
    onRefresh: () -> Unit,
    isRefreshing: State<Boolean>,
    modifier: Modifier = Modifier,
) {
    SwipeRefresh(
        modifier = modifier,
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = Dimens._100)
        ) {
            if(completedMatchListState.itemCount==0){
                item { MyMatchesPlaceHolder(selectedTab = Completed, onClick = onBackPressed) }
            }
            items(completedMatchListState){
                it?.let { completedMatch ->
                    CompletedMatchItem(completedMatch = completedMatch, onMatchClicked = onMatchClicked, modifier = Modifier.padding(horizontal = Dimens.marginScreen))
                }
            }
        }
    }
}

private val MatchItem.matchId: String
    get() = when (this) {
        is CompletedMatch -> matchInfo.matchId
        is LiveMatch -> matchInfo.matchId
        is UpComingMatch -> matchInfo.matchId
    }

@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        backgroundColor = MaterialTheme.colors.primary,
        elevation = Dimens._0,
        modifier = modifier,
        title = {
            Text(
                text = stringResource(id = string.my_matches),
                style = AppTypography._16.semiBold()
            )
        },
        actions = {
            BalanceCardUI(
                balanceInfoState = balanceInfo,
                modifier = Modifier.align(Alignment.CenterVertically),
            )
            Spacer(modifier = Modifier.width(Dimens._12))
        }
    )
}

private val tabsList = listOf(
    Upcoming,
    Live,
    Completed,
)

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun MyMatchesScreenUIPreview() {
    MakeMyWinTheme {
        MyMatchesScreenUI(
            liveMatchListState = rememberTaskStateSuccess(value = liveMatchList),
            completedMatchListState = flowOf(PagingData.from(listOf<CompletedMatch>())).collectAsLazyPagingItems(),
            upcomingMatchListState = rememberTaskStateSuccess(value = upComingMatchInfoList),
            balanceInfo = rememberTaskStateSuccess(value = CashInfo(10000)),
            onTabSelected = {},
            onMatchClicked = {},
            onSportsSelected = {},
            isRefreshing = rememberMutableState(value = false),
            onRefresh = {},
        )
    }
}