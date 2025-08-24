package com.makemywin.app.data.network.api_services

import com.makemywin.app.data.network.post
import com.makemywin.app.models.*
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.utils.apiCall
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import kotlinx.serialization.json.JsonObject
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MatchApiService @Inject constructor(
    private val httpClient: HttpClient,
    private val baseUrlRepo: BaseUrlRepo
) {

    suspend fun fetchBanners(): BannerDTO = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/banners"
        )
    }

    suspend fun fetchUpcomingMatches(filter: String): List<MatchInfo> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/upcoming?sports=$filter"
        )
    }

    suspend fun fetchMatch(matchId: String): MatchInfo = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/info"
        )
    }

    suspend fun generateTeam(
        request: AutoGenerateRequest,
    ): AutoCreateResponse = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/${request.matchId}/tempteam/create",
            body = request
        )
    }

    suspend fun fetchSelectedTeam(
        matchId: String,
        teamId: String,
        isTemp: Boolean,
    ): SelectedTeamInfo = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/myteams/$teamId?temp=$isTemp",
        )
    }

    suspend fun fetchOthersTeam(
        matchId: String,
        teamId: String,
    ): MyTeams = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/otherteams/$teamId/fullteam"
        )
    }

    suspend fun fetchTeamFullDetails(
        matchId: String,
        teamId: String
    ): MyTeamFullDetails = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/myteams/${teamId}/fullteam"
        )
    }

    suspend fun fetchMatchSquads(
        matchId: String,
    ): MatchSquadResponse = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/info",
        )
    }

    suspend fun fetchMatchSquadPercentages(
        matchId: String,
    ): SquadPercentageResponse = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/squadpercentage",
        )
    }

    suspend fun upsertTeam(
        matchId: String,
        selectedTeamInfo: SelectedTeamInfo,
    ): CreateTeamResponse = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/team/upsert",
            body = selectedTeamInfo
        )
    }

    suspend fun upsertMultipleTeams(
        matchId: String,
        selectedTeamInfoList: List<SelectedTeamInfo>,
    ): List<CreateTeamResponse> = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/multipleteams/upsert",
            body = selectedTeamInfoList
        )
    }

    suspend fun cgFilters(): CGFiltersResponse = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/cgfilters"
        )
    }
//    suspend fun fetchContests(
//        matchId: String,
//    ): List<ContestGroup> = apiCall {
//        httpClient.get(
//            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v2/match/$matchId/contest_groups",
//        )
//    }
    suspend fun fetchContestsForJoinMore(
        matchId: String,
        teamId: String,
    ): List<ContestGroup> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/team/$teamId/contests",
        )
    }

    suspend fun fetchContestsForMatch(
        matchId: String,
    ): List<ContestGroup> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/contests",
        )
    }


    suspend fun createMultipleTeams(matchId: String, teamCount: Int): List<CreateMultipleTeamResponse> = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/multipletempteam/create?no_of_teams=$teamCount",
            body = JsonObject(mapOf())
        )
    }

    suspend fun getAllTournamentsList(): List<TournamentInfoItem> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/tl/tournaments",
        )
    }

    suspend fun getLeaderboardOfTournament(tournamentId: String): List<TournamentLeaderboardItem> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/tl/tournament/$tournamentId/leaderboard",
        )
    }

    suspend fun getLeaderboardUserPoints(tournamentId: String, userId: String): List<UserPoints> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/tl/tournament/$tournamentId/user/$userId/points",
        )
    }

}