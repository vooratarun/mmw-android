package com.makemywin.app.ui.my_upcoming_match

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.makemywin.app.R.string
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.MyContest
import com.makemywin.app.models.MyTeamDisplayItem
import com.makemywin.app.models.Rank
import com.makemywin.app.preview.myContestItems
import com.makemywin.app.preview.myTeamDisplayItems
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.AppTabRow
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.ContestStatus.upcoming
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.my_contests.MyContestsUI
import com.makemywin.app.ui.my_teams.MyTeamsUI
import com.makemywin.app.ui.my_upcoming_match.MyUpcomingMatchTab.MyContests
import com.makemywin.app.ui.my_upcoming_match.MyUpcomingMatchTab.MyTeams
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun MyUpcomingMatchScreenUI(
    matchInfoState: State<TaskState<MatchInfo>>,
    myContestsState: State<TaskState<List<MyContest>>>,
    myTeamsState: State<TaskState<List<MyTeamDisplayItem>>>,
    openJoinContest: (teamId: String) -> Unit,
    openLeaderboard: (teamId: String, contestId: String) -> Unit,
    openTeamPreview: (teamId: String, teamName: String) -> Unit,
    onPriceDistributionClicked: (List<Rank>) -> Unit,
    isRefreshing: State<Boolean>,
    onRefresh: (MyUpcomingMatchTab) -> Unit,
    balanceInfo: State<TaskState<CashInfo>>,
    modifier: Modifier = Modifier,
) {

    CommonScaffold(
        appBar = {
            var toolbarTitleState by rememberMutableState(value = stringResource(id = string.my_contests))

            Column {
                AppBar(
                    toolbarTitleState = toolbarTitleState,
                    balanceInfo = balanceInfo,
                    modifier = modifier
                )
                Spacer(modifier = Modifier.height(Dimens._8))
                matchInfoState.Render { matchInfo ->
                    toolbarTitleState = "${matchInfo.team1.shortName} vs ${matchInfo.team2.shortName}"
                    UpComingMatchWithTimer(
                        matchInfo = matchInfo,
                        modifier = Modifier
                    )
                }
                Spacer(modifier = Modifier.height(Dimens._16))
            }
        },
    ) {

        MainContent(
            myContests = myContestsState,
            myTeamsState = myTeamsState,
            openJoinContest = openJoinContest,
            openTeamPreview = openTeamPreview,
            openLeaderboard = openLeaderboard,
            onRefresh = onRefresh,
            isRefreshing = isRefreshing,
            modifier = modifier,
            onPriceDistributionClicked = onPriceDistributionClicked
        )
    }
}

@Composable
private fun MainContent(
    myContests: State<TaskState<List<MyContest>>>,
    myTeamsState: State<TaskState<List<MyTeamDisplayItem>>>,
    openJoinContest: (teamId: String) -> Unit,
    openLeaderboard: (teamId: String, contestId: String) -> Unit,
    openTeamPreview: (teamId: String, teamName: String) -> Unit,
    onPriceDistributionClicked: (List<Rank>) -> Unit,
    isRefreshing: State<Boolean>,
    onRefresh: (MyUpcomingMatchTab) -> Unit,
    modifier: Modifier,
) {

    val coroutineScope = rememberCoroutineScope()
    val tabNames = listOf(
        stringResource(id = string.my_contests),
        stringResource(id = string.my_teams)
    )

    val pagerState = rememberPagerState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(Dimens.marginScreen)
    ) {

        AppTabRow(
            selectedTabIndex = pagerState.currentPage,
            tabTextList = tabNames,
            onTabSelected = { index ->
                coroutineScope.launch {
                    pagerState.animateScrollToPage(index)
                }
            }
        )

        Spacer(modifier = Modifier.height(Dimens._16))

        HorizontalPager(
            count = tabNames.size,
            state = pagerState,
            key = {
                tabNames[it]
            }
        ) { index ->

            when (index) {
                0 -> {
                    MyContestsUI(
                        myContestsList = myContests,
                        contestStatus = upcoming,
                        openJoinContest = openJoinContest,
                        openTeamPreview = openTeamPreview,
                        openLeaderboard = openLeaderboard,
                        isRefreshing = isRefreshing,
                        onRefresh = {
                            onRefresh(MyContests)
                        },
                        onPriceDistributionClicked = onPriceDistributionClicked
                    )
                }
                1 -> {
                    MyTeamsUI(
                        myTeamDisplayItems = myTeamsState,
                        onMyTeamClicked = {
                            openTeamPreview(it.teamId, it.name)
                        },
                        isRefreshing = isRefreshing,
                        onRefresh = {
                            onRefresh(MyTeams)
                        },
                    )
                }
            }

        }
    }

}

@Composable
private fun AppBar(
    toolbarTitleState: String,
    balanceInfo: State<TaskState<CashInfo>>,
    modifier: Modifier,
) {

    TopAppBar(
        backgroundColor = MaterialTheme.colors.primary,
        elevation = Dimens._0,
        navigationIcon = {
            BackIcon()
        },
        title = {
            Text(
                text = toolbarTitleState,
                style = AppTypography._16.semiBold()
            )
        },
        actions = {
            BalanceCardUI(
                balanceInfoState = balanceInfo,
                modifier = Modifier.align(Alignment.CenterVertically),
            )
            Spacer(modifier = Modifier.width(Dimens._12))
        },
        modifier = modifier,
    )
}

@Preview
@Composable
private fun MyUpComingMatchScreenUIPreview() {
    MakeMyWinTheme {
        MyUpcomingMatchScreenUI(
            matchInfoState = rememberTaskStateSuccess(value = sampleMatchInfo[0]),
            myContestsState = rememberTaskStateSuccess(value = myContestItems),
            myTeamsState = rememberTaskStateSuccess(value = myTeamDisplayItems),
            openJoinContest = {},
            openLeaderboard = { _, _ -> },
            openTeamPreview = { _, _ -> },
            isRefreshing = rememberMutableState(value = false),
            onRefresh = {},
            onPriceDistributionClicked = {},
            balanceInfo = rememberTaskStateSuccess(value = CashInfo(1000)),
        )
    }
}