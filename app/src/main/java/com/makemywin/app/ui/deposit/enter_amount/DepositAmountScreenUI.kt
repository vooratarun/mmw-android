package com.makemywin.app.ui.deposit.enter_amount

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Divider
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.custom.AppImage
import com.makemywin.app.custom.CircularProgressIndicator
import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.CashbackItem
import com.makemywin.app.preview.sampleCashbackItems
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.deposit.enter_amount.components.CashbackItemUI
import com.makemywin.app.ui.utils.dashedBorder
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess

@Composable
fun DepositScreenUI(
    cashbackListState: State<TaskState<List<CashbackItem>>>,
    totalBalanceState: State<TaskState<CashInfo>>,
    amount: String,
    loadingState: State<Boolean>,
    startDeposit: suspend (Int) -> Unit,
) {
    val amountState = rememberMutableState(value = if(amount.toInt() > 0) amount else "100")
    val errorState = rememberMutableState(value = false)
    Scaffold(
        topBar = {
            AppBar(totalBalanceState = totalBalanceState)
        },
        backgroundColor = MaterialTheme.colors.primary
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(Dimens.marginScreen)
        ) {
            EnterAmount(
                amount = amountState,
                showError = errorState.value,
                onAmountChanged = {
                    if(it.isNotEmpty()) {
                        if (it.toBigInteger() < amount.toBigInteger()) {
                            errorState.value = true
                            amountState.value = amount
                        } else {
                            errorState.value = false
                            amountState.value = it
                        }
                    }
                },
                modifier = Modifier.padding(vertical = Dimens._24),
            )
            CashbackItems(
                cashbackListState = cashbackListState,
                selectedAmount = amountState,
                changeAmount = {
                    if(it < amount.toInt())
                        amountState.value = amount
                    else
                        amountState.value = it.toString()
                },
            )
            val shape = RoundedCornerShape(10)
            Row(modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colors.secondary.copy(alpha = .1f),
                    shape = shape
                )
                .dashedBorder(
                    width = Dimens._1,
                    color = MaterialTheme.colors.secondaryVariant,
                    shape = shape,
                    on = Dimens._2,
                    off = Dimens._2,
                )
                .padding(Dimens._16),
                verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = drawable.ic_info_warning),
                    contentDescription = "info",
                    modifier = Modifier.size(
                        width = Dimens._24,
                        height = Dimens._24
                    ))
                Text(text = stringResource(id = string.deposit_cash_warning),
                    style = AppTypography._12.normal(color = MaterialTheme.colors.onPrimary).copy(lineHeight = 20.sp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = Dimens._16))
            }
            Box(modifier = Modifier.weight(1f))

            AppButton(
                onClick = {
                    if (!loadingState.value) {
                        startDeposit(amountState.value.toInt())
                    }
                },
                enabled = (amountState.value.toIntOrNull() ?: 0) > 0,
                contentPadding = PaddingValues(Dimens._12),
                modifier = Modifier.fillMaxWidth(),
            ) {
                if (loadingState.value) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(Dimens._20),
                        strokeWidth = Dimens._2
                    )
                } else {
                    val amountText = if (amountState.value.isBlank())
                        "" else "₹${amountState.value}"
                    Text(
                        text = stringResource(id = string.proceed_to_add_amount, amountText),
                        style = AppTypography._16.semiBold().copy(color = AppColors.Black),
                    )
                }
            }
            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally)
                    .padding(vertical = Dimens._20),
                painter = painterResource(id = drawable.ic_features_dark),
                contentDescription = "winnings icon"
            )
        }
    }
}

@Composable
private fun CashbackItems(
    cashbackListState: State<TaskState<List<CashbackItem>>>,
    selectedAmount: State<String>,
    changeAmount: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    cashbackListState.Render { items ->
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(bottom = Dimens._24),
        ) {
            items.forEach { item ->
                val isSelected = remember {
                    derivedStateOf {
                        item.amount.getDisplayAmount() ==
                            selectedAmount.value
                    }
                }
                CashbackItemUI(
                    cashbackItem = item,
                    modifier = Modifier.weight(1f),
                    isSelected = isSelected,
                    onClick = {
                        changeAmount(item.amount.amount.toInt())
                    },
                )
            }
        }
    }
}

@Composable
private fun AppBar(
    totalBalanceState: State<TaskState<CashInfo>>,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {
            Text(
                text = stringResource(id = string.add_cash)
            )
        },
        actions = {
            totalBalanceState.Render {
                Column(
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.padding(horizontal = Dimens.marginScreen)
                ) {
                    Text(
                        modifier = Modifier
                            .alpha(0.7f),
                        text = stringResource(string.total_balance),
                        style = AppTypography._12.normal(color = MaterialTheme.colors.onPrimary)
                    )
                    Row {
                        Text(
                            text = "₹${it.getDisplayAmount()}",
                            style = AppTypography._12.semiBold(color = MaterialTheme.colors.onPrimary)
                        )
                        AppImage(
                            model = painterResource(id = drawable.ic_wallet),
                            modifier = Modifier.padding(start = Dimens._6)
                        )
                    }

                }
            }
        },
        modifier = modifier
    )
}

@Composable
private fun EnterAmount(
    amount: State<String>,
    showError: Boolean,
    onAmountChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    Column(modifier = modifier) {
        Text(
            text = stringResource(string.enter_amount),
            style = AppTypography._12.normal(
                color = LocalContentColor.current.copy(alpha = .7f)
            )
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "₹",
                style = AppTypography._24.bold(
                    color = LocalContentColor.current.copy(alpha = .7f)
                ),
                modifier = Modifier.padding(end = Dimens._8)
            )
            BasicTextField(
                value = amount.value,
                onValueChange = {
                    onAmountChanged(it.filter { char -> char.isDigit() })
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        keyboardController?.hide()
                    }
                ),
                textStyle = AppTypography._24.bold(color = LocalContentColor.current),
                cursorBrush = SolidColor(LocalContentColor.current),
                singleLine = true,
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = Dimens._4)
            )
        }
        Divider(
            modifier = Modifier.padding(top = Dimens._4),
            color = LocalContentColor.current.copy(alpha = .7f)
        )
        Text(
            text = "For selected contest, minimum amount to be added is ₹${amount.value}",
            style = AppTypography._12.normal(color = AppColors.Red100),
            modifier = Modifier.alpha(if(showError) 0.7f else 0f).padding(top = Dimens._8),
        )
    }

}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
internal fun DepositScreenUIPreview() {
    MakeMyWinTheme {
        DepositScreenUI(
            cashbackListState = rememberTaskStateSuccess(
                value = sampleCashbackItems
            ),
            totalBalanceState = rememberTaskStateSuccess(value = CashInfo(1000)),
            startDeposit = {},
            loadingState = rememberMutableState(value = false),
            amount = "10"
        )
    }
}
