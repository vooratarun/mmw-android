package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class Transaction(
    @SerialName("txn_id")
    val id: String,
    @SerialName("txn_number")
    val txnNumber: Int,
    @SerialName("txn_group")
    val txnGroup: String,
    @SerialName("txn_message")
    val txnMessage: String,
    @SerialName("txn_status")
    val txnStatus: String,
    @SerialName("txn_deposit")
    val txnDeposit: CashInfo,
    @SerialName("txn_winnings")
    val txnWinnings: CashInfo,
    @SerialName("txn_amount")
    val amount: CashInfo,
    @SerialName("symbol")
    val symbol: String,
    @SerialName("created_at")
    val createdAt: String,
)

@Keep
@Serializable
data class TransactionsList(
    @SerialName("transaction_list")
    val transactionList: List<Transaction>,

    @SerialName("is_last_page")
    val isLastPage: Boolean,

    @SerialName("last_txn_number")
    val lastTxnNumber: Int?
)

@Keep
@Serializable
data class TransactionId(
    @SerialName("txn_id")
    val transactionId:  String
)