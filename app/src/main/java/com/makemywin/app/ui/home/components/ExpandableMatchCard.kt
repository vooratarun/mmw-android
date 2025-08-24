package com.makemywin.app.ui.home.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush.Companion.linearGradient
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.makemywin.app.BuildConfig
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.custom.AppImage
import com.makemywin.app.custom.SurfaceBackground
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.getTimeCountDownWithHoursMinutes
import com.makemywin.app.ui.utils.dashedBorder
import com.makemywin.app.ui.utils.getSportsIcon
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.safeParse
import com.makemywin.app.utils.timeDiff
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flowOf
import java.util.Date

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun ExpandableMatchCard(
    matchInfo: MatchInfo,
    countdownStringState: State<String>,
    isExpanded: State<Boolean>,
    onCardClicked: (String) -> Unit,
    manualTeamCreate: suspend () -> Unit,
    autoTeamCreate: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {

    val scaleValue = animateFloatAsState(
        targetValue = if (isExpanded.value) 1.02f else 1f,
    )
    val coroutineScope = rememberCoroutineScope()
    val elevationValue = with(LocalDensity.current) {
        animateFloatAsState(
            targetValue = when {
                isExpanded.value -> Dimens._12
                matchInfo.active -> Dimens._4
                else -> Dimens._0
            }.toPx()
        )
    }
    val shape = MaterialTheme.shapes.medium
    Card(
        modifier = modifier
            .graphicsLayer {
                scaleX = scaleValue.value
                scaleY = scaleValue.value
                shadowElevation = elevationValue.value
                this.shape = shape
                clip = true
            },
        onClick = {
            if (matchInfo.active) {
                onCardClicked(matchInfo.matchId)
            } else {
                showToast("Contests for this match will open soon")
            }
        }
    ) {

        val date = remember(matchInfo.tossTime) {
            DateFormats.ServerDateTimeFormat.safeParse(matchInfo.tossTime) ?: Date()
        }
        val isTimeDiffPositive = produceState(initialValue = false, key1 = date, producer = {
            value = date.timeDiff().isPositive()
            if (value) {
                delay(date.timeDiff())
                delay(200)
                value = false
            }
        })

        val showTimer: Boolean
        val isAutoCreateEnabled: Boolean

        if (matchInfo.playing11Announced) {
            isAutoCreateEnabled = true
            showTimer = false
        } else {
            if (!isTimeDiffPositive.value) {
                if (matchInfo.autoTeamsBeforeToss) {
                    isAutoCreateEnabled = true
                    showTimer = false
                } else {
                    showTimer = true
                    isAutoCreateEnabled = false
                }
            } else {
                isAutoCreateEnabled = false
                showTimer = false
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .background(MaterialTheme.colors.surface)
                .fillMaxWidth()
                .alpha(if (matchInfo.active) 1f else 0.5f)

        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppColors.Green20)
                    .padding(vertical = Dimens._2, horizontal = Dimens._12),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ConstraintLayout(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val (tournamentNameRef, lineupsOutRef, iconRef, sportsIcon) = createRefs()
                    Text(
                        text = matchInfo.tournamentInfo.name,
                        style = AppTypography._10.bold(),
                        modifier = Modifier.constrainAs(tournamentNameRef) {
                            start.linkTo(parent.start)
                            top.linkTo(parent.top)
                            bottom.linkTo(parent.bottom)
                        }
                    )
                    Text(
                        text = stringResource(id = string.lineups_out),
                        style = AppTypography._10.bold().copy(color = AppColors.Green95),
                        modifier = Modifier
                            .constrainAs(lineupsOutRef) {
                                end.linkTo(iconRef.start)
                                top.linkTo(parent.top)
                                bottom.linkTo(parent.bottom)
                            }
                            .alpha(if (!showTimer && isAutoCreateEnabled) 1f else 0f),
                    )
                    val rotateState = animateFloatAsState(
                        targetValue = if (isExpanded.value) 180F else 0F,
                    )
                    Row(
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .height(Dimens._32)
                            .constrainAs(iconRef) {
                                end.linkTo(parent.end)
                                top.linkTo(parent.top)
                                bottom.linkTo(parent.bottom)
                            }
                    ) {
                        Image(
                            painter = painterResource(id = getSportsIcon(matchInfo.sportsId)),
                            contentDescription = "selector",
                            modifier = Modifier
                                .size(Dimens._18),
                            colorFilter = ColorFilter.tint(AppColors.Gray80)
                        )
                        /**
                         * Show arrow only when Auto Create & Manual Create are true
                         *//*
                        if (matchInfo.autoCreate == matchInfo.manualCreate) {
                            Image(
                                painter = painterResource(id = drawable.ic_down_arrow_head),
                                contentDescription = "selector",
                                modifier = Modifier
                                    .graphicsLayer {
                                        rotationZ = rotateState.value
                                    }
                                    .alpha(if (matchInfo.active) 1f else 0f),
                                colorFilter = ColorFilter.tint(AppColors.Gray80)
                            )
                        }*/
                    }
                }

            }
            Divider(color = AppColors.Green5, thickness = 1.dp)

            Spacer(modifier = Modifier.height(Dimens._8))
            MatchDetails(
                matchInfo = matchInfo,
                countDownString = countdownStringState
            )
            Spacer(modifier = Modifier.height(Dimens._4))
            /*if(matchInfo.autoCreate && matchInfo.manualCreate) {
                AnimatedVisibility(
                    visible = isExpanded.value,
                ) {
                    TeamCreateButtons(
                        matchInfo = matchInfo,
                        showTimer = showTimer,
                        isAutoCreateEnabled = isAutoCreateEnabled,
                        manualTeamCreate = manualTeamCreate,
                        autoTeamCreate = autoTeamCreate
                    )
                }
            }*/

        }
    }

}

@Composable
private fun MatchDetails(
    matchInfo: MatchInfo,
    countDownString: State<String>,
    modifier: Modifier = Modifier,
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxWidth()
            .padding(Dimens._8)
    ) {
        val (iconOne, iconTwo, textOne, textTwo, middleElement) = createRefs()

        AppImage(
            model = matchInfo.team1.imageUrl,
            contentDescription = "Team 1 icon",
            modifier = Modifier
                .height(Dimens._48)
                .constrainAs(iconOne) {
                    start.linkTo(parent.start)
                }
        )

        Text(
            text = matchInfo.team1.name,
            style = AppTypography._12,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Start,
            maxLines = 1,
            modifier = Modifier
                .padding(top = Dimens._4)
                .constrainAs(textOne) {
                    width = Dimension.fillToConstraints
                    start.linkTo(parent.start)
                    end.linkTo(middleElement.start)
                    top.linkTo(iconOne.bottom)
                }
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.constrainAs(middleElement) {
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
            }
        ) {

            val shape = RoundedCornerShape(50)

            Text(
                text = countDownString.value,
                style = AppTypography._10.semiBold(),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colors.secondary.copy(alpha = .5f),
                        shape = shape
                    )
                    .dashedBorder(
                        width = Dimens._1,
                        color = MaterialTheme.colors.secondaryVariant,
                        shape = shape,
                        on = Dimens._2,
                        off = Dimens._2,
                    )
                    .padding(
                        horizontal = Dimens._12,
                        vertical = Dimens._2
                    )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(width = Dimens._60, height = Dimens._2)
                        .background(
                            linearGradient(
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
                        .background(MaterialTheme.colors.onSecondary, shape = CircleShape)
                        .padding(Dimens._4)
                )

            }
        }

        AppImage(
            model = matchInfo.team2.imageUrl,
            contentDescription = "Team 2 icon",
            modifier = Modifier
                .height(Dimens._48)
                .constrainAs(iconTwo) {
                    end.linkTo(parent.end)
                }
        )

        Text(
            text = matchInfo.team2.name,
            style = AppTypography._12,
            textAlign = TextAlign.End,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(top = Dimens._4)
                .constrainAs(textTwo) {
                    width = Dimension.fillToConstraints
                    start.linkTo(middleElement.end)
                    end.linkTo(parent.end)
                    top.linkTo(iconTwo.bottom)
                }
        )
    }
}

@Composable
private fun TeamCreateButtons(
    matchInfo: MatchInfo,
    showTimer: Boolean,
    isAutoCreateEnabled: Boolean,
    manualTeamCreate: suspend () -> Unit,
    autoTeamCreate: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {

    /**
     * Old Logic
     * */

    // currentTime < tossTime
    //     autoTeamBeforeToss
    //          true  --> no timer, allow autoCreate
    //          false --> playing11announced --> true --> allowAutoCreate
    //                                           false --> show timer
    // currentTime > tossTime
    //      playing11announced
    //          true ---> allow auto-create
    //          false --> disable auto create

    /**
     * New logic for AUTO-CREATE enable/disable and timer
     * */
    // playing11announced
    //          true --> allow auto-create
    //          false --> currentTime < tossTime (toss time not passed)
    //                          true  --> autoTeamBeforeToss
    //                                          true  --> allow auto-create
    //                                          false --> show timer (current time to toss time)
    //                          false --> disable auto-create

    Row(
        modifier = modifier
            .padding(horizontal = Dimens._8)
            .padding(bottom = Dimens._8)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(Dimens._8)
    ) {
        AppButtonOutlined(
            onClick = manualTeamCreate,
            modifier = Modifier.weight(1f),
        ) {
            Text(
                text = stringResource(id = string.manual_create),
                modifier = Modifier.padding(vertical = Dimens._4),
                maxLines= 1,
                overflow = TextOverflow.Ellipsis,
                style = AppTypography._14.semiBold(color = MaterialTheme.colors.secondaryVariant)
            )
        }
        val timerText = remember(matchInfo.tossTime) {
            DateFormats.ServerDateTimeFormat
                .safeParse(matchInfo.tossTime)
                ?.getTimeCountDownWithHoursMinutes() ?: flowOf()
        }.collectAsState(initial = "")
        AppButton(
            onClick = {
                if(BuildConfig.DEBUG)
                    autoTeamCreate()
                if (!showTimer && isAutoCreateEnabled)
                    autoTeamCreate()
                else {
                    showToast("AutoCreate will be enabled after the toss in ${timerText.value}")
                }
            },
            modifier = Modifier
                .weight(1f)
                .alpha(if (!showTimer && isAutoCreateEnabled) 1f else 0.6f),
        ) {
            Text(
                text = stringResource(id = string.auto_create),
                modifier = Modifier.padding(vertical = Dimens._4),
                textAlign = TextAlign.Center,
                style = AppTypography._14.semiBold()
            )

        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff, widthDp = 320)
@Composable
private fun ExpandableMatchCardPreview() {
    MakeMyWinTheme {
        SurfaceBackground {
            ExpandableMatchCard(
                matchInfo = sampleMatchInfo[0],
                isExpanded = rememberMutableState(value = true),
                countdownStringState = rememberMutableState(value = "11h 32m"),
                manualTeamCreate = {},
                autoTeamCreate = {},
                onCardClicked = {},
                modifier = Modifier.padding(Dimens._16)
            )
        }
    }
}
