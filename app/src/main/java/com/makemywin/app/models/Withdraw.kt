package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class WithdrawResponse(
    @SerialName("can_withdraw")
    val canWithdraw: Boolean,
    @SerialName("deduct_percentage")
    val deductPercentage: Float,
    @SerialName("is_upi_verified")
    val isUpiVerified: Boolean,
    @SerialName("max_amount")
    val maxAmount: CashInfo,
    @SerialName("min_amount")
    val minAmount: CashInfo,
    @SerialName("user_vpa")
    val userVpa: String,
    @SerialName("vpa_name")
    val vpaName: String = "",
    @SerialName("withdraw_message")
    val withdrawMessage: String,
    @SerialName("withdraw_highlight_message")
    val withdrawHighlightMessage: String,
    @SerialName("winnings")
    val winnings: CashInfo,
)

@Keep
@Serializable
data class VerifyUPIRequest(
    @SerialName("upi_vpa")
    val upiVpa: String,
)

@Keep
@Serializable
data class VerifyUPIResponse(
    @SerialName("upi_vpa")
    val upiVpa: String="",
    @SerialName("vpa_name")
    val vpaName: String = "",
    @SerialName("is_upi_verified")
    val isUpiVerified: Boolean? = null,
)

@Keep
@Serializable
data class CreateWithdrawOrder(
    @SerialName("amount")
    val amount: String,
)


@Keep
@Serializable
data class CheckWithdrawOrder(
    @SerialName("withdraw_allowed")
    val isWithdrawAllowed: Boolean,
)

@Keep
@Serializable
data class WithdrawOrderCreation(
    @SerialName("txn_id")
    val transactionId: String,
    @SerialName("withdraw_order_id")
    val withdrawId: String,
)