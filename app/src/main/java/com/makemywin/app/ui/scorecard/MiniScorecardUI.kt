package com.makemywin.app.ui.scorecard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.BatsmenStatsInAMatch
import com.makemywin.app.models.BattingPosition
import com.makemywin.app.models.BowlerStatsInAMatch
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.models.MatchStatus.completed
import com.makemywin.app.models.MatchStatus.live
import com.makemywin.app.models.MatchStatus.upcoming
import com.makemywin.app.models.MiniScoreCardDetails
import com.makemywin.app.models.MiniScoreCardInfo
import com.makemywin.app.preview.miniScoreCardInfo
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.AppDivider
import com.makemywin.app.ui.common.Render
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberTaskStateSuccess
import com.makemywin.app.utils.uppercaseFirstLetter

@Composable
fun MiniScorecardUI(
    miniScoreCardInfoState: State<TaskState<MiniScoreCardInfo>>,
    matchStatus: MatchStatus,
    onMyTeamsClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    miniScoreCardInfoState.Render { miniScoreCardInfo ->

        Column(modifier = modifier) {
            ScoreCardsUI(
                miniScoreCardInfo = miniScoreCardInfo,
                matchStatus = matchStatus,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.marginScreen, vertical = Dimens._12)
            )

            when (matchStatus) {
                upcoming -> {
                    // there is no scorecard for upcoming matches
                }
                completed -> {
                    CompletedWinByUI(
                        winByMessage = miniScoreCardInfo.matchInfo.matchSummary,
                        onMyTeamsClicked = onMyTeamsClicked
                    )
                }
                live -> {
                    LiveScoreCard(
                        miniScoreCardInfo = miniScoreCardInfo,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens._8)
                    )
                }
            }

        }
    }

}

@Composable
private fun CompletedWinByUI(
    winByMessage: String,
    onMyTeamsClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = winByMessage,
            style = AppTypography._14.semiBold(),
            textAlign = TextAlign.Center
        )

        AppButtonOutlined(onClick = onMyTeamsClicked) {
            AppImage(model = painterResource(R.drawable.ic_right_point))
            Spacer(modifier = Modifier.width(Dimens._4))
            Text(
                text = stringResource(id = R.string.my_teams),
                style = AppTypography._12.bold()
            )
        }
    }
}

@Composable
private fun LiveScoreCard(
    miniScoreCardInfo: MiniScoreCardInfo,
    modifier: Modifier,
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(Dimens._4)
    ) {

        AppDivider()

        Spacer(modifier = Modifier.height(Dimens._8))

        Row(modifier = Modifier.fillMaxWidth()
            .alpha(if(miniScoreCardInfo.live.currentBatsMenList.isEmpty() && miniScoreCardInfo.live.currentBowler?.name=="-")0f else 1f),
            horizontalArrangement = Arrangement.SpaceBetween) {

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {

                Column(modifier = Modifier.fillMaxWidth()) {
                    val currentBatsmenList = miniScoreCardInfo.live.currentBatsMenList
                    CurrentBatsmenPlayingUI(
                        currentBatsmenList = currentBatsmenList,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Row(modifier = Modifier
                .weight(1f)
                .align(Alignment.Bottom)) {
                val currentBowler = miniScoreCardInfo.live.currentBowler
                currentBowler?.let {
                    CurrentOverAndBowlerUI(
                        currentBowler = it,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

            }
        }
    }
}

@Composable
private fun CurrentOverAndBowlerUI(
    currentBowler: BowlerStatsInAMatch,
    modifier: Modifier = Modifier,
) {

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround) {
            Text(
                text = currentBowler.shortName,
            )

            Text(
                text = "${currentBowler.wicket}/${currentBowler.noBalls} (${currentBowler.overs})",
            )
        }
    }

}

@Composable
private fun CurrentBatsmenPlayingUI(
    currentBatsmenList: List<BatsmenStatsInAMatch>,
    modifier: Modifier,
) {

    val strikingBatsmenList = currentBatsmenList.filter {
        it.position == BattingPosition.STRIKER.position
    }

    val nonStrikingBatsmenList = currentBatsmenList.filter {
        it.position == BattingPosition.NON_STRIKER.position
    }

    Column(modifier = Modifier.fillMaxWidth()) {

        if (strikingBatsmenList.isNotEmpty()) {

            val strikingBatsmen = strikingBatsmenList[0]
            Row(modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    text = "${strikingBatsmen.shortName}*",
                )

                Text(
                    text = "${strikingBatsmen.runsScored}(${strikingBatsmen.ballsFaced})",
                )
            }
        }

        if (nonStrikingBatsmenList.isNotEmpty()) {
            val nonStrikingBatsmen = nonStrikingBatsmenList[0]
            Row(modifier = modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    text = nonStrikingBatsmen.shortName,
                )

                Text(
                    text = "${nonStrikingBatsmen.runsScored}(${nonStrikingBatsmen.ballsFaced})",
                )
            }
        }
    }
}

@Composable
private fun ScoreCardsUI(
    miniScoreCardInfo: MiniScoreCardInfo,
    matchStatus: MatchStatus,
    modifier: Modifier = Modifier,
) {

    val scoreCardList = miniScoreCardInfo.miniScoreCard.scoreCardsList
    if (scoreCardList.size != 2) return
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        ScoreCardTeamUI(
            matchInfo = miniScoreCardInfo.matchInfo,
            scoreCardDetails = scoreCardList[0],
            horizontalAlignment = Alignment.Start,
        )

        Row(modifier = Modifier
            .align(Alignment.Bottom)
            .padding(bottom = Dimens._4)) {

            when (matchStatus) {
                upcoming -> {
                    //do nothing
                }
                completed -> {
                    Box(
                        modifier = Modifier
                            .size(Dimens._4)
                            .clip(CircleShape)
                            .background(AppColors.Green80)
                            .align(Alignment.CenterVertically)
                    )
                }
                live -> {
                    Box(
                        modifier = Modifier
                            .size(Dimens._4)
                            .clip(CircleShape)
                            .background(AppColors.Red)
                            .align(Alignment.CenterVertically)
                    )

                }
            }
            Text(
                text = matchStatus.toString().uppercaseFirstLetter(),
                modifier = Modifier
                    .align(Alignment.Bottom)
                    .padding(start = Dimens._4),
                style = AppTypography._12.bold()
            )
        }

        ScoreCardTeamUI(
            matchInfo = miniScoreCardInfo.matchInfo,
            scoreCardDetails = scoreCardList[1],
            horizontalAlignment = Alignment.End,
        )
    }
}

@Composable
private fun ScoreCardTeamUI(
    matchInfo: MatchInfo,
    scoreCardDetails: MiniScoreCardDetails,
    horizontalAlignment: Alignment.Horizontal,
    modifier: Modifier = Modifier,
) {

    val teamId = scoreCardDetails.teamId
    val teamInfo = if (teamId.equals(matchInfo.team1.id, true)) {
        matchInfo.team1
    } else {
        matchInfo.team2
    }

    Column(
        horizontalAlignment = horizontalAlignment,
        modifier = modifier,
    ) {
        Text(
            teamInfo.name,
            modifier = Modifier.alpha(0.8f),
            style = AppTypography._12.medium()
        )
        Spacer(modifier = Modifier.height(Dimens._4))

        Row(verticalAlignment = Alignment.CenterVertically) {

            Text(
                scoreCardDetails.score,
                modifier = Modifier,
                style = AppTypography._20.bold()
            )
            if(matchInfo.sportsId==1) {
                Text(
                    "(${scoreCardDetails.overs})",
                    modifier = Modifier.padding(start = Dimens._8),
                    style = AppTypography._12.medium()
                )
            }
        }
        Spacer(modifier = Modifier.height(Dimens._4))
    }
}

@Preview
@Composable
private fun MiniScoreCardUIPreview() {
    MakeMyWinTheme {
        Surface(
            color = MaterialTheme.colors.primary
        ) {
            MiniScorecardUI(
                miniScoreCardInfoState = rememberTaskStateSuccess(value = miniScoreCardInfo),
                matchStatus = live,
                onMyTeamsClicked = {

                }
            )
        }
    }
}
