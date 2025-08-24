package com.makemywin.app.ui.seriesLeaderboard.leaderboardScreen

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.repo.MatchesRepo
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.combineRefreshing
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SeriesLeaderboardViewModel @Inject constructor(
    private val matchesRepo: MatchesRepo
) : ViewModel(){

    val selectedTournamentId = mutableStateOf("")
    val selectedTournamentName = mutableStateOf("")

    private val _tournamentInfoTask = Task { matchesRepo.getAllTournamentsList()
        .also {
            selectedTournamentId.value = it.first().tournamentId
            selectedTournamentName.value = it.first().name
            _tournamentLeaderboardTask.refresh()
        }
    }
    val tournamentInfoFlow = _tournamentInfoTask.taskStateFlow.stateIn(viewModelScope)

    private val _tournamentLeaderboardTask = Task { matchesRepo.getLeaderboardOfTournament(tournamentId = selectedTournamentId.value) }
    val tournamentLeaderboardFlow = _tournamentLeaderboardTask.taskStateFlow.stateIn(viewModelScope)

    val isRefreshingFlow = combineRefreshing(
        _tournamentLeaderboardTask.isRunningFlow
    ).stateIn(viewModelScope)

    fun refresh(){
        _tournamentLeaderboardTask.refresh()
    }

}