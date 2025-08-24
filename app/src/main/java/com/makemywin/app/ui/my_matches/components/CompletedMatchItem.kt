package com.makemywin.app.ui.my_matches.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.R.drawable
import com.makemywin.app.models.CompletedMatch
import com.makemywin.app.models.MatchItem
import com.makemywin.app.models.MatchStatus.completed
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.home.components.MatchDetailsMyMatches
import com.makemywin.app.utils.Dimens

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun CompletedMatchItem(
    completedMatch: CompletedMatch,
    onMatchClicked: (MatchItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val matchInfo = completedMatch.matchInfo
    Card(
        elevation = Dimens._12,
        modifier = modifier.padding(vertical = Dimens._6),
        onClick = { onMatchClicked(completedMatch) }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            MatchItemTop(format = completedMatch.matchInfo.format)

            Divider(
                color = AppColors.Green5,
                modifier = Modifier.padding(bottom = Dimens._12)
            )
            MatchDetailsMyMatches(
                matchInfo = matchInfo,
                status = completed,
                modifier = Modifier.padding(
                    horizontal = Dimens._4,
                )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                if (completedMatch.miniScoreCard.scoreCardsList.size > 1) {
                    val team1Score = completedMatch.miniScoreCard.scoreCardsList.first()
                    val team2Score = completedMatch.miniScoreCard.scoreCardsList[1]
                    val team1 = if(matchInfo.sportsId ==1) "${team1Score.score} (${team1Score.overs})" else team1Score.score
                    val team2 = if(matchInfo.sportsId ==1) "${team2Score.score} (${team2Score.overs})" else team2Score.score
                    Text(
                        team1,
                        Modifier.padding(horizontal = Dimens._16),
                        style = AppTypography._10,
                    )
                    Text(
                        team2,
                        Modifier.padding(horizontal = Dimens._16),
                        style = AppTypography._10,
                    )
                }
            }
            Divider(
                color = AppColors.Green5,
                modifier = Modifier.padding(top = Dimens._12)
            )

            ConstraintLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppColors.Green20)
                    .padding(horizontal = Dimens._16, vertical = Dimens._8)
            ) {
                val (investedImg, investedText, winImage, winText, teamsRefs, contestsRef) = createRefs()
                Image(
                    painter = painterResource(id = drawable.ic_investment),
                    contentDescription = "selector",
                    modifier = Modifier.constrainAs(investedImg) {
                        centerVerticallyTo(parent)
                        start.linkTo(parent.start)
                    }
                )
                Text(
                    text = "₹${completedMatch.moneyInvested.getDisplayAmount()}",
                    style = AppTypography._10.medium(),
                    modifier = Modifier
                        .alpha(alpha = .75f)
                        .constrainAs(investedText) {
                            centerVerticallyTo(parent)
                            start.linkTo(investedImg.end)
                        }
                        .padding(start = Dimens._4)
                )
                val isUserWinner = completedMatch.moneyWon.amount.toInt() > 0

                Image(
                    painter = painterResource(id = if (isUserWinner) drawable.ic_winner_cash else drawable.ic_loser_cash),
                    contentDescription = "selector",
                    modifier = Modifier
                        .constrainAs(winImage) {
                            centerVerticallyTo(parent)
                            start.linkTo(investedText.end)
                        }
                        .padding(start = Dimens._16)
                )
                Text(
                    text = "₹${completedMatch.moneyWon.getDisplayAmount()}",
                    style = AppTypography._10.medium(color = if(isUserWinner) AppColors.Green100 else AppColors.Black),
                    modifier = Modifier
                        .alpha(alpha = .75f)
                        .constrainAs(winText) {
                            centerVerticallyTo(parent)
                            start.linkTo(winImage.end)
                        }
                        .padding(start = Dimens._4)
                )
                Text(
                    text = "${completedMatch.numberOfContests} Contests",
                    style = AppTypography._10.medium(),
                    modifier = Modifier
                        .alpha(alpha = .75f)
                        .constrainAs(contestsRef) {
                            centerVerticallyTo(parent)
                            end.linkTo(parent.end)
                        }
                )

                Text(
                    text = "${completedMatch.numberOfTeams} Teams",
                    style = AppTypography._10.medium(),
                    modifier = Modifier
                        .alpha(alpha = .75f)
                        .padding(end = Dimens._16)
                        .constrainAs(teamsRefs) {
                            centerVerticallyTo(parent)
                            end.linkTo(contestsRef.start)
                        }
                )

            }

        }
    }
}