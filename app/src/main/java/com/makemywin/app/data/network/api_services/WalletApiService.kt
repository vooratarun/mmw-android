package com.makemywin.app.data.network.api_services

import com.makemywin.app.data.network.post
import com.makemywin.app.models.CheckWithdrawOrder
import com.makemywin.app.models.CreateWithdrawOrder
import com.makemywin.app.models.VerifyUPIRequest
import com.makemywin.app.models.VerifyUPIResponse
import com.makemywin.app.models.WalletDetailsResponse
import com.makemywin.app.models.WithdrawOrderCreation
import com.makemywin.app.models.WithdrawResponse
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.utils.apiCall
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import javax.inject.Inject

class WalletApiService @Inject constructor(
    private val httpClient: HttpClient,
    private val baseUrlRepo: BaseUrlRepo
) {

    suspend fun fetchWalletInfo(): WalletDetailsResponse = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/balance/"
        )
    }

    suspend fun fetchWithdrawInfo(): WithdrawResponse = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/withdraw-info"
        )
    }

    suspend fun verifyUPI(vpa: String): VerifyUPIResponse = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/verify-upi",
            body = VerifyUPIRequest(vpa)
        )
    }
    suspend fun createWithdrawOrderChecks(amount: String) : CheckWithdrawOrder = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/create-withdraw-order-checks",
            body = CreateWithdrawOrder(amount)
        )
    }
    suspend fun createOrder(amount: String): WithdrawOrderCreation = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/create-withdraw-order",
            body = CreateWithdrawOrder(amount)
        )
    }
}