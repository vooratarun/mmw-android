package com.makemywin.app.ui.transactions

import androidx.lifecycle.ViewModel
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.makemywin.app.models.Transaction
import com.makemywin.app.repo.AllTransactionSource
import com.makemywin.app.repo.DepositTransactionSource
import com.makemywin.app.repo.FailedTransactionSource
import com.makemywin.app.repo.PaymentsRepo
import com.makemywin.app.repo.SuccessTransactionSource
import com.makemywin.app.repo.WithdrawTransactionSource
import com.makemywin.app.ui.transactions.model.TransactionTab
import com.makemywin.app.ui.transactions.model.TransactionTab.All
import com.makemywin.app.ui.transactions.model.TransactionTab.Deposit
import com.makemywin.app.ui.transactions.model.TransactionTab.Fail
import com.makemywin.app.ui.transactions.model.TransactionTab.Success
import com.makemywin.app.ui.transactions.model.TransactionTab.Withdraw
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class TransactionsViewModel @Inject constructor(
    private val payments: PaymentsRepo,
) : ViewModel() {

    private val _selectedTabFlow = MutableStateFlow(All)
    val selectedTabFlow = _selectedTabFlow.asStateFlow()

    private val allTransactionsFlow: Flow<PagingData<Transaction>> = Pager(PagingConfig(pageSize = 100)) {
        AllTransactionSource(paymentsRepo = payments)
    }.flow

    private val depositTransactionFlow: Flow<PagingData<Transaction>> = Pager(PagingConfig(pageSize = 100)) {
        DepositTransactionSource(paymentsRepo = payments)
    }.flow

    private val successTransactionFlow: Flow<PagingData<Transaction>> = Pager(PagingConfig(pageSize = 100)) {
        SuccessTransactionSource(paymentsRepo = payments)
    }.flow

    private val failTransactionFlow: Flow<PagingData<Transaction>> = Pager(PagingConfig(pageSize = 100)) {
        FailedTransactionSource(paymentsRepo = payments)
    }.flow

    private val withdrawTransactionFlow: Flow<PagingData<Transaction>> = Pager(PagingConfig(pageSize = 100)) {
        WithdrawTransactionSource(paymentsRepo = payments)
    }.flow

    val transactionFlow = selectedTabFlow
        .onEach {
            refreshAPI(it)
        }
        .flatMapLatest {
            when (it) {
                All -> allTransactionsFlow
                Deposit -> depositTransactionFlow
                Withdraw -> withdrawTransactionFlow
                Success -> successTransactionFlow
                Fail -> failTransactionFlow
            }
        }

    fun onTabSelected(selectedTab: TransactionTab) {
        if (selectedTabFlow.value != selectedTab) {
            refreshAPI(selectedTab)
        }
        _selectedTabFlow.value = selectedTab
    }

    fun refresh() {
        refreshAPI(selectedTabFlow.value)
    }

    private fun refreshAPI(tab: TransactionTab) {
        when (tab) {
            All -> allTransactionsFlow
            Deposit -> depositTransactionFlow
            Withdraw -> withdrawTransactionFlow
            Success -> successTransactionFlow
            Fail -> failTransactionFlow
        }
    }

}
