@file:OptIn(ExperimentalTime::class)

package com.makemywin.app.utils

import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.time.DurationUnit.MILLISECONDS
import kotlin.time.ExperimentalTime
import kotlin.time.toDuration

object DateFormats {
    val ServerDateTimeFormat: DateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S", Locale.ENGLISH).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    val ServerDateAMPMFormat: DateFormat = SimpleDateFormat("hh:mm a", Locale.ENGLISH)
    val DayMonthDateFormat: DateFormat = SimpleDateFormat("EEE - MMM d", Locale.ENGLISH)
    val DateTimeFormat: DateFormat = SimpleDateFormat("MMM d, HH:mm a", Locale.ENGLISH)
    val MonthYearFormat: DateFormat = SimpleDateFormat("MMMM yyyy", Locale.ENGLISH)
}

fun DateFormat.safeParse(timestamp: String): Date? = try {
    parse(timestamp)
} catch (e: Exception) {
    null
}

fun Date.timeDiff() = (time - System.currentTimeMillis()).toDuration(MILLISECONDS)

