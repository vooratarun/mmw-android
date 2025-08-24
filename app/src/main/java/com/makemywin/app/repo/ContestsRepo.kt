package com.makemywin.app.repo

import com.makemywin.app.data.network.api_services.MatchApiService
import com.makemywin.app.data.network.api_services.PaymentApiService
import com.makemywin.app.models.CGFiltersResponse
import com.makemywin.app.models.ContestGroup
import com.makemywin.app.models.JoinContestRequest
import javax.inject.Inject

class ContestsRepo @Inject constructor(
    private val matchService: MatchApiService,
    private val paymentApiService: PaymentApiService,
) {

//    suspend fun fetchContests(
//        matchId: String,
//    ): List<ContestGroup> = matchService.fetchContests(
//        matchId = matchId
//    )

    suspend fun fetchContestsForJoinMore(
        matchId: String,
        teamId: String,
    ): List<ContestGroup> = matchService.fetchContestsForJoinMore(
        matchId = matchId,
        teamId = teamId
    )
    suspend fun fetchContestsForMatch(
        matchId: String,
    ): List<ContestGroup> = matchService.fetchContestsForMatch(
        matchId = matchId
    )

    suspend fun cgFilters(): CGFiltersResponse = matchService.cgFilters()

    suspend fun joinContests(
        request: JoinContestRequest,
    ) {
        paymentApiService.joinContests(request = request)
    }

}