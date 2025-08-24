package com.makemywin.app.ui.playground

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.models.Player
import com.makemywin.app.repo.MatchesRepo
import com.makemywin.app.repo.TeamsRepo
import com.makemywin.app.ui.destinations.PlaygroundScreenDestination
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.collectAsSnapshotStateMap
import com.makemywin.app.utils.combineRefreshing
import com.makemywin.app.utils.getMatchInfo
import com.makemywin.app.utils.mapOnSuccess
import com.makemywin.app.utils.stateIn
import com.makemywin.app.utils.unWrapTaskState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class PlaygroundViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    matchesRepo: MatchesRepo,
    teamsRepo: TeamsRepo,
) : ViewModel() {

    private val args = PlaygroundScreenDestination.argsFrom(savedStateHandle)

    val sportsId = mutableStateOf(2)
    private val matchSquadsTask = Task {
        matchesRepo.fetchMatchSquads(matchId = args.matchId)
    }
    private val matchSquadsFlow = matchSquadsTask.taskStateFlow.stateIn(viewModelScope)
    val matchInfoFlow = matchSquadsFlow
        .mapOnSuccess { it ->
            it.getMatchInfo().also {
            sportsId.value = it.sportsId
        } }
        .stateIn(viewModelScope)

    val allPlayersMap = matchSquadsFlow.unWrapTaskState()
        .map {
            LinkedHashMap<String, Player>().apply {
                it.team1.squad.forEach { player ->
                    this[player.id] = player
                }
                it.team2.squad.forEach { player ->
                    this[player.id] = player
                }
            }
        }.flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Eagerly, mapOf())
        .collectAsSnapshotStateMap(viewModelScope)

    val playerTeamInfoMap = matchSquadsFlow
        .unWrapTaskState()
        .map {
            LinkedHashMap<String, String>().apply {
                it.team1.squad.forEach { player ->
                    this[player.id] = it.team1.id
                }
                it.team2.squad.forEach { player ->
                    this[player.id] = it.team2.id
                }
            }
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, mapOf())
        .collectAsSnapshotStateMap(viewModelScope)

    val playerPointsMap = LinkedHashMap<String,String>()
    private val teamTask = if(args.isMyTeam) Task {
        val response = teamsRepo.fetchMyTeamFullDetails(matchId = args.matchId, teamId = args.teamId)
        playerPointsMap.apply {
            response.playerPointsEarned.forEach { player->
                this[player.playerId] = player.total.toString()
            }
        }
        response.selectedTeam
    }else Task {
        val response = teamsRepo.fetchOthersTeam(matchId = args.matchId, teamId = args.teamId)
        playerPointsMap.apply {
            response.mySelectedTeams.first().playerPointsEarned.forEach { player ->
                this[player.playerId] = player.total.toString()
            }
        }
        response.mySelectedTeams.first().selectedTeam
    }

    val selectedTeamInfoFlow = teamTask.taskStateFlow
        .stateIn(viewModelScope)

    val isRefreshingFlow = combineRefreshing(
        matchSquadsTask.isRunningFlow,
        teamTask.isRunningFlow
    ).stateIn(viewModelScope)

    val playingPlayersFlow = matchSquadsFlow.mapOnSuccess {
        val playersSet = mutableSetOf<String>()
        playersSet.addAll(it.team1.playing11)
        playersSet.addAll(it.team2.playing11)
        playersSet
    }.unWrapTaskState()
        .stateIn(viewModelScope, SharingStarted.Lazily, setOf())

    fun refresh() {
        matchSquadsTask.refresh()
        teamTask.refresh()
    }

}