package com.makemywin.app.ui.scorecard

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
import androidx.compose.material.ContentAlpha
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.R.string
import com.makemywin.app.models.*
import com.makemywin.app.preview.fullScoreCardDetails
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.ui.common.AppDivider
import com.makemywin.app.ui.common.Render
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun FullScorecardUI(
    fullScoreCardDetailsState: State<TaskState<FullScoreCardDetails>>,
    onRefresh: () -> Unit,
    isRefreshing: State<Boolean>,
    modifier: Modifier = Modifier,
) {

    SwipeRefresh(
        modifier = modifier,
        state = rememberSwipeRefreshState(isRefreshing = isRefreshing.value),
        onRefresh = onRefresh
    ) {

        fullScoreCardDetailsState.Render { fullScoreCardDetails ->
            val teamsScoreCardDetailsList = fullScoreCardDetails.fullScoreCard.scoreCard
            val matchInfo = fullScoreCardDetails.matchInfo

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(state = rememberScrollState())
                    .padding(bottom = Dimens._52)
            ) {

                if (teamsScoreCardDetailsList.isNotEmpty()) {
                    for (item in teamsScoreCardDetailsList.reversed()) {
                        if (item.inningsStatus != TeamStatus.scheduled.name) {
                            ScoreCardItemUI(
                                matchInfo = matchInfo,
                                scoreCardDetails = item,
                                isExpandedState = rememberMutableState(value = item.inningsNumber != 1)
                            )
                            Spacer(modifier = Modifier.height(Dimens._12))
                        }
                    }
                }

            }
        }
    }
}

@Composable
private fun ScoreCardItemUI(
    matchInfo: MatchInfo,
    scoreCardDetails: ScoreCardDetails,
    modifier: Modifier = Modifier,
    isExpandedState: MutableState<Boolean>,
) {

//    var isExpanded = isExpandedState.value && matchInfo.sportsId==1
    var isExpanded by isExpandedState
    val rotateState by animateFloatAsState(targetValue = if (isExpanded && matchInfo.sportsId==1) 180f else 0f)

    Card(
        modifier = modifier
            .animateContentSize(
                animationSpec = tween(
                    delayMillis = 300,
                    easing = LinearOutSlowInEasing
                )
            ),
    ) {
        val batsmenList = scoreCardDetails.scoreCard.batsmenList
        val didNotBatList = scoreCardDetails.scoreCard.didNotBatList
        val bowlersList = scoreCardDetails.scoreCard.bowlersList
        val fallOfWicketsList = scoreCardDetails.scoreCard.fallOfWicketsList

        Column(modifier = modifier.fillMaxWidth()) {

            ScoreCardOverView(
                teamShortName = matchInfo.getTeamShortName(scoreCardDetails.teamId),
                score = scoreCardDetails.score,
                overs = scoreCardDetails.overs,
                sportId = matchInfo.sportsId,
                rotationState = rotateState,
                onIconClick = {
                    isExpanded = !isExpanded
                },
            )
            if (isExpanded && matchInfo.sportsId==1) {
                key("BatsmenTitles") {
                    AppDivider()

                    BatsmenTitlesRow()

                    AppDivider()
                    Spacer(modifier = Modifier.height(Dimens._12))
                }
            }


            if (isExpanded && matchInfo.sportsId==1) {

                // Displaying Batsmen List
                batsmenList.forEach { batsmenStats ->
                    BatsmenStatsRow(
                        batsmenStatsInAMatch = batsmenStats,
                    )
                }

                DidNotBatUI(didNotBatList = didNotBatList)

                key("BowlerTitles") {
                    AppDivider()

                    BowlerTitlesRow()

                    AppDivider()
                    Spacer(modifier = Modifier.height(Dimens._12))
                }

                bowlersList.forEach { bowlerStatsInAMatch ->
                    BowlerStatsRow(
                        bowlerStatsInAMatch = bowlerStatsInAMatch,
                    )
                }

                key("FallOfWickets") {
                    AppDivider()

                    FallOfWicketsTitlesRow()

                    AppDivider()
                    Spacer(modifier = Modifier.height(Dimens._12))
                }

                fallOfWicketsList.forEach { fallOfWicketItem ->
                    FallOfWicketRow(fallOfWicketItem = fallOfWicketItem)
                }

            }
        }
    }
}

@Composable
private fun ScoreCardOverView(
    teamShortName: String,
    score: String,
    overs: String,
    rotationState: Float,
    onIconClick: () -> Unit,
    modifier: Modifier = Modifier,
    sportId: Int,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onIconClick)
            .padding(horizontal = Dimens._16, vertical = Dimens._12),
        horizontalArrangement = Arrangement.End
    ) {

        Text(
            text = teamShortName,
            modifier = Modifier
                .weight(1f)
                .align(Alignment.CenterVertically),
            style = AppTypography._16.medium(),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Row(
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically,
        ) {

            Text(
                text = score,
                style = AppTypography._16.medium(),
                modifier = Modifier
                    .padding(horizontal = Dimens._8),
                textAlign = TextAlign.End,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = if(sportId==1)"($overs overs)" else "($overs goals)",
                style = AppTypography._12.normal(),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = "Drop-Down Arrow",
                modifier = Modifier
                    .padding(Dimens._4)
                    .alpha(if(sportId==1) ContentAlpha.medium else 0f)
                    .rotate(rotationState),
            )

        }
    }
}

@Composable
private fun BatsmenTitlesRow(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens._16, vertical = Dimens._8)
    ) {

        Text(
            text = stringResource(id = string.batter),
            modifier = Modifier
                .fillMaxWidth()
                .weight(4f),
            style = AppTypography._14.normal(),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(Dimens._8, Alignment.End),
            modifier = Modifier
                .weight(6f)
        ) {

            Text(
                text = stringResource(id = string.r),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = stringResource(id = string.b),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = stringResource(id = string.fours_text),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .weight(1f),
                maxLines = 1,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = stringResource(id = string.sixes_test),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = stringResource(id = string.strike_text_text),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .weight(1.5f),
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun BatsmenStatsRow(
    batsmenStatsInAMatch: BatsmenStatsInAMatch,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens._16)
            .padding(bottom = Dimens._12)
    ) {

        Column(
            modifier = Modifier.weight(4f)
        ) {
            Text(
                text = batsmenStatsInAMatch.name,
                style = AppTypography._14.medium(),
                maxLines = 1,
                modifier = Modifier.fillMaxWidth(),
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = batsmenStatsInAMatch.outDescription,
                style = AppTypography._12.normal(),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(Dimens._8, Alignment.End),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .weight(6f),
        ) {

            Text(
                text = batsmenStatsInAMatch.runsScored,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = batsmenStatsInAMatch.ballsFaced,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = batsmenStatsInAMatch.fours,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = batsmenStatsInAMatch.sixes,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = batsmenStatsInAMatch.strikeRate,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1.5f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun BowlerTitlesRow(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens._16, vertical = Dimens._8)
    ) {

        Text(
            text = stringResource(id = string.bowler),
            modifier = Modifier.weight(4f),
            style = AppTypography._14.normal(),
            maxLines = 1,
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(Dimens._8, Alignment.End),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .weight(6f)
        ) {

            Text(
                text = stringResource(id = string.o),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
            )

            Text(
                text = stringResource(string.m),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
            )

            Text(
                text = stringResource(id = string.r),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .weight(1f),
                maxLines = 1,
                textAlign = TextAlign.Center,
            )

            Text(
                text = stringResource(id = string.w),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
            )

            Text(
                text = stringResource(id = string.eco),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .weight(2f),
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun BowlerStatsRow(
    bowlerStatsInAMatch: BowlerStatsInAMatch,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens._16)
            .padding(bottom = Dimens._12)
    ) {

        Text(
            text = bowlerStatsInAMatch.name,
            style = AppTypography._14.medium(),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .fillMaxWidth()
                .weight(4f)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(Dimens._8, Alignment.End),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .weight(6f)
        ) {

            Text(
                text = bowlerStatsInAMatch.overs,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = bowlerStatsInAMatch.maidens,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = bowlerStatsInAMatch.runsConceded,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = bowlerStatsInAMatch.wicket,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = bowlerStatsInAMatch.economy,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(2f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun FallOfWicketsTitlesRow(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens._16, vertical = Dimens._8)
    ) {

        Text(
            text = stringResource(id = string.fall_of_wickets),
            modifier = Modifier.weight(6f),
            style = AppTypography._14.normal(),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Row(
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .weight(4f)
        ) {

            Text(
                text = stringResource(id = string.score),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = stringResource(string.over),
                style = AppTypography._14.normal(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun FallOfWicketRow(
    fallOfWicketItem: FallOfWicketItem,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens._16)
            .padding(bottom = Dimens._12)
    ) {

        Text(
            text = fallOfWicketItem.batsmenName,
            style = AppTypography._14.medium(),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(6f)
        )

        Row(
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .weight(4f)
        ) {

            Text(
                text = fallOfWicketItem.score,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = fallOfWicketItem.overs,
                style = AppTypography._14.medium(),
                modifier = Modifier
                    .weight(1f),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun DidNotBatUI(
    didNotBatList: List<DidNotBatBatsmenInAMatch>,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier
        .fillMaxWidth()
        .padding(horizontal = Dimens._16)
        .padding(bottom = Dimens._12)) {

        val didNotBatListWithCommaSeparated =
            didNotBatList.joinToString(", ") {
                it.name
            }

        Text(
            text = stringResource(id = string.did_not_bat),
            style = AppTypography._14.bold()
        )

        Spacer(modifier = Modifier.height(Dimens._4))
        Text(
            text = didNotBatListWithCommaSeparated,
            modifier = Modifier.fillMaxWidth(),
            style = AppTypography._12.normal()
        )
    }

}

@Preview
@Composable
private fun ScoreCardUIPreview() {
    MakeMyWinTheme {
        Column {
            FullScorecardUI(
                fullScoreCardDetailsState = rememberTaskStateSuccess(value = fullScoreCardDetails),
                onRefresh = {},
                isRefreshing = rememberMutableState(value = false)
            )
        }
    }
}