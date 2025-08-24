package com.makemywin.app.data.network.api_services

import com.makemywin.app.data.network.post
import com.makemywin.app.models.*
import com.makemywin.app.repo.BaseUrlRepo
import com.makemywin.app.utils.apiCall
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PaymentApiService @Inject constructor(
    private val httpClient: HttpClient,
    private val baseUrlRepo: BaseUrlRepo
) {

    suspend fun generateDepositOrder(
        orderIdRequest: CreateOrderIdRequest,
    ): DepositOrderInfo = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/create-deposit-order",
            body = orderIdRequest
        )
    }

    suspend fun getCFToken(
        createCFOrderIdRequest: CreateCFOrderIdRequest,
    ): CFDepositOrderInfo = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/create-deposit-order-cashfree",
            body = createCFOrderIdRequest
        )
    }

    suspend fun verifyCFDeposit(
        paymentsResponse: PaymentsResponse,
    ): EmptyBody = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/order-fulfil-callback-cashfree",
            body = paymentsResponse
        )
    }

    suspend fun verifyDepositOrder(
        depositOrderId: DepositOrderId,
    ): EmptyBody = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/order-fulfil-callback",
            body = depositOrderId
        )
    }

    suspend fun fetchCashbackItems(): List<CashbackItem> = apiCall {
        httpClient.get(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/cashback-list/",
        )
    }

    suspend fun joinContests(
        request: JoinContestRequest,
    ): EmptyBody = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/join-contest-v3",
            body = request,
        )
    }

    suspend fun newJoinContest(
        request: NewJoinContestRequest,
    ): EmptyBody = apiCall {
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/join-contest-v2",
            body = request,
        )
    }


    suspend fun fetchAllTransaction(lastTxn: Int?): TransactionsList = apiCall{
        httpClient.get(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/transactions?filter=all&last_txn_number=$lastTxn",
        )
    }
    suspend fun fetchSuccessTransaction(lastTxn: Int?): TransactionsList = apiCall{
        httpClient.get(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/transactions?filter=success&last_txn_number=$lastTxn",
        )
    }
    suspend fun fetchFailTransaction(lastTxn: Int?): TransactionsList = apiCall{
        httpClient.get(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/transactions?filter=fail&last_txn_number=$lastTxn",
        )
    }
    suspend fun fetchDepositTransaction(lastTxn: Int?): TransactionsList = apiCall{
        httpClient.get(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/transactions?filter=deposit&last_txn_number=$lastTxn",
        )
    }
    suspend fun fetchWithdrawTransaction(lastTxn: Int?): TransactionsList = apiCall{
        httpClient.get(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/transactions?filter=withdraw&last_txn_number=$lastTxn",
        )
    }
    suspend fun depositOrderCancel(request: TransactionId): EmptyBody = apiCall{
        httpClient.post(
            urlString = "${baseUrlRepo.getPaymentBaseUrl()}/ps/v1/deposit-order-cancel",
            body = request,
        )
    }

}