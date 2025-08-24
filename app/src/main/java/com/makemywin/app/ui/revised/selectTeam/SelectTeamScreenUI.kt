package com.makemywin.app.ui.revised.selectTeam

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ExtendedFloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R.drawable
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.MyTeamDisplayItem
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.itemsTaskSate
import com.makemywin.app.ui.create_team.TeamCreateMethod
import com.makemywin.app.ui.create_team.TeamCreateMethod.AutoCreate
import com.makemywin.app.ui.create_team.TeamCreateMethod.ManualCreate
import com.makemywin.app.ui.revised.selectTeam.components.MyTeamUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState

@Composable
fun SelectTeamScreenUI(
    modifier: Modifier = Modifier,
    matchInfoState: State<TaskState<MatchInfo>>,
    isRefreshingFlow: State<Boolean>,
    onRefresh: () -> Unit,
    onNextClicked: () -> Unit,
    onCreateTeamClicked: (TeamCreateMethod, Boolean) -> Unit, // manual/auto-create : teamCreateRules
    myTeamsFlow: State<TaskState<List<MyTeamDisplayItem>>>,
    toggleSelection: (MyTeamDisplayItem) -> Unit,
    selectedTeams: SnapshotStateList<String>,
    maxEntriesAllowed: MutableState<Int>,
) {
    SwipeRefresh(
        state = rememberSwipeRefreshState(isRefreshing = isRefreshingFlow.value),
        onRefresh = onRefresh
    ) {
        CommonScaffold(
            appBar = { AppBar() },
            floatingActionButton = {
                ExtendedFloatingActionButton(
                    onClick = {
                        if(selectedTeams.isNotEmpty()) {
                            onNextClicked()
                        }
                    },
                    shape = RoundedCornerShape(Dimens._32),
                    backgroundColor = AppColors.Black,
                    modifier = Modifier.alpha(if(selectedTeams.isEmpty()) 0f else 1f),
                    icon = {
                        Icon(
                            painter = painterResource(id = drawable.ic_tick),
                            contentDescription = null,
                            modifier = Modifier.size(Dimens._14)
                        )
                    },
                    text = {
                        Text(
                            text = "Select",
                            style = AppTypography._16.medium(color = AppColors.White),
                        )
                    }
                )
            }
        ) {
            Column {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(AppColors.Green95.copy(alpha = 0.1f))
                ) {
                    val text = if(maxEntriesAllowed.value == 1){
                        "Select a team to join contest"
                    } else {
                        "Select up to ${maxEntriesAllowed.value} teams to join contest"
                    }
                    Text(
                        text = text,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = Dimens._12),
                    )
                }
                matchInfoState.Render { matchInfo ->
                    myTeamsFlow.Render() { myTeams ->
                        Box(modifier = modifier){
                            LazyColumn(
                                modifier = modifier
                                    .fillMaxSize()
                                    .padding(vertical = Dimens.marginScreen),
                                contentPadding = PaddingValues(bottom = Dimens._100),
                                verticalArrangement = Arrangement.spacedBy(Dimens._12)
                            ) {
                                val availableToJoin = myTeams.filter { it.teamAllowed }
                                val alreadyJoined = myTeams.filter { it.alreadyJoined }
                                items(availableToJoin) {
                                    MyTeamUI(
                                        myTeamDisplayItem = it,
                                        onMyTeamClicked = {
                                            toggleSelection(it)
                                        },
                                        isChecked = remember {
                                            derivedStateOf {
                                                selectedTeams.contains(it.teamId)
                                            }
                                        },
                                        toggleSelection = {
                                            toggleSelection(it)
                                        },
                                        checkboxVisible = rememberMutableState(value = true),
                                        maxEntriesAllowed = maxEntriesAllowed,
                                        modifier = Modifier.padding(horizontal = Dimens.marginScreen)
                                    )
                                }
                                if(alreadyJoined.isNotEmpty()) {
                                    item {
                                        Text(
                                            text = "Already joined with",
                                            style = AppTypography._20.medium(),
                                            modifier = Modifier
                                                .padding(top = Dimens._20)
                                                .padding(horizontal = Dimens.marginScreen)
                                        )
                                    }
                                    items(alreadyJoined) {
                                        MyTeamUI(
                                            myTeamDisplayItem = it,
                                            onMyTeamClicked = {},
                                            isChecked = remember { derivedStateOf { false } },
                                            toggleSelection = {},
                                            checkboxVisible = rememberMutableState(value = false),
                                            maxEntriesAllowed = maxEntriesAllowed,
                                            modifier = Modifier.padding(horizontal = Dimens.marginScreen)
                                        )
                                    }
                                }
                            }
                        }
                    }

                }
                matchInfoState.Render { matchInfo ->
                    LazyColumn(
                        modifier = modifier
                            .fillMaxSize()
                            .padding(Dimens.marginScreen),
                        contentPadding = PaddingValues(bottom = Dimens._100),
                        verticalArrangement = Arrangement.spacedBy(Dimens._12)
                    ) {
                        itemsTaskSate(
                            taskState = myTeamsFlow.value,
                            emptyContent = { EmptyTeamsList(onCreateTeamClicked, matchInfo) },
                            key = { it.teamId }
                        ) { myTeamDisplayItem ->

                        }

                    }
                }
            }
        }
    }
}

@Composable
private fun AppBar(
    modifier: Modifier = Modifier,
) {
    Column {
        TopAppBar(
            modifier = modifier,
            backgroundColor = MaterialTheme.colors.primary,
            elevation = Dimens._0,
            navigationIcon = { BackIcon() },
            title = {
                AppImage(
                    model = painterResource(id = drawable.logo_home),
                    contentDescription = "Logo"
                )
            }
        )
    }
}

@Composable
fun EmptyTeamsList(onCreateTeamClicked: (TeamCreateMethod, Boolean) -> Unit, matchInfo: MatchInfo){
    Row {
        Button(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(Dimens._32),
            onClick = { onCreateTeamClicked(ManualCreate, matchInfo.teamCreateRules) },
        ) {
            Text(text = "Manual Create")
        }
        if(matchInfo.playing11Announced) {
            Spacer(modifier = Modifier.width(Dimens.marginScreen))
            Button(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(Dimens._32),
                onClick = { onCreateTeamClicked(AutoCreate, matchInfo.teamCreateRules) }
            ) {
                Text(text = "Auto-Create")
            }
        }
    }
}