package com.makemywin.app.repo

import com.makemywin.app.data.network.api_services.MyMatchesApiService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MyMatchesRepo @Inject constructor(
    private val matchesApiService: MyMatchesApiService
) {

    suspend fun fetchesUpComingMatches(sports: String) = matchesApiService.fetchMyUpcomingMatches(sports)
    suspend fun fetchLiveMatches(sports: String) = matchesApiService.fetchMyLiveMatches(sports)
    suspend fun fetchCompletedMatches(sports: String,nextPage: Int)= matchesApiService.fetchMyCompletedMatches(sports, nextPage)
}