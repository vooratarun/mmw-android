package com.makemywin.app.repo

import com.makemywin.app.data.network.api_services.AppUpdateCheckApiService
import com.makemywin.app.models.AppUpdateResponse
import javax.inject.Inject

class AppUpdateCheckRepo @Inject constructor(
    private val appUpdateCheckApiService: AppUpdateCheckApiService,
) {

    suspend fun checkAppUpdate(existingVersionNumber: Int): AppUpdateResponse {
        return appUpdateCheckApiService.checkAppUpdate(existingVersionNumber = existingVersionNumber)
    }
}