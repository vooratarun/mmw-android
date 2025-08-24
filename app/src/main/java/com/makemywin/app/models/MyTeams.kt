package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class MyTeams(

    @SerialName("match_info")
    val matchInfo: MatchInfo,

    @SerialName("teams")
    val mySelectedTeams: List<MySelectedTeams>,

    @SerialName("contest")
    val contestData: ContestData = ContestData()
) {
    /**
     * max entries - n0. of teams already joined
     */
    fun remainingTeamsToSelect() : Int {
        val remainingTeamsCanBeSelected = contestData.maxEntriesAllowed - mySelectedTeams.filter { it.alreadyJoined }.size
        return minOf(remainingTeamsCanBeSelected, contestData.maxSpots-contestData.filledSpots )
    }
}

@Keep
@Serializable
data class ContestData(
    @SerialName("max_spots")
    val maxSpots: Int = 0,

    @SerialName("max_entries_allowed")
    val maxEntriesAllowed: Int = 0,

    @SerialName("contest_id")
    val contestId: String = "",

    @SerialName("filled_spots")
    val filledSpots: Int = 0,
)

@Keep
@Serializable
data class MySelectedTeams(

    @SerialName("team_hash")
    val teamHash: String,

    @SerialName("name")
    val name: String,

    @SerialName("team_id")
    val teamId: String,

    @SerialName("team_allowed")
    var teamAllowed: Boolean = false,

    @SerialName("already_joined")
    var alreadyJoined: Boolean = false,

    @SerialName("total_credits_selected")
    val totalCreditsSelected: String,

    @SerialName("total_points_earned")
    val totalPointsEarned: String? = null,

    @SerialName("team")
    val selectedTeam: SelectedTeamInfo,

    @SerialName("player_points_earned")
    val playerPointsEarned: List<PlayerPoints>,
)

@Keep
@Serializable
data class PlayerPoints(

    @SerialName("player_id")
    val playerId: String,

    @SerialName("total")
    val total: Double,

)

@Keep
@Serializable
data class MyTeamDisplayItem(

    @SerialName("team_id")
    var teamId: String,

    @SerialName("team_name")
    var name: String,

    @SerialName("team_allowed")
    var teamAllowed: Boolean,

    @SerialName("already_joined")
    var alreadyJoined: Boolean,

    @SerialName("role_and_number_of_players_map")
    var roleAndNumberOfPlayersMap: Map<String, Int>,

    @SerialName("captain_info")
    var captainInfo: PlayerInfoDisplayItem,

    @SerialName("vice_captain_info")
    var viceCaptainInfo: PlayerInfoDisplayItem,

    @SerialName("player_info")
    val selectedTeamPlayersCount: List<TeamDisplayItem>,
)

@Keep
@Serializable
data class MyTeamFullDetails(

    @SerialName("match_info")
    val matchInfo: MatchInfo,

    @SerialName("team_id")
    var teamId: String,

    @SerialName("name")
    var name: String,

    @SerialName("team")
    val selectedTeam: SelectedTeamInfo,

    @SerialName("player_points_earned")
    val playerPointsEarned: List<PlayerPoints>,
)

@Keep
@Serializable
data class TeamDisplayItem(
    @SerialName("team_name")
    var teamName: String,

    @SerialName("selected_players_count")
    var selectedPlayersCount: Int = 0,
)

@Keep
@Serializable
data class PlayerInfoDisplayItem(
    @SerialName("player_name")
    var playerName: String,

    @SerialName("image_url")
    var imageURL: String,
)

