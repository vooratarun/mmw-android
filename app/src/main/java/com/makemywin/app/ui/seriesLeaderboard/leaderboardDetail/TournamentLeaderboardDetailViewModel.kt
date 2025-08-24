package com.makemywin.app.ui.seriesLeaderboard.leaderboardDetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.repo.MatchesRepo
import com.makemywin.app.ui.destinations.TournamentLeaderboardDetailScreenDestination
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TournamentLeaderboardDetailViewModel @Inject constructor(
    private val matchesRepo: MatchesRepo,
    savedStateHandle: SavedStateHandle
) : ViewModel(){

    private val args = TournamentLeaderboardDetailScreenDestination.argsFrom(savedStateHandle)

    private val _leaderboardUserPointsTask = Task { matchesRepo.getLeaderboardUserPoints(tournamentId = args.tournamentId, userId = args.userId) }
    val leaderboardUserPointsFlow = _leaderboardUserPointsTask.taskStateFlow.stateIn(viewModelScope)
}