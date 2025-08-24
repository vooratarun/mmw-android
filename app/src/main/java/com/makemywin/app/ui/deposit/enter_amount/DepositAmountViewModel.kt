package com.makemywin.app.ui.deposit.enter_amount

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.makemywin.app.repo.PaymentsRepo
import com.makemywin.app.utils.stateIn
import com.makemywin.app.utils.taskStateFlow
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DepositAmountViewModel @Inject constructor(
    private val paymentsRepo: PaymentsRepo,
) : ViewModel() {

    val cashbackListFlow = taskStateFlow { paymentsRepo.fetchCashbackItems() }
        .stateIn(viewModelScope)

}