package com.makemywin.app.ui.login.verify_otp

import android.os.CountDownTimer
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.google.firebase.messaging.FirebaseMessaging
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.analytics.models.EventName.RESEND_OTP
import com.makemywin.app.analytics.models.EventName.VERIFY_OTP
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.models.LoginRequest
import com.makemywin.app.models.UpdateUserFCMTokenRequest
import com.makemywin.app.models.VerifyOtpRequest
import com.makemywin.app.models.VerifyOtpResponse
import com.makemywin.app.repo.AuthRepo
import com.makemywin.app.repo.OnBoardingRepo
import com.makemywin.app.ui.destinations.VerifyOtpScreenDestination
import com.makemywin.app.utils.applicationScope
import com.makemywin.app.utils.safeTry
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VerifyOtpViewModel @Inject constructor(
    private val onBoardingRepo: OnBoardingRepo,
    private val authRepo: AuthRepo,
    private val savedStateHandle: SavedStateHandle,
    val analytics: AppAnalytics,
) : ViewModel() {

    private val _otpFlow = MutableStateFlow("")
    val otpFlow = _otpFlow.asStateFlow()

    private val _countdownTimer = MutableStateFlow(30)
    val countdownTimer = _countdownTimer.asStateFlow()

    private var timer:  CountDownTimer? = null

    init {
        resetTimer()
    }

    private fun resetTimer(){
        timer?.cancel()
        timer = object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                _countdownTimer.value = (millisUntilFinished / 1000).toInt()
            }
            override fun onFinish() {
            }
        }.start()
    }

    fun updateOtp(otp: String) {
        _otpFlow.value = otp.take(4)
    }

    suspend fun onVerifyOtpClicked() {
        analytics.sendEventForAnalytics(eventType = USER_CLICK, eventName = VERIFY_OTP)
        val response = verifyOTP()
        onOtpVerified(response)
    }

    private suspend fun verifyOTP(): VerifyOtpResponse {
        val args = VerifyOtpScreenDestination.argsFrom(savedStateHandle)
        return authRepo.verifyOTP(VerifyOtpRequest(
            id = args.otpId,
            otp = otpFlow.value
        ))
    }

    private suspend fun onOtpVerified(response: VerifyOtpResponse) {
        authRepo.setToken(response.authToken)
        authRepo.setIsLoggedIn(true)
        authRepo.setIsBasicInfoSaved(!response.showOnBoarding)
        authRepo.openedAt()
        postFcmTokenAndDeviceId()
    }

    private fun postFcmTokenAndDeviceId() {
        FirebaseMessaging.getInstance().token.addOnSuccessListener { fcmToken ->
            applicationScope.launch(Dispatchers.IO) {
                safeTry(catch = {
                    // empty function to avoid toast
                }) {
                    analytics.setNotificationToken(fcmToken)
                    authRepo.updateUserFcmToken(
                        UpdateUserFCMTokenRequest(
                            token = fcmToken,
                            deviceId = authRepo.getDeviceId()
                        )
                    )
                }
            }
        }

    }

    suspend fun isBasicInfoSaved(): Boolean {
        return authRepo.isBasicInfoSavedFlow().first()
    }

    suspend fun resendOTP(mobileNumber: String) {
        resetTimer()
        onBoardingRepo.resendOtp(LoginRequest(mobileNumber = mobileNumber))
        authRepo.setIsBasicInfoSaved(true)
        analytics.sendEventForAnalytics(eventType = USER_CLICK, eventName = RESEND_OTP)
    }

    override fun onCleared() {
        super.onCleared()
        timer?.cancel()
    }

}