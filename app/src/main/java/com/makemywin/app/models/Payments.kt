package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class CreateOrderIdRequest(
    @SerialName("amount")
    val amount: Int,
    @SerialName("cashback_id")
    val cashbackId: String?,
)

@Keep
@Serializable
data class CreateCFOrderIdRequest(
    @SerialName("amount")
    val amount: Int,
    @SerialName("cashback_id")
    val cashbackId: String?,
)

@Keep
@Serializable
data class DepositOrderId(
    @SerialName("txn_id")
    val txnId: String,
)

@Keep
@Serializable
class EmptyBody

@Keep
@Serializable
data class DepositOrderInfo(
    @SerialName("sdk_payload")
    val sdkPayload: SdkPayload,
    @SerialName("txn_id")
    val txnId: String,
)

@Keep
@Serializable
data class CFDepositOrderInfo(
    @SerialName("cftoken")
    val token: String,
    @SerialName("orderId")
    val orderId: String,
    @SerialName("appId")
    val appId: String,
    @SerialName("txn_id")
    val txnId: String,
    @SerialName("notifyUrl")
    val notifyUrl: String,
    @SerialName("orderCurrency")
    val orderCurrency: String,
    @SerialName("customerName")
    val customerName: String,
    @SerialName("customerEmail")
    val customerEmail: String,
    @SerialName("customerPhone")
    val customerPhone: String,

    )

@Keep
@Serializable
data class SdkPayload(
    @SerialName("payload")
    val payload: Payload,
    @SerialName("requestId")
    val requestId: String,
    @SerialName("service")
    val service: String,
)

@Keep
@Serializable
data class Payload(
    @SerialName("action")
    val action: String,
    @SerialName("amount")
    val amount: String,
    @SerialName("clientAuthToken")
    val clientAuthToken: String,
    @SerialName("clientAuthTokenExpiry")
    val clientAuthTokenExpiry: String,
    @SerialName("clientId")
    val clientId: String,
    @SerialName("currency")
    val currency: String,
    @SerialName("customerEmail")
    val customerEmail: String,
    @SerialName("customerId")
    val customerId: String,
    @SerialName("customerPhone")
    val customerPhone: String,
    @SerialName("environment")
    val environment: String,
    @SerialName("merchantId")
    val merchantId: String,
    @SerialName("orderId")
    val orderId: String
)
