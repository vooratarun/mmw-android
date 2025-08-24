package com.makemywin.app.repo

import com.makemywin.app.data.network.api_services.AuthApiService
import com.makemywin.app.models.UpdateProfileRequest
import com.makemywin.app.models.UserInfo
import javax.inject.Inject

class ProfileRepo @Inject constructor(
    private val networkService: AuthApiService,
) {

    suspend fun fetchProfile() = networkService.fetchProfile()

    suspend fun updateUserProfile(user: UserInfo) {
        networkService.updateUserProfile(
            UpdateProfileRequest(
                name = user.name,
                email = user.email,
                dob = user.getUserDob(),
                address = user.address,
                gender = "male",
                stateId = ""
            )
        )
    }

}