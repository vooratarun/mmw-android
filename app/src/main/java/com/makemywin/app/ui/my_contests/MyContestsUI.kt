package com.makemywin.app.ui.my_contests

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.models.MyContest
import com.makemywin.app.models.Rank
import com.makemywin.app.preview.myContestItems
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.ui.common.ContestStatus
import com.makemywin.app.ui.common.ContestUI
import com.makemywin.app.ui.common.itemsTaskSate
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun MyContestsUI(
    myContestsList: State<TaskState<List<MyContest>>>,
    contestStatus: ContestStatus,
    openJoinContest: (teamId: String) -> Unit,
    openTeamPreview: (teamId: String, teamName: String) -> Unit,
    openLeaderboard: (teamId: String, contestId: String) -> Unit,
    onPriceDistributionClicked: (List<Rank>) -> Unit,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {

    SwipeRefresh(
        modifier = modifier,
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = Dimens.marginScreen)
        ) {
            itemsTaskSate(
                taskState = myContestsList.value,
                key = { it.contestId }
            ) { contest ->
                ContestUI(
                    myContest = contest,
                    contestStatus = contestStatus,
                    onJoinMoreClicked = { teamId ->
                        openJoinContest(teamId)
                    },
                    onMyTeamClicked = { teamId, teamName ->
                        openTeamPreview(teamId, teamName)
                    },
                    onLeaderBoardClicked = { teamId, contestId ->
                        openLeaderboard(teamId, contestId)
                    },
                    onPriceDistributionClicked = onPriceDistributionClicked
                )
                Spacer(modifier = modifier.height(Dimens._16))
            }
        }
    }
}

@Preview
@Composable
fun MyContestsPreview() {
    MakeMyWinTheme {
        MyContestsUI(
            myContestsList = rememberTaskStateSuccess(value = myContestItems),
            contestStatus = ContestStatus.upcoming,
            openJoinContest = {},
            openTeamPreview = { _, _ -> },
            openLeaderboard = { _, _ -> },
            isRefreshing = rememberMutableState(false),
            onRefresh = {},
            onPriceDistributionClicked = {},
            modifier = Modifier
        )
    }
}