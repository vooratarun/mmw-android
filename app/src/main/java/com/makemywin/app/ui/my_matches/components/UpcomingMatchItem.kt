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
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import com.makemywin.app.models.MatchItem
import com.makemywin.app.models.MatchStatus.upcoming
import com.makemywin.app.models.UpComingMatch
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.home.components.MatchDetailsMyMatches
import com.makemywin.app.utils.Dimens

@Composable
fun UpComingMatchItem(
    upComingMatch: UpComingMatch,
    onMatchClicked: (MatchItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val matchInfo = upComingMatch.matchInfo
    Card(
        elevation = Dimens._12,
        modifier = modifier.padding(vertical = Dimens._6),
        onClick = { onMatchClicked(upComingMatch) }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            MatchItemTop(format = upComingMatch.matchInfo.format)

            Divider(color = AppColors.Green5)
            MatchDetailsMyMatches(
                matchInfo = matchInfo,
                status = upcoming,
                modifier = Modifier.padding(
                    horizontal = Dimens._4,
                    vertical = Dimens._12
                )
            )
            Divider(color = AppColors.Green5)

            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppColors.Green20)
                    .padding(start = Dimens._16, top = Dimens._8, bottom = Dimens._8),
            ) {

                Text(
                    text = "${upComingMatch.numberOfContests} Contests",
                    style = AppTypography._10.medium(),
                    modifier = Modifier.alpha(alpha = .7f)
                )
                Spacer(modifier = Modifier.width(Dimens._16))
                Text(
                    text = "${upComingMatch.numberOfTeams} Teams",
                    style = AppTypography._10.medium(),
                    modifier = Modifier
                        .alpha(alpha = .7f)
                        .padding(end = Dimens._16)
                )

            }
        }
    }
}