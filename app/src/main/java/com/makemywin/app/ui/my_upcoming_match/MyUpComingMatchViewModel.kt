package com.makemywin.app.ui.my_upcoming_match

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.repo.MatchesRepo
import com.makemywin.app.repo.MyMatchDetailsRepo
import com.makemywin.app.ui.destinations.MyUpcomingMatchScreenDestination
import com.makemywin.app.ui.my_upcoming_match.MyUpcomingMatchTab.MyContests
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapConcat
import javax.inject.Inject

@HiltViewModel
class MyUpComingMatchViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val matchesRepo: MatchesRepo,
    private val matchDetailsRepo: MyMatchDetailsRepo,
) : ViewModel() {

    private var _selectedTabFlow = MutableStateFlow(MyContests)
    private val selectedTabFlow = _selectedTabFlow.asStateFlow()

    private val args = MyUpcomingMatchScreenDestination.argsFrom(savedStateHandle = savedStateHandle)
    val matchId = args.matchId
    val sportsId = mutableStateOf(2)
    private val matchInfoTask = Task {
        matchesRepo.fetchMatch(matchId = matchId)
        .also {
            sportsId.value = it.sportsId
        }
    }
    val matchInfoState = matchInfoTask.taskStateFlow.stateIn(viewModelScope)

    private val myContestsTask = Task { matchDetailsRepo.fetchContests(matchId = matchId) }
    val myContestsState = myContestsTask.taskStateFlow.stateIn(viewModelScope)

    private val myTeamsTask = Task { matchDetailsRepo.fetchMyTeams(matchId = matchId) }
    val myTeamsState = myTeamsTask.taskStateFlow.stateIn(viewModelScope)

    @OptIn(FlowPreview::class)
    var isRefreshing = selectedTabFlow.flatMapConcat {
        when (it) {
            MyContests -> myContestsTask.isRunningFlow
            MyUpcomingMatchTab.MyTeams -> myTeamsTask.isRunningFlow
        }
    }.stateIn(viewModelScope)

    fun onRefresh(tabName: MyUpcomingMatchTab) {
        _selectedTabFlow.value = tabName
        when (tabName) {
            MyContests -> myContestsTask.refresh()
            MyUpcomingMatchTab.MyTeams -> myTeamsTask.refresh()
        }
    }

}