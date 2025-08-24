package com.makemywin.app.data.network.auth

import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.AuthProvider
import io.ktor.client.plugins.auth.providers.BearerAuthProvider
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.headers
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpHeaders
import io.ktor.http.auth.HttpAuthHeader
import timber.log.Timber

/**
 * Adds [BearerAuthProvider] to the client's [Auth] providers.
 */
fun Auth.appAuth(getToken: suspend () -> String) {
    providers.add(AppAuthProvider(getToken))
}

/**
 * Client bearer [AuthProvider].
 */
class AppAuthProvider(
    private val getToken: suspend () -> String,
) : AuthProvider {

    override val sendWithoutRequest: Boolean
        get() = error("Deprecated")

    override fun sendWithoutRequest(request: HttpRequestBuilder): Boolean = true

    /**
     * Check if current provider is applicable to the request.
     */
    override fun isApplicable(auth: HttpAuthHeader): Boolean {
        return true
    }

    /**
     * Add authentication method headers and creds.
     */
    override suspend fun addRequestHeaders(request: HttpRequestBuilder) {
        val token = getToken().ifBlank {
            return
        }

        request.headers {
            Timber.d("AuthToken: $token")
            val tokenValue = "Bearer $token"
            if (contains(HttpHeaders.Authorization)) {
                remove(HttpHeaders.Authorization)
            }
            append(HttpHeaders.Authorization, tokenValue)
        }
    }

    override suspend fun refreshToken(response: HttpResponse): Boolean {
        return false
    }

}
