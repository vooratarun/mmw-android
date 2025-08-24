package com.makemywin.app.ui.my_completed_match

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.models.MatchStatus.completed
import com.makemywin.app.models.MatchStatus.live
import com.makemywin.app.models.MatchStatus.upcoming
import com.makemywin.app.repo.MyMatchDetailsRepo
import com.makemywin.app.ui.destinations.MyCompletedMatchScreenDestination
import com.makemywin.app.ui.my_completed_match.MyCompletedOrLiveMatchTab.MyContests
import com.makemywin.app.ui.my_completed_match.MyCompletedOrLiveMatchTab.Stats
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import java.util.Timer
import java.util.TimerTask
import javax.inject.Inject

@HiltViewModel
class MyCompletedOrLiveMatchViewModel @Inject constructor(
    private val matchDetailsRepo: MyMatchDetailsRepo,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private var _selectedTabFlow = MutableStateFlow(MyContests)
    private val selectedTabFlow = _selectedTabFlow.asStateFlow()

    private val args = MyCompletedMatchScreenDestination.argsFrom(savedStateHandle = savedStateHandle)
    private val matchId = args.matchId
    val sportsId = mutableStateOf(2)

    private val myContestsTask = Task { matchDetailsRepo.fetchContests(matchId = matchId) }
    val myContestsState = myContestsTask.taskStateFlow.stateIn(viewModelScope)

    private val fullScoreCardTask = Task { matchDetailsRepo.fetchScoreCard(matchId = matchId) }
    val fullScoreCardDetails = fullScoreCardTask.taskStateFlow.stateIn(viewModelScope)

    private val miniScoreCardTask = Task {
        matchDetailsRepo.fetchMiniScoreCard(matchId = matchId)
            .also {
                sportsId.value = it.matchInfo.sportsId
            }
    }
    val miniScoreCardTaskInfoState = miniScoreCardTask.taskStateFlow.stateIn(viewModelScope)

    private val statsTask = Task { matchDetailsRepo.fetchMatchStats(matchId = matchId) }
    val statsState = statsTask.taskStateFlow.stateIn(viewModelScope)

    fun updateMatchStatus(matchStatus: MatchStatus) {

        when (matchStatus) {
            upcoming -> {
                // No need to do anything
            }
            completed -> {
                //Just refresh MiniScoreCard
                miniScoreCardTask.refresh()
            }
            live -> {
                //Refresh all apis
                refreshAllAPIsForLiveMatch()
            }
        }
    }

    private fun refreshAllAPIsForLiveMatch() {

        viewModelScope.launch(Dispatchers.IO) {
            // This timer runs repeatedly for every 40 seconds.
            Timer().scheduleAtFixedRate(object : TimerTask() {
                override fun run() {

                    miniScoreCardTask.refresh()

                    // Scorecard api refreshes when user is on scorecard screen
                    if (selectedTabFlow.value == MyCompletedOrLiveMatchTab.ScoreCard) {
                        fullScoreCardTask.refresh()
                    }

                    // Stats api refreshes when user is on Stats screen
                    if (selectedTabFlow.value == Stats) {
                        statsTask.refresh()
                    }
                }
            }, 5000, 40000)
        }
    }

    val isRefreshingFlow = selectedTabFlow.flatMapLatest { selectedTab ->
        when (selectedTab) {
            MyContests -> myContestsTask.isRunningFlow
            MyCompletedOrLiveMatchTab.ScoreCard -> fullScoreCardTask.isRunningFlow
            Stats -> statsTask.isRunningFlow
        }
    }.stateIn(viewModelScope)

    fun onRefresh(selectedTab: MyCompletedOrLiveMatchTab) {
        _selectedTabFlow.value = selectedTab
        when (selectedTab) {
            MyContests -> {
                myContestsTask.refresh()
            }
            MyCompletedOrLiveMatchTab.ScoreCard -> {
                fullScoreCardTask.refresh()
            }
            Stats -> {
                statsTask.refresh()
            }
        }
    }

}