package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class BaseResponse<T : Any?>(
    val data: T,
    val message: String,
    val status: Int
)

@Keep
@Serializable
data class DefaultResponse(
    val error: String = "",
    val message: String = "",
    val status: Int
)
