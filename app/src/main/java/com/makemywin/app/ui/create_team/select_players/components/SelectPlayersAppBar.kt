package com.makemywin.app.ui.create_team.select_players.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.MatchInfo
import com.makemywin.app.models.TeamInfo
import com.makemywin.app.preview.sampleMatchInfo
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.getDataOrNull
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun SelectPlayersMatchInfo(
    matchInfoTaskState: State<TaskState<MatchInfo>>,
    creditsLeft: State<Float>,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.weight(1f)) {
            TeamInfo(
                teamInfo = matchInfoTaskState.value.getDataOrNull()?.team1,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier.align(Alignment.CenterStart)
            )
        }
        CreditsLeftUI(creditsLeft = creditsLeft)
        Box(modifier = Modifier.weight(1f)) {
            TeamInfo(
                teamInfo = matchInfoTaskState.value.getDataOrNull()?.team2,
                horizontalAlignment = Alignment.End,
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }
    }
}

@Composable
private fun TeamInfo(
    teamInfo: TeamInfo?,
    horizontalAlignment: Alignment.Horizontal,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = horizontalAlignment
    ) {
        AppImage(
            model = teamInfo?.imageUrl ?: "",
            contentDescription = teamInfo?.name,
            contentScale = ContentScale.FillHeight,
            modifier = Modifier
                .height(Dimens._40)
        )
        Spacer(modifier = Modifier.height(Dimens._6))
        Text(
            text = teamInfo?.name ?: "1234567890",
            style = AppTypography._10,
        )
    }
}

@Composable
private fun CreditsLeftUI(
    creditsLeft: State<Float>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(string.credits_left),
            style = AppTypography._14.medium()
        )
        Spacer(modifier = Modifier.height(Dimens._8))
        Text(
            text = creditsLeft.value.toString().removeSuffix(".0"),
            style = AppTypography._24.medium(),
            modifier = Modifier.wrapContentSize()
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun SelectPlayersAppBarPreview() {
    MakeMyWinTheme {
        Surface(
            color = MaterialTheme.colors.primary
        ) {
            SelectPlayersMatchInfo(
                matchInfoTaskState = rememberTaskStateSuccess(value = sampleMatchInfo[0]),
                creditsLeft = remember {
                    mutableStateOf(100f)
                },
                modifier = Modifier.padding(Dimens._16)
            )
        }
    }

}
