package com.makemywin.app.ui.match_stats

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
import androidx.compose.material.LocalContentColor
import androidx.compose.material.ProvideTextStyle
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R.string
import com.makemywin.app.models.MatchStats
import com.makemywin.app.models.Player
import com.makemywin.app.models.PlayerStats
import com.makemywin.app.models.SortOrder
import com.makemywin.app.models.SortOrder.Ascending
import com.makemywin.app.models.SortOrder.Descending
import com.makemywin.app.models.SortPlayerBy
import com.makemywin.app.models.SortPlayerBy.C_PERCENT
import com.makemywin.app.models.SortPlayerBy.Points
import com.makemywin.app.models.SortPlayerBy.SELECTED_BY
import com.makemywin.app.models.SortPlayerBy.VC_PERCENT
import com.makemywin.app.preview.matchStats
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.AppDivider
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.SortableText
import com.makemywin.app.ui.create_team.select_players.components.SortType
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun MatchStatsUI(
    matchStatsState: State<TaskState<MatchStats>>,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
) {
    SwipeRefresh(
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(state = rememberScrollState())
                .padding(bottom = Dimens._32)
        ) {
            matchStatsState.Render { matchStats ->
                MatchStatsCard(matchStats = matchStats)
            }
        }
    }
}

@Composable
private fun MatchStatsCard(
    matchStats: MatchStats,
    modifier: Modifier = Modifier,
) {
    val sortBy = remember {
        mutableStateOf(Points)
    }
    val sortOrder = remember {
        mutableStateOf(Descending)
    }
    val matchStat = remember {
        matchStats
    }
    val sortedPlayersList by getSortedPlayers(sortBy, sortOrder, matchStat)

    Card(modifier = modifier) {
        Column {
            Text(
                text = stringResource(id = string.players_stats_at_match_level),
                textAlign = TextAlign.Start,
                style = AppTypography._14.semiBold(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens._16, vertical = Dimens._12)
            )
            AppDivider()
            PlayerStatsTitleRowUI(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens._16, vertical = Dimens._8),
                selectedSortType = Pair(sortBy.value, sortOrder.value)
            ){
                sortBy.value = it.first
                sortOrder.value = it.second
            }
            AppDivider()
            Spacer(modifier = Modifier.height(Dimens._12))

            val playersMap = remember(matchStats.matchInfo) {
                buildMap {
                    matchStats.matchInfo.team1.teamSquad.forEach {
                        put(it.id, it)
                    }
                    matchStats.matchInfo.team2.teamSquad.forEach {
                        put(it.id, it)
                    }
                }
            }
            repeat(matchStats.playerStats.size) { index ->
                val playerStats = sortedPlayersList[index]
                PlayerStatsUI(
                    player = playersMap[playerStats.playerId],
                    playerStats = playerStats,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Dimens._16)
                        .padding(bottom = Dimens._12)
                )
            }
        }
    }
}

@Composable
private fun PlayerStatsUI(
    player: Player?,
    playerStats: PlayerStats,
    modifier: Modifier = Modifier,
) {

    Row(modifier = modifier.fillMaxWidth()) {

        Text(
            text = player?.name ?: "-",
            textAlign = TextAlign.Start,
            modifier = Modifier.weight(2f),
            maxLines = 1,
            style = AppTypography._14.medium(),
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = playerStats.fantasyPoints,
            textAlign = TextAlign.Center,
            style = AppTypography._12.medium(),
            modifier = Modifier.weight(1f)
        )

        Text(
            text = playerStats.selectedPercentage,
            textAlign = TextAlign.Center,
            style = AppTypography._12.medium(),
            modifier = Modifier.weight(1f)
        )

        Text(
            text = playerStats.captainPercentage,
            textAlign = TextAlign.Center,
            style = AppTypography._12.medium(),
            modifier = Modifier.weight(1f)
        )

        Text(
            text = playerStats.viceCaptainPercentage,
            textAlign = TextAlign.Center,
            style = AppTypography._12.medium(),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun PlayerStatsTitleRowUI(
    selectedSortType: SortType,
    modifier: Modifier = Modifier,
    updateSortType: (SortType) -> Unit
) {

    ProvideTextStyle(
        value = AppTypography._12.medium(
            color = LocalContentColor.current.copy(alpha = .7f)
        )
    ) {
        Row(modifier = modifier.fillMaxWidth()) {

            Text(
                text = stringResource(id = string.players),
                textAlign = TextAlign.Start,
                modifier = Modifier.weight(2f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            SortableText(
                sortPlayerBy = Points,
                selectedSortType = selectedSortType,
                updateSortType = updateSortType,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )

            SortableText(
                sortPlayerBy = SELECTED_BY,
                selectedSortType = selectedSortType,
                updateSortType = updateSortType,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )

            SortableText(
                sortPlayerBy = C_PERCENT,
                selectedSortType = selectedSortType,
                updateSortType = updateSortType,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )

            SortableText(
                sortPlayerBy = VC_PERCENT,
                selectedSortType = selectedSortType,
                updateSortType = updateSortType,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Center
            )
        }
    }

}
@Composable
private fun getSortedPlayers(
    sortBy: State<SortPlayerBy>,
    sortOrder: State<SortOrder>,
    matchStats : MatchStats
): State<List<PlayerStats>> {
    return remember {
        derivedStateOf {
            when (sortBy.value) {
                Points -> {
                    when (sortOrder.value) {
                        Ascending -> {
                            matchStats.playerStats.sortedBy {
                                it.fantasyPoints.toDouble()
                            }
                        }
                        Descending -> {
                            matchStats.playerStats.sortedByDescending {
                                it.fantasyPoints.toDouble()
                            }
                        }
                    }

                }
                SELECTED_BY -> {
                    when (sortOrder.value) {
                        Ascending -> {
                            matchStats.playerStats.sortedBy {
                                it.selectedPercentage.toDouble()
                            }
                        }
                        Descending -> {
                            matchStats.playerStats.sortedByDescending {
                                it.selectedPercentage.toDouble()
                            }
                        }
                    }

                }
                VC_PERCENT -> {
                    when (sortOrder.value) {
                        Ascending -> {
                            matchStats.playerStats.sortedBy {
                                it.viceCaptainPercentage.toDouble()
                            }
                        }
                        Descending -> {
                            matchStats.playerStats.sortedByDescending {
                                it.viceCaptainPercentage.toDouble()
                            }
                        }
                    }

                }
                C_PERCENT -> {
                    when (sortOrder.value) {
                        Ascending -> {
                            matchStats.playerStats.sortedBy {
                                it.captainPercentage.toDouble()
                            }
                        }
                        Descending -> {
                            matchStats.playerStats.sortedByDescending {
                                it.captainPercentage.toDouble()
                            }
                        }
                    }

                }
                else -> matchStats.playerStats
            }

        }
    }
}


@Composable
@Preview
private fun MatchStatsUIPreview() {
    MakeMyWinTheme {
        MatchStatsUI(
            matchStatsState = rememberTaskStateSuccess(value = matchStats),
            isRefreshing = rememberMutableState(value = false),
            onRefresh = {},
        )
    }
}