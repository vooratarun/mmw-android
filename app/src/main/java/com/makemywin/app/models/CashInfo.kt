package com.makemywin.app.models

import androidx.annotation.Keep
import androidx.compose.runtime.Immutable
import com.makemywin.app.utils.toDisplayString
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.math.BigDecimal

@Keep
@Immutable
@Serializable
data class CashInfo(
    @SerialName("amount")
    private val _amount: Int = 0,
    @SerialName("currency")
    private val currency: String = "",
    @SerialName("denominator")
    private val denominator: Int = 1,
) {
    val amount: BigDecimal
        get() = BigDecimal(_amount.toDouble() / denominator.coerceAtLeast(minimumValue = 1))

    fun getDisplayAmount() = amount.toDisplayString()
    fun getDisplayAmountWithCurrency() = "₹"+amount.toDisplayString()
    fun getNonZeroDisplayAmountWithCurrency() = if(amount.toInt()==0) null else "₹"+amount.toDisplayString()

    operator fun plus(cashInfo1: CashInfo): CashInfo {
        val cashInfo2 = this
        val denominator = if (cashInfo1.denominator == cashInfo2.denominator) {
            cashInfo1.denominator
        } else {
            cashInfo1.denominator * cashInfo2.denominator
        }
        return copy(
            _amount = ((cashInfo1._amount * (denominator / cashInfo1.denominator)) +
                (cashInfo2._amount * (denominator / cashInfo2.denominator))),
            denominator = denominator
        )
    }
}
