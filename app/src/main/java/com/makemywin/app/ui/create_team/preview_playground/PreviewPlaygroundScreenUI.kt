package com.makemywin.app.ui.create_team.preview_playground

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.Player
import com.makemywin.app.models.SelectedTeamInfo
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.preview.samplePlayersMap
import com.makemywin.app.preview.sampleSelectedTeamInfo
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.common.playground.TeamPlayground
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.getDataOrNull
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun PreviewPlayGroundScreenUI(
    matchInfo: State<TaskState<MatchInfo>>,
    selectedTeamInfo: SelectedTeamInfo,
    playerMap: Map<String, Player>,
    playerTeamMap: Map<String, String>,
    playingPlayers: State<Set<String>>,
    creditsLeft: State<Float>,
    modifier: Modifier = Modifier,
) {
    CommonScaffold(
        appBar = { AppBar() },
        body = {
            Column(modifier = Modifier.fillMaxSize()) {
                    val (team1Count, team2Count) = getTeamCounts(
                        matchInfo = matchInfo,
                        selectedTeamInfo = selectedTeamInfo,
                        playerTeamMap = playerTeamMap
                    )
                    BodyHeader(
                        matchInfo = matchInfo.value.getDataOrNull(),
                        creditsLeft = creditsLeft.value,
                        team1Count = team1Count,
                        team2Count = team2Count,
                    )
                    Box(modifier = Modifier.fillMaxHeight()) {
                        matchInfo.Render() { mInfo ->
                            TeamPlayground(
                                selectedTeamInfo = selectedTeamInfo,
                                playerMap = playerMap,
                                playerTeamMap = playerTeamMap,
                                matchInfo = matchInfo.value.getDataOrNull(),
                                playingPlayers = playingPlayers.value,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .align(Alignment.Center),
                                checkRules = mInfo.teamCreateRules,
                            )
                        }
                    }
                }
        },
        backgroundColor = AppColors.Green100,
        contentColor = MaterialTheme.colors.onPrimary,
        modifier = modifier,
    )
}

@Composable
private fun getTeamCounts(
    matchInfo: State<TaskState<MatchInfo>>,
    selectedTeamInfo: SelectedTeamInfo,
    playerTeamMap: Map<String, String>,
): Pair<Int, Int> = remember(matchInfo, selectedTeamInfo, playerTeamMap) {
    val selectedPlayersIds = selectedTeamInfo.allSelectedPlayers()
    derivedStateOf {
        val team1Id = matchInfo.value.getDataOrNull()?.team1?.shortName ?: ""
        selectedPlayersIds.count { playerTeamMap[it] == team1Id } to
            selectedPlayersIds.count { playerTeamMap[it] != team1Id }
    }
}.value

@Composable
private fun AppBar(modifier: Modifier = Modifier) {
    TopAppBar(
        navigationIcon = { BackIcon() },
        title = { Text(text = "Preview Team", style = AppTypography._16.semiBold()) },
        modifier = modifier
    )
}

@Composable
private fun BodyHeader(
    matchInfo: MatchInfo?,
    creditsLeft: Float,
    team1Count: Int,
    team2Count: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(Dimens.marginScreen),
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(id = R.string.players),
                style = AppTypography._12.normal(
                    color = LocalContentColor.current.copy(alpha = .7f)
                ),
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = (team1Count + team2Count).toString(),
                    style = AppTypography._14.medium()
                )
                Text(
                    text = "/11",
                    style = AppTypography._12.normal(
                        color = LocalContentColor.current.copy(alpha = .7f)
                    ),
                )
            }
        }
        Row(
            modifier = Modifier.weight(2f)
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
        Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = stringResource(id = R.string.credits_left),
                style = AppTypography._12.normal(
                    color = LocalContentColor.current.copy(alpha = .7f)
                ),
            )
            Text(
                text = creditsLeft.toString(),
                style = AppTypography._14.medium()
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun PreviewPlayGroundScreenUIPreview() {
    MakeMyWinTheme {
        PreviewPlayGroundScreenUI(
            matchInfo = rememberTaskStateSuccess(value = sampleMatchInfo[0]),
            selectedTeamInfo = sampleSelectedTeamInfo,
            playerMap = samplePlayersMap,
            creditsLeft = rememberMutableState(9.5f),
            playerTeamMap = mapOf(),
            playingPlayers = rememberMutableState(value = setOf()),
        )
    }

}