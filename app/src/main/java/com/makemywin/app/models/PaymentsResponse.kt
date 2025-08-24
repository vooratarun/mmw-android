package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class PaymentsResponse(
    @SerialName("txn_id")
    val transactionId: String,
    @SerialName("orderId")
    val orderId: String,
    @SerialName("notifyUrl")
    val notifyUrl: String,
    @SerialName("orderAmount")
    val orderAmount: String,
    @SerialName("referenceId")
    val referenceId: String,
    @SerialName("txStatus")
    val txStatus: String,
    @SerialName("paymentMode")
    val paymentMode: String,
    @SerialName("txTime")
    val txTime: String,
    @SerialName("signature")
    val signature: String,
    @SerialName("txMsg")
    val txMsg: String,
)