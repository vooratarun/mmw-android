package com.makemywin.app.ui.leaderboard

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.repo.MyMatchDetailsRepo
import com.makemywin.app.ui.destinations.LeaderBoardScreenDestination
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LeaderBoardViewModel @Inject constructor(
    myMatchDetailsRepo: MyMatchDetailsRepo,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    val navArgs = LeaderBoardScreenDestination.argsFrom(savedStateHandle = savedStateHandle)
    val matchId = navArgs.matchId
    val contestId = navArgs.contestId
    val teamId = navArgs.teamId
    val isUpcoming = navArgs.isUpcoming

    private val leaderBoardTask = Task { myMatchDetailsRepo.fetchLeaderboard(matchId, contestId) }
    val leaderBoardState = leaderBoardTask.taskStateFlow.stateIn(viewModelScope)

    val isRefreshing = leaderBoardTask.isRunningFlow

    fun onRefresh() {
        leaderBoardTask.refresh()
    }

}