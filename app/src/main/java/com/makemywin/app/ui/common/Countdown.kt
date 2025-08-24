package com.makemywin.app.ui.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.safeParse
import com.makemywin.app.utils.timeDiff
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.util.Date
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

fun Date.getHomeTimeCountDown(): Flow<String> = flow {
    val date = this@getHomeTimeCountDown
    var duration = date.timeDiff()
    val days = duration.inWholeDays
    if (days >= 2) {
        emit("$days Days")
        return@flow
    }
    while (duration.isPositive()) {
        val hours = duration.inWholeHours
        val minutes = duration.inWholeMinutes % 60
        if (hours > 0) {
            emit("${hours}h ${minutes}m")
            delay(1.minutes)
        } else {
            val seconds = duration.inWholeSeconds % 60
            emit("${minutes}m ${seconds}s")
            delay(1.seconds)
        }
        duration = date.timeDiff()
    }
    if(!duration.isPositive()){
        emit("")
    }
}

fun Date.getTimeCountDownWithSec(): Flow<String> = flow {
    val date = this@getTimeCountDownWithSec
    var duration = date.timeDiff()
    while (duration.isPositive()) {
        val hours = duration.inWholeHours
        val minutes = duration.inWholeMinutes % 60
        val seconds = duration.inWholeSeconds % 60
        val string = buildString {
            if (hours > 0) {
                append("${hours}h ")
            }
            if (minutes > 0) {
                append("${minutes}m ")
            }
            append("${seconds}s")
        }
        emit(string)
        delay(1.seconds)
        duration = date.timeDiff()
    }
}

fun Date.getCountDownHours(): Flow<String> = flow {
    val date = this@getCountDownHours
    var duration = date.timeDiff()
    while (duration.isPositive()) {
        val hours = duration.inWholeHours
        val hoursString = if (hours < 10L) "0$hours" else "$hours"
        emit(hoursString)
        delay(1.seconds)
        duration = date.timeDiff()
    }
}

fun Date.getCountDownMinutes(): Flow<String> = flow {
    val date = this@getCountDownMinutes
    var duration = date.timeDiff()
    while (duration.isPositive()) {
        val minutes = duration.inWholeMinutes % 60
        val minutesString = if (minutes < 10L) "0$minutes" else "$minutes"
        emit(minutesString)
        delay(1.seconds)
        duration = date.timeDiff()
    }
}

fun Date.getCountDownSeconds(): Flow<String> = flow {
    val date = this@getCountDownSeconds
    var duration = date.timeDiff()
    while (duration.isPositive()) {
        val seconds = duration.inWholeSeconds % 60

        val string = if (seconds < 10L) "0$seconds" else "$seconds"
        emit(string)
        delay(1.seconds)
        duration = date.timeDiff()
    }
}

fun Date.getTimeCountDownWithHoursMinutesSeconds(): Flow<String> = flow {
    val date = this@getTimeCountDownWithHoursMinutesSeconds
    var duration = date.timeDiff()
    while (duration.isPositive()) {
        val hours = duration.inWholeHours
        val minutes = duration.inWholeMinutes % 60
        val seconds = duration.inWholeSeconds % 60
        val string = buildString {
            if (hours > 0) {
                append("${hours}h ")
            }
            if (minutes > 0) {
                append("${minutes}m ")
            }
            append("${seconds}s")
        }
        emit(string)
        delay(1.seconds)
        duration = date.timeDiff()
    }
}

fun Date.getTimeCountDownWithHoursMinutes(): Flow<String> = flow {
    val date = this@getTimeCountDownWithHoursMinutes
    var duration = date.timeDiff()
    while (duration.isPositive()) {
        val hours = duration.inWholeHours
        val minutes = duration.inWholeMinutes % 60
        val string = buildString {
            if (hours > 0) {
                append("${hours}h ")
            }
            if (minutes > 0) {
                append("${minutes}m ")
            }
        }
        emit(string)
        delay(1.seconds)
        duration = date.timeDiff()
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun TimeCountDownPreview() {

    Column {
        val date = remember {
            Date(System.currentTimeMillis() + 100000)
        }
        Text(
            text = date.getHomeTimeCountDown().collectAsState(initial = "3h 10s").value,
            modifier = Modifier.padding(Dimens.marginScreen)
        )

        val matchStartTime = "2022-02-28 11:00:00.0"
        val hours = remember(matchStartTime) {
            DateFormats.ServerDateTimeFormat
                .safeParse(matchStartTime)
                ?.getCountDownHours()
        }?.collectAsState(initial = null)?.
        value ?: "-"

        val minutes = remember(matchStartTime) {
            DateFormats.ServerDateTimeFormat
                .safeParse(matchStartTime)
                ?.getCountDownMinutes()
        }?.collectAsState(initial = null)?.
        value ?: "-"

        val seconds = remember(matchStartTime) {
            DateFormats.ServerDateTimeFormat
                .safeParse(matchStartTime)
                ?.getCountDownSeconds()
        }?.collectAsState(initial = null)?.
        value ?: "-"

        Text(
            text = "$hours : $minutes : $seconds",
            modifier = Modifier.padding(Dimens.marginScreen)
        )
    }
}