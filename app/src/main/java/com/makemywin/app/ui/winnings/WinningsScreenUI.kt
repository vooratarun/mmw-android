package com.makemywin.app.ui.winnings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.R
import com.makemywin.app.components.AppButton
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.models.WalletDetailsResponse
import com.makemywin.app.preview.sampleWalletResponse
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.profile.components.UserProfileImage
import com.makemywin.app.ui.utils.AppGradients
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun WinningsScreenUI(
    userName: State<String>,
    walletData: State<TaskState<WalletDetailsResponse>>,
    onWithdrawClick: () -> Unit,
    onAddCashClicked: () -> Unit,
    earnBonusClicked: () -> Unit,
    onAllTransactionsClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(color = MaterialTheme.colors.primary, modifier = Modifier.fillMaxSize()) {
        walletData.Render {
            Column(modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(bottom = Dimens._56)) {
                ConstraintLayout(
                    modifier = modifier.fillMaxSize()
                ) {
                    val (bgRef, userImageReg, historyRef, balanceRef, walletActionRef) = createRefs()

                    UserInfo(
                        userName = userName,
                        walletDetails = it,
                        modifier = Modifier
                            .constrainAs(historyRef) {
                                top.linkTo(bgRef.bottom)
                                centerHorizontallyTo(parent)
                            }
                    )

                    Image(
                        painter = painterResource(id = R.drawable.bg_top_winnings),
                        contentDescription = "background",
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .alpha(0.3f)
                            .constrainAs(bgRef) {
                                top.linkTo(parent.top)
                            }
                    )
                    UserProfileImage(
                        imageUrl = "",
                        modifier = Modifier
                            .constrainAs(userImageReg) {
                                centerAround(bgRef.bottom)
                                centerHorizontallyTo(parent)
                            }
                            .padding(start = Dimens._8)
                            // Set image size to 40 dp
                            .size(Dimens._64)
                            // Clip image to be shaped as a circle
                            .clip(CircleShape)
                    )

                    Card(
                        elevation = Dimens._0,
                        contentColor = MaterialTheme.colors.onPrimary,
                        modifier = Modifier
                            .constrainAs(balanceRef) {
                                top.linkTo(historyRef.bottom)
                            }
                            .padding(
                                end = Dimens.marginScreen,
                                start = Dimens.marginScreen,
                                top = Dimens.marginScreen
                            ),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(AppGradients.Green.horizontalGradient)
                                .padding(horizontal = Dimens._16, vertical = Dimens._20),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.padding(end = Dimens._20)
                            ) {
                                Text(
                                    text = "₹${it.totalBalance.getDisplayAmount()}",
                                    style = AppTypography._24.bold(),
                                )
                                Text(
                                    text = "Total Balance",
                                    style = AppTypography._16.medium(),
                                )
                            }

                            AppButtonOutlined(
                                onClick = {
                                    onAllTransactionsClicked()
                                },
                                contentPadding = PaddingValues(horizontal = Dimens._16, vertical = Dimens._2),
                                modifier = modifier
                                    .height(Dimens._48),
                                border = BorderStroke(
                                    ButtonDefaults.OutlinedBorderSize, AppColors.White
                                )
                            ) {
                                Text(
                                    text = "All Transactions",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = AppTypography._14.semiBold(),
                                )

                                Image(modifier = Modifier.padding(start = Dimens._12),
                                    painter = painterResource(id = R.drawable.ic_right_chevron),
                                    contentDescription = "wallet")
                            }

                        }

                    }

                    WalletCard(
                        walletDetails = it,
                        onWithdrawClick = onWithdrawClick,
                        onAddCashClicked = onAddCashClicked,
                        earnBonusClicked = earnBonusClicked,
                        modifier = Modifier
                            .constrainAs(walletActionRef) {
                                top.linkTo(balanceRef.bottom)
                                centerHorizontallyTo(parent)
                            }
                    )
                }
            }
        }
    }

}

@Composable
private fun UserInfo(
    userName: State<String>,
    walletDetails: WalletDetailsResponse,
    modifier: Modifier = Modifier,
) {
    Card(
        elevation = Dimens._0,
        border = BorderStroke(Dimens._1, AppColors.Gray10),
        backgroundColor = AppColors.BlueishGray,
        modifier = modifier
            .padding(horizontal = Dimens.marginScreen),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = Dimens._8, horizontal = Dimens._16),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {

            Text(
                text = userName.value,
                style = AppTypography._16.medium(),
                modifier = Modifier
                    .padding(top = Dimens._36)
            )

            Divider(
                color = AppColors.Gray80,
                modifier = Modifier
                    .padding(top = Dimens._20)
                    .height(Dimens._1)
                    .fillMaxWidth()
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = Dimens._20),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.Start) {
                    Row {
                        Image(
                            modifier = Modifier.padding(end = Dimens._12),
                            painter = painterResource(id = R.drawable.ic_winnings),
                            contentDescription = "winnings icon"
                        )

                        Column(
                            modifier = Modifier
                        ) {
                            Text(
                                text = "₹ ${walletDetails.lifetimeWinnings.getDisplayAmount()}",
                                style = AppTypography._16.semiBold(),
                            )
                            Text(
                                text = "Lifetime Winnings",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = AppTypography._12.medium(),
                                modifier = Modifier.alpha(0.7f)
                            )
                        }
                    }
                }
                Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.End) {
                    Row {
                        Image(
                            modifier = Modifier.padding(end = Dimens._12),
                            painter = painterResource(id = R.drawable.ic_games_played),
                            contentDescription = "games played icon"
                        )

                        Column {
                            Text(
                                text = walletDetails.gamesPlayed.toString(),
                                style = AppTypography._16.semiBold(),
                            )
                            Text(
                                text = "Games Played",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                style = AppTypography._12.medium(),
                                modifier = Modifier.alpha(0.7f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WalletCard(
    walletDetails: WalletDetailsResponse,
    onWithdrawClick: () -> Unit,
    onAddCashClicked: () -> Unit,
    earnBonusClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        elevation = Dimens._0,
        border = BorderStroke(
            width = Dimens._1,
            color = AppColors.Gray20
        ),
        modifier = modifier
            .padding(Dimens.marginScreen),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.BlueishGray)
                .padding(vertical = Dimens._8),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens._16, vertical = Dimens._16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.padding(end = Dimens._20)
                ) {
                    Text(
                        text = "₹${walletDetails.deposit.getDisplayAmount()}",
                        style = AppTypography._20.semiBold(MaterialTheme.colors.surface),
                    )
                    Text(
                        modifier = Modifier.alpha(0.7f),
                        text = "Deposit",
                        style = AppTypography._14.medium(MaterialTheme.colors.surface),
                    )
                }

                AppButton(
                    onClick = onAddCashClicked,
                    contentPadding = PaddingValues(
                        horizontal = Dimens._24,
                        vertical = Dimens._8
                    ),
                    shape = MaterialTheme.shapes.small.copy(CornerSize(Dimens._4)),

                    ) {
                    Text(
                        text = "Add Cash",
                        style = AppTypography._14.semiBold(color = AppColors.White),
                    )
                }

            }
            Divider(
                color = AppColors.Gray80,
                modifier = Modifier
                    .height(Dimens._1)
                    .fillMaxWidth(0.92f)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Dimens._16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.padding(end = Dimens._20)
                ) {
                    Text(
                        text = "₹${walletDetails.winnings.getDisplayAmount()}",
                        style = AppTypography._20.semiBold(MaterialTheme.colors.surface),
                    )
                    Text(
                        modifier = Modifier.alpha(0.7f),
                        text = "Winnings",
                        style = AppTypography._14.medium(MaterialTheme.colors.surface),
                    )
                }

                AppButton(
                    onClick = onWithdrawClick,
                    contentPadding = PaddingValues(
                        horizontal = Dimens._24,
                        vertical = Dimens._8
                    ),
                    shape = MaterialTheme.shapes.small.copy(CornerSize(Dimens._4)),
                    backgroundBrush = AppGradients.Orange.horizontalGradient
                ) {
                    Text(
                        text = "Withdraw",
                        style = AppTypography._14.semiBold(color = AppColors.Black),
                    )
                }
            }
            Divider(
                color = AppColors.Gray80,
                modifier = Modifier
                    .height(Dimens._1)
                    .fillMaxWidth(0.92f)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens._16, vertical = Dimens._16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.padding(end = Dimens._20)
                ) {
                    Text(
                        text = walletDetails.bonus.getDisplayAmountWithCurrency(),
                        style = AppTypography._20.semiBold(MaterialTheme.colors.surface),
                    )
                    Text(
                        modifier = Modifier.alpha(0.7f),
                        text = "Real Bonus",
                        style = AppTypography._14.medium(MaterialTheme.colors.surface),
                    )
                }

                AppButtonOutlined(
                    onClick = earnBonusClicked,
                    contentPadding = PaddingValues(
                        horizontal = Dimens._20,
                        vertical = Dimens._8
                    ),
                    shape = MaterialTheme.shapes.small.copy(CornerSize(Dimens._4)),
                    border = BorderStroke(
                        ButtonDefaults.OutlinedBorderSize, AppColors.White
                    ),
                ) {
                    Text(
                        text = "Earn Bonus",
                        style = AppTypography._14.semiBold(color = AppColors.White),
                    )
                }

            }

        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun WinningsScreenUIPreview() {
    MakeMyWinTheme {
        WinningsScreenUI(
            userName = rememberMutableState(value = "Tushar Garg"),
            walletData = rememberTaskStateSuccess(sampleWalletResponse),
            onWithdrawClick = {},
            earnBonusClicked = {},
            onAddCashClicked = {},
            onAllTransactionsClicked = {}
        )
    }
}