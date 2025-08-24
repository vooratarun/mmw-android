package com.makemywin.app.ui.create_team.select_players.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.Player
import com.makemywin.app.models.PlayerPercentageInfo
import com.makemywin.app.models.PlayingStatus
import com.makemywin.app.models.PlayingStatus.inPlaying
import com.makemywin.app.models.PlayingStatus.notInPaying
import com.makemywin.app.preview.samplePlayerList
import com.makemywin.app.preview.samplePlayerPercentageInfoList
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.Label
import com.makemywin.app.utils.Dimens

@Composable
fun SelectPlayerCard(
    player: Player,
    percentageInfo: PlayerPercentageInfo?,
    teamShortName: String,
    selected: State<Boolean>,
    toggleSelection: () -> Unit,
    playingStatus: PlayingStatus,
    modifier: Modifier = Modifier,
) {

    ConstraintLayout(
        modifier = modifier
            .background(if (selected.value) AppColors.SemiTransparentGreen70 else AppColors.Transparent)
            .fillMaxWidth()
            .clickable(onClick = toggleSelection)
            .padding(horizontal = Dimens._24, vertical = Dimens._8)
    ) {
        val (iconRef, creditsRef, pointsRef, imageRef, teamShortRef, infoRef) = createRefs()

        Box(
            modifier = Modifier.constrainAs(iconRef) {
                end.linkTo(parent.end)
                centerVerticallyTo(parent)
            }
        ) {
            val painterRes = if (selected.value)
                drawable.ic_remove_minus
            else
                drawable.ic_add_plus

            val contentDescription = if (selected.value)
                stringResource(string.add)
            else
                stringResource(string.remove)

            Image(
                painter = painterResource(id = painterRes),
                contentDescription = contentDescription,
                modifier = Modifier.size(Dimens._14)
            )
        }

        val creditsMargin = Dimens._8
        Text(
            text = player.credits.toString(),
            style = AppTypography._14.medium(),
            modifier = Modifier.constrainAs(creditsRef) {
                end.linkTo(iconRef.start, margin = creditsMargin)
                centerVerticallyTo(parent)
            }
        )

        Text(
            text = String.format("%02d", percentageInfo?.points?.toInt() ?: 0),
            style = AppTypography._14,
            modifier = Modifier.constrainAs(pointsRef) {
                centerHorizontallyTo(parent, bias = .7f)
                centerVerticallyTo(parent)
            }
        )
        AppImage(
            model = player.imgUrl,
            contentDescription = stringResource(string.player_image),
            modifier = Modifier
                .size(Dimens._40)
                .clip(CircleShape)
                .background(AppColors.Gray20)
                .constrainAs(imageRef) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                }
        )
        Text(
            text = teamShortName.take(5),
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
            playingStatus = playingStatus,
            percentage = percentageInfo,
            modifier = Modifier.constrainAs(infoRef) {
                start.linkTo(imageRef.end)
                top.linkTo(parent.top)
            }
        )

    }
    Divider(color = AppColors.SemiTransparentGrey,
        thickness = 1.dp,
        modifier = Modifier.fillMaxWidth())
}

@Composable
private fun InfoUI(
    player: Player,
    playingStatus: PlayingStatus,
    percentage: PlayerPercentageInfo?,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(horizontal = Dimens._8)) {
        Text(
            text = player.name,
            style = AppTypography._14,
        )
        Text(
            text = "Selected by ${percentage?.selectedPercentage ?: "-"}%",
            style = AppTypography._10.copy(LocalContentColor.current.copy(alpha = .6f)),
            modifier = modifier.padding(vertical = Dimens._2),
        )
        Label(
            text = if(playingStatus==inPlaying)stringResource(string.playing) else if(playingStatus==notInPaying) stringResource(string.not_in_playing) else "",
            dotColor = if(playingStatus==inPlaying) MaterialTheme.colors.secondaryVariant else MaterialTheme.colors.error,
            modifier = modifier.alpha(if(playingStatus==inPlaying || playingStatus==notInPaying)1f else 0f),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun SelectPlayerCardPreview() {
    MakeMyWinTheme {
        Column {
            repeat(4) { index ->
                SelectPlayerCard(
                    player = samplePlayerList[index],
                    percentageInfo = samplePlayerPercentageInfoList[index],
                    teamShortName = "KKR",
                    selected = remember {
                        mutableStateOf(index == 1)
                    },
                    toggleSelection = {},
                    playingStatus = inPlaying,
                )
            }
        }

    }
}