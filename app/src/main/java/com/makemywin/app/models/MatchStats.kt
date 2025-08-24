package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class MatchStats(
    @SerialName("match_info")
    val matchInfo: MatchInfo,

    @SerialName("player_stats")
    val playerStats: List<PlayerStats>,
)

@Keep
@Serializable
data class PlayerStats(

    @SerialName("vice_captain_percentage")
    val viceCaptainPercentage: String,

    @SerialName("player_id")
    val playerId: String,

    @SerialName("selected_percentage")
    val selectedPercentage: String,

    @SerialName("captain_percentage")
    val captainPercentage: String,

    @SerialName("fantasy_points")
    val fantasyPoints: String,
)