package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@Keep
data class CreateMultipleTeamResponse(
    @SerialName("match_info")
    val matchInfo: MatchInfo,

    @SerialName("team")
    val team: SelectedTeamInfo,

    @SerialName("temporary")
    val temporary: Boolean,

    @SerialName("team_id")
    val teamId: String,

    @SerialName("sports_id")
    val sportsId: Int

)


//@Keep
//@Serializable
//data class TeamResponse(
//    @SerialName("ar")
//    val ar : List<String> = emptyList(),
//    @SerialName("wk")
//    val wk : List<String> = emptyList(),
//    @SerialName("bat")
//    val bat : List<String> = emptyList(),
//    @SerialName("bowl")
//    val bowl : List<String> = emptyList(),
//    @SerialName("gk")
//    val gk : List<String> = emptyList(),
//    @SerialName("mid")
//    val mid : List<String> = emptyList(),
//    @SerialName("def")
//    val def : List<String> = emptyList(),
//    @SerialName("frwd")
//    val frwd : List<String> = emptyList(),
//)