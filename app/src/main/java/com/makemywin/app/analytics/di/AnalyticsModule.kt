package com.makemywin.app.analytics.di

import android.content.Context
import com.amplitude.api.Amplitude
import com.amplitude.api.AmplitudeClient
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.makemywin.app.BuildConfig
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.app.MakeMyWinApp
import dagger.Module
import dagger.Provides
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@EntryPoint
@InstallIn(SingletonComponent::class)
interface AppAnalyticsEntryPoint {
    fun appAnalytics(): AppAnalytics
}

@InstallIn(SingletonComponent::class)
@Module
class AnalyticsModule {

    @Provides
    @Singleton
    fun provideFirebaseAnalytics(
        @ApplicationContext context: Context,
    ): FirebaseAnalytics {
        return FirebaseAnalytics.getInstance(context)
    }

    @Provides
    fun provideFirebaseCrashlytics(): FirebaseCrashlytics {
        return FirebaseCrashlytics.getInstance()
    }

    @Provides
    @Singleton
    fun provideAmplitudeAnalytics(
        @ApplicationContext context: Context,
    ): AmplitudeClient {
        return Amplitude.getInstance()
            .initialize(context, if(BuildConfig.DEBUG) "e3dd5d12889372bde9ad793736aabad9" else "ea21d86903820f6a6a1f8f8cbc3b1be5")
            .enableForegroundTracking(MakeMyWinApp.instance)
    }
}
