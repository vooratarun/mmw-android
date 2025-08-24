package com.makemywin.app.utils

import com.makemywin.app.models.BaseResponse

@Suppress("MemberVisibilityCanBePrivate")
class BaseResponseException(
    val baseResponse: BaseResponse<out Any?>,
) : DisplayException(baseResponse.message, Exception("Failed server response: $baseResponse"))

open class DisplayException(
    message: String,
    cause: Throwable = Exception(),
) : Exception(message, cause)

fun Exception.withDefaultMessage(message: String): DisplayException {
    if (this is DisplayException) {
        return this
    }
    return DisplayException(message = message, cause = this)
}
