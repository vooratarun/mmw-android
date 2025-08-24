package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class WalletDetailsResponse(
    @SerialName("total")
    val totalBalance: CashInfo = CashInfo(),
    @SerialName("deposit")
    val deposit: CashInfo = CashInfo(),
    @SerialName("winnings")
    val winnings: CashInfo = CashInfo(),
    @SerialName("lifetime_winnings")
    val lifetimeWinnings: CashInfo = CashInfo(),
    @SerialName("lifetime_contests")
    val gamesPlayed: Int = 0,
    @SerialName("bonus")
    val bonus: CashInfo = CashInfo(),
    @SerialName("user_vpa")
    val userVpa: String = "",
    @SerialName("vpa_name")
    val vpaName: String = "",
)
