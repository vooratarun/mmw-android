package com.makemywin.app.ui.create_team.team_overview

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.Player
import com.makemywin.app.models.PlayerPercentageInfo
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.preview.samplePlayerList
import com.makemywin.app.preview.sampleSelectedPlayersState
import com.makemywin.app.preview.sampleSquadPercentageResponse
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonBottomSheetScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.getTimeCountDownWithSec
import com.makemywin.app.ui.create_team.TeamCreateMode
import com.makemywin.app.ui.create_team.TeamCreateMode.EditTeam
import com.makemywin.app.ui.create_team.TeamCreateMode.JoinContest
import com.makemywin.app.ui.create_team.team_overview.components.SelectCaptainVCTable
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import com.makemywin.app.utils.safeParse

@Composable
fun TeamOverviewScreenUI(
    matchInfoState: State<TaskState<MatchInfo>>,
    players: State<List<Player>>,
    percentageInfos: Map<String, PlayerPercentageInfo>,
    isRefreshing: State<Boolean>,
    onRefresh: () -> Unit,
    playersTeamMap: Map<String, String>,
    onCaptainChanged: (id: String) -> Unit,
    onViceCaptainChanged: (id: String) -> Unit,
    captainId: State<String>,
    vcId: State<String>,
    mode: TeamCreateMode,
    onJoinClick: suspend () -> Unit,
    onEditClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    CommonBottomSheetScaffold(
        appBar = {
            TopAppBar(
                matchInfoState = matchInfoState
            )
        },
        appBarExtra = {
            Column {
//                TeamCreationProgress(
//                    modifier = Modifier.padding(Dimens.marginScreen),
//                    teamCreationProgress = if (captainId.value != "" && vcId.value != "")
//                        TeamCreationProgress.JoinContest else SelectCaptain
//                )
                BackLayer()
            }
        },
        bottomSheetContent = {
               FooterUI(
                   enableJoin = remember {
                       derivedStateOf {
                           captainId.value != "" && vcId.value != ""
                       }
                   },
                   mode = mode,
                   onJoinClick = onJoinClick,
                   onEditClick = onEditClick,
               )
        },
        modifier = modifier.fillMaxSize()
    ) {
        SwipeRefresh(
            state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
            onRefresh = onRefresh,
            modifier = Modifier.fillMaxSize()
        ) {
            FrontLayer(
                playersTeamMap = playersTeamMap,
                players = players.value,
                percentageInfos = percentageInfos,
                onCaptainChanged = onCaptainChanged,
                onViceCaptainChanged = onViceCaptainChanged,
                captainId = captainId,
                vcId = vcId
            )
        }
    }
}

@Composable
private fun TopAppBar(
    matchInfoState: State<TaskState<MatchInfo>>
) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {
            matchInfoState.Render {
                Column {
                    Text(
                        text = it.tournamentInfo.name,
                        style = AppTypography._16.semiBold(),
                        modifier = Modifier.padding(bottom = Dimens._4)
                    )
                    val countDownText = remember(it.startTime) {
                        DateFormats.ServerDateTimeFormat
                            .safeParse(it.startTime)
                            ?.getTimeCountDownWithSec()
                    }?.collectAsState(initial = null)?.value ?: "-"
                    Text(
                        text = "Starts In $countDownText",
                        style = AppTypography._14.medium(color = MaterialTheme.colors.secondary)
                    )
                }
            }
        }
    )
}

@Composable
private fun FooterUI(
    enableJoin: State<Boolean>,
    mode: TeamCreateMode,
    onJoinClick: suspend () -> Unit,
    onEditClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                top = Dimens._8,
                bottom = Dimens.marginScreen,
                start = Dimens.marginScreen,
                end = Dimens.marginScreen
            )
    ) {

        val (joinButtonRef, modifyRef) = createRefs()
        val centerGuideline = createGuidelineFromStart(.5f)

        AppButtonOutlined(
            onClick = onEditClick,
            contentPadding = PaddingValues(vertical = Dimens._12),
            modifier = Modifier
                .padding(end = Dimens._12)
                .constrainAs(modifyRef) {
                    end.linkTo(centerGuideline)
                    centerVerticallyTo(parent)
                    start.linkTo(parent.start)
                    width = Dimension.fillToConstraints
                }
        ) {
            Text(
                text = stringResource(string.edit_team),
                style = AppTypography._16.semiBold(color = MaterialTheme.colors.secondaryVariant),
            )
        }

        AppButton(
            onClick = onJoinClick,
            enabled = enableJoin.value,
            contentPadding = PaddingValues(vertical = Dimens._12),
            modifier = Modifier
                .padding(start = Dimens._12)
                .constrainAs(joinButtonRef) {
                    end.linkTo(parent.end)
                    centerVerticallyTo(parent)
                    start.linkTo(centerGuideline)
                    width = Dimension.fillToConstraints
                }
        ) {
            Text(
                text = when (mode) {
                    JoinContest -> stringResource(string.save_team)
                    EditTeam -> stringResource(string.save_team)
                },
                style = AppTypography._16.semiBold(color = Color.White),
            )
        }

    }
}

@Composable
private fun BackLayer(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.marginScreen)
            .padding(bottom = Dimens._16)

    ) {
        Text(
            text = stringResource(string.confirm_captain_and_vice_captain),
            modifier = Modifier.padding(bottom = Dimens._8)
        )

        CompositionLocalProvider(
            LocalContentColor provides MaterialTheme.colors.secondary
        ) {

            Row {

                Image(
                    painter = painterResource(id = R.drawable.ic_captain),
                    modifier = Modifier.size(Dimens._16),
                    contentDescription = "vice captain"
                )

                Text(
                    text = "gets 2x points",
                    style = AppTypography._14.medium(),
                    modifier = Modifier.padding(horizontal = Dimens._4)
                )

                Text(
                    text = "|",
                    style = AppTypography._14.medium(),
                    modifier = Modifier.padding(horizontal = Dimens._12)
                )

                Image(
                    painter = painterResource(id = R.drawable.ic_vice_captain),
                    modifier = Modifier.size(Dimens._16),
                    contentDescription = "vice captain"
                )

                Text(
                    text = "gets 1.5x points",
                    style = AppTypography._14.medium(),
                    modifier = Modifier.padding(horizontal = Dimens._4)
                )

            }

        }
    }
}

@Composable
private fun FrontLayer(
    playersTeamMap: Map<String, String>,
    players: List<Player>,
    percentageInfos: Map<String, PlayerPercentageInfo>,
    onCaptainChanged: (id: String) -> Unit,
    onViceCaptainChanged: (id: String) -> Unit,
    captainId: State<String>,
    vcId: State<String>,
    modifier: Modifier = Modifier,
) {
    if (players.isNotEmpty())
        SelectCaptainVCTable(
            playersTeamMap = playersTeamMap,
            players = players,
            percentageInfos = percentageInfos,
            onCaptainChanged = onCaptainChanged,
            onViceCaptainChanged = onViceCaptainChanged,
            captainId = captainId,
            vcId = vcId,
            modifier = modifier
        )
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun TeamOverviewScreenUIPreview() {
    val playerList = mutableListOf<Player>()
    playerList.addAll(samplePlayerList)
    val percentageInfos = mutableMapOf<String, PlayerPercentageInfo>()
    sampleSquadPercentageResponse.team1Percentage.percentageInfos.forEach {
        percentageInfos[it.id] = it
    }
    sampleSquadPercentageResponse.team2Percentage.percentageInfos.forEach {
        percentageInfos[it.id] = it
    }
    val selectedPlayersMap = mutableMapOf<String, Boolean>()

    playerList.forEach {
        selectedPlayersMap[it.id] = true
    }
    samplePlayerList.forEach {
        if (selectedPlayersMap.containsKey(it.id).not()) playerList.remove(it)
    }

    MakeMyWinTheme {
        TeamOverviewScreenUI(
            matchInfoState = rememberTaskStateSuccess(value = sampleMatchInfo[0]),
            players = rememberMutableState(playerList),
            percentageInfos = percentageInfos,
            isRefreshing = rememberMutableState(value = false),
            onRefresh = {},
            playersTeamMap = sampleSelectedPlayersState.playersTeamMap,
            onCaptainChanged = {},
            onViceCaptainChanged = {},
            captainId = rememberMutableState(""),
            vcId = rememberMutableState(""),
            mode = JoinContest,
            onJoinClick = {},
            onEditClick = {},
        )
    }
}