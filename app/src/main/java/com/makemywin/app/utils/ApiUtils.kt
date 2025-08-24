package com.makemywin.app.utils

import com.makemywin.app.models.BaseResponse
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpStatusCode
import io.ktor.http.isSuccess

fun <T: Any?> BaseResponse<T>.unWrap(status: HttpStatusCode): T {
    val baseResponse = this
    if (status.isSuccess()) {
        return baseResponse.data
    } else {
        throw BaseResponseException(baseResponse)
    }
}

suspend inline fun <reified T : Any?, reified R : BaseResponse<T>> apiCall(crossinline request: suspend () -> HttpResponse): T {
    try {
        val response = request()
        return response.body<R>().unWrap(response.status)
    } catch (e: Exception) {
        throw e.withDefaultMessage(e.message.toString())
    }
}
