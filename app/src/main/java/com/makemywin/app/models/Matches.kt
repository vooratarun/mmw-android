package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
sealed class MatchItem

@Keep
@Serializable
data class UpComingMatch(
    @SerialName("match_info")
    val matchInfo: MatchInfo,

    @SerialName("no_of_teams")
    val numberOfTeams: String = "0",

    @SerialName("no_of_contests")
    val numberOfContests: String = "0",
) : MatchItem()

@Keep
@Serializable
data class LiveMatch(
    @SerialName("match_info")
    val matchInfo: MatchInfo,

    @SerialName("no_of_teams")
    val numberOfTeams: String = "0",

    @SerialName("no_of_contests")
    val numberOfContests: String = "0",

    @SerialName("mini_scorecard")
    val miniScoreCard: MiniScoreCard,
) : MatchItem()

@Keep
@Serializable
data class CompletedMatch(

    @SerialName("match_info")
    val matchInfo: MatchInfo,

    @SerialName("no_of_teams")
    val numberOfTeams: String = "0",

    @SerialName("no_of_contests")
    val numberOfContests: String = "0",

    @SerialName("mini_scorecard")
    val miniScoreCard: MiniScoreCard,

    @SerialName("money_won")
    val moneyWon: CashInfo = CashInfo(),

    @SerialName("money_invested")
    val moneyInvested: CashInfo,
) : MatchItem()

@Keep
@Serializable
data class MiniScoreCard(
    @SerialName("scorecards")
    val scoreCardsList: List<MiniScoreCardDetails>,
)

@Keep
@Serializable
data class MiniScoreCardDetails(

    @SerialName("score")
    val score: String,

    @SerialName("overs")
    val overs: String = "",

    @SerialName("team_id")
    val teamId: String,

    @SerialName("innings_status")
    val status: TeamStatus = TeamStatus.scheduled,

    @SerialName("innings_no")
    val inningsNo: Int = 1,
)

@Keep
@Serializable
data class MatchInfo(

    @SerialName("start_time")
    val startTime: String,

    @SerialName("toss_time")
    val tossTime: String = "",

    @SerialName("match_id")
    val matchId: String,

    @SerialName("format")
    val format: String,

    @SerialName("sports_id")
    val sportsId: Int,

    @SerialName("match_summary")
    val matchSummary : String = "-",

    @SerialName("venue")
    val venue: String? = null,

    @SerialName("tournament")
    val tournamentInfo: TournamentInfo,

    @SerialName("team_1")
    val team1: TeamInfo,

    @SerialName("team_2")
    val team2: TeamInfo,

    @SerialName("active")
    val active: Boolean = true,

    @SerialName("manual_create")
    val manualCreate: Boolean = true,

    @SerialName("auto_create")
    val autoCreate: Boolean = true,

    @SerialName("team_create_rules")
    val teamCreateRules: Boolean,

    @SerialName("auto_teams_before_toss")
    val autoTeamsBeforeToss: Boolean = false,

    @SerialName("playing11_announced")
    val playing11Announced: Boolean = false,

) {

    fun defaultSelectedPlayerIds(): List<String> {
        return try {
            listOf(team1.topSquad[0].id, team2.topSquad[0].id)
        } catch (e: Exception) {
            listOf()
        }
    }

    fun getPlayerName(playerId: String): String {

        val team1PlayerInfo = team1.teamSquad.filter {
            it.id.equals(playerId, true)
        }

        if (team1PlayerInfo.isNotEmpty()) return team1PlayerInfo[0].name

        val team2PlayerInfo = team1.teamSquad.filter {
            it.id.equals(playerId, true)
        }

        if (team2PlayerInfo.isNotEmpty()) return team2PlayerInfo[0].name

        return "-"
    }

    fun getTeamShortName(teamId: String): String {

        return when {
            team1.id.equals(teamId, true) -> team1.shortName
            team2.id.equals(teamId, true) -> team2.shortName
            else -> "Team"
        }
    }

    fun getTeamFullName(teamId: String): String {

        return when {
            team1.id.equals(teamId, true) -> team1.name
            team2.id.equals(teamId, true) -> team2.name
            else -> "Team"
        }
    }
}

enum class MatchStatus { upcoming, completed, live }

enum class PlayingStatus { inPlaying, notInPaying, notDecided }

@Keep
@Serializable
data class TeamInfo(

    @SerialName("id")
    val id: String,

    @SerialName("img_url")
    val imageUrl: String = "",

    @SerialName("name")
    val name: String,

    @SerialName("short_name")
    val shortName: String,

    @SerialName("top_squad")
    val topSquad: List<TopPlayerInfo> = listOf(),

    @SerialName("squad")
    val teamSquad: List<Player> = listOf(),

    @SerialName("players")
    val players: List<String> = listOf(),

    @SerialName("playing_11")
    val playingEleven: List<String> = listOf(),

    @SerialName("team_status")
    val status: TeamStatus = TeamStatus.scheduled,
)

enum class TeamStatus {
    scheduled, completed, playing, abandoned
}

@Keep
@Serializable
data class TopPlayerInfo(
    @SerialName("id")
    val id: String,
    @SerialName("img_url")
    val imageUrl: String,
    @SerialName("name")
    val name: String,
    @SerialName("selected_percentage")
    val selectedPercentage: Float,
)

@Keep
@Serializable
data class TournamentInfo(

    @SerialName("name")
    val name: String,

    @SerialName("short_name")
    val shortName: String,

    @SerialName("id")
    val tournamentId : String,
)

@Keep
@Serializable
data class TournamentInfoItem(

    @SerialName("name")
    val name: String,

    @SerialName("tournament_id")
    val tournamentId : String,
)
