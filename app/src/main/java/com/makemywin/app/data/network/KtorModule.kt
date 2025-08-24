package com.makemywin.app.data.network

import android.annotation.SuppressLint
import android.content.Context
import android.provider.Settings
import com.chuckerteam.chucker.api.ChuckerCollector
import com.chuckerteam.chucker.api.ChuckerInterceptor.Builder
import com.chuckerteam.chucker.api.RetentionManager
import com.makemywin.app.BuildConfig
import com.makemywin.app.data.network.auth.appAuth
import com.makemywin.app.data.preferences.DataStoreRep
import com.makemywin.app.models.DefaultResponse
import com.makemywin.app.utils.DisplayException
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.ContentNegotiation
import io.ktor.client.plugins.HttpResponseValidator
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.ResponseException
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.cache.HttpCache
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.observer.ResponseObserver
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.first
import kotlinx.serialization.json.Json

@Module
@InstallIn(SingletonComponent::class)
class KtorModule {

    @SuppressLint("HardwareIds")
    @Provides
    fun providesClient(
        @ApplicationContext context: Context,
        dataStoreRep: DataStoreRep,
    ): HttpClient {
        return HttpClient(OkHttp) {
            Logging()
            engine {
                addInterceptor(Builder(context = context)
                    .collector(
                        ChuckerCollector(
                            context = context,
                            showNotification = true,
                            retentionPeriod = RetentionManager.Period.ONE_DAY
                        )
                    )
                    .build())
            }
            install(Auth) {
                appAuth(
                    getToken = {
                        dataStoreRep.getTokenFlow().first()
                    }
                )
            }
            install(ContentNegotiation) {
                json(
                    json = Json {
                        encodeDefaults = true
                        isLenient = true
                        allowSpecialFloatingPointValues = true
                        allowStructuredMapKeys = true
                        prettyPrint = false
                        useArrayPolymorphism = false
                        ignoreUnknownKeys = true
                    },
                    contentType = ContentType.Any,
                )
            }
            HttpResponseValidator {
                handleResponseException { exception ->
                    if (exception is ResponseException) {
                        val response = exception.response.body<DefaultResponse>()
                        throw DisplayException(response.message.ifBlank { response.error })
                    }
                }
            }
            install(HttpCache)
            defaultRequest {
                this.headers.append(HttpHeaders.ContentType, ContentType.Application.Json.toString())
                this.headers.append("platform","android")
                this.headers.append("version",BuildConfig.VERSION_CODE.toString())
                this.headers.append("deviceId", Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID))
            }
            install(HttpTimeout){
                socketTimeoutMillis = HttpTimeout.INFINITE_TIMEOUT_MS
                connectTimeoutMillis = HttpTimeout.INFINITE_TIMEOUT_MS
                requestTimeoutMillis = HttpTimeout.INFINITE_TIMEOUT_MS
            }
            install(ResponseObserver) {
                onResponse {
                    if (it.status == HttpStatusCode.Unauthorized) {
                        dataStoreRep.onLogout()
                    }
                }
                filter {
                    it.response.status == HttpStatusCode.Unauthorized
                }
            }

        }
    }

}
