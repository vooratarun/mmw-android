package com.makemywin.app.ui.login.enter_number

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.analytics.models.EventName.GET_OTP
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.models.LoginRequest
import com.makemywin.app.repo.AuthRepo
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.utils.safeTry
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EnterNumberViewModel @Inject constructor(
    private val authRepo: AuthRepo,
    private val baseUrlRepo: BaseUrlRepo,
    private val analytics: AppAnalytics,
) : ViewModel() {

    private val _mobileNumberFlow = MutableStateFlow("")
    val mobileNumberFlow = _mobileNumberFlow.asStateFlow()

    fun updateMobileNumber(number: String) {
        _mobileNumberFlow.value = number.take(10)
    }

    fun selectProd() {
        viewModelScope.launch {
            baseUrlRepo.setProdAsActive()
        }
    }

    fun selectStaging() {
        viewModelScope.launch {
            baseUrlRepo.setStagingAsActive()
        }
    }

    suspend fun fetchOtpId(): String {
        analytics.sendEventForAnalytics(USER_CLICK, GET_OTP)
        return safeTry(default = "") {
            authRepo.login(LoginRequest(mobileNumberFlow.value)).id.apply {
                analytics.setUserInAnalytics(userId = this, mobileNumber = mobileNumberFlow.value)
            }
        }
    }

}