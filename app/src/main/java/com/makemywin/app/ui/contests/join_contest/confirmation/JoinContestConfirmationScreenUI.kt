package com.makemywin.app.ui.contests.join_contest.confirmation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.makemywin.app.components.AppButton
import com.makemywin.app.models.CashInfo
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonBottomSheetScaffold
import com.makemywin.app.ui.utils.AppPathEffects
import com.makemywin.app.ui.wallet.balance_card.BalanceCardUI
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.getDataOrNull
import com.makemywin.app.utils.rememberTaskStateSuccess
import com.makemywin.app.utils.toDisplayString
import java.math.BigDecimal

@Composable
fun JoinConfirmationScreenUI(
    amountToPay: BigDecimal,
    contestCount: Int,
    balanceInfo: State<TaskState<CashInfo>>,
    onJoinClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    CommonBottomSheetScaffold(
        appBar = { AppBar(balanceInfo) },
        body = {
            val walletBalance = balanceInfo.value.getDataOrNull()?.amount ?: BigDecimal.ZERO
            Body(
                amountToPay = amountToPay,
                walletBalance = walletBalance,
            )
        },
        bottomSheetContent = {
            FooterUI(
                numberOfContests = contestCount,
                totalAmount = amountToPay,
                onJoinClick = onJoinClick,
                modifier = Modifier.fillMaxWidth()
            )
        },
        modifier = modifier,
    )
}

@Composable
private fun AppBar(
    balanceInfo: State<TaskState<CashInfo>>,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {
            Text(
                text = "Confirmation",
                style = AppTypography._16.semiBold()
            )
        },
        actions = {
            BalanceCardUI(
                balanceInfoState = balanceInfo,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .padding(end = Dimens.marginScreen),
            )
        },
        modifier = modifier
    )
}

@Composable
private fun Body(
    amountToPay: BigDecimal,
    walletBalance: BigDecimal,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = Dimens._16),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Card(
            modifier = modifier.padding(Dimens._20)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = Dimens._24, bottom = Dimens._16),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Dimens._16),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        modifier = Modifier.alpha(0.7f),
                        text = "Amount to Pay",
                        style = AppTypography._14,
                    )
                    Text(
                        text = "₹ ${amountToPay.toDisplayString()}",
                        style = AppTypography._14.medium(),
                    )

                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Dimens._16, vertical = Dimens._16),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        modifier = Modifier.alpha(0.7f),
                        text = "Wallet Deduction",
                        style = AppTypography._14,
                    )

                    Text(
                        modifier = Modifier.alpha(0.7f),
                        text = "- ₹ ${minOf(walletBalance, amountToPay).toDisplayString()}",
                        style = AppTypography._14.medium(AppColors.Red110),
                    )

                }

                Canvas(
                    modifier = Modifier
                        .height(1.dp)
                        .fillMaxWidth()
                ) {

                    drawLine(
                        color = AppColors.Gray85,
                        start = Offset(0f, 0f),
                        end = Offset(size.width, 0f),
                        pathEffect = AppPathEffects.dottedLine
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = Dimens._12, start = Dimens._16, end = Dimens._16),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        modifier = Modifier.alpha(0.7f),
                        text = "To Pay",
                        style = AppTypography._14,
                    )
                    Text(
                        text = "₹ ${(amountToPay - walletBalance).coerceAtLeast(BigDecimal.ZERO)}",
                        style = AppTypography._14.medium(color = AppColors.Green90),
                    )

                }

            }
        }

        Card(
            modifier = modifier.padding(horizontal = Dimens._20)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Dimens._16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    modifier = Modifier.alpha(0.7f),
                    text = "Remaining Wallet Balance",
                    style = AppTypography._14,
                )
                Text(
                    text = "₹ ${(walletBalance - amountToPay).coerceAtLeast(BigDecimal.ZERO).toDisplayString()}",
                    style = AppTypography._14.medium(),
                )

            }
        }
    }
}

@Composable
private fun FooterUI(
    numberOfContests: Int,
    totalAmount: BigDecimal,
    onJoinClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    ConstraintLayout(
        modifier = modifier.padding(
            top = Dimens._8,
            bottom = Dimens.marginScreen,
            start = Dimens.marginScreen,
            end = Dimens.marginScreen
        )
    ) {

        val (joinButtonRef, totalLabelRef, totalRef) = createRefs()
        val centerGuideline = createGuidelineFromStart(.5f)
        createVerticalChain(totalLabelRef, totalRef, chainStyle = ChainStyle.Spread)
        Text(
            text = "$numberOfContests Contests",
            style = AppTypography._14,
            modifier = Modifier.constrainAs(totalLabelRef) {
                start.linkTo(parent.start)
            }
        )
        Text(
            text = "₹${totalAmount.toDisplayString()}",
            style = AppTypography._20.semiBold(),
            modifier = Modifier.constrainAs(totalRef) {
                start.linkTo(parent.start)
            }
        )

        AppButton(
            onClick = onJoinClick,
            contentPadding = PaddingValues(vertical = Dimens._12),
            modifier = Modifier.constrainAs(joinButtonRef) {
                end.linkTo(parent.end)
                centerVerticallyTo(parent)
                start.linkTo(centerGuideline)
                width = Dimension.fillToConstraints
            }
        ) {
            Text(
                text = "Confirm to join",
                style = AppTypography._14.semiBold(color = Color.White),
            )
        }

    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun JoinConfirmationUIPreview() {
    MakeMyWinTheme {
        JoinConfirmationScreenUI(
            amountToPay = BigDecimal(1000),
            balanceInfo = rememberTaskStateSuccess(value = CashInfo(900)),
            contestCount = 3,
            onJoinClick = {}
        )
    }
}