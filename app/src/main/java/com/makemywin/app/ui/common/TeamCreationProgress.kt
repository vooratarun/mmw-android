package com.makemywin.app.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.makemywin.app.R.drawable
import com.makemywin.app.custom.AppImage
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.TeamCreationProgress.CreateTeam
import com.makemywin.app.ui.common.TeamCreationProgress.JoinContest
import com.makemywin.app.ui.common.TeamCreationProgress.SelectCaptain
import com.makemywin.app.ui.utils.AppGradients
import com.makemywin.app.utils.Dimens

@Composable
fun TeamCreationProgress(
    teamCreationProgress: TeamCreationProgress,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            val (firstSpot, firstDivider, secondSpot, secondDivider, thirdSpot) = createRefs()

            if (teamCreationProgress > CreateTeam)
                CompletedBox(
                    modifier = Modifier.constrainAs(firstSpot) {
                        start.linkTo(parent.start)
                        centerVerticallyTo(parent)
                    }
                )
            else IncompleteBox(
                position = 1,
                highlight = teamCreationProgress == CreateTeam,
                modifier = Modifier
                    .constrainAs(firstSpot) {
                        start.linkTo(parent.start)
                        centerVerticallyTo(parent)
                    },
            )
            Divider(
                color = if (teamCreationProgress > CreateTeam) AppColors.Green95 else AppColors.Gray80,
                thickness = Dimens._2,
                modifier = Modifier
                    .constrainAs(firstDivider) {
                        centerVerticallyTo(parent)
                        start.linkTo(firstSpot.end)
                        end.linkTo(secondSpot.start)
                        width = Dimension.fillToConstraints
                    }
            )
            if (teamCreationProgress > SelectCaptain)
                CompletedBox(
                    modifier = Modifier.constrainAs(secondSpot) {
                        start.linkTo(firstSpot.end)
                        end.linkTo(thirdSpot.start)
                        centerVerticallyTo(parent)
                    }
                )
            else
                IncompleteBox(
                    position = 2,
                    highlight = teamCreationProgress == SelectCaptain,
                    modifier = Modifier.constrainAs(secondSpot) {
                        start.linkTo(firstSpot.end)
                        end.linkTo(thirdSpot.start)
                        centerVerticallyTo(parent)
                    }
                )
            Divider(
                color = if (teamCreationProgress > SelectCaptain) AppColors.Green95 else AppColors.Gray80,
                thickness = Dimens._2,
                modifier = Modifier
                    .constrainAs(secondDivider) {
                        centerVerticallyTo(parent)
                        start.linkTo(secondSpot.end)
                        end.linkTo(thirdSpot.start)
                        width = Dimension.fillToConstraints
                    },
            )
            IncompleteBox(
                position = 3,
                highlight = teamCreationProgress == JoinContest,
                modifier = Modifier.constrainAs(thirdSpot) {
                    end.linkTo(parent.end)
                    centerVerticallyTo(parent)
                }
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens._8),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (teamCreationProgress == CreateTeam) "Create Team" else "Created Team",
                style = AppTypography._12.medium(AppColors.Green5),
                textAlign = TextAlign.Start
            )
            Text(
                text = if (teamCreationProgress == JoinContest) "Selected C & VC" else "Select C & VC",
                style = AppTypography._12.medium(AppColors.Green5),
                textAlign = TextAlign.Center
            )
            Text(
                text = "Join Contest",
                style = AppTypography._12.medium(AppColors.Green5),
                textAlign = TextAlign.End
            )
        }
    }
}

enum class TeamCreationProgress {
    CreateTeam, SelectCaptain, JoinContest
}

@Composable
private fun CompletedBox(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(Dimens._24)
            .background(AppGradients.Green.crossGradient, CircleShape)
    ) {
        AppImage(
            model = painterResource(id = drawable.ic_tick),
            modifier = Modifier.align(Companion.Center)
        )
    }
}

@Composable
private fun IncompleteBox(
    position: Int,
    highlight: Boolean,
    modifier: Modifier = Modifier,
) {
    val borderColor = if (highlight) MaterialTheme.colors.secondary else AppColors.Gray80
    Box(
        modifier = modifier
            .size(Dimens._24)
            .border(BorderStroke(Dimens._1, borderColor), CircleShape)
    ) {
        Text(
            text = position.toString(),
            style = AppTypography._12.semiBold(AppColors.Green5),
            modifier = Modifier.align(Companion.Center)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0x000)
@Composable
private fun TeamCreationPreview1() {
    MakeMyWinTheme {
        Surface(color = MaterialTheme.colors.primary) {
            TeamCreationProgress(CreateTeam)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0x000)
@Composable
private fun TeamCreationPreview2() {
    MakeMyWinTheme {
        Surface(color = MaterialTheme.colors.primary) {
            TeamCreationProgress(SelectCaptain)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0x000)
@Composable
private fun TeamCreationPreview3() {
    MakeMyWinTheme {
        Surface(color = MaterialTheme.colors.primary) {
            TeamCreationProgress(JoinContest)
        }
    }
}