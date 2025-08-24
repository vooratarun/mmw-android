package com.makemywin.app.ui.create_team.select_players.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.R
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.preview.sampleSelectedPlayersState
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.create_team.model.SelectedPlayersState
import com.makemywin.app.utils.Dimens

@Composable
fun SelectedPlayerIcons(
    selectedPlayersState: SelectedPlayersState,
    modifier: Modifier = Modifier,
    sportsId: Int = 1,
    onResetButtonClicked: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth(),
    ) {
        val selectedPlayerCounts by selectedPlayersState.selectedPlayerCountsState
        ConstraintLayout(modifier = Modifier.fillMaxWidth()) {
            val (iconsRef, resetRef) = createRefs()
            Row(modifier = Modifier.constrainAs(iconsRef){
                start.linkTo(parent.start)
            }) {

                if (selectedPlayerCounts.totalCount > 0) {
                    PlayerIcons(
                            p1 = selectedPlayerCounts.t1,
                            p2 = selectedPlayerCounts.t2,
                            p3 = selectedPlayerCounts.t3,
                            p4 = selectedPlayerCounts.t4,
                            sportsId = sportsId,
                            isSelected = true,
                            modifier = Modifier
                        )
                    } else {
                        PlayerIcons(
                            p1 = 1,
                            p2 = 3,
                            p3 = 1,
                            p4 = 3,
                            sportsId = sportsId,
                            isSelected = false,
                            modifier = Modifier
                        )
                    }

                }
            Box(modifier = Modifier.constrainAs(resetRef){
                    end.linkTo(parent.end)
                }) {
                AppButtonOutlined(
                    onClick = onResetButtonClicked,
                    contentPadding = PaddingValues(horizontal = Dimens._6),
                    shape = MaterialTheme.shapes.small.copy(CornerSize(Dimens._4)),
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .height(Dimens._24)
                        .alpha(if (selectedPlayerCounts.totalCount > 0) 1f else 0.5f),
                ) {
                    Text(
                        text = stringResource(string.reset),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = AppTypography._12.medium(color = AppColors.White)
                    )
                }
            }
        }
    }
}

@Composable
private fun PlayerIcons(
    p1: Int,
    p2: Int,
    p3: Int,
    p4: Int,
    sportsId: Int = 1,
    isSelected: Boolean,
    modifier: Modifier
) {
    repeat(p1) {
        IconUI(
            painter = getIcon(playerType = 1, sportsId = sportsId),
            isSelected = isSelected,
            modifier = modifier
        )
    }
    repeat(p2) {
        IconUI(
            painter = getIcon(playerType = 2, sportsId = sportsId),
            isSelected = isSelected,
            modifier = modifier
        )
    }
    repeat(p3) {
        IconUI(
            painter = getIcon(playerType = 3, sportsId = sportsId),
            isSelected = isSelected,
            modifier = modifier
        )
    }
    repeat(p4) {
        IconUI(
            painter = getIcon(playerType = 4, sportsId = sportsId),
            isSelected = isSelected,
            modifier = modifier
        )
    }
    repeat(11 - p1 - p2 - p3 - p4) {
        IconUI(
            painter = null,
            isSelected = false
        )
    }
}

@Composable
private fun getIcon(playerType: Int, sportsId: Int): Painter {
    return when(sportsId){
        1 -> {
            when(playerType) {
                1 -> painterResource(id = R.drawable.ic_wicket)
                2 -> painterResource(id = R.drawable.ic_bat)
                3 -> painterResource(id = R.drawable.ic_bat_ball)
                else -> painterResource(id = R.drawable.ic_tennis_ball)
            }
        }
        else -> {
            when(playerType) {
                1 -> painterResource(id = R.drawable.ic_football_gk)
                2 -> painterResource(id = R.drawable.ic_football_mid)
                3 -> painterResource(id = R.drawable.ic_football_def)
                else -> painterResource(id = R.drawable.ic_football_frwd)
            }
        }
    }
}

@Composable
private fun IconUI(
    painter: Painter?,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
) {
    Surface(
        color = if (isSelected) MaterialTheme.colors.secondaryVariant else AppColors.Gray80,
        contentColor = AppColors.White.copy(alpha = if (isSelected) 1f else .6f),
        shape = RoundedCornerShape(Dimens._4),
        modifier = modifier
            .size(Dimens._20),
    ) {
        if (painter != null) {
            Icon(
                painter = painter,
                contentDescription = "",
                modifier = Modifier.padding(Dimens._4)
            )
        }

    }
    Spacer(modifier = Modifier.width(Dimens._2))

}

@Preview(showBackground = true, backgroundColor = 0xff000000, widthDp = 320)
@Composable
private fun SelectedPlayerIconsPreview() {
    MakeMyWinTheme {
        SelectedPlayerIcons(
            selectedPlayersState = sampleSelectedPlayersState,
            onResetButtonClicked = {},
            modifier = Modifier.padding(Dimens._16),
        )
    }

}