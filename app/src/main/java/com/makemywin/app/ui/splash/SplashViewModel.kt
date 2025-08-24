package com.makemywin.app.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.repo.AuthRepo
import com.makemywin.app.repo.OnBoardingRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val authRepo: AuthRepo,
    private val onBoardingRepo: OnBoardingRepo,
    private val analytics: AppAnalytics,
) : ViewModel() {

    suspend fun isLoggedIn() = authRepo.isLoggedInFlow().first()
    suspend fun isOnBoardingCompleted() = onBoardingRepo.isOnBoardingCompletedFlow().first()
    suspend fun isBasicInfoSaved() = authRepo.isBasicInfoSavedFlow().first()
    private suspend fun isFirstOpen() = authRepo.isFirstOpenFlow().first()

    init {
        viewModelScope.launch {
            if (isFirstOpen()) {
                analytics.logInstallEvent()
            }
            if (isLoggedIn()) {
                authRepo.openedAt()
            }
        }
    }

}