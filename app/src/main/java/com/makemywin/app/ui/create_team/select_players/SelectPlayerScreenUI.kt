package com.makemywin.app.ui.create_team.select_players

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.Player
import com.makemywin.app.models.PlayerPercentageInfo
import com.makemywin.app.models.Role
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.preview.samplePlayerList
import com.makemywin.app.preview.sampleSelectedPlayersState
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.BottomButtons
import com.makemywin.app.ui.common.CommonBottomSheetScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.TeamCreationProgress
import com.makemywin.app.ui.common.getTimeCountDownWithSec
import com.makemywin.app.ui.common.rememberCommonBottomSheetScaffoldState
import com.makemywin.app.ui.create_team.TeamCreateMode
import com.makemywin.app.ui.create_team.TeamCreateMode.EditTeam
import com.makemywin.app.ui.create_team.model.SelectPlayerBottomSheet
import com.makemywin.app.ui.create_team.model.SelectPlayerBottomSheet.DiscardConfirmation
import com.makemywin.app.ui.create_team.model.SelectPlayerBottomSheet.None
import com.makemywin.app.ui.create_team.model.SelectPlayerBottomSheet.ResetConfirmation
import com.makemywin.app.ui.create_team.model.SelectedPlayersState
import com.makemywin.app.ui.create_team.select_players.components.SelectPlayersMatchInfo
import com.makemywin.app.ui.create_team.select_players.components.SelectPlayersPager
import com.makemywin.app.ui.create_team.select_players.components.SelectPlayersTable
import com.makemywin.app.ui.create_team.select_players.components.SelectedPlayerIcons
import com.makemywin.app.ui.create_team.select_players.components.tabsList
import com.makemywin.app.ui.create_team.select_players.dialogs.DiscardChangesDialog
import com.makemywin.app.ui.create_team.select_players.dialogs.ResetTeamDialog
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import com.makemywin.app.utils.safeParse

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun SelectPlayerScreenUI(
    matchInfoState: State<TaskState<MatchInfo>>,
    playersMapState: State<TaskState<Map<Role, List<Player>>>>,
    percentageInfos: Map<String, PlayerPercentageInfo>,
    playingPlayersState: State<Set<String>>,
    selectedPlayersState: SelectedPlayersState,
    teamCreationProgress: TeamCreationProgress,
    showTeamRulesWarning: State<Boolean>,
    onAcknowledgeRules: () -> Unit,
    mode: TeamCreateMode,
    checkRules: Boolean,
    applyChanges: suspend () -> Unit,
    onPreviewClick: () -> Unit,
    popBackStack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val screenBottomSheetState = rememberMutableState(None)
    val commonScaffoldState = rememberCommonBottomSheetScaffoldState()
    CommonBottomSheetScaffold(
        modifier = modifier.fillMaxSize(),
        commonBottomSheetScaffoldState = commonScaffoldState,
        appBar = {
            TopAppBar(
                matchInfoState = matchInfoState,
                selectedPlayersState = selectedPlayersState,
            )
        },
        appBarExtra = {
            Column(
                modifier = Modifier.padding(Dimens.marginScreen),
            ) {
//                TeamCreationProgress(
//                    teamCreationProgress = teamCreationProgress,
//                    modifier = Modifier.padding(bottom = Dimens.marginScreen),
//                )
                SelectPlayersMatchInfo(
                    matchInfoTaskState = matchInfoState,
                    creditsLeft = selectedPlayersState.remainingCredits,
                )
                Spacer(modifier = Modifier.height(Dimens._24))
                matchInfoState.Render {
                    SelectedPlayerIcons(
                        sportsId = it.sportsId,
                        selectedPlayersState = selectedPlayersState,
                        onResetButtonClicked = {
                            if(selectedPlayersState.selectedPlayerIds.isNotEmpty())
                                screenBottomSheetState.value = ResetConfirmation
                        }
                    )
                }

            }
        },
        bottomSheetContent = {
            if(showTeamRulesWarning.value && mode == TeamCreateMode.JoinContest){
                TeamRulesWarningUI(
                    mode = mode,
                    onClickClose = onAcknowledgeRules
                )
            } else {
               BottomButtons(
                    positiveButtonText = stringResource(string._continue),
                    onPositiveButtonClick = applyChanges,
                    negativeButtonText = stringResource(string.preview),
                    onNegativeButtonClick = onPreviewClick,
                )

           }
        }
    ) {
        matchInfoState.Render {
            Body(
                playingPlayersState = playingPlayersState,
                sportsId = it.sportsId,
                checkRules = checkRules,
                playersMapState = playersMapState,
                percentageInfos = percentageInfos,
                selectedPlayersState = selectedPlayersState,
            )
        }
    }

    BackHandler {
        if(selectedPlayersState.selectedPlayerIds.isNotEmpty())
            screenBottomSheetState.value = DiscardConfirmation
        else
            popBackStack()
    }
    ScreenBottomSheets(
        selectPlayerBottomSheet = screenBottomSheetState,
        onResetTeamClick = selectedPlayersState::clearAll,
        onDiscardClick = popBackStack,
        resetBottomSheet = {
            screenBottomSheetState.value = None
        }
    )
}

@Composable
private fun TopAppBar(
    matchInfoState: State<TaskState<MatchInfo>>,
    selectedPlayersState: SelectedPlayersState,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {
            Column {
                matchInfoState.Render {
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
                        text = stringResource(id = string.starts_in_countdown, countDownText),
                        style = AppTypography._14.medium(color = MaterialTheme.colors.secondary)
                    )
                }
            }
        },
        actions = {
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.padding(end = Dimens.marginScreen)
            ) {
                Text(
                    text = "Players",
                    style = AppTypography._12.normal(
                        color = LocalContentColor.current.copy(alpha = .7f)
                    )
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = selectedPlayersState
                            .selectedPlayerCountsState.value.totalCount.toString(),
                        style = AppTypography._14.medium()
                    )
                    Text(
                        text = "/11",
                        style = AppTypography._12.normal(
                            color = LocalContentColor.current.copy(alpha = .7f)
                        )
                    )
                }
            }
        },
        modifier = modifier
    )
}

@OptIn(ExperimentalPagerApi::class)
@Composable
private fun Body(
    playersMapState: State<TaskState<Map<Role, List<Player>>>>,
    percentageInfos: Map<String, PlayerPercentageInfo>,
    playingPlayersState: State<Set<String>>,
    sportsId: Int,
    checkRules: Boolean,
    selectedPlayersState: SelectedPlayersState,
    modifier: Modifier = Modifier,
) {
    playersMapState.Render { playersMap ->
        Column(modifier = modifier.fillMaxSize()) {
            val pagerState = rememberPagerState()
            SelectPlayersPager(
                sportsId = sportsId,
                selectedPlayersCounts = selectedPlayersState.selectedPlayerCountsState,
                modifier = Modifier
                    .padding(horizontal = Dimens.marginScreen)
                    .padding(top = Dimens.marginScreen),
                pagerState = pagerState
            )

            HorizontalPager(
                count = tabsList.size,
                state = pagerState,
                key = {
                    tabsList[it]
                },
                modifier = Modifier.fillMaxSize()
            ) { index ->
                val selectedRole = tabsList[index]
                SelectPlayersTable(
                    players = playersMap[selectedRole] ?: listOf(),
                    percentageInfos = percentageInfos,
                    playingPlayers = playingPlayersState.value,
                    selectedPlayers = selectedPlayersState.selectedPlayerIds.keys,
                    playerTeamsMap = selectedPlayersState.playersTeamMap,
                    toggleSelection = { player, isSelected ->
                        if (isSelected) {
                            selectedPlayersState.selectPlayer(player, sportsId = sportsId, checkRules = checkRules)
                        } else {
                            selectedPlayersState.unselectPlayer(player, sportsId = sportsId)
                        }
                    }
                )
            }
        }
    }
}


@Composable
private fun TeamRulesWarningUI(
    mode: TeamCreateMode,
    onClickClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                top = Dimens._8,
                bottom = Dimens.marginScreen,
                start = Dimens.marginScreen,
                end = Dimens.marginScreen
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        AppImage(
            model = drawable.ic_info_warning,
            modifier = modifier.size(Dimens._56)
        )
        Text(text = "Note: There's no rules for creating a team, you can select any 11 players without any constraints.")
        AppButtonOutlined(onClick = onClickClose ) {
            Text(text = "Alright")
        }
    }
}


@Composable
private fun ScreenBottomSheets(
    selectPlayerBottomSheet: State<SelectPlayerBottomSheet>,
    onResetTeamClick: suspend () -> Unit,
    onDiscardClick: suspend () -> Unit,
    resetBottomSheet: () -> Unit,
) {
    when (selectPlayerBottomSheet.value) {
        None -> {}
        ResetConfirmation -> {
            ResetTeamDialog(
                onResetTeamClick = onResetTeamClick,
                onDismiss = resetBottomSheet,
            )
        }
        DiscardConfirmation -> {
            DiscardChangesDialog(
                onDiscardClick = onDiscardClick,
                onDismiss = resetBottomSheet,
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun SelectPlayerScreenUIPreview() {

    val players = remember {
        HashMap<Role, List<Player>>().apply {
            put(Role.wk, samplePlayerList.filter { it.role == Role.wk })
            put(Role.bat, samplePlayerList.filter { it.role == Role.bat })
            put(Role.ar, samplePlayerList.filter { it.role == Role.ar })
            put(Role.bowl, samplePlayerList.filter { it.role == Role.bowl })
        }
    }
    MakeMyWinTheme {
        SelectPlayerScreenUI(
            matchInfoState = rememberTaskStateSuccess(value = sampleMatchInfo[0]),
            playersMapState = rememberTaskStateSuccess(value = players),
            percentageInfos = mapOf(),
            checkRules = false,
            mode = EditTeam,
            onAcknowledgeRules = {},
            showTeamRulesWarning = rememberMutableState(value = false),
            selectedPlayersState = sampleSelectedPlayersState,
            teamCreationProgress = TeamCreationProgress.CreateTeam,
            applyChanges = {},
            onPreviewClick = {},
            popBackStack = {},
            playingPlayersState = rememberMutableState(value = setOf())
        )
    }
}
