package com.makemywin.app.ui.contests.join_contest.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.AlertDialog
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.makemywin.app.models.Rank
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens

@Composable
fun RankDistributionUI(
    show : Boolean,
    rankDistribution: List<Rank>,
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit
) {
    if(show) {
        AlertDialog(
            modifier = Modifier.padding(Dimens.marginScreen),
            title = {
                Text(
                    text = "Prize distribution",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            },
            onDismissRequest = onDismissRequest,
            text = {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = Dimens._16, vertical = Dimens._8)) {
                        Text(
                            text = "Rank",
                            style = AppTypography._14.semiBold(color = AppColors.Green100),
                            modifier = modifier.weight(1f),
                            textAlign = TextAlign.Start
                        )
                        Text(
                            text = "Prize",
                            style = AppTypography._14.semiBold(color = AppColors.Green100),
                            modifier = modifier.weight(1f),
                            textAlign = TextAlign.End
                        )
                    }
                    rankDistribution.forEach { rank ->
                        Row(verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = Dimens._16, vertical = Dimens._4)) {
                            Text(
                                text = rank.getRankRange(),
                                modifier = modifier.weight(1f),
                                textAlign = TextAlign.Start
                            )
                            Text(
                                text = rank.getRankPrice(),
                                modifier = modifier.weight(1f),
                                textAlign = TextAlign.End
                            )
                        }
                    }
                }
            },
            buttons = {
                Text(
                    text = "Close",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = Dimens.marginScreen, bottom = Dimens.marginScreen)
                        .clickable {
                            onDismissRequest()
                        },
                    textAlign = TextAlign.End
                )
            }
        )
    }
}