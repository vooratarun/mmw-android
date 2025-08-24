package com.makemywin.app.ui.login.enter_number

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.LocalContentAlpha
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.BuildConfig
import com.makemywin.app.R.dimen
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState

@Composable
fun EnterNumberScreenUI(
    numberState: State<String>,
    onNumberChanged: (String) -> Unit,
    onSendOtpClicked: suspend () -> Unit,
    onTermAndConditionClicked: () -> Unit,
    onProdSelected: () -> Unit,
    onStagingSelected: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
            .padding(
                horizontal = dimensionResource(id = dimen.spacing_layout_horizontal),
                vertical = dimensionResource(id = dimen.spacing_layout_vertical)
            )
    ) {
        val (headerRef, mobileNumberRef, buttonRef, termsRef, optionalViewRef) = createRefs()
        HeaderUI(modifier = Modifier.constrainAs(headerRef) {
            top.linkTo(parent.top)
            start.linkTo(parent.start)
        })
        MobileNumberUI(
            number = numberState,
            onNumberChanged = onNumberChanged,
            modifier = Modifier.constrainAs(mobileNumberRef) {
                top.linkTo(headerRef.bottom, margin = 32.dp)
                start.linkTo(parent.start)
            }
        )
        if(BuildConfig.DEBUG) {
            Column(modifier = Modifier
                .padding(top = Dimens.marginScreen)
                .constrainAs(optionalViewRef) {
                    top.linkTo(mobileNumberRef.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }) {
                val prodState = rememberMutableState(value = false)
                val prodText = rememberMutableState(value = "Prod")
                val stagText = rememberMutableState(value = "Staging Selected")
                val stagState = rememberMutableState(value = true)
                AppButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .alpha(if (stagState.value) 1f else 0.4f),
                    onClick = {
                        prodText.value = "Prod"
                        stagText.value = "Staging Selected"
                        prodState.value = false
                        stagState.value = true
                        onStagingSelected()
                    }
                ) {
                    Text(text = stagText.value)
                }
                AppButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .alpha(if (prodState.value) 1f else 0.4f),
                    onClick = {
                        prodText.value = "Prod Selected"
                        stagText.value = "Staging"
                        prodState.value = true
                        stagState.value = false
                        onProdSelected()
                    }
                ) {
                    Text(text = prodText.value)
                }
            }
        }

        SendOtpButton(
            sendOtp = onSendOtpClicked,
            enabled = numberState.value.length == 10,
            modifier = Modifier
                .fillMaxWidth()
                .constrainAs(buttonRef) {
                    bottom.linkTo(termsRef.top, margin = 8.dp)
                }
        )

        TermsAndConditionsUI(
            onClick = onTermAndConditionClicked,
            modifier = Modifier.constrainAs(termsRef) {
                bottom.linkTo(parent.bottom)
                start.linkTo(parent.start)
            }
        )

    }
}

@Composable
private fun HeaderUI(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(string.login_or_create_account),
            style = AppTypography._20.semiBold(AppColors.White)
        )
        Spacer(modifier = Modifier.requiredHeight(Dimens._8))
        Text(
            text = stringResource(string.message_sms_verify),
            style = AppTypography._14.medium(color = AppColors.White).copy(lineHeight = 20.sp),
            modifier = Modifier.padding(end = Dimens._48)
        )
    }
}

@Composable
private fun MobileNumberUI(
    number: State<String>,
    onNumberChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(end = Dimens._48)
    ) {
        val textStyle = AppTypography._24.semiBold(
            color = LocalContentColor.current.copy(alpha = LocalContentAlpha.current)
        )
        Text(
            text = "+91",
            style = textStyle,
        )
        Spacer(modifier = Modifier.requiredWidth(Dimens._8))
        Box {
            val focusRequester = remember { FocusRequester() }
            val focusManager = LocalFocusManager.current
            BasicTextField(
                value = number.value,
                onValueChange = onNumberChanged,
                singleLine = true,
                cursorBrush = SolidColor(MaterialTheme.colors.secondary),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone,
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
            LaunchedEffect(key1 = Unit) {
                focusRequester.requestFocus()
            }
            if (number.value.isEmpty()) {
                Text(
                    text = stringResource(string.enter_number),
                    style = textStyle,
                    modifier = Modifier
                        .alpha(.4f)
                )
            }
        }
    }
}

@Composable
private fun SendOtpButton(
    enabled: Boolean,
    sendOtp: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppButton(
        onClick = {
            sendOtp()
        },
        enabled = enabled,
        modifier = modifier,
        contentPadding = PaddingValues(Dimens._12)
    ) {
        Text(
            text = "Get OTP",
            style = AppTypography._16.semiBold(color = MaterialTheme.colors.primary)
        )
    }
}

@Composable
private fun TermsAndConditionsUI(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val conditionsText = stringResource(string.terms_conditions_text)
    val annotatedText = buildAnnotatedString {
        append(conditionsText)
        withStyle(
            style = SpanStyle(
                color = MaterialTheme.colors.secondary,
                fontWeight = FontWeight.Medium
            )
        ) {
            append(" Terms & Conditions")
        }
    }
    ClickableText(
        text = annotatedText,
        modifier = modifier.alpha(alpha = .7f),
        style = AppTypography._10.copy(
            letterSpacing = 0.sp,
            lineHeight = 20.sp,
            color = LocalContentColor.current.copy(alpha = LocalContentAlpha.current)
        )
    ) { offset ->
        // We check if there is an *URL* annotation attached to the text
        // at the clicked position
        if (offset > conditionsText.length) {
            onClick()
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun LoginScreenUIPreview() {
    MakeMyWinTheme {
        Surface(color = MaterialTheme.colors.primary) {
            EnterNumberScreenUI(
                numberState = remember {
                    mutableStateOf("")
                },
                onNumberChanged = { },
                onSendOtpClicked = { },
                onTermAndConditionClicked = {},
                onProdSelected = {},
                onStagingSelected = {}
            )
        }
    }
}
