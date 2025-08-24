package com.makemywin.app.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.repo.MatchesRepo
import com.makemywin.app.repo.ProfileRepo
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.combineRefreshing
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val matchesRepo: MatchesRepo,
    profileRepo: ProfileRepo,
) : ViewModel() {

    private val _bannersTask = Task { matchesRepo.fetchHomeBanners() }
    val bannersFlow = _bannersTask.taskStateFlow.stateIn(viewModelScope)

    private var filter :String = "all"

    private val _matchInfoTask = Task { matchesRepo.fetchUpcomingMatches(filter) }
    val matchInfoFlow = _matchInfoTask.taskStateFlow.stateIn(viewModelScope)

    val isRefreshingFlow = combineRefreshing(
        _bannersTask.isRunningFlow,
        _matchInfoTask.isRunningFlow
    ).stateIn(viewModelScope)

    init {
        viewModelScope.launch { profileRepo.fetchProfile() }
    }

    fun setFilter(newFilter: String){
        filter = newFilter
        refresh()
    }

    fun refresh() {
        _matchInfoTask.refresh()
        _bannersTask.refresh()
    }

}