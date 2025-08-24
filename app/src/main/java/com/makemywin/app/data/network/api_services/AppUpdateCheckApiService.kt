package com.makemywin.app.data.network.api_services

import com.makemywin.app.models.AppUpdateResponse
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.utils.apiCall
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import javax.inject.Inject

class AppUpdateCheckApiService @Inject constructor(
    private val httpClient: HttpClient,
    private val baseUrlRepo: BaseUrlRepo
) {

    suspend fun checkAppUpdate(existingVersionNumber: Int): AppUpdateResponse = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getMatchBaseUrl()}/ms/v1/android/$existingVersionNumber/check",
        )
    }
}