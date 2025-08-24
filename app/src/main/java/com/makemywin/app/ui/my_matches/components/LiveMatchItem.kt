package com.makemywin.app.ui.my_matches.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import com.makemywin.app.models.LiveMatch
import com.makemywin.app.models.MatchItem
import com.makemywin.app.models.MatchStatus.live
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.ScoreLabel
import com.makemywin.app.ui.home.components.MatchDetailsMyMatches
import com.makemywin.app.utils.Dimens

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun LiveMatchItem(
    liveMatch: LiveMatch,
    onMatchClicked: (MatchItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val matchInfo = liveMatch.matchInfo
    Card(
        elevation = Dimens._12,
        modifier = modifier.padding(vertical = Dimens._6),
        onClick = { onMatchClicked(liveMatch) }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            MatchItemTop(format = liveMatch.matchInfo.format)

            Divider(
                color = AppColors.Green5,
                modifier = Modifier.padding(bottom = Dimens._12)
            )
            MatchDetailsMyMatches(
                matchInfo = matchInfo,
                status = live,
                modifier = Modifier.padding(
                    horizontal = Dimens._4,
                )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = Dimens._4),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (liveMatch.miniScoreCard.scoreCardsList.isNotEmpty()) {
                    val team1Score = liveMatch.miniScoreCard.scoreCardsList.first()
                    val team2Score = liveMatch.miniScoreCard.scoreCardsList[1]
                    val team1 = if(matchInfo.sportsId ==1) "${team1Score.score} (${team1Score.overs})" else team1Score.score
                    val team2 = if(matchInfo.sportsId ==1) "${team2Score.score} (${team2Score.overs})" else team2Score.score
                    ScoreLabel(
                        Modifier.padding(horizontal = Dimens._12),
                        team1,
                        liveMatch.miniScoreCard.scoreCardsList[0].status
                    )
                    ScoreLabel(
                        Modifier.padding(horizontal = Dimens._12),
                        team2,
                        liveMatch.miniScoreCard.scoreCardsList[1].status
                    )
                }
            }
            Divider(
                color = AppColors.Green5,
                modifier = Modifier.padding(top = Dimens._12)
            )

            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppColors.Green20)
                    .padding(start = Dimens._16, top = Dimens._8, bottom = Dimens._8),
            ) {
                Text(
                    text = "${liveMatch.numberOfContests} Contests",
                    style = AppTypography._10.medium(),
                    modifier = Modifier.alpha(alpha = .7f)
                )
                Spacer(modifier = Modifier.width(Dimens._16))
                Text(
                    text = "${liveMatch.numberOfTeams} Teams",
                    style = AppTypography._10.medium(),
                    modifier = Modifier
                        .alpha(alpha = .7f)
                        .padding(end = Dimens._16)
                )

            }
        }
    }
}