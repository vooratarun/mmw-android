package com.makemywin.app.analytics

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.makemywin.app.analytics.di.AppAnalyticsEntryPoint
import dagger.hilt.android.EntryPointAccessors

object AnalyticsHelper {

    @Composable
    fun getAppAnalytics(): AppAnalytics {
        val context = LocalContext.current
        return remember {
            EntryPointAccessors.fromApplication(context, AppAnalyticsEntryPoint::class.java).appAnalytics()
        }
    }

}