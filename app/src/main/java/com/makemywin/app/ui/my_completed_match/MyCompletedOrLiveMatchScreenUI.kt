package com.makemywin.app.ui.my_completed_match

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.makemywin.app.R.string
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.FullScoreCardDetails
import com.makemywin.app.models.MatchStats
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.models.MiniScoreCardInfo
import com.makemywin.app.models.MyContest
import com.makemywin.app.models.Rank
import com.makemywin.app.preview.fullScoreCardDetails
import com.makemywin.app.preview.matchStats
import com.makemywin.app.preview.miniScoreCardInfo
import com.makemywin.app.preview.myContestItems
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.AppTabRow
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.ContestStatus.completed
import com.makemywin.app.ui.match_stats.MatchStatsUI
import com.makemywin.app.ui.my_completed_match.MyCompletedOrLiveMatchTab.MyContests
import com.makemywin.app.ui.my_completed_match.MyCompletedOrLiveMatchTab.ScoreCard
import com.makemywin.app.ui.my_completed_match.MyCompletedOrLiveMatchTab.Stats
import com.makemywin.app.ui.my_contests.MyContestsUI
import com.makemywin.app.ui.scorecard.FullScorecardUI
import com.makemywin.app.ui.scorecard.MiniScorecardUI
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import kotlinx.coroutines.launch

@Composable
fun MyCompletedOrLiveMatchScreenUI(
    miniScoreCardInfoState: State<TaskState<MiniScoreCardInfo>>,
    myContestsState: State<TaskState<List<MyContest>>>,
    fullScoreCardDetailsState: State<TaskState<FullScoreCardDetails>>,
    matchStatsState: State<TaskState<MatchStats>>,
    matchStatus: MatchStatus,
    openJoinContest: (teamId: String) -> Unit,
    openLeaderboard: (teamId: String, contestId: String) -> Unit,
    openTeamPreview: (teamId: String, teamName: String) -> Unit,
    onPriceDistributionClicked: (List<Rank>) -> Unit,
    openMyTeams: () -> Unit,
    isRefreshing: State<Boolean>,
    onRefresh: (MyCompletedOrLiveMatchTab) -> Unit,
    balanceInfo: State<TaskState<CashInfo>>,
    modifier: Modifier = Modifier,
) {

    CommonScaffold(
        appBar = {
            Column(modifier = Modifier.fillMaxWidth()) {
                AppBar(
                    balanceInfo = balanceInfo,
                )
                Spacer(modifier = Modifier.height(Dimens._8))
                MiniScorecardUI(
                    miniScoreCardInfoState = miniScoreCardInfoState,
                    matchStatus = matchStatus,
                    onMyTeamsClicked = openMyTeams,
                    modifier = Modifier.padding(Dimens._8)
                )
            }
        },
        modifier = modifier
    ) {
        MainContent(
            myContests = myContestsState,
            fullScoreCardDetailsState = fullScoreCardDetailsState,
            matchStatsState = matchStatsState,
            openJoinContest = openJoinContest,
            openLeaderboard = openLeaderboard,
            openTeamPreview = openTeamPreview,
            onRefresh = onRefresh,
            isRefreshing = isRefreshing,
            onPriceDistributionClicked = onPriceDistributionClicked
        )
    }
}

@Composable
private fun MainContent(
    myContests: State<TaskState<List<MyContest>>>,
    fullScoreCardDetailsState: State<TaskState<FullScoreCardDetails>>,
    matchStatsState: State<TaskState<MatchStats>>,
    openJoinContest: (teamId: String) -> Unit,
    openLeaderboard: (teamId: String, contestId: String) -> Unit,
    openTeamPreview: (teamId: String, teamName: String) -> Unit,
    onPriceDistributionClicked: (List<Rank>) -> Unit,
    isRefreshing: State<Boolean>,
    onRefresh: (MyCompletedOrLiveMatchTab) -> Unit,
    modifier: Modifier = Modifier,
) {

    val coroutineScope = rememberCoroutineScope()
    val tabNames = listOf(
        stringResource(id = string.my_contests),
        stringResource(id = string.scorecard),
        stringResource(id = string.stats),
    )

    val pagerState = rememberPagerState()

    Column(
        modifier = modifier.fillMaxSize()
    ) {

        AppTabRow(
            selectedTabIndex = pagerState.currentPage,
            tabTextList = tabNames,
            onTabSelected = { index ->
                coroutineScope.launch {
                    pagerState.animateScrollToPage(index)
                }
            },
            modifier = Modifier.padding(Dimens.marginScreen)
        )

        HorizontalPager(
            count = tabNames.size,
            state = pagerState,
            key = { tabNames[it] },
            modifier = Modifier.fillMaxSize()
        ) { index ->
            when (index) {
                0 -> {
                    MyContestsUI(
                        myContestsList = myContests,
                        contestStatus = completed,
                        openJoinContest = openJoinContest,
                        openLeaderboard = openLeaderboard,
                        openTeamPreview = openTeamPreview,
                        isRefreshing = isRefreshing,
                        onRefresh = {
                            onRefresh(MyContests)
                        },
                        modifier = Modifier
                            .padding(horizontal = Dimens.marginScreen),
                        onPriceDistributionClicked = onPriceDistributionClicked
                    )
                }
                1 -> {
                    FullScorecardUI(
                        fullScoreCardDetailsState = fullScoreCardDetailsState,
                        onRefresh = {
                            onRefresh(ScoreCard)
                        },
                        isRefreshing = isRefreshing,
                        modifier = Modifier
                            .padding(horizontal = Dimens.marginScreen)
                    )
                }
                2 -> {
                    MatchStatsUI(
                        matchStatsState = matchStatsState,
                        isRefreshing = isRefreshing,
                        onRefresh = { onRefresh(Stats) },
                        modifier = Modifier
                            .padding(horizontal = Dimens.marginScreen)
                    )
                }
            }
        }
    }

}

@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        backgroundColor = MaterialTheme.colors.primary,
        elevation = Dimens._0,
        navigationIcon = {
            BackIcon()
        },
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
        },
        modifier = modifier
    )
}

@Preview
@Composable
private fun MyCompletedMatchScreenUIPreview() {

    MakeMyWinTheme {
        MyCompletedOrLiveMatchScreenUI(
            miniScoreCardInfoState = rememberTaskStateSuccess(value = miniScoreCardInfo),
            myContestsState = rememberTaskStateSuccess(value = myContestItems),
            fullScoreCardDetailsState = rememberTaskStateSuccess(value = fullScoreCardDetails),
            matchStatsState = rememberTaskStateSuccess(value = matchStats),
            matchStatus = MatchStatus.completed,
            openTeamPreview = { _, _ -> },
            openLeaderboard = { _, _ -> },
            isRefreshing = rememberMutableState(false),
            onRefresh = {},
            balanceInfo = rememberTaskStateSuccess(CashInfo(1000)),
            openMyTeams = {},
            openJoinContest = {},
            onPriceDistributionClicked = {}
        )
    }

}