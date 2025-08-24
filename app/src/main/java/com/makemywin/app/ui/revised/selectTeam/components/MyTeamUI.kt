package com.makemywin.app.ui.revised.selectTeam.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.MyTeamDisplayItem
import com.makemywin.app.preview.myTeamDisplayItem
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.playground.PlayerUI
import com.makemywin.app.ui.contests.join_contest.components.CircularCheckBox
import com.makemywin.app.ui.contests.join_contest.components.RoundedCheckBox
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState

@Composable
fun MyTeamUI(
    myTeamDisplayItem: MyTeamDisplayItem,
    onMyTeamClicked: (MyTeamDisplayItem) -> Unit,
    isChecked: State<Boolean>,
    toggleSelection: () -> Unit,
    checkboxVisible: State<Boolean>,
    maxEntriesAllowed: MutableState<Int>,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Card(
            modifier = Modifier.weight(0.8f),
            contentColor = MaterialTheme.colors.onPrimary,
            onClick = {
                onMyTeamClicked(myTeamDisplayItem)
            }
        ) {
            Column {
                MyTeamTopUI(
                    myTeamDisplayItem = myTeamDisplayItem,
                )
                MyTeamBottomUI(
                    myTeamDisplayItem = myTeamDisplayItem,
                )
            }
        }
        Spacer(modifier = Modifier.width(Dimens._12))
        val alpha = if(checkboxVisible.value) 1f else 0f
        if(maxEntriesAllowed.value>1){
            RoundedCheckBox(
                checked = isChecked.value,
                onCheckedChange = {
                    if (checkboxVisible.value) {
                        toggleSelection()
                    }
                },
                modifier = Modifier.alpha(alpha)
            )
        }
        else {
            CircularCheckBox(
                checked = isChecked.value,
                onCheckedChange = {
                    if (checkboxVisible.value) {
                        toggleSelection()
                    }
                },
                modifier = Modifier.alpha(alpha)
            )
        }
    }
}

@Composable
private fun MyTeamTopUI(
    myTeamDisplayItem: MyTeamDisplayItem,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(AppColors.Green100)
            .padding(horizontal = Dimens._8),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = myTeamDisplayItem.name.uppercase(),
            style = AppTypography._12.medium(),
            modifier = Modifier
                .weight(1f)
                .padding(
                    horizontal = Dimens._8,
                    vertical = Dimens._6,
                ),
        )
        AppImage(
            model = painterResource(id = R.drawable.ic_right_arrow),
            contentDescription = "Right Arrow",
            modifier = Modifier.padding(end = Dimens._8),
        )
    }
}

@Composable
fun MyTeamBottomUI(
    myTeamDisplayItem: MyTeamDisplayItem,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    listOf(
                        Color(0xff009a11),
                        Color(0xff00740c)
                    )
                )
            )
    ) {
        AppImage(
            model = painterResource(id = R.drawable.bg_my_teams), contentDescription = "",
            modifier = Modifier
                .alpha(.06f)
                .matchParentSize(),
            contentScale = ContentScale.FillBounds
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens._16)
        ) {
            PlayerUI(
                name = myTeamDisplayItem.captainInfo.playerName,
                imageUrl = myTeamDisplayItem.captainInfo.imageURL,
                labelText = " C ",
                modifier = Modifier
                    .weight(0.25f)
                    .padding(end = Dimens._16),
                color = MaterialTheme.colors.background,
            )
            MyTeamMiddleUI(
                myTeamDisplayItem = myTeamDisplayItem,
                modifier = Modifier
                    .weight(0.5f)
            )
            PlayerUI(
                name = myTeamDisplayItem.viceCaptainInfo.playerName,
                imageUrl = myTeamDisplayItem.viceCaptainInfo.imageURL,
                labelText = "VC",
                modifier = Modifier
                    .fillMaxWidth(0.25f)
                    .padding(start = Dimens._16),
                color = MaterialTheme.colors.primary
            )
        }
    }

}

@Composable
fun MyTeamMiddleUI(
    myTeamDisplayItem: MyTeamDisplayItem,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .border(
                width = Dimens._1,
                color = LocalContentColor.current,
                shape = MaterialTheme.shapes.medium,
            )
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Dimens._4)
        ) {
            myTeamDisplayItem.selectedTeamPlayersCount.forEach { team ->
                Text(
                    text = "${team.teamName} (${team.selectedPlayersCount})",
                    style = AppTypography._12.medium()
                )
            }
        }
        Divider(color = LocalContentColor.current)
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Dimens._4)
        ) {
            myTeamDisplayItem.roleAndNumberOfPlayersMap.forEach { (role, count) ->
                if(count!=0) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = role.uppercase(),
                            style = AppTypography._10.medium()
                        )
                        Spacer(modifier = Modifier.height(Dimens._4))
                        Text(
                            text = count.toString(),
                            style = AppTypography._14.medium()
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun MyTeamUIPreview() {
    MakeMyWinTheme {
        MyTeamUI(
            myTeamDisplayItem = myTeamDisplayItem,
            onMyTeamClicked = {},
            isChecked = rememberMutableState(value = false),
            toggleSelection = {},
            maxEntriesAllowed = rememberMutableState(value = 1),
            checkboxVisible = rememberMutableState(value = false)
        )
    }
}