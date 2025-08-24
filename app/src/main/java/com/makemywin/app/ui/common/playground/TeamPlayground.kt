package com.makemywin.app.ui.common.playground

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.models.MatchStatus.upcoming
import com.makemywin.app.models.Player
import com.makemywin.app.models.Role
import com.makemywin.app.models.Role.ar
import com.makemywin.app.models.Role.bat
import com.makemywin.app.models.Role.bowl
import com.makemywin.app.models.Role.def
import com.makemywin.app.models.Role.frwd
import com.makemywin.app.models.Role.gk
import com.makemywin.app.models.Role.mid
import com.makemywin.app.models.Role.wk
import com.makemywin.app.models.SelectedTeamInfo
import com.makemywin.app.preview.samplePlayersMap
import com.makemywin.app.preview.sampleSelectedTeamInfo
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.utils.Dimens

@Composable
fun TeamPlayground(
    selectedTeamInfo: SelectedTeamInfo,
    playerMap: Map<String, Player>,
    playerTeamMap: Map<String, String>,
    matchInfo: MatchInfo?,
    playingPlayers: Set<String>,
    modifier: Modifier = Modifier,
    matchStatus: MatchStatus = upcoming,
    contentPadding: PaddingValues = PaddingValues(),
    playerPointsMap: LinkedHashMap<String, String> = linkedMapOf(),
    checkRules: Boolean,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.marginScreen)
            .padding(contentPadding),
        contentAlignment = Alignment.Center
    ) {
        AppImage(
            model = painterResource(id = drawable.bg_preview_team),
            contentDescription = "Playground background",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.matchParentSize(),
        )
        AppImage(
            model = painterResource(id = drawable.ic_splash_logo),
            contentDescription = "Watermark",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .padding(Dimens._56)
                .alpha(0.1f),
        )
        val captainAndViceIds = selectedTeamInfo.captain to selectedTeamInfo.viceCaptain
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
                .padding(Dimens._16),
            verticalArrangement = Arrangement.spacedBy(Dimens._32)
        ) {
            val isCricket = matchInfo?.sportsId==1
            if(selectedTeamInfo.wk.isNotEmpty() || selectedTeamInfo.gk.isNotEmpty()) {
                RoleSection(
                    role = if (isCricket) wk else gk,
                    team1SNameId = Pair(matchInfo?.team1?.id ?: "", matchInfo?.team1?.shortName ?: ""),
                    selectedPlayerIds = if (isCricket) selectedTeamInfo.wk else selectedTeamInfo.gk,
                    matchStatus = matchStatus,
                    playersMap = playerMap,
                    playerPointsMap = playerPointsMap,
                    playerTeamMap = playerTeamMap,
                    captainAndViceIds = captainAndViceIds,
                    playingPlayers = playingPlayers,
                    checkRules = checkRules,
                )
            }
            if(selectedTeamInfo.bat.isNotEmpty() || selectedTeamInfo.mid.isNotEmpty()) {
                RoleSection(
                    role = if (isCricket) bat else mid,
                    team1SNameId = Pair(matchInfo?.team1?.id ?: "", matchInfo?.team1?.shortName ?: ""),
                    selectedPlayerIds = if (isCricket) selectedTeamInfo.bat else selectedTeamInfo.mid,
                    playersMap = playerMap,
                    playerTeamMap = playerTeamMap,
                    playingPlayers = playingPlayers,
                    matchStatus = matchStatus,
                    captainAndViceIds = captainAndViceIds,
                    playerPointsMap = playerPointsMap,
                    checkRules = checkRules,
                )
            }
            if(selectedTeamInfo.ar.isNotEmpty() || selectedTeamInfo.def.isNotEmpty()) {
                RoleSection(
                    role = if (isCricket) ar else def,
                    team1SNameId = Pair(matchInfo?.team1?.id ?: "", matchInfo?.team1?.shortName ?: ""),
                    selectedPlayerIds = if (isCricket) selectedTeamInfo.ar else selectedTeamInfo.def,
                    playersMap = playerMap,
                    playerTeamMap = playerTeamMap,
                    playingPlayers = playingPlayers,
                    matchStatus = matchStatus,
                    captainAndViceIds = captainAndViceIds,
                    playerPointsMap = playerPointsMap,
                    checkRules = checkRules,
                )
            }
            if(selectedTeamInfo.bowl.isNotEmpty() || selectedTeamInfo.frwd.isNotEmpty()) {
                RoleSection(
                    role = if (isCricket) bowl else frwd,
                    team1SNameId = Pair(matchInfo?.team1?.id ?: "", matchInfo?.team1?.shortName ?: ""),
                    selectedPlayerIds = if (isCricket) selectedTeamInfo.bowl else selectedTeamInfo.frwd,
                    playersMap = playerMap,
                    playerTeamMap = playerTeamMap,
                    playingPlayers = playingPlayers,
                    matchStatus = matchStatus,
                    captainAndViceIds = captainAndViceIds,
                    playerPointsMap = playerPointsMap,
                    checkRules = checkRules,
                )
            }
        }
    }

}

@Composable
private fun RoleSection(
    role: Role,
    team1SNameId: Pair<String, String>,
    selectedPlayerIds: List<String>,
    playersMap: Map<String, Player>,
    playerTeamMap: Map<String, String>,
    playingPlayers: Set<String>,
    matchStatus: MatchStatus,
    captainAndViceIds: Pair<String, String>,
    modifier: Modifier = Modifier,
    playerPointsMap: LinkedHashMap<String, String> = linkedMapOf(),
    checkRules: Boolean,
) {
    val totalPlayersSize = selectedPlayerIds.size
    Column(
        modifier = modifier
            .alpha(if (totalPlayersSize == 0) .3f else 1f)
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val roleName = stringResource(id = role.displayTextRes).uppercase()
        Text(text = "$roleName ($totalPlayersSize)", style = AppTypography._10.medium(color = MaterialTheme.colors.background))
        Spacer(modifier = Modifier.height(Dimens._16))

        if (totalPlayersSize == 0) {
            PlayersRow {
                EmptyPlayerItem()
            }
        }
        val firstRowMaxCount = if (totalPlayersSize == 5) 3 else 4
        PlayersRow {
            (0 until minOf(totalPlayersSize, firstRowMaxCount)).forEach {
                val playerId = selectedPlayerIds[it]
                PlayerItem(
                    player = playersMap[playerId] ?: return@forEach,
                    playerPoints = if(playerPointsMap.isEmpty()) "" else playerPointsMap[playerId]?:"0",
                    isTeam1 = playerTeamMap[playerId] == team1SNameId.first || playerTeamMap[playerId]== team1SNameId.second,
                    isPlaying = if (playingPlayers.isNotEmpty())
                        playingPlayers.contains(playerId) else null,
                    labelText = when(playerId){
                        captainAndViceIds.first -> " C "
                        captainAndViceIds.second -> "VC"
                        else -> ""
                    },
                    checkRules = checkRules,
                    matchStatus = matchStatus
                )
            }
        }
        val secondRowCount = if(totalPlayersSize - firstRowMaxCount > 4) 4 else (totalPlayersSize - firstRowMaxCount)
        if (secondRowCount > 0) {
            Spacer(modifier = Modifier.height(Dimens._12))
            PlayersRow {
                (firstRowMaxCount until firstRowMaxCount + secondRowCount).forEach {
                    val playerId = selectedPlayerIds[it]
                    PlayerItem(
                        player = playersMap[playerId] ?: return@forEach,
                        isTeam1 = playerTeamMap[playerId] == team1SNameId.first || playerTeamMap[playerId]==team1SNameId.second,
                        isPlaying = if (playingPlayers.isNotEmpty())
                            playingPlayers.contains(playerId) else null,
                        labelText = when(playerId){
                            captainAndViceIds.first -> " C "
                            captainAndViceIds.second -> "VC"
                            else -> ""
                        },
                        matchStatus = matchStatus,
                        playerPoints = "",
                        checkRules = checkRules
                    )
                }
            }
        }
        val thirdRowCount = if(totalPlayersSize - firstRowMaxCount - secondRowCount > 4) 4 else (totalPlayersSize - firstRowMaxCount - secondRowCount)
        if (thirdRowCount > 0) {
            Spacer(modifier = Modifier.height(Dimens._12))
            PlayersRow {
                (firstRowMaxCount+secondRowCount until totalPlayersSize).forEach {
                    val playerId = selectedPlayerIds[it]
                    PlayerItem(
                        player = playersMap[playerId] ?: return@forEach,
                        isTeam1 = playerTeamMap[playerId] == team1SNameId.first || playerTeamMap[playerId]==team1SNameId.second,
                        isPlaying = if (playingPlayers.isNotEmpty())
                            playingPlayers.contains(playerId) else null,
                        labelText = when(playerId){
                            captainAndViceIds.first -> " C "
                            captainAndViceIds.second -> "VC"
                            else -> ""
                        },
                        matchStatus = matchStatus,
                        playerPoints = "",
                        checkRules = checkRules
                    )
                }
            }
        }
    }
}

@Composable
private fun PlayersRow(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Dimens._24, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.Bottom
    ) {
        content()
    }
}

@Composable
private fun EmptyPlayerItem() {
    PlayerUI(
        name = "Player",
        credits = 0f,
        color = MaterialTheme.colors.primary,
        modifier = Modifier.width(LocalConfiguration.current.screenWidthDp.dp * .15f),
    )
}

@Composable
private fun PlayerItem(
    player: Player,
    isTeam1: Boolean,
    isPlaying: Boolean?,
    labelText: String,
    modifier: Modifier = Modifier,
    matchStatus: MatchStatus,
    playerPoints: String,
    checkRules: Boolean,
) {
    PlayerUI(
        name = player.shortName,
        credits = if (checkRules) player.credits else -1f,
        pointsText = playerPoints,
        matchStatus = matchStatus,
        playing = isPlaying,
        imageUrl = player.imgUrl,
        labelText = labelText,
        color = if (isTeam1) MaterialTheme.colors.primary else MaterialTheme.colors.background,
        modifier = modifier.width(LocalConfiguration.current.screenWidthDp.dp * .15f),
    )
}

private val Role.displayTextRes: Int
    get() = when (this) {
        wk -> string.wicket_keeper
        bat -> string.batman
        ar -> string.all_rounder
        bowl -> string.bowler
        gk -> string.goal_keeper
        mid -> string.mid
        def -> string.defence
        frwd -> string.forward
    }

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun PreviewTeamPreview() {
    MakeMyWinTheme {
        TeamPlayground(
            selectedTeamInfo = sampleSelectedTeamInfo,
            playerMap = samplePlayersMap,
            playerTeamMap = mapOf(),
            matchInfo = null,
            playingPlayers = setOf(),
            matchStatus = upcoming,
            playerPointsMap = linkedMapOf(),
            checkRules = false
        )
    }
}

