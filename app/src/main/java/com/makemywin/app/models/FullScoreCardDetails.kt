package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class FullScoreCardDetails(

    @SerialName("match_info")
    val matchInfo: MatchInfo,

    @SerialName("full_scorecard")
    val fullScoreCard: FullScoreCard,

    @SerialName("live")
    val live: LiveScoreCard = LiveScoreCard(),
)

@Keep
@Serializable
data class MiniScoreCardInfo(

    @SerialName("match_info")
    val matchInfo: MatchInfo,

    @SerialName("mini_scorecard")
    val miniScoreCard: MiniScoreCard,

    @SerialName("live")
    val live: LiveScoreCard = LiveScoreCard(),
)

@Keep
@Serializable
data class LiveScoreCard(

    @SerialName("current_bowler")
    val currentBowler: BowlerStatsInAMatch?=null,

    @SerialName("current_batsmen")
    val currentBatsMenList: List<BatsmenStatsInAMatch> = listOf(),
)

@Keep
@Serializable
data class FullScoreCard(
    @SerialName("scorecards")
    val scoreCard: List<ScoreCardDetails>,
)

@Keep
@Serializable
data class ScoreCardDetails(

    @SerialName("score")
    val score: String,

    @SerialName("innings_status")
    val inningsStatus: String="",

    @SerialName("innings_no")
    val inningsNumber: Int=0,

    @SerialName("team_id")
    val teamId: String,

    @SerialName("overs")
    val overs: String="",

    @SerialName("scorecard")
    val scoreCard: ScoreCard = ScoreCard(),
) {
    @SerialName("name")
    var teamName: String = "-"

    @SerialName("short_name")
    var teamShortName: String = "-"
}

@Keep
@Serializable
data class ScoreCard(

    @SerialName("bowlers")
    val bowlersList: List<BowlerStatsInAMatch> = emptyList(),

    @SerialName("batsmen")
    val batsmenList: List<BatsmenStatsInAMatch> = emptyList(),

    @SerialName("did_not_bat")
    val didNotBatList: List<DidNotBatBatsmenInAMatch> = emptyList(),

    @SerialName("fow")
    val fallOfWicketsList: List<FallOfWicketItem> = emptyList(),
)

@Keep
@Serializable
data class FallOfWicketItem(
    @SerialName("score")
    val score: String,

    @SerialName("player_id")
    val playerID: String = "-",

    @SerialName("wicket_number")
    val wicketNumber: Int = 0,

    @SerialName("name")
    val batsmenName: String,

    @SerialName("short_name")
    val shortName: String,

    @SerialName("overs")
    val overs: String,
)

@Keep
@Serializable
data class BowlerStatsInAMatch(

    @SerialName("player_id")
    val playerID: String = "-",

    @SerialName("runs_conceded")
    val runsConceded: String = "-",

    @SerialName("name")
    val name: String = "-",

    @SerialName("maidens")
    val maidens: String = "-",

    @SerialName("noballs")
    val noBalls: String = "-",

    @SerialName("short_name")
    val shortName: String = "-",

    @SerialName("economy")
    val economy: String = "-",

    @SerialName("overs")
    val overs: String = "-",

    @SerialName("wickets")
    val wicket: String = "-",

    @SerialName("wides")
    val wides: String = "-",
)

@Keep
@Serializable
data class DidNotBatBatsmenInAMatch(

    @SerialName("player_id")
    val playerID: String = "-",

    @SerialName("name")
    val name: String = "-",

    @SerialName("short_name")
    val shortName: String = "-",
)

@Keep
@Serializable
data class BatsmenStatsInAMatch(

    @SerialName("strike_rate")
    val strikeRate: String = "-",

    @SerialName("runs_scored")
    val runsScored: String = "-",

    @SerialName("player_id")
    val playerID: String = "-",

    @SerialName("sixes")
    val sixes: String = "-",

    @SerialName("is_out")
    val out: Boolean = false,

    @SerialName("name")
    val name: String = "-",

    @SerialName("out_description")
    val outDescription: String = "-",

    @SerialName("short_name")
    val shortName: String = "-",

    @SerialName("fours")
    val fours: String = "-",

    @SerialName("balls_faced")
    val ballsFaced: String = "-",

    @SerialName("position")
    val position: String = BattingPosition.STRIKER.position,

    )


@Keep
enum class BattingPosition(var position: String){
    STRIKER("striker"),
    NON_STRIKER("non-striker")
}