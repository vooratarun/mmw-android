package com.makemywin.app.ui.create_team.select_players.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.R.string
import com.makemywin.app.models.Player
import com.makemywin.app.models.PlayerPercentageInfo
import com.makemywin.app.models.PlayingStatus.inPlaying
import com.makemywin.app.models.PlayingStatus.notDecided
import com.makemywin.app.models.PlayingStatus.notInPaying
import com.makemywin.app.models.SortOrder
import com.makemywin.app.models.SortOrder.Ascending
import com.makemywin.app.models.SortOrder.Descending
import com.makemywin.app.models.SortPlayerBy
import com.makemywin.app.preview.samplePlayerList
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.normal
import com.makemywin.app.ui.common.SortableText
import com.makemywin.app.utils.Dimens

@Composable
fun SelectPlayersTable(
    players: List<Player>,
    percentageInfos: Map<String, PlayerPercentageInfo>,
    selectedPlayers: Set<String>,
    playerTeamsMap: Map<String, String>,
    playingPlayers: Set<String>,
    toggleSelection: (player: Player, isSelected: Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val sortBy = remember {
        mutableStateOf(SortPlayerBy.Points)
    }
    val sortOrder = remember {
        mutableStateOf(Descending)
    }
    val sortedPlayersList by getSortedPlayers(sortBy, sortOrder, players, percentageInfos)

    LazyColumn(
        contentPadding = PaddingValues(bottom = 150.dp),
        modifier = modifier.fillMaxSize(),
    ) {
        item(key = "label") {
            Labels(
                modifier = Modifier.padding(horizontal = Dimens._24, vertical = Dimens._8),
                sortType = Pair(sortBy.value, sortOrder.value)
            ) {
                sortBy.value = it.first
                sortOrder.value = it.second
            }
            Divider(
                color = AppColors.SemiTransparentGrey,
                thickness = 1.dp,
                modifier = Modifier.fillMaxWidth()
            )
        }
        items(
            sortedPlayersList,
            key = { player ->
                player.id
            }
        ) { player ->
            val percentageInfo = percentageInfos[player.id]
            val selectedState = remember {
                derivedStateOf {
                    selectedPlayers.contains(player.id)
                }
            }
            SelectPlayerCard(
                player = player,
                percentageInfo = percentageInfo,
                playingStatus = if(playingPlayers.isEmpty()) notDecided else if(playingPlayers.contains(player.id)) inPlaying else notInPaying,
                selected = selectedState,
                teamShortName = playerTeamsMap[player.id] ?: "-",
                toggleSelection = {
                    toggleSelection(
                        player,
                        !selectedState.value
                    )
                }
            )
        }
    }
}

@Composable
private fun getSortedPlayers(
    sortBy: State<SortPlayerBy>,
    sortOrder: State<SortOrder>,
    players: List<Player>,
    percentageInfos: Map<String, PlayerPercentageInfo>,
): State<List<Player>> {
    return remember {
        derivedStateOf {
            when (sortBy.value) {
                SortPlayerBy.Points -> {
                    when (sortOrder.value) {
                        Ascending -> {
                            players.sortedBy {
                                percentageInfos[it.id]?.points
                            }
                        }
                        Descending -> {
                            players.sortedByDescending {
                                percentageInfos[it.id]?.points
                            }
                        }
                    }

                }
                SortPlayerBy.Credits -> {
                    when (sortOrder.value) {
                        Ascending -> {
                            players.sortedBy {
                                it.credits
                            }
                        }
                        Descending -> {
                            players.sortedByDescending {
                                it.credits
                            }
                        }
                    }

                }
                else -> players
            }

        }
    }
}

@Composable
private fun Labels(
    sortType: SortType,
    modifier: Modifier = Modifier,
    updateSortType: (SortType) -> Unit,
) {
    ConstraintLayout(
        modifier = modifier.fillMaxWidth()
    ) {
        val (playersRef, pointsRef, creditsRef) = createRefs()
        Text(
            text = stringResource(string.players),
            style = AppTypography._14.normal(),
            modifier = Modifier
                .alpha(alpha = .75f)
                .padding(Dimens._8)
                .constrainAs(playersRef) {
                    centerVerticallyTo(parent)
                    start.linkTo(parent.start)
                }
        )
        SortableText(
            sortPlayerBy = SortPlayerBy.Points,
            selectedSortType = sortType,
            updateSortType = updateSortType,
            modifier = Modifier
                .alpha(alpha = .75f)
                .constrainAs(pointsRef) {
                    centerHorizontallyTo(parent, bias = .7f)
                    centerVerticallyTo(parent)
                }
        )
        SortableText(
            sortPlayerBy = SortPlayerBy.Credits,
            selectedSortType = sortType,
            updateSortType = updateSortType,
            modifier = Modifier
                .alpha(alpha = .75f)
                .constrainAs(creditsRef) {
                    centerVerticallyTo(parent)
                    end.linkTo(parent.end)
                }
        )

    }
}

typealias SortType = Pair<SortPlayerBy, SortOrder>

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
internal fun SelectPlayersTablePreview() {
    MakeMyWinTheme {
        SelectPlayersTable(
            players = samplePlayerList,
            percentageInfos = mapOf(),
            selectedPlayers = setOf(samplePlayerList[0].id),
            playerTeamsMap = mapOf(),
            toggleSelection = { _, _ ->

            },
            playingPlayers = setOf()
        )
    }
}
