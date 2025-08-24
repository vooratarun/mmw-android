@file:Suppress("unused")

package com.makemywin.app.preview

import com.makemywin.app.models.CGFiltersResponse
import com.makemywin.app.models.Range
import com.makemywin.app.models.RangeInt
import com.makemywin.app.models.RangeObject
import com.makemywin.app.models.RangeValues
import com.makemywin.app.models.RangeValuesInt
import com.makemywin.app.models.StringValues

val contestTypeStringValues = StringValues(
    values = listOf("MEGA", "Single Entry", "Multi Entry", "Single Winner", "Multi Winner", "Head to Head"),
    name = "Contest Type"
)
val riskTypeStringValues = StringValues(
    values = listOf("LOW RISK", "MEDIUM RISK", "HIGH RISK"),
    name = "Risk Type"
)

val prizePoolValues = RangeValues(
    values = listOf(
        Range(
            max = RangeObject(
                _amount = 10,
                currency = "INR",
                denominator = 1
            ),
            min = RangeObject(
                _amount = 1,
                currency = "INR",
                denominator = 1
            )
        ),
        Range(
            max = RangeObject(
                _amount = 100,
                currency = "INR",
                denominator = 1
            ),
            min = RangeObject(
                _amount = 10,
                currency = "INR",
                denominator = 1
            )
        ),
        Range(
            max = RangeObject(
                _amount = 1000,
                currency = "INR",
                denominator = 1
            ),
            min = RangeObject(
                _amount = 100,
                currency = "INR",
                denominator = 1
            )
        )
    ),
    name = "Prize"
)

val investValues = RangeValues(
    values = listOf(
        Range(
            max = RangeObject(
                _amount = 100,
                currency = "INR",
                denominator = 1
            ),
            min = RangeObject(
                _amount = 1,
                currency = "INR",
                denominator = 1
            )
        ),
        Range(
            max = RangeObject(
                _amount = 500,
                currency = "INR",
                denominator = 1
            ),
            min = RangeObject(
                _amount = 101,
                currency = "INR",
                denominator = 1
            )
        ),
        Range(
            max = RangeObject(
                _amount = 1000,
                currency = "INR",
                denominator = 1
            ),
            min = RangeObject(
                _amount = 501,
                currency = "INR",
                denominator = 1
            )
        ),
        Range(
            max = RangeObject(
                _amount = 2000,
                currency = "INR",
                denominator = 1
            ),
            min = RangeObject(
                _amount = 1001,
                currency = "INR",
                denominator = 1
            )
        )
    ),
    name = "Invest"
)

val rangeValuesInt = RangeValuesInt(
    values = listOf(
        RangeInt(
            min = 2,
            max = 4
        ),
        RangeInt(
            min = 5,
            max = 8
        ),
        RangeInt(
            min = 8,
            max = 12
        ),
        RangeInt(
            min = 12,
            max = 40
        ),
    ),
    name = "Spots"
)

val sampleCGFiltersResponse = CGFiltersResponse(
    contestType = contestTypeStringValues,
    riskType = riskTypeStringValues,
    invest = investValues,
    spots = rangeValuesInt,
    prizePool = prizePoolValues,
)

