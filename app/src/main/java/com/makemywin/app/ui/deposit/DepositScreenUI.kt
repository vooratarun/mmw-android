package com.makemywin.app.ui.deposit

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.ui.deposit.deposit_status.DepositFailedBottomSheet
import com.makemywin.app.ui.deposit.deposit_status.DepositProcessingScreenUI
import com.makemywin.app.ui.deposit.deposit_status.DepositSuccessScreenUI
import com.makemywin.app.ui.deposit.enter_amount.DepositAmountScreen
import com.makemywin.app.ui.deposit.models.PaymentState
import com.makemywin.app.ui.deposit.models.PaymentState.EnterAmount
import com.makemywin.app.ui.deposit.models.PaymentState.Failed
import com.makemywin.app.ui.deposit.models.PaymentState.Loading
import com.makemywin.app.ui.deposit.models.PaymentState.PaymentInfoState
import com.makemywin.app.ui.deposit.models.PaymentState.Pending
import com.makemywin.app.ui.deposit.models.PaymentState.Processing
import com.makemywin.app.ui.deposit.models.PaymentState.SelectPaymentMode
import com.makemywin.app.ui.deposit.models.PaymentState.Success
import com.makemywin.app.ui.deposit.payment_screen.PaymentScreenUI
import com.makemywin.app.utils.rememberMutableState

@Composable
fun DepositScreenUI(
    paymentState: PaymentState,
    depositAmount: String,
    startDeposit: (Int, String, String) -> Unit, // amount, cashbackId, upiAppId
    selectPaymentMode: (Int, String) -> Unit,
    openTransactions: () -> Unit,
    resetToEnterAmount: () -> Unit,
    availableUpiApps: ArrayList<String>,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colors.primary,
    ) {
        val loadingState = rememberMutableState(value = false)
        LaunchedEffect(paymentState is Loading){
            loadingState.value = paymentState is Loading
        }
        when (paymentState) {
            is EnterAmount, is Failed, is Loading -> {
                DepositAmountScreen(
                    selectPaymentMode = selectPaymentMode,
                    isLoadingState = loadingState,
                    depositAmount = depositAmount
                )
            }
            is SelectPaymentMode -> {
                PaymentScreenUI(
                    amount = paymentState.amount.toString(),
                    cashbackId = paymentState.cashbackId.toString(),
                    availableUpiApps = availableUpiApps,
                    startDeposit = startDeposit
                )
            }
            is Processing, is Pending -> {
                paymentState as PaymentInfoState
                DepositProcessingScreenUI(
                    amount = paymentState.amount,
                    openTransactionHistory = openTransactions
                )
            }
            is Success -> DepositSuccessScreenUI(
                amount = paymentState.amount,
                transactionId = paymentState.orderId,
                openTransactionHistory = openTransactions
            )
        }
    }

    if (paymentState is Failed) {
        DepositFailedBottomSheet(
            onDismiss = resetToEnterAmount,
            openTransactionHistory = openTransactions
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
internal fun DepositScreenPreview() {
    DepositScreenUI(
        paymentState = EnterAmount,
        depositAmount = "100",
        startDeposit = { _, _, _ -> },
        selectPaymentMode = { _, _ -> },
        openTransactions = {},
        resetToEnterAmount = {},
        availableUpiApps = ArrayList()
    )
}
