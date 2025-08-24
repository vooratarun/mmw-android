package com.makemywin.app.ui.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.makemywin.app.custom.AppImage
import com.makemywin.app.custom.SurfaceBackground
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.ScoreLabel
import com.makemywin.app.ui.common.getHomeTimeCountDown
import com.makemywin.app.ui.utils.dashedBorder
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.safeParse

@Composable
fun MatchDetailsMyMatches(
    matchInfo: MatchInfo,
    status: MatchStatus,
    modifier: Modifier = Modifier,
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens._12, vertical = Dimens._4)){
        val (teamOne, teamOneName, middle, teamTwo, teamTwoName) = createRefs()
        Column(
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.constrainAs(teamOne){
                start.linkTo(parent.start)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
            }
        ) {
            AppImage(
                model = matchInfo.team1.imageUrl,
                contentDescription = "Team 1 icon",
                modifier = Modifier.height(Dimens._48)
            )
        }


        Text(
            text = matchInfo.team1.name,
            style = AppTypography._12.semiBold(),
            textAlign = TextAlign.Start,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier.padding(top = Dimens._4).constrainAs(teamOneName){
                width = Dimension.fillToConstraints
                top.linkTo(teamOne.bottom)
                start.linkTo(teamOne.start)
                end.linkTo(middle.start)
            }
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.constrainAs(middle){
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                top.linkTo(parent.top)
                bottom.linkTo(teamOne.bottom, margin = 8.dp)
            }
        ) {

            val shape = RoundedCornerShape(50)
            val date = remember {
                DateFormats.ServerDateTimeFormat.safeParse(matchInfo.startTime)
            }
            if (status != MatchStatus.completed)
                Text(
                    text = if (status == MatchStatus.live) "Live" else date?.getHomeTimeCountDown()
                        ?.collectAsState(initial = null)?.value ?: "-",
                    style = AppTypography._10
                        .semiBold(
                            color = if (status == MatchStatus.live)
                                MaterialTheme.colors.error else MaterialTheme.colors.primary
                        ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .background(
                            color = if (status == MatchStatus.live) MaterialTheme.colors.error.copy(
                                alpha = .2f
                            ) else MaterialTheme.colors.secondary.copy(alpha = .4f),
                            shape = shape
                        )
                        .dashedBorder(
                            width = Dimens._1,
                            color = if (status == MatchStatus.live)
                                MaterialTheme.colors.error else MaterialTheme.colors.secondaryVariant,
                            shape = shape,
                            on = Dimens._2,
                            off = Dimens._2,
                        )
                        .padding(
                            horizontal = Dimens._12,
                            vertical = Dimens._2
                        )
                )
            else
                ScoreLabel(text = "Completed")
            Spacer(modifier = Modifier.height(8.dp))

            Box {
                Box(
                    modifier = Modifier
                        .size(width = Dimens._60, height = Dimens._2)
                        .align(Alignment.Center)
                        .background(
                            Brush.linearGradient(
                                0f to AppColors.White,
                                0.3f to AppColors.Black,
                                0.7f to AppColors.Black,
                                1f to AppColors.White
                            )
                        )
                )
                Text(
                    text = " vs ",
                    style = AppTypography._10.bold(),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colors.onPrimary,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .background(color = MaterialTheme.colors.onSecondary, shape = CircleShape)
                        .padding(Dimens._4)
                )

            }
        }
        Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier.constrainAs(teamTwo){
                end.linkTo(parent.end)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
        }) {
            AppImage(
                model = matchInfo.team2.imageUrl,
                contentDescription = "Team 2 icon",
                modifier = Modifier
                    .height(Dimens._48)
                    .align(Alignment.End),
            )
        }


        Text(
            text = matchInfo.team2.name,
            style = AppTypography._12.semiBold(),
            textAlign = TextAlign.End,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier.padding(top = Dimens._4).constrainAs(teamTwoName){
                width = Dimension.fillToConstraints
                end.linkTo(teamTwo.end)
                top.linkTo(teamTwo.bottom)
                start.linkTo(middle.end)

            }
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun MatchDetailsUpcomingPreview() {
    MakeMyWinTheme {
        SurfaceBackground {
            MatchDetailsMyMatches(
                matchInfo = sampleMatchInfo[0],
                status = MatchStatus.upcoming,
                modifier = Modifier.padding(Dimens._16),
            )
        }

    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun MatchDetailsLivePreview() {
    MakeMyWinTheme {
        SurfaceBackground {
            MatchDetailsMyMatches(
                matchInfo = sampleMatchInfo[0],
                status = MatchStatus.live,
                modifier = Modifier.padding(Dimens._16),
            )
        }

    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun MatchDetailsCompletedPreview() {
    MakeMyWinTheme {
        SurfaceBackground {
            MatchDetailsMyMatches(
                matchInfo = sampleMatchInfo[0],
                status = MatchStatus.completed,
                modifier = Modifier.padding(Dimens._16),
            )
        }

    }
}
