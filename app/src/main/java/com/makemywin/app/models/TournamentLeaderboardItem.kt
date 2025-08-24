package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@Keep
data class TournamentLeaderboardItem(
    @SerialName("user_id")
    val userId: String,
    @SerialName("user_name")
    val username: String,
    @SerialName("total_points")
    val totalPoints: Float,
    @SerialName("name")
    val name: String,
    @SerialName("rank")
    val rank: Int,
){
    fun getValidName() : String {
        return if(name.lowercase().contains("optimus")){
            username
        }
        else name
    }
}

@Serializable
@Keep
data class UserPoints(
    @SerialName("team_1")
    val team1: TeamShortInfo,
    @SerialName("match_id")
    val matchId: String,
    @SerialName("team_id")
    val teamId: String,
    @SerialName("team_name")
    val teamName: String,
    @SerialName("points")
    val points: Float,
    @SerialName("team_2")
    val team2: TeamShortInfo,
){
    fun getTeamDuoWithTeamName(): String {
        return "${team1.shortName} vs ${team2.shortName} ($teamName)"
    }
}

@Serializable
@Keep
data class TeamShortInfo(
    @SerialName("name")
    val name: String,
    @SerialName("short_name")
    val shortName: String,
    @SerialName("id")
    val id: String,
)

