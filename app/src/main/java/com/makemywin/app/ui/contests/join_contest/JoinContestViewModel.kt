package com.makemywin.app.ui.contests.join_contest

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.models.SortOption
import com.makemywin.app.models.SortOption.Relevance
import com.makemywin.app.models.SortsAndFilters
import com.makemywin.app.repo.ContestsRepo
import com.makemywin.app.repo.MatchesRepo
import com.makemywin.app.ui.destinations.JoinContestScreenDestination
import com.makemywin.app.ui.sort_and_filters.SelectedFilterState
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.combineRefreshing
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class JoinContestViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val contestsRepo: ContestsRepo,
    private val matchesRepo: MatchesRepo,
) : ViewModel() {

    private val args = JoinContestScreenDestination.argsFrom(savedStateHandle)

    private val _joinContestInfoTask = Task { contestsRepo.fetchContestsForJoinMore(matchId = args.matchId, teamId = args.teamId) }
    val joinContestInfoFlow = _joinContestInfoTask.taskStateFlow.stateIn(viewModelScope)

    private val matchInfoTask = Task { matchesRepo.fetchMatch(matchId = args.matchId) }
    val matchInfoState = matchInfoTask.taskStateFlow.stateIn(viewModelScope)

    val sortAndFilters = mutableStateOf(value = SortsAndFilters())
    private val sortOption = mutableStateOf(Relevance)

    val isRefreshingFlow = combineRefreshing(
        _joinContestInfoTask.isRunningFlow
    ).stateIn(viewModelScope)

    private val _cgFiltersTask = Task {
        contestsRepo.cgFilters()
    }
    val cgFilters = _cgFiltersTask.taskStateFlow.stateIn(viewModelScope)

    var selectedFilterState = mutableStateOf(value = SelectedFilterState())
    fun sortContestsBy(sortOption: SortOption){
        this.sortOption.value = sortOption
    }
    fun updateFilters(selected: SelectedFilterState){
        selectedFilterState.value = SelectedFilterState()
        selectedFilterState.value = selected
    }

    fun updateQuickFilters(sortsAndFilters: SortsAndFilters){
        sortAndFilters.value = sortsAndFilters
    }

    fun refresh() {
        _joinContestInfoTask.refresh()
    }

}