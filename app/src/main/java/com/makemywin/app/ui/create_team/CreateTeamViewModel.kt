package com.makemywin.app.ui.create_team

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.models.Player
import com.makemywin.app.models.PlayerPercentageInfo
import com.makemywin.app.models.Role.ar
import com.makemywin.app.models.Role.bat
import com.makemywin.app.models.Role.bowl
import com.makemywin.app.models.Role.def
import com.makemywin.app.models.Role.frwd
import com.makemywin.app.models.Role.gk
import com.makemywin.app.models.Role.mid
import com.makemywin.app.models.Role.wk
import com.makemywin.app.repo.MatchesRepo
import com.makemywin.app.repo.TeamsRepo
import com.makemywin.app.ui.create_team.model.SelectedPlayersState
import com.makemywin.app.ui.create_team.utils.getSelectedTeamInfo
import com.makemywin.app.ui.destinations.TeamOverviewScreenDestination
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.utils.*
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class CreateTeamViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    matchesRepo: MatchesRepo,
    private val teamsRepo: TeamsRepo,
) : ViewModel() {

    private var args = TeamOverviewScreenDestination.argsFrom(savedStateHandle)

    val alreadyShownWarning = mutableStateOf(false)
    private val squadPercentagesTask = Task {
        matchesRepo.fetchMatchSquadPercentages(matchId = args.matchId)
    }
    val squadPercentagesMap = squadPercentagesTask.taskStateFlow
        .unWrapTaskState()
        .map {
            LinkedHashMap<String, PlayerPercentageInfo>().apply {
                it.team1Percentage.percentageInfos.forEach { playerPercentage ->
                    this[playerPercentage.id] = playerPercentage
                }
                it.team2Percentage.percentageInfos.forEach { playerPercentage ->
                    this[playerPercentage.id] = playerPercentage
                }
            }
        }.flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Eagerly, mapOf())
        .collectAsSnapshotStateMap(viewModelScope)

    private val matchSquadsTask = Task {
        matchesRepo.fetchMatchSquads(matchId = args.matchId)
    }
    private val matchSquadsFlow = matchSquadsTask.taskStateFlow.stateIn(viewModelScope)
    val matchInfoFlow = matchSquadsFlow
        .mapOnSuccess { it.getMatchInfo() }
        .stateIn(viewModelScope)

    private val allPlayersMap = matchSquadsFlow.unWrapTaskState()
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

    val playersByRoleMapFlow = matchSquadsFlow
        .mapOnSuccess {
            val t1 = arrayListOf<Player>()
            val t2 = arrayListOf<Player>()
            val t3 = arrayListOf<Player>()
            val t4 = arrayListOf<Player>()
            it.team1.squad.forEach { player ->
                when (player.role) {
                    wk -> t1.add(player)
                    bat -> t2.add(player)
                    ar -> t3.add(player)
                    bowl -> t4.add(player)
                    gk -> t1.add(player)
                    mid -> t2.add(player)
                    def -> t3.add(player)
                    frwd -> t4.add(player)
                }
            }
            it.team2.squad.forEach { player ->
                when (player.role) {
                    wk -> t1.add(player)
                    bat -> t2.add(player)
                    ar -> t3.add(player)
                    bowl -> t4.add(player)
                    gk -> t1.add(player)
                    mid -> t2.add(player)
                    def -> t3.add(player)
                    frwd -> t4.add(player)
                }
            }
            mapOf(
                wk to t1,
                bat to t2,
                ar to t3,
                bowl to t4,
                gk to t1,
                mid to t2,
                def to t3,
                frwd to t4,
            )
        }.flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Lazily)

    private val selectionConfigMap = matchSquadsFlow
        .unWrapTaskState()
        .map {
            it.selectionConfig
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, mapOf())
        .collectAsSnapshotStateMap(viewModelScope)

    private val playerTeamInfoMap = matchSquadsFlow
        .unWrapTaskState()
        .map {
            LinkedHashMap<String, String>().apply {
                it.team1.squad.forEach { player ->
                    this[player.id] = it.team1.shortName
                }
                it.team2.squad.forEach { player ->
                    this[player.id] = it.team2.shortName
                }
            }
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, mapOf())
        .collectAsSnapshotStateMap(viewModelScope)

    val playingPlayersFlow = matchSquadsFlow.mapOnSuccess {
        val playersSet = mutableSetOf<String>()
        playersSet.addAll(it.team1.playing11)
        playersSet.addAll(it.team2.playing11)
        playersSet
    }.unWrapTaskState()
        .stateIn(viewModelScope, SharingStarted.Lazily, setOf())

    val selectedPlayersState = SelectedPlayersState(
        allPlayersMap = allPlayersMap,
        selectionConfigMap = selectionConfigMap,
        playersTeamMap = playerTeamInfoMap
    )
    val temporarySelectedPlayerState: SelectedPlayersState = selectedPlayersState.copy()

    val isRefreshingFlow = combineRefreshing(matchSquadsTask.isRunningFlow, squadPercentagesTask.isRunningFlow)
        .stateIn(viewModelScope)

    init {
        viewModelScope.launch {
            safeTry {
                val selectedTeamInfo = teamsRepo.fetchSelectedTeam(
                    matchId = args.matchId,
                    teamId = args.teamId,
                    isTemp = args.tempTeam
                )
                selectedPlayersState.setDefaultSelectedPlayers(
                    captain = selectedTeamInfo.captain,
                    viceCaptain = selectedTeamInfo.viceCaptain,
                    selectedPlayerId = selectedTeamInfo.toMap(),
                )
                copyToTemporaryPlayerState()
            }
        }
    }

    suspend fun copyToTemporaryPlayerState() {
        temporarySelectedPlayerState.copyFrom(selectedPlayersState)
    }

    fun refresh() {
        squadPercentagesTask.refresh()
    }

    private fun verifyCaptainSelection(selectedPlayersState: SelectedPlayersState){
        if (selectedPlayersState.captain.value.isBlank()) {
            throw DisplayException("Captain needs to be selected")
        }
        if (selectedPlayersState.viceCaptain.value.isBlank()) {
            throw DisplayException("Vice Captain needs to be selected")
        }
    }

    private suspend fun verifySelectionConfig(selectedPlayersState: SelectedPlayersState) = withContext(Dispatchers.Default) {
        val playerCounts = selectedPlayersState.selectedPlayerCountsState.value

        if (playerCounts.totalCount != 11){
            throw DisplayException("11 players needs to be selected")
        }

        selectionConfigMap.forEach { (role, config) ->
            val count = playerCounts.getCount(role)
            if (count > config.max || count < config.min) {
                throw DisplayException("${config.min} to ${config.max} ${role.fullName} needs to be selected")
            }
        }
    }

    suspend fun saveTempTeam(checkRules: Boolean){
        if(checkRules) {
            verifySelectionConfig(temporarySelectedPlayerState)
        }
        selectedPlayersState.copyFrom(temporarySelectedPlayerState)
    }

    suspend fun saveTeam(checkRules: Boolean): String {
        try {
            if(checkRules) {
                verifySelectionConfig(selectedPlayersState)
                verifyCaptainSelection(selectedPlayersState)
            }
            val selectedTeamInfo = selectedPlayersState.getSelectedTeamInfo()
            if (!args.tempTeam) {
                selectedTeamInfo.teamId = args.teamId
            }
            val teamId = teamsRepo.upsertTeam(
                matchId = args.matchId,
                selectedTeamInfo = selectedTeamInfo
            ).teamId
            onTeamSaved(teamId)
            return teamId
        }catch (e: DisplayException){
            showToast(e.message.toString())
            return ""
        }
    }

    private fun onTeamSaved(teamId: String) {
        savedStateHandle.set("teamId", teamId)
        savedStateHandle.set("tempTeam", false)
        args = TeamOverviewScreenDestination.argsFrom(savedStateHandle)
    }

}