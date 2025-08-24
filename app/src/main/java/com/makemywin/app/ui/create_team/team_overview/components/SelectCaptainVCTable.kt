package com.makemywin.app.ui.create_team.team_overview.components

import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.models.Player
import com.makemywin.app.models.PlayerPercentageInfo
import com.makemywin.app.models.SortOrder
import com.makemywin.app.models.SortOrder.Ascending
import com.makemywin.app.models.SortOrder.Descending
import com.makemywin.app.models.SortPlayerBy
import com.makemywin.app.models.SortPlayerBy.C_PERCENT
import com.makemywin.app.models.SortPlayerBy.Points
import com.makemywin.app.models.SortPlayerBy.VC_PERCENT
import com.makemywin.app.preview.samplePlayerList
import com.makemywin.app.preview.sampleSelectedPlayersState
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.normal
import com.makemywin.app.ui.common.SortableText
import com.makemywin.app.ui.create_team.select_players.components.SortType
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState

@Composable
fun SelectCaptainVCTable(
    playersTeamMap: Map<String, String>,
    players: List<Player>,
    percentageInfos: Map<String, PlayerPercentageInfo>,
    onCaptainChanged: (id: String) -> Unit,
    onViceCaptainChanged: (id: String) -> Unit,
    captainId: State<String>,
    vcId: State<String>,
    modifier: Modifier = Modifier,
) {
    val sortBy = remember {
        mutableStateOf(Points)
    }
    val sortOrder = remember {
        mutableStateOf(Descending)
    }
    val sortedPlayersList by getSortedPlayers(sortBy, sortOrder, players, percentageInfos)

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(bottom = Dimens._100)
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
            SelectCaptainVCCard(
                playersTeamMap = playersTeamMap,
                player = player,
                percentageInfo = percentageInfo,
                onCaptainChanged = onCaptainChanged,
                onViceCaptainChanged = onViceCaptainChanged,
                isCaptain = remember {
                    derivedStateOf {
                        captainId.value == player.id
                    }
                },
                isVc = remember {
                    derivedStateOf {
                        vcId.value == player.id
                    }
                },
            )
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
        val (playersRef, pointsRef, Cref, VCref) = createRefs()
        val viceCapStartGuideline = createGuidelineFromStart(0.88f)
        Text(
            text = "Players",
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
            sortPlayerBy = Points,
            selectedSortType = sortType,
            updateSortType = updateSortType,
            modifier = Modifier
                .alpha(alpha = .6f)
                .constrainAs(pointsRef) {
                    centerHorizontallyTo(parent, bias = .6f)
                    centerVerticallyTo(parent)
                }
        )


        SortableText(
            sortPlayerBy = VC_PERCENT,
            selectedSortType = sortType,
            updateSortType = updateSortType,
            modifier = Modifier
                .alpha(alpha = .75f)
                .constrainAs(VCref) {
                    start.linkTo(viceCapStartGuideline)
                    centerVerticallyTo(parent)
                    end.linkTo(parent.end)
                }
        )
        val capStartGuideline = createGuidelineFromStart(0.68f)
        SortableText(
            sortPlayerBy = C_PERCENT,
            selectedSortType = sortType,
            updateSortType = updateSortType,
            modifier = Modifier
                .alpha(alpha = .75f)
                .constrainAs(Cref) {
                    centerVerticallyTo(parent)
                    start.linkTo(capStartGuideline)
                    end.linkTo(VCref.start)
                }
        )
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
                Points -> {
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
                VC_PERCENT -> {
                    when (sortOrder.value) {
                        Ascending -> {
                            players.sortedBy {
                                percentageInfos[it.id]?.viceCaptainPercentage
                            }
                        }
                        Descending -> {
                            players.sortedByDescending {
                                percentageInfos[it.id]?.viceCaptainPercentage
                            }
                        }
                    }

                }
                C_PERCENT -> {
                    when (sortOrder.value) {
                        Ascending -> {
                            players.sortedBy {
                                percentageInfos[it.id]?.captainPercentage
                            }
                        }
                        Descending -> {
                            players.sortedByDescending {
                                percentageInfos[it.id]?.captainPercentage
                            }
                        }
                    }

                }
                else -> players
            }

        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
internal fun SelectPlayersTablePreview() {
    MakeMyWinTheme {
        SelectCaptainVCTable(
            players = samplePlayerList,
            percentageInfos = mapOf(),
            onCaptainChanged = {},
            onViceCaptainChanged = {},
            captainId = rememberMutableState(value = samplePlayerList[0].id),
            vcId = rememberMutableState(value = samplePlayerList[1].id),
            playersTeamMap = sampleSelectedPlayersState.playersTeamMap
        )
    }
}
