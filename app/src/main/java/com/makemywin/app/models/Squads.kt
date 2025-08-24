package com.makemywin.app.models

import androidx.annotation.Keep
import androidx.compose.runtime.Immutable
import com.makemywin.app.models.Role.ar
import com.makemywin.app.models.Role.bat
import com.makemywin.app.models.Role.bowl
import com.makemywin.app.models.Role.def
import com.makemywin.app.models.Role.frwd
import com.makemywin.app.models.Role.gk
import com.makemywin.app.models.Role.mid
import com.makemywin.app.models.Role.wk
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class MatchSquadResponse(
    @SerialName("match_id")
    val matchId: String,
    @SerialName("sports_id")
    val sportsId: Int,
    @SerialName("start_time")
    val startTime: String,
    @SerialName("team_1")
    val team1: TeamSquad,
    @SerialName("team_2")
    val team2: TeamSquad,
    @SerialName("tournament")
    val tournamentInfo: TournamentInfo,
    @SerialName("config")
    val selectionConfig: Map<Role, SelectionConfig>,
)

@Keep
@Serializable
data class TeamSquad(
    @SerialName("id")
    val id: String,
    @SerialName("name")
    val name: String,
    @SerialName("short_name")
    val shortName: String,
    @SerialName("img_url")
    val imageUrl: String = "",
    @SerialName("playing_11")
    val playing11: List<String>,
    @SerialName("squad")
    val squad: List<Player>,
)

@Keep
@Serializable
data class Player(
    @SerialName("id")
    val id: String,
    @SerialName("img_url")
    val imgUrl: String,
    @SerialName("name")
    val name: String,
    @SerialName("credits")
    val credits: Float,
    @SerialName("role")
    val role: Role,
    @SerialName("short_name")
    val shortName: String,
)

enum class SortPlayerBy(val title: String){
    Credits("Credits"),
    Points("Points"),
    SELECTED_BY("%Sel by"),
    C_PERCENT("%C"),
    VC_PERCENT("%VC")
}

enum class SortOrder(val symbol: String){
    Ascending("⬆"),
    Descending("⬇")
}

@Suppress("EnumEntryName")
enum class Role(val fullName: String) {
    wk("Wicket Keeper"), bat("Batsman"), ar("All Rounder"), bowl("Bowler"),
    gk("Goal Keeper"), mid("Middle"), def("Defence"), frwd("Forward")
}

@Immutable
@Keep
@Serializable
data class SelectionConfig(
    @SerialName("max")
    val max: Int = 11,
    @SerialName("min")
    val min: Int = 0,
)

val Role.displayString: String
    get() = when (this) {
        wk -> "wk"
        bat -> "Bat"
        ar -> "ar"
        bowl -> "Bowl"

        gk -> "gk"
        mid -> "mid"
        def -> "def"
        frwd -> "frwd"
    }
