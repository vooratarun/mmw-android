package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

//@Keep
//@Serializable
//data class MatchContestsResponse(
//    @SerialName("contest_groups")
//    val list: List<ContestGroup>,
////    @SerialName("contest_type")
////    val contestType: ContestType,
//)

@Keep
@Serializable
data class ContestGroup(
    @SerialName("contest_group_id")
    val contestGroupId: String,
    @SerialName("contest_id")
    val contestId: String,
    @SerialName("entry_fee")
    val entryFee: CashInfo,
    @SerialName("first_prize")
    val firstPrize: CashInfo,
    @SerialName("total_prize")
    val totalPrize: CashInfo,
    @SerialName("prize_pool")
    val prizePool: CashInfo,
    @SerialName("max_entries_allowed")
    val maxEntriesAllowed: Int,
    @SerialName("max_spots")
    val maxSpots: Int,
    @SerialName("risk_type")
    val riskType: String = "LOW RISK",
    @SerialName("no_of_winners")
    val noOfWinners: Int,
    @SerialName("winners_percentage")
    val winnersPercentage: Int,
    @SerialName("filled_spots")
    val filledSpots: Int,
    @SerialName("guaranteed")
    val guaranteed: Boolean = true,
    @SerialName("active")
    val active: Boolean = true,
    @SerialName("is_default")
    val isCheckedDefault: Boolean = false,
    @SerialName("category")
    val category: String,
    @SerialName("rank_distribution")
    val rankDistribution: List<Rank> = emptyList()
)

@Keep
@Serializable
data class ContestType(
    @SerialName("contestants")
    val contestants: Int,
    @SerialName("percentage")
    val percentage: Float,
    @SerialName("type")
    val type: String,
    @SerialName("winners")
    val winners: Int,
)

@Keep
@Serializable
data class Rank(
    @SerialName("max_rank")
    val maxRank: Int,
    @SerialName("min_rank")
    val minRank: Int,
    @SerialName("prize")
    val prize: CashInfo,
){
    fun getRankRange(): String {
        return if(minRank== maxRank)
            "# $minRank"
        else
            "# $minRank - $maxRank"
    }

    fun getRankPrice(): String {
        return prize.getDisplayAmountWithCurrency()
    }
}

@Keep
@Serializable
data class NewJoinContestRequest(
    @SerialName("match_id")
    val matchId: String,
    @SerialName("team_list")
    val teamList: List<String>,
    @SerialName("contest_list")
    val contestList: List<String>,
)

@Keep
@Serializable
data class JoinContestRequest(
    @SerialName("match_id")
    val matchId: String,
    @SerialName("team_list")
    val teamId: List<String>,
    @SerialName("contest_id")
    val contestId: String,
    @SerialName("contest_group_id")
    val contestGroupId: String,
    @SerialName("tournament_id")
    val tournamentId: String,
    @SerialName("sports_id")
    val sports_id: Int,
    @SerialName("entry_fee")
    val entryFee: Int,

)

@Keep
@Serializable
data class MyContest(

    @SerialName("winners_percentage")
    val winnersPercentage: Int,

    @SerialName("teams")
    val contestTeams: List<ContestTeam>,

    @SerialName("is_confirmed")
    val isConfirmed: Boolean?,

    @SerialName("match_id")
    val matchId: String,

    @SerialName("entry_fee")
    val entryFee: CashInfo,

    @SerialName("type")
    val type: String,

    @SerialName("contest_id")
    val contestId: String,

    @SerialName("first_prize")
    val firstPrize: CashInfo,

    @SerialName("tournament_id")
    val tournamentId: String,

    @SerialName("filled_spots")
    val filledSpots: Int = 0,

    @SerialName("max_spots")
    val maxSpots: Int = 0,

    @SerialName("max_entries_allowed")
    val maxEntriesAllowed: Int = 0,

    @SerialName("min_spots")
    val minSpots: Int = 0,

    @SerialName("distribution_group_id")
    val distributionGroupId: String,

    @SerialName("rank_distribution")
    val rankDistribution: List<Rank>,

    @SerialName("no_of_winners")
    val numberOfWinners: String,

    @SerialName("category")
    val category: String,

    @SerialName("total_prize")
    val totalPrize: CashInfo,

    ) {

    fun getTeamId(index: Int) : String {
        return contestTeams[index].id
    }
}

@Keep
@Serializable
data class ContestTeam(

    @SerialName("team_name")
    val name: String,

    @SerialName("team_id")
    val id: String,

    @SerialName("team_rank")
    val rank: String? = "-",

    @SerialName("team_points")
    val teamPoints: String? = "-",

    @SerialName("money_won")
    val winnings: CashInfo = CashInfo(),
){
    fun getTeamRank() : String {
        return if(rank!="-")
            "#$rank"
        else rank
    }
}

