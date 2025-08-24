package com.makemywin.app.repo

import android.content.Context
import com.makemywin.app.data.network.api_services.PaymentApiService
import com.makemywin.app.models.CreateCFOrderIdRequest
import com.makemywin.app.models.CreateOrderIdRequest
import com.makemywin.app.models.DepositOrderId
import com.makemywin.app.models.PaymentsResponse
import com.makemywin.app.models.TransactionId
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class PaymentsRepo @Inject constructor(
    @ApplicationContext private val context: Context,
    private val paymentApiService: PaymentApiService,
) {

    suspend fun generateDepositOrder(orderIdRequest: CreateOrderIdRequest) =
        paymentApiService.generateDepositOrder(orderIdRequest = orderIdRequest)

    suspend fun getCFToken(cfOrderIdRequest: CreateCFOrderIdRequest) =
        paymentApiService.getCFToken(createCFOrderIdRequest = cfOrderIdRequest)

    suspend fun verifyCFDeposit(paymentsResponse: PaymentsResponse) = paymentApiService.verifyCFDeposit(paymentsResponse)

    suspend fun verifyDepositOrder(
        depositOrderId: DepositOrderId,
    ) = paymentApiService.verifyDepositOrder(depositOrderId = depositOrderId)

    suspend fun fetchCashbackItems() = paymentApiService.fetchCashbackItems()

    suspend fun fetchAllTransaction(lastTxn: Int?) = paymentApiService.fetchAllTransaction(lastTxn)

    suspend fun fetchSuccessTransaction(lastTxn: Int?) = paymentApiService.fetchSuccessTransaction(lastTxn)
    
    suspend fun fetchFailTransaction(lastTxn: Int?) = paymentApiService.fetchFailTransaction(lastTxn)
    
    suspend fun fetchDepositTransaction(lastTxn: Int?) = paymentApiService.fetchDepositTransaction(lastTxn)
    
    suspend fun fetchWithdrawTransaction(lastTxn: Int?) = paymentApiService.fetchWithdrawTransaction(lastTxn)
    
    suspend fun depositOrderCancel(transactionId: TransactionId) = paymentApiService.depositOrderCancel(transactionId)
}