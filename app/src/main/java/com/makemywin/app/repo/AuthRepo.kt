package com.makemywin.app.repo

import android.annotation.SuppressLint
import android.content.Context
import android.provider.Settings
import com.makemywin.app.data.network.api_services.AuthApiService
import com.makemywin.app.data.preferences.DataStoreRep
import com.makemywin.app.models.LoginRequest
import com.makemywin.app.models.LoginResponse
import com.makemywin.app.models.UpdateUserFCMTokenRequest
import com.makemywin.app.models.VerifyOtpRequest
import com.makemywin.app.models.VerifyOtpResponse
import com.makemywin.app.models.VerifyReferralKeyRequest
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AuthRepo @Inject constructor(
    private val dataStoreRep: DataStoreRep,
    private val networkService: AuthApiService,
    @ApplicationContext private val context: Context
) {

    fun isLoggedInFlow(): Flow<Boolean> = dataStoreRep.isLoggedInFlow()

    suspend fun setIsLoggedIn(isLoggedIn: Boolean) {
        dataStoreRep.setIsLoggedIn(isLoggedIn)
    }

    fun isFirstOpenFlow(): Flow<Boolean> = dataStoreRep.isFirstOpenFlow()

    suspend fun setIsFirstOpen(isFirstOpen: Boolean) {
        dataStoreRep.setIsFirstOpen(isFirstOpen)
    }

    suspend fun getAllReferrals() = networkService.getAllReferrals()

    fun isBasicInfoSavedFlow(): Flow<Boolean> = dataStoreRep.getIsBasicInfoSaved()

    suspend fun setIsBasicInfoSaved(isBasicInfoSaved: Boolean) {
        dataStoreRep.setIsBasicInfoSaved(isBasicInfoSaved)
    }

    suspend fun setToken(token: String) {
        dataStoreRep.setToken(token)
    }

    fun getToken(): Flow<String> {
        return dataStoreRep.getTokenFlow()
    }

    @SuppressLint("HardwareIds")
    suspend fun getDeviceId(): String = withContext(Dispatchers.IO) {
        Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
    }

    suspend fun login(loginRequest: LoginRequest): LoginResponse {
        return networkService.login(loginRequest)
    }

    suspend fun openedAt() {
        networkService.openedAt()
    }

    suspend fun verifyOTP(verifyOtpRequest: VerifyOtpRequest): VerifyOtpResponse {
        return networkService.verifyOTP(verifyOtpRequest)
    }

    suspend fun updateUserFcmToken(updateUserFCMTokenRequest: UpdateUserFCMTokenRequest) {
        networkService.updateFCMToken(updateUserFCMTokenRequest)
    }

    suspend fun verifyReferralKey(verifyReferralKeyRequest: VerifyReferralKeyRequest): Boolean {
        return networkService.verifyReferralKey(verifyReferralKeyRequest)
    }

    suspend fun clearData() {
        dataStoreRep.onLogout()
    }

}