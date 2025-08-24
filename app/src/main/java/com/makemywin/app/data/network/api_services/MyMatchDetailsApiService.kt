package com.makemywin.app.data.network.api_services

import com.makemywin.app.models.FullScoreCardDetails
import com.makemywin.app.models.LeaderBoard
import com.makemywin.app.models.MatchStats
import com.makemywin.app.models.MiniScoreCardInfo
import com.makemywin.app.models.MyContest
import com.makemywin.app.models.MyTeams
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.utils.apiCall
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MyMatchDetailsApiService @Inject constructor(
    private val httpClient: HttpClient,
    private val baseUrlRepo: BaseUrlRepo
) {

    suspend fun fetchContests(
        matchId: String,
    ): List<MyContest> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/mycontests",
        )
    }

    suspend fun fetchMyTeams(
        matchId: String,
    ): MyTeams = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/myteams"
        )
    }

    suspend fun fetchMyTeamsForContests(
        matchId: String,
        contestId: String,
    ): MyTeams = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/contest/$contestId/jointeams"
        )
    }

    suspend fun fetchLeaderBoard(
        matchId: String,
        contestId: String,
    ): LeaderBoard = apiCall {
        httpClient.get(urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/contest/$contestId/leaderboard")
    }

    suspend fun fetchScoreCard(
        matchId: String
    ): FullScoreCardDetails = apiCall {
        httpClient.get(urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/fullscorecard")
    }

    suspend fun fetchMiniScoreCard(
        matchId: String
    ): MiniScoreCardInfo = apiCall {
        httpClient.get(urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/miniscorecard")
    }

    suspend fun fetchMatchStats(
        matchId: String
    ): MatchStats = apiCall {
        httpClient.get(urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/match/$matchId/stats")
    }

}