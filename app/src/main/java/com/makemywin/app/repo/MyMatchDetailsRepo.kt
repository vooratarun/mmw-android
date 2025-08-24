package com.makemywin.app.repo

import com.makemywin.app.data.network.api_services.MyMatchDetailsApiService
import com.makemywin.app.models.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MyMatchDetailsRepo @Inject constructor(
    private val myMatchService: MyMatchDetailsApiService,
) {

    suspend fun fetchContests(matchId: String): List<MyContest> {
        return myMatchService.fetchContests(matchId = matchId)
    }

    suspend fun fetchMyTeams(matchId: String): List<MyTeamDisplayItem> {
        return myMatchService.fetchMyTeams(matchId = matchId).getMyTeamDisplayItemsList()
    }

    suspend fun fetchMyTeamsForContests(matchId: String, contestId: String): Pair<List<MyTeamDisplayItem>, MyTeams> {
        val response = myMatchService.fetchMyTeamsForContests(matchId = matchId, contestId = contestId)
        return Pair(response.getMyTeamDisplayItemsList(), response)
    }

    suspend fun fetchLeaderboard(matchId: String, contestId: String): LeaderBoard {
        return myMatchService.fetchLeaderBoard(matchId, contestId)
    }

    suspend fun fetchScoreCard(matchId: String): FullScoreCardDetails {
        return myMatchService.fetchScoreCard(matchId = matchId)
    }

    suspend fun fetchMiniScoreCard(matchId: String): MiniScoreCardInfo {
        return myMatchService.fetchMiniScoreCard(matchId = matchId)
    }

    suspend fun fetchMatchStats(matchId: String): MatchStats {
        return myMatchService.fetchMatchStats(matchId = matchId)
    }

    private suspend fun MyTeams.getMyTeamDisplayItemsList(): List<MyTeamDisplayItem> = withContext(Dispatchers.Default) {
        val myTeamDisplayItemList = ArrayList<MyTeamDisplayItem>()

        val team1PlayerIds = LinkedHashSet<String>()
        val allPlayersMap = LinkedHashMap<String, Player>()
        matchInfo.team1.teamSquad.forEach {
            team1PlayerIds.add(it.id)
            allPlayersMap[it.id] = it
        }
        matchInfo.team2.teamSquad.forEach {
            allPlayersMap[it.id] = it
        }

        mySelectedTeams.forEach { selectedTeamInfo ->
            val mySelectedTeam = selectedTeamInfo.selectedTeam
            var team1SelectedCount = 0

            mySelectedTeam.allPlayersForEach { playerId ->
                if (team1PlayerIds.contains(playerId)) {
                    team1SelectedCount++
                }
            }

            val roleAndNumberOfPlayersMap = buildMap {
                put(Role.wk.name, mySelectedTeam.wk.size)
                put(Role.bat.name, mySelectedTeam.bat.size)
                put(Role.ar.name, mySelectedTeam.ar.size)
                put(Role.bowl.name, mySelectedTeam.bowl.size)
                put(Role.gk.name, mySelectedTeam.gk.size)
                put(Role.mid.name, mySelectedTeam.mid.size)
                put(Role.def.name, mySelectedTeam.def.size)
                put(Role.frwd.name, mySelectedTeam.frwd.size)
            }

            val captainInfo = allPlayersMap[mySelectedTeam.captain]
            val viceCaptainInfo = allPlayersMap[mySelectedTeam.viceCaptain]

            val selectedTeamNameAndCount = listOf(
                TeamDisplayItem(
                    teamName = matchInfo.team1.shortName,
                    selectedPlayersCount = team1SelectedCount
                ),
                TeamDisplayItem(
                    teamName = matchInfo.team2.shortName,
                    selectedPlayersCount = 11 - team1SelectedCount
                ),
            )

            val myTeamDisplayItem = MyTeamDisplayItem(
                teamId = selectedTeamInfo.teamId,
                name = selectedTeamInfo.name,
                roleAndNumberOfPlayersMap = roleAndNumberOfPlayersMap,
                teamAllowed = selectedTeamInfo.teamAllowed,
                alreadyJoined = selectedTeamInfo.alreadyJoined,
                captainInfo = PlayerInfoDisplayItem(
                    captainInfo?.name ?: "Captain",
                    captainInfo?.imgUrl ?: ""
                ),
                viceCaptainInfo = PlayerInfoDisplayItem(
                    viceCaptainInfo?.name ?: "Vice Captain",
                    viceCaptainInfo?.imgUrl ?: ""
                ),
                selectedTeamPlayersCount = selectedTeamNameAndCount
            )

            myTeamDisplayItemList.add(myTeamDisplayItem)
        }

        myTeamDisplayItemList
    }

    private fun SelectedTeamInfo.allPlayersForEach(action: (String) -> Unit) {
        wk.forEach(action)
        bat.forEach(action)
        ar.forEach(action)
        bowl.forEach(action)
        gk.forEach(action)
        mid.forEach(action)
        def.forEach(action)
        frwd.forEach(action)
    }

}