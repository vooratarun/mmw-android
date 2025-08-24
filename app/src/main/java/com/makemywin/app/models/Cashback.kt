package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Keep
@Serializable
data class CashbackItem(
    @SerialName("amount")
    val amount: CashInfo,
    @SerialName("cashback")
    val cashback: CashInfo,
    @SerialName("cashback_id")
    val cashbackId: String,
    @SerialName("final_amount")
    val finalAmount: CashInfo,
    @SerialName("group")
    val group: Int,
    @SerialName("group_id")
    val groupId: String
)
