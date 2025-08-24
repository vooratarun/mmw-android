package com.makemywin.app.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.models.TeamStatus
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.utils.Dimens

@Composable
fun ScoreLabel(modifier: Modifier = Modifier, text: String, battingStatus: TeamStatus? = null) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier,
    ) {
        when (battingStatus) {
            TeamStatus.playing, null -> {
                Box(
                    modifier = Modifier
                        .size(Dimens._4)
                        .background(MaterialTheme.colors.secondaryVariant, CircleShape),
                )
                Spacer(modifier = Modifier.width(Dimens._4))
            }
            TeamStatus.completed -> {
                Box(
                    modifier = Modifier
                        .size(Dimens._4)
                        .background(AppColors.Gray70, CircleShape)
                )
                Spacer(modifier = Modifier.width(Dimens._4))
            }
            TeamStatus.abandoned, TeamStatus.scheduled -> {}
        }
        Text(
            text = text,
            style = AppTypography._10,
        )
    }
}


@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun ScoreLabelPreview() {
    MakeMyWinTheme {
        ScoreLabel(text = "121/4 (4)", battingStatus = TeamStatus.completed)
    }
}
