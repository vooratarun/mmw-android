package com.makemywin.app.ui.contests.join_contest.confirmation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.makemywin.app.models.JoinContestRequest
import com.makemywin.app.repo.ContestsRepo
import com.makemywin.app.ui.destinations.JoinContestConfirmScreenDestination
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class JoinContestConfirmationViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val contestsRepo: ContestsRepo,
) : ViewModel() {

    private val args = JoinContestConfirmScreenDestination.argsFrom(savedStateHandle)

    private val teamIdsList = args.teamId.split(";")
    val teamCount = teamIdsList.size

    suspend fun joinContest() {
        contestsRepo.joinContests(
            JoinContestRequest(
                matchId = args.matchId,
                teamId = teamIdsList,
                contestId = args.contestId,
                contestGroupId = args.contestGroupId,
                tournamentId = args.contestGroupId,
                sports_id = args.sportsId,
                entryFee = args.amountToPay,
            )
        )
    }

}