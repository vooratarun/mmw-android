package com.makemywin.app.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.MyContest
import com.makemywin.app.models.Rank
import com.makemywin.app.preview.myContestItem
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.theme.thin
import com.makemywin.app.ui.common.ContestStatus.completed
import com.makemywin.app.ui.common.ContestStatus.upcoming
import com.makemywin.app.utils.Dimens

@Composable
fun ContestUI(
    myContest: MyContest,
    contestStatus: ContestStatus,
    onJoinMoreClicked: (String) -> Unit, // teamId
    onMyTeamClicked: (String, String) -> Unit, // teamId, teamName
    onLeaderBoardClicked: (String, String) -> Unit, // teamId, contestId
    onPriceDistributionClicked: (List<Rank>) -> Unit, // listOf(ranks)
    modifier: Modifier = Modifier,
) {

        Card(modifier = modifier) {
        Column {
            ContestTopUI(myContest = myContest)

            ContestTableUI(myContest = myContest, contestStatus = contestStatus, onMyTeamClicked = onMyTeamClicked, onJoinMoreClicked = onJoinMoreClicked)

            ContestBottomUI(
                myContest = myContest,
                onLeaderBoardClicked = onLeaderBoardClicked,
                modifier = Modifier.align(Alignment.End),
                onPriceDistributionClicked = onPriceDistributionClicked
            )
        }
    }
}

@Composable
private fun ContestTopUI(
    myContest: MyContest,
    modifier: Modifier = Modifier,
) {

    Row(
        modifier = modifier
            .background(AppColors.Green30)
            .padding(horizontal = Dimens._16, vertical = Dimens._8),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContestKeyValueColumn(label = "Price pool", value = myContest.totalPrize.getDisplayAmountWithCurrency(), modifier = Modifier
            .fillMaxWidth()
            .weight(1f))
        ContestKeyValueColumn(label = "Spots", value = "${myContest.filledSpots}/${myContest.maxSpots}", modifier = Modifier
            .fillMaxWidth()
            .weight(1f))
        ContestKeyValueColumn(label = "Entry Fee", value = myContest.entryFee.getDisplayAmountWithCurrency(), modifier = Modifier
            .fillMaxWidth()
            .weight(1f))
    }
}


@Composable
private fun ContestTableUI(
    myContest: MyContest,
    contestStatus: ContestStatus,
    modifier: Modifier = Modifier,
    onJoinMoreClicked: (String) -> Unit,
    onMyTeamClicked: (String, String) -> Unit,
) {
    if(contestStatus==upcoming){
        ContestTableColumnNameUI(upcoming=true)
        ContestTableContentUI(upcoming = true,myContest = myContest, contestStatus = contestStatus, modifier = modifier, onMyTeamClicked = onMyTeamClicked, onJoinMoreClicked = onJoinMoreClicked)
    }else {
        ContestTableColumnNameUI(upcoming = false)
        ContestTableContentUI(upcoming = false,myContest = myContest, contestStatus = contestStatus, modifier = modifier, onMyTeamClicked = onMyTeamClicked, onJoinMoreClicked = onJoinMoreClicked)
    }
}

@Composable
private fun ContestTableColumnNameUI(
    modifier: Modifier = Modifier,
    upcoming: Boolean,
){
    if(upcoming){
        Row(
            modifier = modifier
                .fillMaxWidth()
                .height(Dimens._24)
                .background(AppColors.Gray10.copy(alpha = 0.25f))
                .padding(horizontal = Dimens._16),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ContestKeyRows(label = "Team name", modifier = Modifier
                .fillMaxWidth()
                .weight(1f), textStyle = AppTypography._12.semiBold())
            ContestKeyRows(label = "Join more", modifier = Modifier
                .fillMaxWidth()
                .weight(1f), textStyle = AppTypography._12.semiBold())
            ContestKeyRows(label = "Preview", modifier = Modifier
                .fillMaxWidth()
                .weight(1f), textStyle = AppTypography._12.semiBold())
        }
    } else {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .height(Dimens._24)
                .background(AppColors.Gray10.copy(alpha = 0.25f))
                .padding(horizontal = Dimens._16),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ContestKeyRows(label = "Team name", modifier = Modifier
                .fillMaxWidth()
                .weight(1f), textStyle = AppTypography._12.semiBold())
            ContestKeyRows(label = "Points", modifier = Modifier
                .fillMaxWidth()
                .weight(1f), textStyle = AppTypography._12.semiBold())
            ContestKeyRows(label = "Rank", modifier = Modifier
                .fillMaxWidth()
                .weight(1f), textStyle = AppTypography._12.semiBold())
        }
    }
}

@Composable
private fun ContestTableContentUI(
    myContest: MyContest,
    contestStatus: ContestStatus,
    modifier: Modifier = Modifier,
    onMyTeamClicked: (String, String) -> Unit,
    onJoinMoreClicked: (String) -> Unit,
    upcoming: Boolean,
){
    if(upcoming){
        myContest.contestTeams.forEachIndexed { index, contestTeam ->
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .height(Dimens._40)
                    .background(if (index % 2 == 0) AppColors.White else AppColors.Gray10.copy(alpha = 0.1f))
                    .padding(horizontal = Dimens._16)
                    .clickable {
                        onMyTeamClicked(contestTeam.id, contestTeam.name)
                    },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                ContestKeyRows(
                    label = contestTeam.name,
                    value = if(contestStatus==completed) contestTeam.winnings.getNonZeroDisplayAmountWithCurrency() else null,
                    textStyle = AppTypography._12.thin(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f))

                AppButton(
                    shape = RoundedCornerShape(Dimens._4),
                    onClick = { onJoinMoreClicked(contestTeam.id) },
                    enabled = true,
                    elevation = ButtonDefaults.elevation(defaultElevation = 0.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .height(height = Dimens._32),
                    contentPadding = PaddingValues(horizontal = Dimens._8, vertical = Dimens._4)
                ) {
                    Text(
                        text = stringResource(string.join_more),
                        style = AppTypography._10.medium(),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.width(Dimens._6))
                    AppImage(
                        model = painterResource(id = drawable.ic_right_arrow),
                        modifier = Modifier.size(
                            width = Dimens._12,
                            height = Dimens._8
                        ),
                    )
                }
                AppButtonOutlined(
                    onClick = { onMyTeamClicked(contestTeam.id, contestTeam.name) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 4.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)
                ) {
                    ContestKeyRows(
                        label = "Preview",
                        textStyle = AppTypography._12.thin(),
                    )
                }
            }
        }
    } else {
        myContest.contestTeams.forEachIndexed { index, contestTeam ->
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .height(Dimens._40)
                    .background(if (index % 2 == 0) AppColors.White else AppColors.Gray10.copy(alpha = 0.1f))
                    .padding(horizontal = Dimens._16)
                    .clickable {
                        onMyTeamClicked(contestTeam.id, contestTeam.name)
                    },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                ContestKeyRows(
                    label = contestTeam.name,
                    value = if(contestStatus==completed) contestTeam.winnings.getNonZeroDisplayAmountWithCurrency() else null,
                    textStyle = AppTypography._12.thin(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f))

                ContestKeyRows(
                    label = contestTeam.teamPoints.toString(),
                    textStyle = AppTypography._12.thin(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f))

                ContestKeyRows(
                    label = contestTeam.getTeamRank(),
                    textStyle = AppTypography._12.thin(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f))
            }
        }
    }

}


@Composable
private fun ContestKeyValueColumn(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            modifier = Modifier.fillMaxWidth(),
            style = AppTypography._12.medium(),
            textAlign = TextAlign.Center,
        )
        Text(
            text = value,
            modifier = Modifier.fillMaxWidth(),
            style = AppTypography._16.semiBold(),
            textAlign = TextAlign.Center,
        )
    }
}


@Composable
private fun ContestKeyRows(
    label: String,
    modifier: Modifier = Modifier,
    value: String? = null,
    textStyle: TextStyle,
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.Center) {
        Text(
            text = label,
            modifier = Modifier.wrapContentSize(),
            style = textStyle
        )
        if(value!=null) {
            Text(
                text = " : Won $value",
                modifier = Modifier.wrapContentSize(),
                style = textStyle.copy(color = AppColors.Green90, fontSize = 12.sp)
            )
        }
    }
}

@Composable
private fun ContestBottomUI(
    myContest: MyContest,
    onLeaderBoardClicked: (String, String) -> Unit,
    onPriceDistributionClicked: (List<Rank>) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(AppColors.Green30)
            .padding(Dimens._8),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppButtonOutlined(
            onClick = { onPriceDistributionClicked(myContest.rankDistribution) },
            contentPadding = PaddingValues(horizontal = Dimens._8, vertical = Dimens._4),
            shape = MaterialTheme.shapes.small.copy(CornerSize(Dimens._4)),
            modifier = modifier
                .wrapContentWidth()
                .height(Dimens._24),
            border = BorderStroke(
                width = ButtonDefaults.OutlinedBorderSize,
                brush = SolidColor(AppColors.Black.copy(alpha = 0.6f))
            ),
        ) {
            Text(text = "Winnings", style = AppTypography._10.medium(color = AppColors.Black.copy(alpha = 0.7f)))
            Spacer(modifier = Modifier.width(Dimens._8))
            AppImage(model = painterResource(id = drawable.ic_down_arrow))
        }
        Spacer(modifier = Modifier.width(Dimens._16))
        /**
         * If match not yet started, allow user to JOIN more contests,
         * If match started then show {Leaderboard} option and hide {Join More} option
         */

        AppButtonOutlined(
            onClick = {
                onLeaderBoardClicked(myContest.getTeamId(0), myContest.contestId)
            },
            contentPadding = PaddingValues(horizontal = Dimens._8, vertical = Dimens._4),
            shape = MaterialTheme.shapes.small.copy(CornerSize(Dimens._4)),
            modifier = modifier
                .height(Dimens._24),
            border = BorderStroke(
                width = ButtonDefaults.OutlinedBorderSize,
                brush = SolidColor(AppColors.BlackLight)
            ),
        ) {
            Text(
                text = stringResource(string.leaderboard),
                style = AppTypography._10.medium(color = AppColors.BlackLight)
            )
        }

        Spacer(modifier = Modifier.width(Dimens._8))

    }
}

@Preview
@Composable
fun ContestUIPreview() {

    MakeMyWinTheme {
        ContestUI(
            myContest = myContestItem,
            contestStatus = upcoming,
            onJoinMoreClicked = {},
            onMyTeamClicked = { _,_ -> },
            onLeaderBoardClicked = { _, _ -> },
            onPriceDistributionClicked = {}
        )
    }
}

enum class ContestStatus {
    completed, upcoming, live
}