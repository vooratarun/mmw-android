package com.makemywin.app.ui.my_upcoming_match

import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.core.text.isDigitsOnly
import com.makemywin.app.R
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.TeamInfo
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.ui.common.getCountDownHours
import com.makemywin.app.ui.common.getCountDownMinutes
import com.makemywin.app.ui.common.getCountDownSeconds
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.safeParse
import java.util.Locale

@Composable
fun UpComingMatchWithTimer(
    matchInfo: MatchInfo,
    modifier: Modifier = Modifier,
) {

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.marginScreen)
            .wrapContentHeight()

    ) {

        TeamImageWithName(
            teamInfo = matchInfo.team1,
            modifier = Modifier
                .weight(1f),
            alignment = Alignment.Start
        )

        Box(modifier = Modifier.padding(horizontal = Dimens._4)) {

            val startTime = matchInfo.startTime
            val hours = remember(startTime) {
                DateFormats.ServerDateTimeFormat
                    .safeParse(startTime)
                    ?.getCountDownHours()
            }?.collectAsState(initial = null)?.value ?: "-"

            if (hours.isDigitsOnly()) {
                when {
                    hours.toInt() < 24 -> {
                        MatchTimer(
                            matchStartTime = startTime,
                            modifier = Modifier
                                .align(Alignment.Center)
                        )
                    }

                    hours.toInt() in 25..47 -> {
                        TomorrowTimer(
                            startTime = startTime, modifier = Modifier
                                .align(Alignment.Center)
                                .wrapContentHeight(Alignment.CenterVertically)
                        )
                    }

                    hours.toInt() > 47 -> {
                        DateTimer(
                            startTime = startTime,
                            modifier = Modifier
                                .align(Alignment.Center)
                        )
                    }
                }
            } else {
                MatchTimer(
                    matchStartTime = startTime,
                    modifier = Modifier
                        .align(Alignment.Center)
                )
            }
        }

        TeamImageWithName(
            teamInfo = matchInfo.team2,
            modifier = Modifier
                .weight(1f),
            alignment = Alignment.End
        )
    }
}

@Composable
private fun TeamImageWithName(
    teamInfo: TeamInfo,
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal
) {
    Column(
        modifier = modifier,
        horizontalAlignment = alignment
    ) {
        AppImage(
            model = teamInfo.imageUrl,
            contentDescription = teamInfo.name,
            modifier = Modifier
                .width(Dimens._40)
                .height(Dimens._40)
        )
        Spacer(modifier = Modifier.height(Dimens._2))
        Text(
            text = teamInfo.name,
            style = AppTypography._14.medium(),
            color = MaterialTheme.colors.surface,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(Dimens._2))
    }
}

@Composable
private fun MatchTimer(
    matchStartTime: String,
    modifier: Modifier = Modifier,
) {
    ConstraintLayout(
        modifier = modifier
    ) {

        val (titleId, hoursView, firstColumn, minutesView, secondColumn, secondsView) = createRefs()

        Text(
            text = stringResource(id = R.string.match_starts_in),
            style = AppTypography._10.normal(),
            color = MaterialTheme.colors.surface,
            textAlign = TextAlign.Center,
            modifier = Modifier.constrainAs(titleId) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        val hours = remember(matchStartTime) {
            DateFormats.ServerDateTimeFormat
                .safeParse(matchStartTime)
                ?.getCountDownHours()
        }?.collectAsState(initial = null)?.value ?: "-"

        val minutes = remember(matchStartTime) {
            DateFormats.ServerDateTimeFormat
                .safeParse(matchStartTime)
                ?.getCountDownMinutes()
        }?.collectAsState(initial = null)?.value ?: "-"

        val seconds = remember(matchStartTime) {
            DateFormats.ServerDateTimeFormat
                .safeParse(matchStartTime)
                ?.getCountDownSeconds()
        }?.collectAsState(initial = null)?.value ?: "-"

        TimeWithSuffix(
            hourOrMinuteOrSeconds = hours,
            suffix = stringResource(id = R.string.hh),
            modifier = Modifier
                .constrainAs(hoursView) {
                    top.linkTo(titleId.bottom)
                    start.linkTo(titleId.start)
                }
        )

        Spacer(modifier = Modifier.width(Dimens._4))

        ColumnView(modifier = Modifier
            .constrainAs(firstColumn) {
                top.linkTo(titleId.bottom)
                start.linkTo(hoursView.end)
            })

        TimeWithSuffix(
            hourOrMinuteOrSeconds = minutes,
            suffix = stringResource(id = R.string.mm),
            modifier = Modifier
                .constrainAs(minutesView) {
                    top.linkTo(titleId.bottom)
                    start.linkTo(titleId.start)
                    end.linkTo(titleId.end)
                }
        )

        ColumnView(modifier = Modifier
            .constrainAs(secondColumn) {
                top.linkTo(titleId.bottom)
                start.linkTo(minutesView.end)
                end.linkTo(secondsView.start)
            })

        Spacer(modifier = Modifier.width(Dimens._4))

        TimeWithSuffix(
            hourOrMinuteOrSeconds = seconds,
            suffix = stringResource(id = R.string.ss),
            modifier = Modifier
                .constrainAs(secondsView) {
                    top.linkTo(titleId.bottom)
                    end.linkTo(titleId.end)
                }
        )

    }

}

@Composable
private fun TimeWithSuffix(
    hourOrMinuteOrSeconds: String,
    suffix: String,
    modifier: Modifier,
) {
    Column(modifier = modifier) {
        Text(
            text = hourOrMinuteOrSeconds,
            style = AppTypography._14.medium(color = MaterialTheme.colors.secondary)
        )

        Text(
            text = suffix,
            style = AppTypography._10.normal(color = MaterialTheme.colors.surface)
        )

    }
}

@Composable
private fun TomorrowTimer(
    startTime: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {

        Text(
            text = stringResource(id = R.string.tomorrow),
            style = AppTypography._10.normal(),
            color = MaterialTheme.colors.surface,
            textAlign = TextAlign.Center,
        )

        val date = DateFormats.ServerDateTimeFormat.safeParse(startTime)
        date?.let { it ->
            val dateInAMPM = DateFormats.ServerDateAMPMFormat.format(it)
            val dateString = dateInAMPM.format(it)

            Text(
                text = dateString.uppercase(Locale.ENGLISH),
                style = AppTypography._12.medium(),
                color = MaterialTheme.colors.secondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
private fun DateTimer(
    startTime: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        val date = DateFormats.ServerDateTimeFormat.safeParse(startTime)
        date?.let {
            val dayMonthAndDate = DateFormats.DayMonthDateFormat.format(it)
            val dateString = dayMonthAndDate.format(it)
            Text(
                text = dateString.uppercase(),
                style = AppTypography._14.bold(),
                color = MaterialTheme.colors.surface,
                textAlign = TextAlign.Center,
            )
        }

        date?.let { it ->
            val dateInAMPM = DateFormats.ServerDateAMPMFormat.format(it)
            val dateString = dateInAMPM.format(it)

            Text(
                text = dateString,
                style = AppTypography._14.bold(),
                color = MaterialTheme.colors.secondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
private fun ColumnView(
    modifier: Modifier,
) {
    Text(
        text = ":",
        style = AppTypography._14.medium(color = MaterialTheme.colors.secondary),
        modifier = modifier
    )
}

@Preview
@Composable
private fun UpComingMatchWithTimerUIPreview() {
    MakeMyWinTheme {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            UpComingMatchWithTimer(matchInfo = sampleMatchInfo[0])

            val matchStartTime = "2022-02-28 11:00:00.0"

            Spacer(modifier = Modifier.height(Dimens._4))
            TomorrowTimer(startTime = matchStartTime)

            Spacer(modifier = Modifier.height(Dimens._4))
            DateTimer(startTime = matchStartTime)
        }

    }
}