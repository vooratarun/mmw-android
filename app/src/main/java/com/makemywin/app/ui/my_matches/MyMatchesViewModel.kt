package com.makemywin.app.ui.my_matches

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.analytics.models.EventName.COMPLETED_TAB
import com.makemywin.app.analytics.models.EventName.LIVE_TAB
import com.makemywin.app.analytics.models.EventName.UPCOMING_TAB
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.models.CompletedMatch
import com.makemywin.app.repo.CompletedMatchSource
import com.makemywin.app.repo.MyMatchesRepo
import com.makemywin.app.ui.my_matches.models.MyMatchTab
import com.makemywin.app.ui.my_matches.models.MyMatchTab.Completed
import com.makemywin.app.ui.my_matches.models.MyMatchTab.Live
import com.makemywin.app.ui.my_matches.models.MyMatchTab.Upcoming
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
class MyMatchesViewModel @Inject constructor(
    private val myMatchesRepo: MyMatchesRepo,
    private val analytics: AppAnalytics,
) : ViewModel() {

    private val _selectedTabFlow = MutableStateFlow(Upcoming)
    private val selectedTabFlow = _selectedTabFlow.asStateFlow()

    private var filter :String = "all"

    //Upcoming Matches Task
    private val upComingMatchesTask = Task { myMatchesRepo.fetchesUpComingMatches(filter) }
    val upComingMatchesFlow = upComingMatchesTask.taskStateFlow.stateIn(viewModelScope)

    //Live Matches Task
    private val liveMatchesTask = Task { myMatchesRepo.fetchLiveMatches(filter) }
    val liveMatchesFlow = liveMatchesTask.taskStateFlow.stateIn(viewModelScope)

    //Completed Matches Task
    val completedMatchFlow: Flow<PagingData<CompletedMatch>> = Pager(PagingConfig(pageSize = 6)) {
        CompletedMatchSource(myMatchesRepo = myMatchesRepo, filter)
    }.flow

    fun setFilter(newFilter: String){
        filter = newFilter
        refresh()
    }

    val isRefreshingFlow = selectedTabFlow.flatMapLatest { selectedTab ->
        when (selectedTab) {
            Live -> liveMatchesTask.isRunningFlow
            Upcoming -> upComingMatchesTask.isRunningFlow
            Completed -> emptyFlow()
        }
    }.stateIn(viewModelScope)

    fun onTabSelected(selectedTab: MyMatchTab) {
        if (selectedTabFlow.value != selectedTab) {
            val tabName  = when(selectedTab){
                Upcoming -> UPCOMING_TAB
                Live -> LIVE_TAB
                Completed -> COMPLETED_TAB
            }
            analytics.sendEventForAnalytics(USER_CLICK, tabName)
            refreshAPI(selectedTab)
        }
        _selectedTabFlow.value = selectedTab
    }

    fun refresh() {
        refreshAPI(selectedTabFlow.value)
    }

    private fun refreshAPI(tab: MyMatchTab) {
        when (tab) {
            Live -> liveMatchesTask.refresh()
            Completed -> completedMatchFlow
            Upcoming -> upComingMatchesTask.refresh()
        }
    }


}