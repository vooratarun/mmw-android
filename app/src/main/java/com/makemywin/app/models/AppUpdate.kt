package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class AppUpdateResponse(

    @SerialName("app_link")
    val appLink: String,

    @SerialName("latest_version")
    val latestVersion: Int = 1,

    @SerialName("mandatory_update")
    val mandatoryUpdate: Boolean = true,

    @SerialName("installed_version")
    val installedVersion: Int = 1,

    @SerialName("app_name")
    val apkName: String = "",

    )