package com.makemywin.app.app

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import androidx.work.WorkManager
import coil.Coil
import coil.ImageLoader
import coil.decode.SvgDecoder
import com.google.firebase.FirebaseApp
import com.makemywin.app.BuildConfig
import com.makemywin.app.R
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.utils.applicationScope
import com.moengage.core.MoEngage
import com.moengage.core.config.FcmConfig
import com.moengage.core.config.NotificationConfig
import com.moengage.core.enableAdIdTracking
import com.singular.sdk.Singular
import com.uxcam.UXCam
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.launch
import timber.log.Timber
import timber.log.Timber.DebugTree
import javax.inject.Inject

@HiltAndroidApp
class MakeMyWinApp : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory
    @Inject
    lateinit var baseUrlRepo: BaseUrlRepo

    override fun onCreate() {
        super.onCreate()
        instance = this
        setUpCoil()
        if (BuildConfig.DEBUG) {
            Timber.plant(DebugTree())
        }
        applicationScope.launch {
            if (BuildConfig.DEBUG) {
                if (baseUrlRepo.getAuthBaseUrl().isNullOrEmpty()) {
                    baseUrlRepo.setStagingAsActive()
                }
            } else {
                baseUrlRepo.setProdAsActive()
            }
        }

        FirebaseApp.initializeApp(applicationContext)

        // Initializing MoEngage sdk
        val moEngage = MoEngage.Builder(this, "8X8F4MAIEWBMA6LXK9XMG9Y5")
            .configureNotificationMetaData(NotificationConfig(R.drawable.ic_notification_icon, R.mipmap.ic_app_launcher))
            .configureFcm(FcmConfig(false))
            .build()
        MoEngage.initialiseDefaultInstance(moEngage)
        enableAdIdTracking(this)

        UXCam.startWithKey(if (BuildConfig.DEBUG) "l6gb310i11bakf3" else "31ne56nm5aaju3b")
        UXCam.setAutomaticScreenNameTagging(true)
        // provide custom configuration
        val myConfig = Configuration.Builder()
            .setMinimumLoggingLevel(android.util.Log.INFO)
            .build()

        // initialize WorkManager
        WorkManager.initialize(this, myConfig)

        //initialize Singular
        Singular.init(applicationContext,"makemywin_ca164c01","ce3e039099f9c8527a207f59021fc2d0")
    }

    private fun setUpCoil() {
        Coil.setImageLoader(
            ImageLoader.Builder(this)
                .components {
                    add(SvgDecoder.Factory())
                }
                .build()
        )

    }

    companion object {
        lateinit var instance: Application
    }

    override fun getWorkManagerConfiguration() = Configuration.Builder().setWorkerFactory(workerFactory).build()

}