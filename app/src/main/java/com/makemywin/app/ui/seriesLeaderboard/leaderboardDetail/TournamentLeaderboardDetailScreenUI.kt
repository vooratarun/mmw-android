package com.makemywin.app.ui.seriesLeaderboard.leaderboardDetail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.UserPoints
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.light
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState

@Composable
fun TournamentLeaderboardDetailUI(
    balanceInfo: State<TaskState<CashInfo>>,
    onUserIconClick: () -> Unit,
    modifier: Modifier = Modifier,
    leaderboardUserPointsState: State<TaskState<List<UserPoints>>>,
    onTeamClicked: (String, String) -> Unit,
    username: String,
    tournamentName: String,
    rank: Int,
    points: Float,
) {

    val scrollState = rememberScrollState()
    CommonScaffold(
        appBar = {
            AppBar(
                balanceInfo = balanceInfo,
                onUserIconClick = onUserIconClick,
            )
        }
    ) {
        Column() {
            Row(
                verticalAlignment = CenterVertically,
                modifier = Modifier.padding(Dimens.marginScreen)
            ) {
                Text(
                    text = tournamentName,
                    Modifier.weight(7f)
                )
                Column(Modifier.weight(2f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "RANK",
                        style = AppTypography._12.semiBold()
                    )
                    Text(
                        text = rank.toString(),
                        style = AppTypography._14.medium()
                    )
                }
                Column(Modifier.weight(2f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "POINTS",
                        style = AppTypography._12.semiBold()
                    )
                    Text(
                        text = points.toString(),
                        style = AppTypography._14.medium()
                    )
                }

            }
            leaderboardUserPointsState.Render() { list ->
                Row(
                    verticalAlignment = CenterVertically,
                    modifier = Modifier
                        .height(Dimens._48)
                        .background(color = AppColors.Orange.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "Matches (${list.size})",
                        style = AppTypography._16.medium(color = Color.Black),
                        modifier = Modifier
                            .weight(3f)
                            .padding(start = Dimens.marginScreen)
                    )
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Points",
                            style = AppTypography._16.light(color = Color.Black),
                        )
                    }
                }
                Column(
                    Modifier.verticalScroll(scrollState)
                ) {
                    list.forEach { item ->
                        Row(
                            verticalAlignment = CenterVertically,
                            modifier = Modifier
                                .padding(horizontal = Dimens.marginScreen)
                                .padding(vertical = Dimens._16)
                                .clickable {
                                    onTeamClicked(item.matchId, item.teamId)
                                }
                        ) {
                            Text(
                                text = item.getTeamDuoWithTeamName(),
                                style = AppTypography._16.medium(),
                                modifier = Modifier.weight(3f)
                            )
                            Row(
                                modifier = Modifier.weight(1f).height(Dimens._32),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = CenterVertically
                            ) {
                                Text(
                                    text = item.points.toString(),
                                    style = AppTypography._16.medium(),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                        Divider()
                    }

                }
            }
        }
    }

}

@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    onUserIconClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        modifier = modifier,
        backgroundColor = MaterialTheme.colors.primary,
        elevation = Dimens._0,
        navigationIcon = { BackIcon() },
        title = {
            Text(
                text = "Team Stats",
                style = AppTypography._16.semiBold()
            )
        },
        actions = {
            BalanceCardUI(
                balanceInfoState = balanceInfo,
                modifier = Modifier.align(CenterVertically),
            )
            Spacer(modifier = Modifier.width(Dimens._12))
        }
    )
}



//@Preview(showBackground = true, backgroundColor = 0xfff)
//@Composable
//private fun ReferralScreenUIPreview() {
//    MakeMyWinTheme {
//        TournamentLeaderboardDetailUI(
//            balanceInfo = rememberTaskStateSuccess(value = CashInfo(10000)),
//            onUserIconClick = {},
//            modifier = Modifier,
//            leaderboardUserPointsState = rememberTaskStateSuccess(value = )
//        )
//    }
//}