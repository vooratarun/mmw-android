package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class LeaderBoard(

    @SerialName("match_id")
    val matchID: String,

    @SerialName("contest_id")
    val contestId: String,

    @SerialName("leaderboard")
    val leaderBoardList: List<LeaderBoardItem>,
)

@Keep
@Serializable
data class LeaderBoardItem(
    @SerialName("team_points")
    val teamPoints: Double?,

    @SerialName("user_id")
    val userId: String,

    @SerialName("user_name")
    val userName: String,

    @SerialName("team_id")
    val teamId: String,

    @SerialName("money_won")
    val moneyWon: CashInfo = CashInfo(),

    @SerialName("team_rank")
    val teamRank: Int?,

    @SerialName("team_name")
    val teamName: String,

    @SerialName("user_dp")
    val imageURL: String = "",

    )