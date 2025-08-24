package com.makemywin.app.ui.on_boarding

import androidx.lifecycle.ViewModel
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.analytics.models.EventName.ONBOARDING_SUBMIT
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.repo.OnBoardingRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class OnBoardingViewModel @Inject constructor(
    private val onBoardingRepo: OnBoardingRepo,
    private val analytics: AppAnalytics,
) : ViewModel() {

    suspend fun setOnBoardingCompleted() {
        analytics.sendEventForAnalytics(USER_CLICK,ONBOARDING_SUBMIT)
        onBoardingRepo.setIsOnBoardingFlow(true)
    }

}