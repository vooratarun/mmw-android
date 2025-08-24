package com.makemywin.app.repo

import com.makemywin.app.data.preferences.DataStoreRep
import javax.inject.Inject

class BaseUrlRepo @Inject constructor(
    private val dataStoreRep: DataStoreRep
    ){



    companion object {
        var AUTH_DEBUG      = "http://35.154.221.203:3030"
        var MATCH_DEBUG      = "http://3.111.140.16:8080"
        var PAYMENT_DEBUG      = "http://35.154.221.203:4000"

        var AUTH_PRODUCTION = "https://mmw-auth-prod-75xfeha6ha-el.a.run.app"
        var MATCH_PRODUCTION = "https://mmw-match-prod-75xfeha6ha-el.a.run.app"
        var PAYMENT_PRODUCTION = "https://mmw-payment-prod-75xfeha6ha-el.a.run.app"
    }


    suspend fun setStagingAsActive(){
        dataStoreRep.run {
            setAuthBaseUrl(AUTH_DEBUG)
            setMatchBaseUrl(MATCH_DEBUG)
            setPaymentBaseUrl(PAYMENT_DEBUG)
        }
    }

    suspend fun setProdAsActive(){
        dataStoreRep.run {
            setAuthBaseUrl(AUTH_PRODUCTION)
            setMatchBaseUrl(MATCH_PRODUCTION)
            setPaymentBaseUrl(PAYMENT_PRODUCTION)
        }
    }

    suspend fun getAuthBaseUrl() = dataStoreRep.getAuthBaseUrl()

    suspend fun getMatchBaseUrl() = dataStoreRep.getMatchBaseUrl()

    suspend fun getPaymentBaseUrl() = dataStoreRep.getPaymentBaseUrl()


}