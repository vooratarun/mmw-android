package com.makemywin.app.repo

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.makemywin.app.models.Transaction

class AllTransactionSource(
    private val paymentsRepo: PaymentsRepo
) : PagingSource<Int, Transaction>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Transaction> {
        return try {
            val nextPage = params.key
            val transactionResponse = paymentsRepo.fetchAllTransaction(nextPage)
            LoadResult.Page(
                data = transactionResponse.transactionList,
                prevKey = null,
                nextKey = transactionResponse.lastTxnNumber
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Transaction>): Int? {
        return state.anchorPosition
    }
}

class DepositTransactionSource(
    private val paymentsRepo: PaymentsRepo
) : PagingSource<Int, Transaction>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Transaction> {
        return try {
            val nextPage = params.key
            val transactionResponse = paymentsRepo.fetchDepositTransaction(nextPage)
            LoadResult.Page(
                data = transactionResponse.transactionList,
                prevKey = null,
                nextKey = transactionResponse.lastTxnNumber
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Transaction>): Int? {
        return state.anchorPosition
    }
}

class WithdrawTransactionSource(
    private val paymentsRepo: PaymentsRepo
) : PagingSource<Int, Transaction>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Transaction> {
        return try {
            val nextPage = params.key
            val transactionResponse = paymentsRepo.fetchWithdrawTransaction(nextPage)
            LoadResult.Page(
                data = transactionResponse.transactionList,
                prevKey = null,
                nextKey = transactionResponse.lastTxnNumber
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Transaction>): Int? {
        return state.anchorPosition
    }
}

class FailedTransactionSource(
    private val paymentsRepo: PaymentsRepo
) : PagingSource<Int, Transaction>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Transaction> {
        return try {
            val nextPage = params.key
            val transactionResponse = paymentsRepo.fetchFailTransaction(nextPage)
            LoadResult.Page(
                data = transactionResponse.transactionList,
                prevKey = null,
                nextKey = transactionResponse.lastTxnNumber
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Transaction>): Int? {
        return state.anchorPosition
    }
}

class SuccessTransactionSource(
    private val paymentsRepo: PaymentsRepo
) : PagingSource<Int, Transaction>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Transaction> {
        return try {
            val nextPage = params.key
            val transactionResponse = paymentsRepo.fetchSuccessTransaction(nextPage)
            LoadResult.Page(
                data = transactionResponse.transactionList,
                prevKey = null,
                nextKey = transactionResponse.lastTxnNumber
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Transaction>): Int? {
        return state.anchorPosition
    }
}