package com.makemywin.app.ui.withdraw

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.models.VerifyUPIResponse
import com.makemywin.app.models.WalletDetailsResponse
import com.makemywin.app.models.WithdrawResponse
import com.makemywin.app.preview.sampleWalletResponse
import com.makemywin.app.preview.sampleWithdrawResponse
import com.makemywin.app.preview.sampleWithdrawResponseWithNoHighlight
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.utils.dashedBorder
import com.makemywin.app.ui.utils.roundToTwoDecimal
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.ui.withdraw.WithdrawSheetState.None
import com.makemywin.app.ui.withdraw.WithdrawSheetState.WithdrawStarted
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.getDataOrNull
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.max
import kotlin.math.roundToInt

@Composable
fun WithdrawScreenUI(
    modifier: Modifier = Modifier,
    walletData: State<TaskState<WalletDetailsResponse>>,
    withdrawData: State<TaskState<WithdrawResponse>>,
    withdrawCheckPassed: State<Boolean>,
    verificationState: State<VerifyUPIResponse>,
    onAmountChange: (String) -> Unit,
    onVerifyClicked: suspend () -> Unit,
    amountState: State<String>,
    onUpiChange: (String) -> Unit,
    upiState: State<String>,
    onWithdrawClicked: suspend (String) -> Unit,
) {

    val bottomSheetState = rememberMutableState(value = None)
    val coroutineScope = rememberCoroutineScope()

    val netAmount = remember(amountState, withdrawData) {
        derivedStateOf {
            val deductPercentage = withdrawData.value.getDataOrNull()?.deductPercentage ?: 0f
            val withdrawAmount = amountState.value.toIntOrNull() ?: 0
            val feeAmount = ((deductPercentage / 100.0) * withdrawAmount)
                .roundToTwoDecimal()
            withdrawAmount - feeAmount
        }
    }
    if(withdrawCheckPassed.value){
        bottomSheetState.value = WithdrawStarted
    }
    Scaffold(
        backgroundColor = MaterialTheme.colors.primary,
        topBar = {
            AppBar(walletData = walletData)
        },
        modifier = modifier
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Dimens.marginScreen),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            withdrawData.Render {

                val withdrawRange = remember(it) {
                    //Min max amount text
                    val maximumAmount = it.maxAmount.amount.toFloat()
                    val minAmount = it.minAmount.amount.toFloat()
                    val balanceAmount = it.winnings.amount.toFloat()
                    minAmount.rangeTo(max(maximumAmount, balanceAmount))
                }

                //amount header text
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = Dimens._12)
                        .alpha(0.7f),
                    text = "Slide or Enter Custom Amount",
                    textAlign = TextAlign.Start,
                    style = AppTypography._12.normal(color = MaterialTheme.colors.onPrimary)
                )

                //Amount selection slider and text
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = Dimens._12)) {
                    val textStyle = AppTypography._24.semiBold(
                        color = AppColors.White
                    )
                    Text(
                        text = "₹",
                        style = textStyle,
                    )
                    Spacer(modifier = Modifier.requiredWidth(Dimens._8))
                    Box {
                        val focusRequester = remember { FocusRequester() }
                        val focusManager = LocalFocusManager.current
                        BasicTextField(
                            value = amountState.value,
                            onValueChange = { value ->
                                if ((value.toIntOrNull() ?: 0) < withdrawRange.endInclusive.toInt()) {
                                    onAmountChange(value.filter { char -> char.isDigit() })
                                } else {
                                    onAmountChange(withdrawRange.endInclusive.toInt().toString())
                                }
                            },
                            singleLine = true,
                            cursorBrush = SolidColor(MaterialTheme.colors.secondary),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number,
                                imeAction = ImeAction.Done,
                            ),
                            keyboardActions = KeyboardActions(onDone = {
                                focusManager.clearFocus()
                            }),
                            textStyle = textStyle,
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusRequester(focusRequester),
                        )

                    }

                }

                Divider(
                    color = AppColors.Gray70,
                    modifier = Modifier
                        .padding(top = Dimens._4)
                        .height(Dimens._1)
                        .fillMaxWidth()
                )


                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = Dimens._6),
                    text = it.withdrawMessage,
                    textAlign = TextAlign.Start,
                    style = AppTypography._12.normal(color = MaterialTheme.colors.onPrimary)
                )

                //Slider
                Slider(
                    value = amountState.value.toFloatOrNull() ?: 0f,
                    onValueChange = { changedValue ->
                        onAmountChange(changedValue.toInt().toString())
                    },
                    valueRange = withdrawRange,
                    enabled = true,
                    colors = SliderDefaults.colors(
                        activeTrackColor = AppColors.Green90,
                        inactiveTrackColor = AppColors.Gray85,
                        thumbColor = AppColors.Green90,
                    ),
                )

                //slider range text ₹1 - ₹100
                Row {
                    Text(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(bottom = Dimens._12)
                            .alpha(0.7f),
                        text = "₹" + withdrawRange.start.toInt(),
                        textAlign = TextAlign.Start,
                        style = AppTypography._14.normal(color = MaterialTheme.colors.onPrimary)
                    )
                    Text(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(bottom = Dimens._12)
                            .alpha(0.7f),
                        text = "₹" + withdrawRange.endInclusive.toInt(),
                        textAlign = TextAlign.End,
                        style = AppTypography._14.normal(color = MaterialTheme.colors.onPrimary)
                    )
                }

                if(it.withdrawHighlightMessage.isNotEmpty()) {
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
                            painter = painterResource(id = drawable.ic_withdrawal_highlight),
                            contentDescription = "withdraw highlight icon",
                            modifier = Modifier.size(
                                width = Dimens._24,
                                height = Dimens._24
                            ))
                        Text(text = it.withdrawHighlightMessage,
                            style = AppTypography._12.normal(color = MaterialTheme.colors.onPrimary).copy(lineHeight = 20.sp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = Dimens._16))
                    }
                    Spacer(modifier = Modifier.height(Dimens._16))
                }

                //Withdraw details box
                WidthDrawBox(
                    withdrawAmountState = remember {
                        derivedStateOf {
                            amountState.value.toIntOrNull() ?: 0
                        }
                    },
                    netAmountState = netAmount,
                    modifier = Modifier.padding()
                )

                val uriHandler = LocalUriHandler.current
                val tncUrl = stringResource(id = string.tnc_url)

                //T&C text
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = Dimens._8)
                        .alpha(0.7f)
                        .clickable {
                            uriHandler.openUri(Uri
                                .parse(tncUrl)
                                .toString())
                        },
                    text = "A ${it.deductPercentage}% charge is applicable on all withdrawals as mentioned in the T&C",
                    textAlign = TextAlign.Start,
                    style = AppTypography._12.normal(color = MaterialTheme.colors.onPrimary)
                )
                // UPI Image
                if (it.isUpiVerified.not()) {
                    Image(
                        painterResource(id = drawable.ic_upi),
                        contentDescription = "upi",
                        modifier = Modifier
                            .padding(top = Dimens._16)
                            .fillMaxWidth(),
                        alignment = Alignment.TopStart
                    )

                    //UPI id card
                    Card(
                        modifier = Modifier.padding(top = Dimens._12),
                        border = BorderStroke(
                            width = Dimens._1,
                            color = AppColors.Gray10
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(AppColors.BlueishGray)
                                .padding(vertical = Dimens._2),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {

                            val focusRequester = remember { FocusRequester() }
                            val focusManager = LocalFocusManager.current
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(
                                        horizontal = Dimens._16,
                                        vertical = Dimens._12
                                    )
                            ) {
                                Text(
                                    modifier = Modifier
                                        .alpha(0.7f),
                                    text = "Enter UPI ID",
                                    style = AppTypography._10.normal(color = MaterialTheme.colors.onPrimary)
                                )
                                BasicTextField(
                                    value = upiState.value,
                                    onValueChange = { upi ->
                                        onUpiChange(upi)
                                    },
                                    enabled = verificationState.value.isUpiVerified != true,
                                    singleLine = true,
                                    cursorBrush = SolidColor(MaterialTheme.colors.onPrimary),
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = KeyboardType.Text,
                                        imeAction = ImeAction.Done,
                                    ),
                                    keyboardActions = KeyboardActions(
                                        onDone = { focusManager.clearFocus() }
                                    ),
                                    textStyle = AppTypography._14.semiBold(color = MaterialTheme.colors.onPrimary),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .focusRequester(focusRequester),
                                )
                            }

                            when (verificationState.value.isUpiVerified) {
                                true -> Image(
                                    modifier = Modifier.padding(horizontal = Dimens._16, vertical = Dimens._8),
                                    painter = painterResource(id = drawable.ic_valid_upi),
                                    contentDescription = "winnings icon"
                                )
                                false -> Image(
                                    modifier = Modifier.padding(horizontal = Dimens._16, vertical = Dimens._8),
                                    painter = painterResource(id = drawable.ic_invalid_upi),
                                    contentDescription = "winnings icon"
                                )
                                null -> AppButton(
                                    onClick = { onVerifyClicked() },
                                    modifier = Modifier.padding(horizontal = Dimens._16, vertical = Dimens._4),
                                    contentPadding = PaddingValues(vertical = Dimens._6, horizontal = Dimens._16)
                                ) {
                                    Text(
                                        text = "Verify",
                                        style = AppTypography._14.semiBold(color = MaterialTheme.colors.primary)
                                    )
                                }
                            }

                        }
                    }
                    //T&C text part 2
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = Dimens._6)
                            .alpha(0.7f),
                        text = "UPI ID once added cannot be changed later",
                        textAlign = TextAlign.Start,
                        style = AppTypography._12.normal(color = MaterialTheme.colors.onPrimary)
                    )
                } else {
                    Card(
                        modifier = Modifier.padding(top = Dimens._32),
                        border = BorderStroke(
                            width = Dimens._1,
                            color = AppColors.Gray10
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(AppColors.BlueishGray)
                                .padding(vertical = Dimens._20),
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
                                    text = "UPI ID",
                                    style = AppTypography._12.medium(color = AppColors.White),
                                )
                                Text(
                                    text = it.userVpa,
                                    style = AppTypography._12.medium(color = AppColors.White),
                                )

                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = Dimens._16, end = Dimens._16, top = Dimens._16),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Registered Name",
                                    style = AppTypography._12.medium(color = AppColors.White),
                                )

                                Text(
                                    text = it.vpaName,
                                    style = AppTypography._12.medium(color = AppColors.White),
                                )

                            }
                        }
                    }
                    Text(
                        modifier = Modifier
                            .padding(vertical = Dimens._12)
                            .alpha(0.7f),
                        text = "UPI ID once added cannot be changed later",
                        style = AppTypography._12.medium(color = MaterialTheme.colors.onPrimary)
                    )
                }
                //space to push everything to bottom
                Spacer(modifier = Modifier.weight(1f))

                walletData.value.Render { walletResponse ->
                    //Text for confirmation
                    if (it.isUpiVerified) {

                        //button for confirmation
                        AppButton(
                            onClick = {
                                if (checkIfAmountCanBeWithdrawn(
                                        enteredAmount = amountState.value.toInt(),
                                        walletBalance = walletResponse.winnings.amount.toInt(),
                                        minWithdrawLimit = withdrawRange.start.toInt(),
                                        maxWithdrawLimit = withdrawRange.endInclusive.toInt(),
                                    )
                                ) {
                                    val first  = (400..600).random().toLong()
                                    val second = (600..1500).random().toLong()
                                    val finalRandom = (first..second).random()
                                    coroutineScope.launch { delay(finalRandom) }
                                    onWithdrawClicked(netAmount.value.toString())
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth(),
                            contentPadding = PaddingValues(Dimens._12)
                        ) {
                            Text(
                                text = "Confirm & Withdraw",
                                style = AppTypography._16.semiBold(color = MaterialTheme.colors.onPrimary)
                            )
                        }
                    }
                    if (verificationState.value.isUpiVerified == true) {
                        Text(
                            modifier = Modifier
                                .padding(bottom = Dimens._12)
                                .alpha(0.7f),
                            text = "Registered Name: ${verificationState.value.vpaName}",
                            style = AppTypography._12.medium(color = MaterialTheme.colors.onPrimary)
                        )
                        AppButton(
                            onClick = {
                                if (checkIfAmountCanBeWithdrawn(
                                        enteredAmount = amountState.value.toInt(),
                                        walletBalance = walletResponse.winnings.amount.toInt(),
                                        minWithdrawLimit = withdrawRange.start.toInt(),
                                        maxWithdrawLimit = withdrawRange.endInclusive.toInt(),
                                    )
                                ) {
                                    val first  = (400..600).random().toLong()
                                    val second = (600..1500).random().toLong()
                                    val finalRandom = (first..second).random()
                                    coroutineScope.launch { delay(finalRandom) }
                                    onWithdrawClicked(netAmount.value.toString())
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth(),
                            contentPadding = PaddingValues(Dimens._12)
                        ) {
                            Text(
                                text = "Confirm & Withdraw ₹ ${amountState.value}",
                                style = AppTypography._16.semiBold(color = MaterialTheme.colors.onPrimary)
                            )
                        }
                    }
                }
                Image(
                    modifier = Modifier.padding(vertical = Dimens._20),
                    painter = painterResource(id = drawable.ic_features_dark),
                    contentDescription = "winnings icon"
                )
            }
        }
    }
    withdrawData.Render {
        Box {
            when (bottomSheetState.value) {
                WithdrawStarted -> {
                    WithdrawBottomSheet(
                        amount = netAmount.value.toString(),
                        onDismiss = {
                            bottomSheetState.value = None
                        },
                        upiId = it.userVpa
                    )
                }
                None -> {}
            }
        }
    }
}

@Composable
private fun WidthDrawBox(
    withdrawAmountState: State<Int>,
    netAmountState: State<Double>,
    modifier: Modifier = Modifier,
) {
    val withdrawAmount by withdrawAmountState
    val netProfit by netAmountState
    val platFormFeesAmount = ((withdrawAmount * 100) - (netProfit * 100).roundToInt()) / 100.0

    Card(
        border = BorderStroke(
            width = Dimens._1,
            color = AppColors.Gray10
        ),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(AppColors.BlueishGray)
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
                    text = "Withdrawal Amount",
                    style = AppTypography._14.medium(color = AppColors.White),
                )
                Text(
                    text = "₹ $withdrawAmount",
                    style = AppTypography._14.medium(color = AppColors.White),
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
                    text = "Platform Fee",
                    style = AppTypography._14.medium(color = AppColors.White),
                )

                Text(
                    text = "- ₹ $platFormFeesAmount",
                    style = AppTypography._14.medium(color = AppColors.White),
                )

            }
            Divider(
                color = AppColors.Gray80,
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .padding(bottom = Dimens._8)
                    .height(Dimens._1)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens._16),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "You Get",
                    style = AppTypography._16.semiBold(color = AppColors.White),
                )
                Text(
                    text = "₹ $netProfit",
                    style = AppTypography._16.bold(color = AppColors.White),
                )

            }

        }
    }

}

@Composable
private fun AppBar(
    walletData: State<TaskState<WalletDetailsResponse>>,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {
            Text(
                text = "Withdraw",
                style = AppTypography._16.semiBold()
            )

        },
        actions = {
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.padding(horizontal = Dimens.marginScreen)
            ) {
                Text(
                    modifier = Modifier
                        .alpha(0.7f),
                    text = "Winnings Balance",
                    style = AppTypography._12.normal(color = MaterialTheme.colors.onPrimary)
                )
                walletData.Render { walletData ->
                    Text(
                        text = "₹${walletData.winnings.getDisplayAmount()}",
                        style = AppTypography._14.semiBold(color = MaterialTheme.colors.onPrimary)
                    )
                }
            }
        },
        modifier = modifier
    )

}

private enum class WithdrawSheetState {
    None, WithdrawStarted
}

private fun checkIfAmountCanBeWithdrawn(enteredAmount: Int, walletBalance: Int, minWithdrawLimit: Int, maxWithdrawLimit: Int): Boolean{
    when {
        enteredAmount<minWithdrawLimit -> {
            showToast("Entered amount should be greater than ₹$minWithdrawLimit")
            return false
        }
        enteredAmount>maxWithdrawLimit -> {
            showToast("Entered amount should be smaller than ₹$maxWithdrawLimit")
            return false
        }
        enteredAmount> walletBalance -> {
            showToast("You've insufficient balance")
            return false
        }
        else -> {
            return true
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun WithdrawUIPreview() {
    MakeMyWinTheme {
        WithdrawScreenUI(
            walletData = rememberTaskStateSuccess(sampleWalletResponse),
            withdrawData = rememberTaskStateSuccess(sampleWithdrawResponse),
            verificationState = rememberMutableState(VerifyUPIResponse(isUpiVerified = true, vpaName = "tushar")),
            onAmountChange = { },
            onVerifyClicked = {},
            amountState = remember {
                mutableStateOf("200")
            },
            onUpiChange = {},
            upiState = remember {
                mutableStateOf("9717263330@paytm")
            },
            onWithdrawClicked = {},
            withdrawCheckPassed = rememberMutableState(value = false),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun WithdrawUI2Preview() {
    MakeMyWinTheme {
        WithdrawScreenUI(
            walletData = rememberTaskStateSuccess(sampleWalletResponse),
            withdrawData = rememberTaskStateSuccess(sampleWithdrawResponseWithNoHighlight),
            verificationState = rememberMutableState(VerifyUPIResponse(isUpiVerified = true, vpaName = "tushar")),
            withdrawCheckPassed = rememberMutableState(value = false),
            onAmountChange = { },
            onVerifyClicked = {},
            amountState = remember {
                mutableStateOf("200")
            },
            onUpiChange = {},
            upiState = remember {
                mutableStateOf("9717263330@paytm")
            },
            onWithdrawClicked = {},
        )
    }
}