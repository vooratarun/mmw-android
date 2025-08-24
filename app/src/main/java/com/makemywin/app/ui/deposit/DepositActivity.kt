package com.makemywin.app.ui.deposit

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import com.cashfree.pg.CFPaymentService
import com.makemywin.app.analytics.AppAnalytics
import com.makemywin.app.models.PaymentsResponse
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.ui.deposit.models.PaymentState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class DepositActivity : FragmentActivity() {

    private val viewModel by viewModels<DepositViewModel>()
    private val depositAmount by lazy { intent.getIntExtra(DEPOSIT_AMOUNT,0) }

    @Inject
    lateinit var appAnalytics: AppAnalytics

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MakeMyWinTheme {
                LaunchedEffect(key1 = true) {
                    val response = CFPaymentService.getCFPaymentServiceInstance().getUpiClients(this@DepositActivity)
                    viewModel.upiAppsMap.addAll(response)
                }
                DepositScreenUI(
                    paymentState = viewModel.paymentStateFlow.collectAsState().value,
                    availableUpiApps = viewModel.upiAppsMap,
                    startDeposit = { amount, cashbackId, appId ->
                        lifecycleScope.launch {
                            viewModel.depositAmount.value = amount
                            startProcess(appId, amount, cashbackId)
                        }
                    },
                    openTransactions = {},
                    selectPaymentMode = { amount, cashbackId ->
                        viewModel.moveToSelectPaymentModeScreen(amount, cashbackId)
                    },
                    resetToEnterAmount = viewModel::resetToEnterAmountScreen,
                    depositAmount = depositAmount.toString()
                )
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (data != null) {
            val bundle = data.extras
            if (bundle != null) {
                when (bundle.getString("txStatus")) {
                    "SUCCESS" -> {
                        val paymentResponse = PaymentsResponse(
                            transactionId = viewModel.transactionId.value,
                            notifyUrl = viewModel.notifyUrl.value,
                            orderAmount = bundle.getString("orderAmount").toString(),
                            orderId = bundle.getString("orderId").toString(),
                            referenceId = bundle.getString("referenceId").toString(),
                            txMsg = bundle.getString("txMsg").toString(),
                            txStatus = bundle.getString("txStatus").toString(),
                            paymentMode = bundle.getString("paymentMode").toString(),
                            txTime = bundle.getString("txTime").toString(),
                            signature = bundle.getString("signature").toString(),
                        )
                        lifecycleScope.launch { viewModel.verifyPayment(paymentResponse) }

                    }
                    "CANCELLED" -> {
                        viewModel.updatePaymentState(PaymentState.Failed(bundle.getString("orderId").toString(), depositAmount))
                    }
                    "FAILED" -> {
                        viewModel.updatePaymentState(PaymentState.Failed(bundle.getString("orderId").toString(), depositAmount))
                    }
                    "PENDING" -> {
                        viewModel.updatePaymentState(PaymentState.Pending(bundle.getString("orderId").toString(), depositAmount))
                    }
                }
            }
        }
    }

    private suspend fun startProcess(appId: String, amount: Int, cashbackId: String) {
        val order = viewModel.fetchCFDepositOrder(amount, cashbackId)
        val params: HashMap<String, String> = HashMap()
        params[CFPaymentService.PARAM_APP_ID] = order.appId
        params[CFPaymentService.PARAM_ORDER_ID] = order.orderId
        params[CFPaymentService.PARAM_ORDER_AMOUNT] = amount.toString()
        params[CFPaymentService.PARAM_CUSTOMER_NAME] = order.customerName
        params[CFPaymentService.PARAM_CUSTOMER_EMAIL] = order.customerEmail
        params[CFPaymentService.PARAM_CUSTOMER_PHONE] = order.customerPhone
        params[CFPaymentService.PARAM_NOTIFY_URL] = viewModel.notifyUrl.value
        params[CFPaymentService.PARAM_PAYMENT_OPTION] = "upi"
        params[CFPaymentService.PARAM_UPI_APP_ID] = appId
        CFPaymentService.getCFPaymentServiceInstance().upiPayment(this, params, order.token, "PROD")
    }

    companion object {
        const val DEPOSIT_AMOUNT = "depositAmount"

        fun launch(context: Context, depositAmount: Int) {
            val intent = Intent(context, DepositActivity::class.java)
            intent.putExtra(DEPOSIT_AMOUNT, depositAmount)
            context.startActivity(intent)
        }
    }

}
