package com.makemywin.app.ui.wallet.balance_card

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.models.CashInfo
import com.makemywin.app.repo.WalletRepo
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.utils.DisplayException
import com.makemywin.app.utils.Task
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.combineRefreshing
import com.makemywin.app.utils.mapOnSuccess
import com.makemywin.app.utils.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class WalletViewModel @Inject constructor(
    private val walletRepo: WalletRepo,
) : ViewModel() {

    private val _walletTask = Task { walletRepo.fetchWalletInfo() }
    val walletFlow = _walletTask.taskStateFlow.stateIn(viewModelScope)

    private val _amountFlow = MutableStateFlow("50")
    private val amountFlow = _amountFlow.asStateFlow()

    private val _withdrawCheckPassed = MutableStateFlow(value = false)
    val withdrawCheckPassed = _withdrawCheckPassed.asStateFlow()

    val balanceFlow: StateFlow<TaskState<CashInfo>> = walletFlow.mapOnSuccess {
        _amountFlow.value = it.winnings.getDisplayAmount()
        it.totalBalance
    }.stateIn(viewModelScope)

    val isRefreshing = combineRefreshing(_walletTask.isRunningFlow)

    fun refresh() {
        _walletTask.refresh()
    }

    suspend fun createWithdrawOrderChecks() {
        try {
            val response = walletRepo.createWithdrawOrderChecks(amountFlow.value)
            if (response.isWithdrawAllowed)
                _withdrawCheckPassed.value = true
        } catch (e: DisplayException) {
            e.localizedMessage?.let { showToast(it) }
            _withdrawCheckPassed.value = false
        }
    }

}
