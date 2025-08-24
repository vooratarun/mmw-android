package com.makemywin.app.repo

import com.makemywin.app.data.network.api_services.WalletApiService
import javax.inject.Inject

class WalletRepo @Inject constructor(
    private val apiService: WalletApiService,
) {

    suspend fun fetchWalletInfo() = apiService.fetchWalletInfo()
    suspend fun fetchWithdrawInfo() = apiService.fetchWithdrawInfo()
    suspend fun verifyUPI(vpa: String) = apiService.verifyUPI(vpa)
    suspend fun createOrder(amount: String) = apiService.createOrder(amount)
    suspend fun createWithdrawOrderChecks(amount: String) = apiService.createWithdrawOrderChecks(amount)

}