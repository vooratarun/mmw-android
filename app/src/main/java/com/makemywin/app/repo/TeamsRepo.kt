package com.makemywin.app.repo

import com.makemywin.app.data.network.api_services.MatchApiService
import com.makemywin.app.models.AutoCreateResponse
import com.makemywin.app.models.AutoGenerateRequest
import com.makemywin.app.models.CreateTeamResponse
import com.makemywin.app.models.MyTeamFullDetails
import com.makemywin.app.models.MyTeams
import com.makemywin.app.models.SelectedTeamInfo
import javax.inject.Inject

class TeamsRepo @Inject constructor(
    private val matchService: MatchApiService,
) {

    suspend fun generateTeam(
        request: AutoGenerateRequest,
    ): AutoCreateResponse = matchService.generateTeam(
        request = request,
    )

    suspend fun fetchSelectedTeam(
        matchId: String,
        teamId: String,
        isTemp: Boolean,
    ): SelectedTeamInfo = matchService.fetchSelectedTeam(
        matchId = matchId,
        teamId = teamId,
        isTemp = isTemp,
    )

    suspend fun fetchMyTeamFullDetails(matchId: String,teamId: String): MyTeamFullDetails {
        return matchService.fetchTeamFullDetails(matchId = matchId, teamId = teamId)
    }

    suspend fun fetchOthersTeam(
        matchId: String,
        teamId: String,
    ): MyTeams = matchService.fetchOthersTeam(
        matchId = matchId,
        teamId = teamId,
    )

    suspend fun upsertTeam(
        matchId: String,
        selectedTeamInfo: SelectedTeamInfo,
    ): CreateTeamResponse = matchService.upsertTeam(
        matchId = matchId,
        selectedTeamInfo = selectedTeamInfo
    )

    suspend fun upsertMultipleTeams(
        matchId: String,
        selectedTeamInfoList: List<SelectedTeamInfo>,
    ): List<CreateTeamResponse> = matchService.upsertMultipleTeams(
        matchId = matchId,
        selectedTeamInfoList = selectedTeamInfoList
    )

}