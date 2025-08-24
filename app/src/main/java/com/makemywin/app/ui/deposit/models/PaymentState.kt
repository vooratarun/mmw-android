package com.makemywin.app.ui.deposit.models

sealed class PaymentState {
    object EnterAmount : PaymentState()
    object Loading : PaymentState()

    sealed class SelectPaymentModeState(val amount: Int, val cashbackId: String?) : PaymentState()
    class SelectPaymentMode(amount: Int, cashbackId: String?) : SelectPaymentModeState(amount, cashbackId)

    sealed class PaymentInfoState(val orderId: String, val amount: Int) : PaymentState()
    class Processing(orderId: String, amount: Int) : PaymentInfoState(orderId, amount)
    class Success(orderId: String, amount: Int) : PaymentInfoState(orderId, amount)
    class Pending(orderId: String, amount: Int) : PaymentInfoState(orderId, amount)
    class Failed(orderId: String, amount: Int) : PaymentInfoState(orderId, amount)
}