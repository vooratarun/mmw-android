package com.makemywin.app.data.network.api_services

import com.makemywin.app.data.network.post
import com.makemywin.app.models.*
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.utils.apiCall
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import kotlinx.serialization.json.JsonObject
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthApiService @Inject constructor(
    private val httpClient: HttpClient,
    private val baseUrlRepo: BaseUrlRepo
) {
    suspend fun login(loginRequest: LoginRequest): LoginResponse = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/auth/login",
            body = loginRequest
        )
    }

    suspend fun openedAt(): EmptyBody? = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/auth/opened-at",
            body = JsonObject(mapOf())
        )
    }

    suspend fun verifyOTP(verifyOtpRequest: VerifyOtpRequest): VerifyOtpResponse = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/auth/login/verify",
            body = verifyOtpRequest
        )

    }

    suspend fun updateFCMToken(updateUserFCMTokenRequest: UpdateUserFCMTokenRequest): EmptyBody? = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/profile/notificationToken",
            body = updateUserFCMTokenRequest
        )

    }

    suspend fun verifyReferralKey(verifyReferralKeyRequest: VerifyReferralKeyRequest): Boolean = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/referral/verifyReferralKey",
            body = verifyReferralKeyRequest
        )

    }

    suspend fun logout(): Unit = apiCall {
        httpClient.get(
            urlString = "/auth/v1/profile/logout",
        )
    }

    suspend fun fetchProfile(): UserInfo = apiCall {
        httpClient.get(urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/profile/user")
    }

    suspend fun fetchOnBoardingInfo(): OnBoardingInfoResponse = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/auth/onboarding-data",
        )
    }

    suspend fun updateOnBoardingInfo(updateOnBoardingRequest: UpdateOnBoardingRequest): Unit = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/auth/update-onboarding",
            body = updateOnBoardingRequest
        )
    }

    suspend fun updateUserProfile(updateProfileRequest: UpdateProfileRequest): EmptyBody? = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/profile",
            body = updateProfileRequest
        )
    }

    suspend fun resendOtp(loginRequest: LoginRequest): LoginResponse = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/auth/resend-otp",
            body = loginRequest
        )
    }

    suspend fun getAllReferrals(): Referral = apiCall {
        httpClient.get(urlString = "${baseUrlRepo.getAuthBaseUrl()}/auth/v1/referral/getReferralDetails")
    }

}