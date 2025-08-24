package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class AutoGenerateRequest(
    @SerialName("match_id")
    val matchId: String,
    @SerialName("players")
    val players: List<String> = listOf(),
)

@Keep
@Serializable
data class AutoCreateResponse(
    @SerialName("team_id")
    val teamId: String,
    @SerialName("temporary")
    val temporary: Boolean = false,
)

@Keep
@Serializable
data class SquadPercentageResponse(
    @SerialName("tournament_id")
    val tournamentId: String,
    @SerialName("match_id")
    val matchId: String,
    @SerialName("sports_id")
    val sportsId: Int,
    @SerialName("team_1")
    val team1Percentage: TeamPercentageInfo,
    @SerialName("team_2")
    val team2Percentage: TeamPercentageInfo,
)

@Keep
@Serializable
data class TeamPercentageInfo(
    @SerialName("selected_percentage")
    val percentageInfos: List<PlayerPercentageInfo> = listOf(),
)

@Keep
@Serializable
data class PlayerPercentageInfo(
    @SerialName("id")
    val id: String,
    @SerialName("captain_percentage")
    val captainPercentage: Float = 0f,
    @SerialName("selected_percentage")
    val selectedPercentage: Float = 0f,
    @SerialName("vice_captain_percentage")
    val viceCaptainPercentage: Float = 0f,
    @SerialName("points")
    val points: Float = 0f,
)

@Keep
@Serializable
data class SelectedTeamInfo(
    @SerialName("captain")
    val captain: String = "",
    @SerialName("vice_captain")
    val viceCaptain: String = "",
    @SerialName("ar")
    val ar: List<String> = listOf(),
    @SerialName("bat")
    val bat: List<String> = listOf(),
    @SerialName("bowl")
    val bowl: List<String> = listOf(),
    @SerialName("wk")
    val wk: List<String> = listOf(),
    @SerialName("gk")
    val gk: List<String> = listOf(),
    @SerialName("mid")
    val mid: List<String> = listOf(),
    @SerialName("def")
    val def: List<String> = listOf(),
    @SerialName("frwd")
    val frwd: List<String> = listOf(),
    @SerialName("team_id")
    var teamId: String? = null,
) {
    fun allSelectedPlayers() = ar + bat + bowl + wk + gk + mid + def + frwd
}

@Keep
@Serializable
data class CreateTeamResponse(
    @SerialName("id")
    val teamId: String,
)

