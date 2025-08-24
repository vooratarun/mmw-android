package com.makemywin.app.ui.create_team.team_overview.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.tooling.preview.Preview
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.makemywin.app.R
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.Player
import com.makemywin.app.models.PlayerPercentageInfo
import com.makemywin.app.models.displayString
import com.makemywin.app.preview.samplePlayerList
import com.makemywin.app.preview.samplePlayerPercentageInfoList
import com.makemywin.app.preview.sampleSelectedPlayersState
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState
import java.util.Locale

@Composable
fun SelectCaptainVCCard(
    playersTeamMap: Map<String,String>,
    player: Player,
    percentageInfo: PlayerPercentageInfo?,
    onCaptainChanged: (id: String) -> Unit,
    onViceCaptainChanged: (id: String) -> Unit,
    isCaptain: State<Boolean>,
    isVc: State<Boolean>,
    modifier: Modifier = Modifier,
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens._24, vertical = Dimens._8)
    ) {
        val (vCRef, CRef, pointsRef, imageRef, teamShortRef, infoRef) = createRefs()
        val viceCapStartGuideline = createGuidelineFromStart(0.9f)
        Column(modifier = Modifier
            .constrainAs(vCRef) {
                width = Dimension.fillToConstraints
                start.linkTo(viceCapStartGuideline)
                end.linkTo(parent.end)
                centerVerticallyTo(parent)
            }
        ) {
            SelectableCircle(
                text = "VC",
                selected = isVc.value,
                modifier = Modifier
                    .align(CenterHorizontally).clickable(onClick = { onViceCaptainChanged(player.id) })
            )
            Text(
                text = "${percentageInfo?.viceCaptainPercentage ?: ""}%",
                style = AppTypography._10,
                modifier = Modifier
                    .align(CenterHorizontally)
                    .padding(top = Dimens._2)
                    .alpha(alpha = .75f)
            )
        }

        val capStartGuideline = createGuidelineFromStart(0.7f)
        Column(modifier = Modifier
            .constrainAs(CRef) {
                width = Dimension.fillToConstraints
                start.linkTo(capStartGuideline)
                end.linkTo(viceCapStartGuideline)
                centerVerticallyTo(parent)
            }
        ) {
            SelectableCircle(
                text = " C ",
                selected = isCaptain.value,
                modifier = Modifier
                    .align(CenterHorizontally).clickable(onClick = { onCaptainChanged(player.id) })
            )

            Text(
                text = "${percentageInfo?.captainPercentage ?: ""}%",
                style = AppTypography._10,
                modifier = Modifier
                    .align(CenterHorizontally)
                    .padding(top = Dimens._2)
                    .alpha(alpha = .75f)
            )
        }

        Text(
            text = String.format("%02d", percentageInfo?.points?.toInt() ?: 0),
            style = AppTypography._14,
            modifier = Modifier.constrainAs(pointsRef) {
                centerHorizontallyTo(parent, bias = .6f)
                centerVerticallyTo(parent)
            }
        )
        AppImage(
            model = player.imgUrl,
            contentDescription = stringResource(R.string.player_image),
            modifier = Modifier
                .size(Dimens._36)
                .clip(CircleShape)
                .background(AppColors.Gray20)
                .constrainAs(imageRef) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                }
        )
        Text(
            text = playersTeamMap[player.id] ?:"",
            style = AppTypography._10.medium(),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .background(
                    color = MaterialTheme.colors.secondary,
                    shape = RoundedCornerShape(Dimens._4),
                )
                .defaultMinSize(minWidth = Dimens._24)
                .padding(horizontal = Dimens._4)
                .constrainAs(teamShortRef) {
                    centerHorizontallyTo(imageRef)
                    centerAround(imageRef.bottom)
                }
        )

        InfoUI(
            player = player,
            modifier = Modifier.constrainAs(infoRef) {
                start.linkTo(imageRef.end)
                top.linkTo(parent.top)
            }
        )

    }
}

@Composable
private fun InfoUI(
    player: Player,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(
        horizontal = Dimens._8,
        vertical = Dimens._2,
    )) {
        Text(
            text = player.name,
            style = AppTypography._12,
        )
        Text(
            text = player.role.displayString.uppercase(),
            style = AppTypography._12.copy(LocalContentColor.current.copy(alpha = .6f)),
        )
    }
}

@Composable
private fun SelectableCircle(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
) {
    val textColor = if (selected)
        MaterialTheme.colors.surface
    else
        MaterialTheme.colors.primary

    val backgroundColor = if (selected)
        MaterialTheme.colors.secondaryVariant
    else
        Color.Transparent

    val borderColor = if (selected)
        MaterialTheme.colors.secondaryVariant
    else
        MaterialTheme.colors.primary

    val shape = RoundedCornerShape(50)
    Text(
        text = text,
        color = textColor,
        style = AppTypography._10.semiBold(),
        textAlign = TextAlign.Center,
        modifier = Modifier
            .clip(shape)
            .then(modifier)
            .background(
                color = backgroundColor,
                shape = shape
            )
            .border(
                width = Dimens._1,
                color = borderColor,
                shape = shape
            )
            .padding(
                horizontal = Dimens._4,
                vertical = Dimens._4
            )
    )
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun SelectCaptainVCPreview() {
    MakeMyWinTheme {
        Column {

            SelectCaptainVCCard(
                player = samplePlayerList[0],
                percentageInfo = samplePlayerPercentageInfoList[0],
                onCaptainChanged = {},
                onViceCaptainChanged = {},
                isCaptain = rememberMutableState(value = false),
                isVc = rememberMutableState(value = true),
                playersTeamMap = sampleSelectedPlayersState.playersTeamMap
            )

        }

    }
}