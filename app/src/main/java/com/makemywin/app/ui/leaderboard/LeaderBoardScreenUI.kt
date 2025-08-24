package com.makemywin.app.ui.leaderboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.LeaderBoard
import com.makemywin.app.models.LeaderBoardItem
import com.makemywin.app.preview.leaderBoard
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.AppDivider
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun LeaderBoardScreenUI(
    leaderBoardState: State<TaskState<LeaderBoard>>,
    teamId: String,
    onRefresh: () -> Unit,
    isRefreshing: State<Boolean>,
    balanceInfo: State<TaskState<CashInfo>>,
    onLeaderBoardItemClicked: (Triple<String, String, Boolean>) -> Unit,
    modifier: Modifier = Modifier,
) {
    CommonScaffold(
        appBar = {
            AppBar(
                balanceInfo = balanceInfo,
            )
        },
        modifier = modifier
    ) {

        LeaderBoardUI(
            teamId = teamId,
            leaderBoardState = leaderBoardState,
            onRefresh = onRefresh,
            isRefreshing = isRefreshing,
            onLeaderBoardItemClicked = onLeaderBoardItemClicked
        )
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
                text = stringResource(id = string.leaderboard),
                style = AppTypography._16.semiBold()
            )
        },
        actions = {
            BalanceCardUI(
                balanceInfoState = balanceInfo,
                modifier = Modifier.align(Alignment.CenterVertically),
            )
            Spacer(modifier = Modifier.width(Dimens.marginScreen))
        },
        modifier = modifier
    )
}

@Composable
fun LeaderBoardUI(
    leaderBoardState: State<TaskState<LeaderBoard>>,
    teamId: String,
    onRefresh: () -> Unit,
    isRefreshing: State<Boolean>,
    onLeaderBoardItemClicked: (Triple<String, String, Boolean>) -> Unit,
    modifier: Modifier = Modifier,
) {

    SwipeRefresh(
        modifier = modifier,
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(state = rememberScrollState())
                .padding(Dimens.marginScreen)
        ) {

            leaderBoardState.Render {
                LeaderBoardTableUI(
                    teamId = teamId,
                    leaderBoard = it,
                    modifier = Modifier.fillMaxWidth(),
                    onLeaderBoardItemClicked = onLeaderBoardItemClicked
                )
            }
        }

    }
}

@Composable
fun LeaderBoardTableUI(
    teamId: String,
    leaderBoard: LeaderBoard,
    onLeaderBoardItemClicked: (Triple<String, String, Boolean>) -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
    ) {
        Column {

            Text(
                text = stringResource(id = string.points_updated),
                modifier = Modifier.padding(horizontal = Dimens._16, vertical = Dimens._12),
                style = AppTypography._14.semiBold()
            )

            AppDivider()

            LeaderBoardTableTitleRowUI(
                membersSize = leaderBoard.leaderBoardList.size,
                modifier = Modifier.padding(horizontal = Dimens._16, vertical = Dimens._8)
            )

            AppDivider()

            leaderBoard.leaderBoardList.forEachIndexed { index, leaderBoardItem ->
                val userId = leaderBoard.leaderBoardList.firstOrNull { it.teamId == teamId }?.userId ?: ""
                LeaderBoardTableItemUI(
                    teamId = teamId,
                    userId = userId,
                    leaderBoardItem = leaderBoardItem,
                    index = index,
                    onLeaderBoardItemClicked = onLeaderBoardItemClicked
                )
            }
        }
    }
}

@Composable
private fun LeaderBoardTableTitleRowUI(
    membersSize: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "${stringResource(id = string.all_teams)} ($membersSize)",
            modifier = Modifier.weight(7f),
            style = AppTypography._12.medium(),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = stringResource(id = string.points),
            modifier = Modifier.weight(1.5f),
            textAlign = TextAlign.Center,
            style = AppTypography._12.normal()

        )

        Text(
            text = stringResource(id = string.rank),
            modifier = Modifier.weight(1.5f),
            textAlign = TextAlign.End,
            style = AppTypography._12.normal()
        )

    }
}

@Composable
private fun LeaderBoardTableItemUI(
    leaderBoardItem: LeaderBoardItem,
    userId: String,
    index: Int,
    teamId: String,
    onLeaderBoardItemClicked: (Triple<String, String, Boolean>) -> Unit,
    modifier: Modifier = Modifier,
) {
    val backgroundColor = if (index % 2 == 0) AppColors.Green20 else AppColors.White
    val isMyTeam = userId==leaderBoardItem.userId
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = if (isMyTeam) AppColors.Green50 else backgroundColor)
            .clickable {
                onLeaderBoardItemClicked(
                    Triple(
                        leaderBoardItem.teamId,
                        leaderBoardItem.userName,
                        isMyTeam
                    )
                )
            }
            .padding(horizontal = Dimens._16, vertical = Dimens._8),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Row(
            modifier = Modifier.weight(7f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppImage(
                model = leaderBoardItem.imageURL, contentDescription = "Leader Board",
                modifier = Modifier
                    .size(Dimens._40)
                    .clip(CircleShape)
            )

            Spacer(
                modifier = Modifier.width(Dimens._0),
            )

            Text(
                text = leaderBoardItem.userName + "(${leaderBoardItem.teamName})",
                modifier = Modifier.wrapContentWidth(),
                style = AppTypography._12.normal(),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if(leaderBoardItem.moneyWon.amount.toInt()>0) {
                Text(
                    text = " : Won ${leaderBoardItem.moneyWon.getDisplayAmountWithCurrency()}",
                    modifier = Modifier.wrapContentWidth(),
                    style = AppTypography._12.bold().copy(color = AppColors.Green95),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

        }


        Text(
            text = " ${leaderBoardItem.teamPoints ?: ""}",
            modifier = Modifier.weight(1.5f),
            textAlign = TextAlign.Center,
            style = AppTypography._12.normal()

        )

        Text(
            text = "${leaderBoardItem.teamRank ?: ""}",
            modifier = Modifier.weight(1.5f),
            textAlign = TextAlign.End,
            style = AppTypography._12.normal()
        )
    }
}

@Composable
@Preview
private fun LeaderBoardTableUIPreview() {
    MakeMyWinTheme {
        LeaderBoardScreenUI(
            leaderBoardState = rememberTaskStateSuccess(value = leaderBoard),
            onRefresh = {},
            isRefreshing = rememberMutableState(value = false),
            balanceInfo = rememberTaskStateSuccess(value = CashInfo(100)),
            onLeaderBoardItemClicked = {},
            teamId = "",
        )
    }
}