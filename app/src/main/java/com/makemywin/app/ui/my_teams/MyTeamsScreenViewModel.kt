package com.makemywin.app.ui.my_teams

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.repo.MyMatchDetailsRepo
import com.makemywin.app.ui.destinations.MyTeamsScreenDestination
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MyTeamsScreenViewModel @Inject constructor(
    myMatchDetailsRepo: MyMatchDetailsRepo,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val args = MyTeamsScreenDestination.argsFrom(savedStateHandle = savedStateHandle)
    private val matchId = args.matchId

    private val myTeamsTask = Task { myMatchDetailsRepo.fetchMyTeams(matchId = matchId) }
    val myTeamsState = myTeamsTask.taskStateFlow.stateIn(viewModelScope)

    val isRefreshingFlow = myTeamsTask.isRunningFlow

    fun refresh(){
        myTeamsTask.refresh()
    }

}