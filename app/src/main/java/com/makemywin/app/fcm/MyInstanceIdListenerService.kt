package com.makemywin.app.fcm

import com.google.firebase.messaging.FirebaseMessagingService
import com.makemywin.app.models.UpdateUserFCMTokenRequest
import com.makemywin.app.repo.AuthRepo
import com.makemywin.app.utils.applicationScope
import com.makemywin.app.utils.safeTry
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class FcmTokenUpdateListenerService : FirebaseMessagingService() {

    @Inject
    lateinit var authRepo: AuthRepo

    override fun onNewToken(token: String) {
        applicationScope.launch {
            safeTry {
                if (authRepo.isLoggedInFlow().first()) {
                    authRepo.updateUserFcmToken(
                        UpdateUserFCMTokenRequest(
                            token = token,
                            deviceId = authRepo.getDeviceId()
                        )
                    )
                }
            }
        }
    }
}