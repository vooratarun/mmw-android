package com.makemywin.app.data.network.api_services

import com.makemywin.app.models.CompletedMatch
import com.makemywin.app.models.LiveMatch
import com.makemywin.app.models.UpComingMatch
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.utils.apiCall
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MyMatchesApiService @Inject constructor(
    private val httpClient: HttpClient,
    private val baseUrlRepo: BaseUrlRepo
) {

    suspend fun fetchMyUpcomingMatches(sports: String): List<UpComingMatch> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/mymatches/upcoming?sports=$sports"
        )
    }

    suspend fun fetchMyLiveMatches(sports: String): List<LiveMatch> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/mymatches/live?sports=$sports"
        )
    }

    suspend fun fetchMyCompletedMatches(sports: String, nextPage: Int): List<CompletedMatch> = apiCall {
        httpClient.get(urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/mymatches/completed/$nextPage?sports=$sports")
    }

}