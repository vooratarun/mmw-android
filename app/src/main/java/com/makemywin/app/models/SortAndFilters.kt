package com.makemywin.app.models

import androidx.annotation.Keep
import com.makemywin.app.utils.toDisplayString
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.math.BigDecimal

@Keep
enum class SortAndFilters {
    Sort, Mega, LowRisk, HighRisk, Filters
}

@Keep
data class SortsAndFilters(
    var MegaSelected: Boolean = false,
    var LowRiskSelected: Boolean = false,
    var HighRiskSelected: Boolean = false
)

@Keep
enum class SortOption {
    Relevance, InvestLowToHigh, InvestHighToLow, SpotsMinToMax, SpotsMaxToMin, WinningsMaxToMin
}

@Keep
@Serializable
data class CGFiltersResponse(
    @SerialName("contest_type")
    val contestType: StringValues,
    @SerialName("risk_type")
    val riskType: StringValues,
    @SerialName("invest")
    val invest: RangeValues,
    @SerialName("spots")
    val spots: RangeValuesInt,
    @SerialName("prize_pool")
    val prizePool: RangeValues,
)

@Keep
@Serializable
data class StringValues(
    @SerialName("values")
    val values: List<String>,
    @SerialName("name")
    val name: String
)

@Keep
@Serializable
data class RangeValues(
    @SerialName("values")
    val values: List<Range>,
    @SerialName("name")
    val name: String
)

@Keep
@Serializable
data class RangeValuesInt(
    @SerialName("values")
    val values: List<RangeInt>,
    @SerialName("name")
    val name: String
)
@Keep
@Serializable
data class RangeInt(
    @SerialName("max")
    val max: Int,
    @SerialName("min")
    val min: Int
)

@Keep
@Serializable
data class Range(
    @SerialName("max")
    val max: RangeObject,
    @SerialName("min")
    val min: RangeObject
)

@Keep
@Serializable
data class RangeObject(
    @SerialName("amount")
    private val _amount: Int = 0,
    @SerialName("currency")
    private val currency: String = "",
    @SerialName("denominator")
    private val denominator: Int = 1,
){
    val amount: BigDecimal
        get() = BigDecimal(_amount.toDouble() / denominator.coerceAtLeast(minimumValue = 1))

    fun getDisplayAmount() = amount.toDisplayString()
    fun getDisplayAmountWithCurrency() = "₹"+amount.toDisplayString()
}