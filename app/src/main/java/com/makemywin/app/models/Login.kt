package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class LoginRequest(
    @SerialName("mobile_no")
    val mobileNumber: String,
)

@Keep
@Serializable
data class LoginResponse(
    @SerialName("id")
    val id: String,
)

@Keep
@Serializable
data class VerifyOtpRequest(
    @SerialName("id")
    val id: String,
    @SerialName("otp")
    val otp: String,
)

@Keep
@Serializable
data class VerifyReferralKeyRequest(
    @SerialName("referralKey")
    val referralKey: String
)

enum class REFERRAL_CODE_STATUS {
    VERIFIED,
    NOT_VERIFIED,
    DEFAULT
}

@Keep
@Serializable
data class VerifyOtpResponse(
    @SerialName("id")
    val id: String="",
    @SerialName("authToken")
    val authToken: String="",
    @SerialName("show_onboarding")
    val showOnBoarding: Boolean=true,
)

@Keep
@Serializable
data class UpdateUserFCMTokenRequest(
    @SerialName("token")
    val token: String,
    @SerialName("deviceId")
    val deviceId: String,
)