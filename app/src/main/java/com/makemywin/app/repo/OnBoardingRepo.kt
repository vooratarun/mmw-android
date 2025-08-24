package com.makemywin.app.repo

import com.makemywin.app.data.network.api_services.AuthApiService
import com.makemywin.app.data.preferences.DataStoreRep
import com.makemywin.app.models.LoginRequest
import com.makemywin.app.models.OnBoardingInfoResponse
import com.makemywin.app.models.UpdateOnBoardingRequest
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class OnBoardingRepo @Inject constructor(
    private val dataStoreRep: DataStoreRep,
    private val authApiService: AuthApiService,
) {

    fun isOnBoardingCompletedFlow(): Flow<Boolean> = dataStoreRep.isOnBoardingCompletedFlow()

    suspend fun setIsOnBoardingFlow(isOnBoardingCompleted: Boolean) {
        dataStoreRep.setIsOnBoardingCompleted(isOnBoardingCompleted)
    }

    suspend fun fetchOnBoardingInfo(): OnBoardingInfoResponse = authApiService.fetchOnBoardingInfo()

    suspend fun updateOnBoardingInfo(updateOnBoardingRequest: UpdateOnBoardingRequest) {
        authApiService.updateOnBoardingInfo(updateOnBoardingRequest = updateOnBoardingRequest)
    }

    suspend fun resendOtp(loginRequest: LoginRequest) = authApiService.resendOtp(loginRequest = loginRequest)

}