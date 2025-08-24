package com.makemywin.app.ui.playground

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.BottomSheetValue.Collapsed
import androidx.compose.material.BottomSheetValue.Expanded
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.rememberBottomSheetScaffoldState
import androidx.compose.material.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.models.MatchStatus.upcoming
import com.makemywin.app.models.Player
import com.makemywin.app.models.SelectedTeamInfo
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.preview.samplePlayersMap
import com.makemywin.app.preview.sampleSelectedTeamInfo
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.BottomButtons
import com.makemywin.app.ui.common.CommonBottomSheetScaffold
import com.makemywin.app.ui.common.Label
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.playground.TeamPlayground
import com.makemywin.app.ui.common.rememberCommonBottomSheetScaffoldState
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.getDataOrNull
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun PlaygroundScreenUI(
    title: String,
    matchStatus: MatchStatus,
    matchInfo: State<TaskState<MatchInfo>>,
    selectedTeamInfoState: State<TaskState<SelectedTeamInfo>>,
    playerMap: Map<String, Player>,
    playerTeamMap: Map<String, String>,
    playingPlayers: State<Set<String>>,
    playerPointsMap: LinkedHashMap<String, String>,
    isRefreshing: State<Boolean>,
    isMyTeam: Boolean,
    openEditTeam: () -> Unit,
    openJoinContest: () -> Unit,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    checkRules: Boolean,
) {
    val state = rememberCommonBottomSheetScaffoldState(
        bottomSheetScaffoldState = rememberBottomSheetScaffoldState(
            bottomSheetState = rememberBottomSheetState(
                initialValue = if (matchStatus == upcoming) Expanded else Collapsed
            )
        ),
    )
    CommonBottomSheetScaffold(
        commonBottomSheetScaffoldState = state,
        appBar = {
            AppBar(
                title = title,
            )
        },
        body = {
            SwipeRefresh(
                state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
                onRefresh = onRefresh
            ) {
                Body(
                    matchInfo = matchInfo,
                    selectedTeamInfoState = selectedTeamInfoState,
                    playerMap = playerMap,
                    checkRules = checkRules,
                    playerPointsMap = playerPointsMap,
                    playerTeamMap = playerTeamMap,
                    playingPlayers = playingPlayers,
                    matchStatus = matchStatus,
                    showEditOption = isMyTeam&&matchStatus==upcoming
                )
            }
        },
        backgroundColor = AppColors.Green100,
        contentColor = MaterialTheme.colors.onPrimary,
        modifier = modifier,
        sheetPeekHeight = 0.dp,
        bottomSheetContent = {
            BottomButtons(
                positiveButtonText = stringResource(id = R.string.join_more),
                onPositiveButtonClick = openJoinContest,
                negativeButtonText = stringResource(id = R.string.edit_team),
                onNegativeButtonClick = openEditTeam
            )
        }
    )
}

@Composable
private fun Body(
    matchInfo: State<TaskState<MatchInfo>>,
    selectedTeamInfoState: State<TaskState<SelectedTeamInfo>>,
    playerMap: Map<String, Player>,
    playerTeamMap: Map<String, String>,
    playerPointsMap: LinkedHashMap<String, String>,
    playingPlayers: State<Set<String>>,
    matchStatus: MatchStatus,
    modifier: Modifier = Modifier,
    showEditOption: Boolean,
    checkRules: Boolean,
) {
    Column(modifier = modifier.fillMaxSize()) {
        val (team1Count, team2Count) = getTeamCounts(
            matchInfo = matchInfo,
            selectedTeamInfoState = selectedTeamInfoState,
            playerTeamMap = playerTeamMap
        )
        BodyHeader(
            matchInfo = matchInfo.value.getDataOrNull(),
            team1Count = team1Count,
            team2Count = team2Count,
            showPlayingLabels = playingPlayers.value.isNotEmpty()
        )
        Box(
            modifier = Modifier
                .wrapContentHeight()
                .padding(bottom = if (showEditOption) Dimens._100 else Dimens._0)
        ) {

            selectedTeamInfoState.Render { selectedTeamInfo ->
                TeamPlayground(
                    selectedTeamInfo = selectedTeamInfo,
                    playerMap = playerMap,
                    checkRules = checkRules,
                    playerPointsMap = playerPointsMap,
                    playerTeamMap = playerTeamMap,
                    matchInfo = matchInfo.value.getDataOrNull(),
                    matchStatus = matchStatus,
                    playingPlayers = playingPlayers.value,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                )
            }

        }
    }
}

@Composable
private fun getTeamCounts(
    matchInfo: State<TaskState<MatchInfo>>,
    selectedTeamInfoState: State<TaskState<SelectedTeamInfo>>,
    playerTeamMap: Map<String, String>,
): Pair<Int, Int> = remember(matchInfo, selectedTeamInfoState, playerTeamMap) {
    derivedStateOf {
        val selectedPlayersIds = selectedTeamInfoState.value
            .getDataOrNull()
            ?.allSelectedPlayers() ?: listOf()

        val team1Id = matchInfo.value.getDataOrNull()?.team1?.id ?: ""
        selectedPlayersIds.count { playerTeamMap[it] == team1Id } to
            selectedPlayersIds.count { playerTeamMap[it] != team1Id }
    }
}.value

@Composable
private fun AppBar(
    title: String,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        navigationIcon = { BackIcon() },
        title = { Text(text = title, style = AppTypography._16.semiBold()) },
        modifier = modifier
    )
}

@Composable
private fun BodyHeader(
    matchInfo: MatchInfo?,
    team1Count: Int,
    team2Count: Int,
    showPlayingLabels: Boolean,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(Dimens.marginScreen),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(.5f)
        ) {
            if (matchInfo != null) {
                Surface(
                    color = MaterialTheme.colors.primary,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "${matchInfo.team1.shortName} $team1Count Players",
                        style = AppTypography._10.medium(),
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = Dimens._2),
                    )
                }
                Surface(
                    color = MaterialTheme.colors.background,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "${matchInfo.team2.shortName} $team2Count Players",
                        style = AppTypography._10.medium(),
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = Dimens._2),
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(Dimens._12))
        if(showPlayingLabels){
            PlayingLabels()
        }
    }
}

@Composable
private fun PlayingLabels(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .wrapContentSize()
            .background(AppColors.Green110, MaterialTheme.shapes.small)
            .padding(vertical = Dimens._6, horizontal = Dimens._12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Label(
            text = stringResource(id = R.string.playing),
            dotColor = MaterialTheme.colors.secondary
        )
        Spacer(modifier = Modifier.width(Dimens._16))
        Label(
            text = stringResource(id = R.string.not_in_playing),
            dotColor = MaterialTheme.colors.error
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun PlaygroundScreenUIPreview() {
    MakeMyWinTheme {
        PlaygroundScreenUI(
            title = "My Team",
            matchStatus = upcoming,
            matchInfo = rememberTaskStateSuccess(value = sampleMatchInfo[0]),
            selectedTeamInfoState = rememberTaskStateSuccess(value = sampleSelectedTeamInfo),
            playerMap = samplePlayersMap,
            playerTeamMap = mapOf(),
            playingPlayers = rememberMutableState(value = sampleSelectedTeamInfo.wk.toSet()),
            playerPointsMap = linkedMapOf(),
            isRefreshing = rememberMutableState(value = false),
            isMyTeam = false,
            openEditTeam = {},
            openJoinContest = {},
            onRefresh = {},
            checkRules = false
        )
    }
}
