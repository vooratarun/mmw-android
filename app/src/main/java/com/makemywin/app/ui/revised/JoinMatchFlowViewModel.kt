package com.makemywin.app.ui.revised

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.models.MyTeamDisplayItem
import com.makemywin.app.models.SortOption
import com.makemywin.app.models.SortOption.Relevance
import com.makemywin.app.models.SortsAndFilters
import com.makemywin.app.repo.ContestsRepo
import com.makemywin.app.repo.MatchesRepo
import com.makemywin.app.repo.MyMatchDetailsRepo
import com.makemywin.app.ui.destinations.JoinMatchFlowScreenDestination
import com.makemywin.app.ui.revised.models.MatchFlowTabs
import com.makemywin.app.ui.revised.models.MatchFlowTabs.Contests
import com.makemywin.app.ui.revised.models.MatchFlowTabs.MyContests
import com.makemywin.app.ui.revised.models.MatchFlowTabs.MyTeams
import com.makemywin.app.ui.sort_and_filters.SelectedFilterState
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.combineRefreshing
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class JoinMatchFlowViewModel @Inject constructor(
    private val contestsRepo: ContestsRepo,
    private val matchesRepo: MatchesRepo,
    private val myMatchDetailsRepo: MyMatchDetailsRepo,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private var args = JoinMatchFlowScreenDestination.argsFrom(savedStateHandle)
    val matchId = mutableStateOf(args.matchId)

    val contestId = mutableStateOf("")
    val myTeamsCount = mutableStateOf(0)
    val myContestsCount = mutableStateOf(0)
    val teamCreateRules = mutableStateOf(false)
    val sportsId = mutableStateOf(2)
    val selectedTeams = mutableStateListOf<String>()
    val map = mutableMapOf<MyTeamDisplayItem, Boolean>()
    val maxEntriesAllowed = mutableStateOf(1)

    /**
     *  required by AllContestsScreenUI
     */
    private val _allContestsTask = Task { contestsRepo.fetchContestsForMatch(matchId.value) }
    val allContestsFlow = _allContestsTask.taskStateFlow.stateIn(viewModelScope)

    private val _matchInfoTask = Task {
        matchesRepo.fetchMatch(matchId = matchId.value).also {
            teamCreateRules.value = it.teamCreateRules
            sportsId.value = it.sportsId
        }
    }
    val matchInfoState = _matchInfoTask.taskStateFlow.stateIn(viewModelScope)

    private val _cgFiltersTask = Task { contestsRepo.cgFilters() }
    val cgFilters = _cgFiltersTask.taskStateFlow.stateIn(viewModelScope)

    val sortAndFilters = mutableStateOf(value = SortsAndFilters())
    private val sortOption = mutableStateOf(Relevance)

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

    /**
     * My CONTESTS FLOW
     */

    private val _myContestsTask = Task {
        myMatchDetailsRepo.fetchContests(matchId = matchId.value).also {
            myContestsCount.value = it.size
        }
    }
    val myContestsState = _myContestsTask.taskStateFlow.stateIn(viewModelScope)

    /**
     * MY TEAMS FLOW
     */

    private val _myTeamsForContests = Task {
        myMatchDetailsRepo.fetchMyTeamsForContests(matchId = matchId.value, contestId = contestId.value)
            .also { (_, myTeam) ->
                maxEntriesAllowed.value = myTeam.remainingTeamsToSelect()
            }.first
    }
    val myTeamsForContestsState = _myTeamsForContests.taskStateFlow.stateIn(viewModelScope)

    private val _myTeamsTask = Task {
        myMatchDetailsRepo.fetchMyTeams(matchId = matchId.value).also { list ->
            /**
             * Updating the team count which is used to show in tabs
             */
            myTeamsCount.value = list.size

            /**
             * if there's only 1 team, marking it as selected by default.
             */
//            if(list.size == 1 && selectedTeams.isEmpty()){
//                selectedTeams.add(list.first().teamId)
//            }
        }
    }
    val myTeamsState = _myTeamsTask.taskStateFlow.stateIn(viewModelScope)

    /**
     * Common methods for all tabs
     */

    val isRefreshingFlow = combineRefreshing(
        _allContestsTask.isRunningFlow,
        _myTeamsTask.isRunningFlow
    ).stateIn(viewModelScope)

    fun refreshAll() {
        _allContestsTask.refresh()
        _myContestsTask.refresh()
        _matchInfoTask.refresh()
        _myTeamsTask.refresh()
    }
    fun refreshMyContestTeams() {
        _matchInfoTask.refresh()
        _myTeamsForContests.refresh()
    }

    fun refresh(matchFlowTabs: MatchFlowTabs) {
        when(matchFlowTabs){
            Contests -> {
                _allContestsTask.refresh()
            }
            MyContests -> {
                _myContestsTask.refresh()
            }
            MyTeams -> {
                _matchInfoTask.refresh()
                _myTeamsTask.refresh()
            }
        }

    }

}