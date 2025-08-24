package com.makemywin.app.ui.contests.join_contest.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.boundsInParent
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.R.drawable
import com.makemywin.app.components.AppButton
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.custom.AppImage
import com.makemywin.app.custom.LinearProgressIndicator
import com.makemywin.app.models.ContestGroup
import com.makemywin.app.models.Rank
import com.makemywin.app.preview.sampleContests
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.RoundedCutoutShape
import com.makemywin.app.ui.utils.AppGradients
import com.makemywin.app.utils.Dimens

@Composable
fun JoinContestCard(
    contestGroup: ContestGroup,
    onClick: () -> Unit,
    onPriceDistributionClicked: (List<Rank>) -> Unit,
    modifier: Modifier = Modifier,
) {

    val cornerRadius = 10.dp
    var separatorOffsetY by remember { mutableStateOf<Float?>(null) }
    Card(
        shape = RoundedCutoutShape(separatorOffsetY, cornerRadius),
        modifier = modifier
            .clickable(onClick = onClick)
            .alpha(if (contestGroup.active) 1f else 0.5f),
    ) {
        if(contestGroup.category=="MEGA") {
            TopLabelUI(
                image = drawable.mega_bg,
                label = "Mega Contest"
            )
        } else{
            if(contestGroup.riskType.isNotEmpty()){
                when(contestGroup.riskType){
                    "LOW RISK" -> TopLabelUI(
                        image = drawable.low_risk_bg,
                        label = "LOW RISK"
                    )
                    "HIGH RISK" -> TopLabelUI(
                        image = drawable.high_risk_bg,
                        label = "HIGH RISK"
                    )
                    "MEDIUM RISK" -> TopLabelUI(
                        image = drawable.medium_risk_bg,
                        label = "MEDIUM RISK"
                    )
                }

            }
        }
        Column(
            horizontalAlignment = CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
        ) {

            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(vertical = Dimens._8)
                    .padding(end = Dimens._8),
                verticalAlignment = CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                AppButtonOutlined(
                    onClick = { onPriceDistributionClicked(contestGroup.rankDistribution) },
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

            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens._20, vertical = Dimens._2),
            ) {
                Column(
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Text(
                        text = "Invest",
                        style = AppTypography._12.medium(),
                        modifier = Modifier
                            .alpha(0.7f)
                            .padding(bottom = Dimens._4)
                    )
                    Text(
                        text = "₹${contestGroup.entryFee.getDisplayAmount()}",
                        style = AppTypography._20.semiBold(),
                    )
                }

                Column(
                    modifier = Modifier.align(Alignment.Center)
                ) {
                    Text(
                        text = "Prize pool",
                        style = AppTypography._12.medium(),
                        modifier = Modifier
                            .alpha(0.7f)
                            .padding(bottom = Dimens._4)
                    )
                    Text(
                        text = "₹${contestGroup.prizePool.getDisplayAmount()}",
                        style = AppTypography._20.semiBold(),
                    )
                }

                if (contestGroup.active) {
                    Column(
                        modifier = Modifier.align(Alignment.CenterEnd),
                        horizontalAlignment = CenterHorizontally
                    ) {
                        AppButton(onClick = onClick) {
                            Text(text = "Join")
                        }
                    }

                }
            }

            val progress = contestGroup.filledSpots.toFloat() / contestGroup.maxSpots.toFloat()
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .padding(top = Dimens._6),
                brush = AppGradients.Green.horizontalProgressGradient,
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = Dimens._16, end = Dimens._16, top = Dimens._6),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = CenterVertically
            ) {
                Text(
                    text = if(contestGroup.category=="MEGA"){ "${contestGroup.maxSpots - contestGroup.filledSpots} Spots Left" } else "${if(contestGroup.active) contestGroup.maxSpots - contestGroup.filledSpots else contestGroup.maxSpots} Spots Left",
                    style = AppTypography._12.medium(MaterialTheme.colors.error),
                )
                Text(
                    text = "${contestGroup.maxSpots} Spots",
                    style = AppTypography._12.medium(),
                )

            }

            //Bottom row
            val pathEffect = PathEffect.dashPathEffect(
                intervals = floatArrayOf(10f, 10f),
                phase = 0f,
            )
            Canvas(
                Modifier
                    .fillMaxWidth()
                    .padding(top = Dimens._16)
                    .height(1.dp)
                    .onGloballyPositioned {
                        separatorOffsetY = it.boundsInParent().center.y
                    }
            ) {

                drawLine(
                    color = AppColors.Gray20,
                    start = Offset(0f, 0f),
                    end = Offset(size.width, 0f),
                    pathEffect = pathEffect
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = Dimens._16, end = Dimens._16, top = Dimens._12, bottom = Dimens._8),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = CenterVertically
                ) {
                    FooterLabelUI(
                        text = contestGroup.firstPrize.getDisplayAmountWithCurrency(),
                        image = drawable.first_prize
                    )
                    Spacer(modifier = Modifier.width(Dimens._12))
                    FooterLabelUI(text = "${contestGroup.winnersPercentage}%")
                    Spacer(modifier = Modifier.width(Dimens._12))
                    FooterLabelUI(
                        text = if (contestGroup.maxEntriesAllowed == 1) "Single" else "Upto ${contestGroup.maxEntriesAllowed}",
                        image = if (contestGroup.maxEntriesAllowed == 1) drawable.ic_s else drawable.ic_m
                    )
                }
                if (contestGroup.guaranteed) {
                    Row(
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = drawable.ic_assured),
                            contentDescription = "selector"
                        )
                        Text(
                            modifier = Modifier.padding(start = Dimens._6),
                            text = "Guaranteed",
                            style = AppTypography._10.medium(),
                        )
                    }
                }

            }
        }

    }
}

@Composable
fun TopLabelUI(image: Int, label: String){
    ConstraintLayout(
        modifier = Modifier
            .wrapContentSize()
            .padding(top = Dimens._8)
    ) {
        val (img, text) = createRefs()
        AppImage(
            model = image,
            modifier = Modifier
                .height(Dimens._32)
                .constrainAs(img) {}
        )
        Text(
            text = label,
            modifier = Modifier.constrainAs(text) {
                start.linkTo(img.start)
                end.linkTo(img.end)
                top.linkTo(img.top)
                bottom.linkTo(img.bottom, 4.dp)
            },
            textAlign = TextAlign.Center,
            style = AppTypography._12.medium().copy(color = Color.White)
        )
    }
}

@Composable
fun FooterLabelUI(text: String, image: Int = drawable.ic_trophy){
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = CenterVertically
    ) {
        AppImage(
            model = image,
            modifier = Modifier.size(Dimens._16),
            contentDescription = "selector"
        )
        Text(
            modifier = Modifier.padding(start = Dimens._6),
            text = text,
            style = AppTypography._10.medium(),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun JoinContestCardPreview() {
    MakeMyWinTheme {

        JoinContestCard(
            contestGroup = sampleContests[0],
            onClick = {},
            onPriceDistributionClicked = {},
            modifier = Modifier.padding(Dimens._16)
        )
    }

}