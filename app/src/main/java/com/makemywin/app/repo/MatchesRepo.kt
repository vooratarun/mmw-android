package com.makemywin.app.repo

import com.makemywin.app.data.network.api_services.MatchApiService
import com.makemywin.app.models.CreateMultipleTeamResponse
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.MatchSquadResponse
import com.makemywin.app.models.SquadPercentageResponse
import com.makemywin.app.models.TournamentInfoItem
import com.makemywin.app.models.TournamentLeaderboardItem
import com.makemywin.app.models.UserPoints
import javax.inject.Inject

class MatchesRepo @Inject constructor(
    private val matchService: MatchApiService,
) {

    suspend fun fetchHomeBanners(): List<Pair<String,Int>> {
        return matchService.fetchBanners().banners.map { it.imgUrl to it.imageMeta.height }
    }

    suspend fun fetchUpcomingMatches(filter: String): List<MatchInfo> {
        return matchService.fetchUpcomingMatches(filter)
    }

    suspend fun createMultipleTeams(matchId: String, teamCount: Int) : List<CreateMultipleTeamResponse> {
        return matchService.createMultipleTeams(matchId, teamCount)
    }

    suspend fun getAllTournamentsList() : List<TournamentInfoItem> {
        return matchService.getAllTournamentsList()
    }

    suspend fun getLeaderboardOfTournament(tournamentId: String) : List<TournamentLeaderboardItem> {
        return matchService.getLeaderboardOfTournament(tournamentId = tournamentId)
    }

    suspend fun getLeaderboardUserPoints(tournamentId: String, userId: String) : List<UserPoints> {
        return matchService.getLeaderboardUserPoints(tournamentId = tournamentId, userId = userId)
    }

    suspend fun fetchMatch(matchId: String) : MatchInfo{
        return matchService.fetchMatch(matchId = matchId)
    }

    suspend fun fetchMatchSquads(
        matchId: String,
    ): MatchSquadResponse = matchService.fetchMatchSquads(matchId = matchId)

    suspend fun fetchMatchSquadPercentages(
        matchId: String,
    ): SquadPercentageResponse = matchService.fetchMatchSquadPercentages(matchId = matchId)

}