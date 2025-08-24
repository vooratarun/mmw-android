package com.makemywin.app.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.makemywin.app.BuildConfig
import com.makemywin.app.repo.BaseUrlRepo
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Singleton
class DataStoreRep @Inject constructor(@ApplicationContext private val context: Context) {

    private val dataStore = context.dataStore

    suspend fun setIsLoggedIn(isLoggedIn: Boolean) {
        dataStore.edit {
            it[isLoggedInKey] = isLoggedIn
        }
    }



    fun isLoggedInFlow(): Flow<Boolean> {
        return dataStore.data.map {
            it[isLoggedInKey] ?: false
        }
    }

    fun isFirstOpenFlow(): Flow<Boolean> {
        return dataStore.data.map {
            it[isFirstOpenKey] ?: false
        }
    }

    suspend fun setIsFirstOpen(isFirstOpen: Boolean) {
        dataStore.edit {
            it[isFirstOpenKey] = isFirstOpen
        }
    }

    suspend fun setIsOnBoardingCompleted(isOnBoardingCompleted: Boolean) {
        dataStore.edit {
            it[isOnBoardingCompletedKey] = isOnBoardingCompleted
        }
    }

    fun isOnBoardingCompletedFlow(): Flow<Boolean> {
        return dataStore.data.map {
            it[isOnBoardingCompletedKey] ?: false
        }
    }

    suspend fun setIsBasicInfoSaved(isBasicInfoSaved: Boolean) {
        dataStore.edit {
            it[isBasicInfoSavedKey] = isBasicInfoSaved
        }
    }

    fun getIsBasicInfoSaved(): Flow<Boolean> {
        return dataStore.data.map {
            it[isBasicInfoSavedKey] ?: false
        }
    }

    suspend fun setToken(token: String) {
        dataStore.edit {
            it[tokenKey] = token
        }
    }

    suspend fun setAuthBaseUrl(authBaseUrl: String){
        dataStore.edit {
            it[authBaseUrlKey] = authBaseUrl
        }
    }

    suspend fun getAuthBaseUrl(): String? {
        return dataStore.data.map {
            it[authBaseUrlKey] ?: ""
        }.firstOrNull()
    }

    suspend fun getMatchBaseUrl(): String? {
        return dataStore.data.map {
            it[matchBaseUrlKey] ?: ""
        }.firstOrNull()
    }

    suspend fun getPaymentBaseUrl(): String? {
        return dataStore.data.map {
            it[paymentBaseUrlKey] ?: ""
        }.firstOrNull()
    }

    suspend fun setMatchBaseUrl(matchBaseUrl: String){
        dataStore.edit {
            it[matchBaseUrlKey] = matchBaseUrl
        }
    }

    suspend fun setPaymentBaseUrl(paymentBaseUrl: String){
        dataStore.edit {
            it[paymentBaseUrlKey] = paymentBaseUrl
        }
    }

    fun getTokenFlow(): Flow<String> {
        return dataStore.data.map {
            it[tokenKey] ?: ""
        }
    }

    suspend fun getDeviceId(): String {
        val deviceId = dataStore.data.map {
            it[deviceIdKey] ?: ""
        }.firstOrNull()

        return if (deviceId.isNullOrBlank()) {
            UUID.randomUUID().toString().apply {
                dataStore.edit {
                    it[deviceIdKey] = this
                }
            }
        } else {
            deviceId
        }
    }

    suspend fun onLogout(){
        dataStore.edit {
            val isOnBoardingCompleted = it[isOnBoardingCompletedKey]
            val deviceId = it[deviceIdKey]
            val paymentBaseUrl = it[paymentBaseUrlKey]
            val authBaseUrl = it[authBaseUrlKey]
            val matchBaseUrl = it[matchBaseUrlKey]

            it.clear()

            it[isOnBoardingCompletedKey] = isOnBoardingCompleted ?: false
            it[deviceIdKey] = deviceId ?: UUID.randomUUID().toString()
            it[authBaseUrlKey] = authBaseUrl ?: if(BuildConfig.DEBUG) BaseUrlRepo.AUTH_DEBUG else BaseUrlRepo.AUTH_PRODUCTION
            it[paymentBaseUrlKey] = paymentBaseUrl ?: if(BuildConfig.DEBUG) BaseUrlRepo.PAYMENT_DEBUG else BaseUrlRepo.PAYMENT_PRODUCTION
            it[matchBaseUrlKey] = matchBaseUrl ?: if(BuildConfig.DEBUG) BaseUrlRepo.MATCH_DEBUG else BaseUrlRepo.MATCH_PRODUCTION
         }
    }

    private val isLoggedInKey = booleanPreferencesKey("isLoggedIn")
    private val isFirstOpenKey = booleanPreferencesKey("isFirstOpen")
    private val isOnBoardingCompletedKey = booleanPreferencesKey("isOnBoardingCompleted")
    private val isBasicInfoSavedKey = booleanPreferencesKey("isBasicInfoSaved")
    private val authBaseUrlKey = stringPreferencesKey("authBaseUrl")
    private val matchBaseUrlKey = stringPreferencesKey("matchBaseUrl")
    private val paymentBaseUrlKey = stringPreferencesKey("paymentBaseUrl")
    private val tokenKey = stringPreferencesKey("token")
    private val deviceIdKey = stringPreferencesKey("deviceId")

}