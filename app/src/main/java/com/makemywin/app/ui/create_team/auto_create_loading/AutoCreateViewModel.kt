package com.makemywin.app.ui.create_team.auto_create_loading

import androidx.lifecycle.ViewModel
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.analytics.models.EventName.ERROR_AUTO_CREATE
import com.makemywin.app.analytics.models.EventType.ERRORS
import com.makemywin.app.models.AutoGenerateRequest
import com.makemywin.app.repo.TeamsRepo
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.utils.DisplayException
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AutoCreateViewModel @Inject constructor(
    private val teamsRepo: TeamsRepo,
    private val analytics: AppAnalytics
): ViewModel() {

    suspend fun generateTeam(
        matchId: String,
        players: List<String>,
    ): String {
        return try {
            teamsRepo.generateTeam(
                AutoGenerateRequest(
                    matchId = matchId,
                    players = players
                )
            ).teamId
        } catch (e: DisplayException) {
            analytics.sendEventForAnalytics(ERRORS,ERROR_AUTO_CREATE, mapOf("error" to e.toString()))
            showToast("Unable to AutoCreate team, try again!!!")
            ""
        }
    }

}