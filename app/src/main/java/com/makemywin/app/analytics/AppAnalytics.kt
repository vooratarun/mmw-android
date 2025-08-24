package com.makemywin.app.analytics

import android.content.Context
import android.os.Bundle
import com.amplitude.api.AmplitudeClient
import com.amplitude.api.Identify
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.logEvent
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.makemywin.app.analytics.models.EventName
import com.makemywin.app.analytics.models.EventName.SIGN_UP
import com.makemywin.app.analytics.models.EventParameters.EVENT_NAME
import com.makemywin.app.analytics.models.EventParameters.SCREEN_CLASS
import com.makemywin.app.analytics.models.EventParameters.SCREEN_NAME
import com.makemywin.app.analytics.models.EventParameters.USER_ID
import com.makemywin.app.analytics.models.EventParameters.USER_MOBILE_NUMBER
import com.makemywin.app.analytics.models.EventParameters.USER_NAME
import com.makemywin.app.analytics.models.EventType
import com.makemywin.app.analytics.models.EventType.SCREEN_VISIT
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.moengage.core.Properties
import com.moengage.core.analytics.MoEAnalyticsHelper
import com.moengage.core.model.AppStatus
import com.moengage.firebase.MoEFireBaseHelper
import com.singular.sdk.Singular
import com.uxcam.UXCam
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.json.JSONException
import org.json.JSONObject
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppAnalytics @Inject constructor(
    private val firebaseAnalytics: FirebaseAnalytics,
    private val firebaseCrashlytics: FirebaseCrashlytics,
    private val amplitudeClient: AmplitudeClient,
    @ApplicationContext private val context: Context,
) {

    private val analyticsScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun setUserLoginEvent(mobileNumber: String) {
        analyticsScope.launch {
            val bundle = Bundle().apply {
                this.putString(FirebaseAnalytics.Param.ITEM_NAME, mobileNumber)
            }
            firebaseAnalytics.logEvent(FirebaseAnalytics.Event.LOGIN, bundle)
        }
    }

    fun setUserSignUpEvent(name: String?, stateSelected: String?) {
        analyticsScope.launch {

            val bundle = Bundle().apply {
                putString(FirebaseAnalytics.UserProperty.SIGN_UP_METHOD, "mobile")
                name?.let {
                    putString(FirebaseAnalytics.Param.ITEM_NAME, it)
                }
                stateSelected?.let {
                    putString(FirebaseAnalytics.Param.ITEM_NAME, stateSelected)
                }
            }
            sendEventForAnalytics(USER_CLICK, SIGN_UP)
            firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SIGN_UP, bundle)
        }
    }

    fun sendScreenVisitedEvent(
        screenName: String,
        screenClass: String,
        parameters: Map<String, Any>,
    ) {
        analyticsScope.launch {
            val bundle = Bundle().apply {
                this.putString(FirebaseAnalytics.Param.SCREEN_NAME, screenName)
                this.putString(FirebaseAnalytics.Param.SCREEN_CLASS, screenClass)
                parameters.forEach {
                    this.putString(it.key, it.value.toString())
                }
            }
            firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle)
            sendScreenVisitEvent(
                screenName = screenName,
                screenClass = screenClass,
                parameters = parameters
            )
        }
    }

    fun setUserInAnalytics(userId: String? = null, mobileNumber: String? = null, userName: String? = null) {
        val identify = Identify()
        mobileNumber?.let {
            UXCam.setUserIdentity(it)
            Singular.setCustomUserId(it)
            MoEAnalyticsHelper.setMobileNumber(context, it)
            identify[USER_MOBILE_NUMBER.name] = it
        }
        userId?.let {
            UXCam.setUserIdentity(it)
            Singular.setCustomUserId(it)
            MoEAnalyticsHelper.setUniqueId(context = context, uniqueId = it)
            identify[USER_ID.name] = it
        }
        userName?.let {
            UXCam.setUserProperty(USER_ID.name, it)
            MoEAnalyticsHelper.setUserName(context, it)
            identify[USER_NAME.name] = it

        }
        amplitudeClient.identify(identify)
    }

    private fun sendScreenVisitEvent(
        screenName: String,
        screenClass: String,
        parameters: Map<String, Any> = mapOf(),
    ) {
        com.makemywin.app.utils.log("current screen :\t$screenName, args: $parameters")
        analyticsScope.launch {
            val properties = Properties()
            val eventProperties = JSONObject().apply {
                try {
                    this.put(SCREEN_NAME.name, screenName)
                    this.put(SCREEN_CLASS.name, screenClass)
                    parameters.forEach {
                        this.put(it.key, it.value)
                        properties.addAttribute(it.key, it.value)
                    }
                } catch (e: JSONException) {
                    System.err.println("Invalid JSON")
                    e.printStackTrace()
                }
            }
            UXCam.logEvent(SCREEN_VISIT.name,eventProperties)
            Singular.event(SCREEN_VISIT.name,eventProperties)
            amplitudeClient.logEvent(SCREEN_VISIT.name, eventProperties)
            MoEAnalyticsHelper.trackEvent(context, SCREEN_VISIT.name, properties)
        }
    }

    fun sendEventForAnalytics(
        eventType: EventType,
        eventName: EventName,
        parameters: Map<String, Any> = mapOf(),
    ) {
        analyticsScope.launch {
            val properties = Properties()
            val eventProperties = JSONObject().apply {
                try {
                    this.put(EVENT_NAME.name, eventName)
                    parameters.forEach {
                        this.put(it.key, it.value)
                        properties.addAttribute(it.key, it.value)
                    }
                } catch (e: JSONException) {
                    System.err.println("Invalid JSON")
                    e.printStackTrace()
                }
            }
            UXCam.logEvent(eventType.name,eventProperties)
            Singular.event(eventType.name,eventProperties)
            amplitudeClient.logEvent(eventType.name, eventProperties)
            MoEAnalyticsHelper.trackEvent(context, eventName.name, properties)
            firebaseAnalytics.logEvent(eventType.name) {
                parameters.forEach { (key, value) ->
                    this.param(key, value.toString())
                }
            }

        }
    }

    fun log(message: String) {
        firebaseCrashlytics.log(message)
    }

    fun log(exception: Exception) {
        firebaseCrashlytics.recordException(exception)
    }

    fun logInstallEvent() {
        MoEAnalyticsHelper.setAppStatus(context, AppStatus.INSTALL)
    }

    fun logUpdateEvent() {
        MoEAnalyticsHelper.setAppStatus(context, AppStatus.UPDATE)
    }

    fun setNotificationToken(token: String) {
        MoEFireBaseHelper.getInstance().passPushToken(context, token)
    }

}