package com.makemywin.app.ui.referral

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.repo.AuthRepo
import com.makemywin.app.ui.referral.ReferralScreenTab.Refer
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ReferralViewModel  @Inject constructor(
    private val authRepo: AuthRepo,
) : ViewModel() {
    private val _selectedTabFlow = MutableStateFlow(Refer)
    val selectedTabFlow = _selectedTabFlow.asStateFlow()

    private val allReferralTask = Task { authRepo.getAllReferrals() }
    val allReferralTaskFlow = allReferralTask.taskStateFlow
        .stateIn(viewModelScope)

    fun onTabSelected(selectedTab: ReferralScreenTab) {
        _selectedTabFlow.value = selectedTab
    }
    fun refresh()  = allReferralTask.refresh()

    val isRefreshingFlow = allReferralTask.isRunningFlow.stateIn(viewModelScope)
}