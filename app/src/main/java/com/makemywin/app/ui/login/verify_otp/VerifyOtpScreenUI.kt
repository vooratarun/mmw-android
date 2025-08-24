package com.makemywin.app.ui.login.verify_otp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material.LocalContentAlpha
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.R.dimen
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.login.verify_otp.components.OtpView
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

@Composable
fun VerifyOtpScreenUI(
    mobileNumber: String,
    otp: State<String>,
    timer: State<Int>,
    onOtpChanged: (String) -> Unit,
    verifyOtp: suspend () -> Unit,
    resendOtp: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        backgroundColor = MaterialTheme.colors.primary,
        topBar = {
            AppBar()
        },
        modifier = modifier
    ) {
        ConstraintLayout(
            modifier = modifier
                .fillMaxSize()
                .padding(
                    horizontal = dimensionResource(id = dimen.spacing_layout_horizontal),
                    vertical = dimensionResource(id = dimen.spacing_20)
                )
                .padding(bottom = Dimens._20)
        ) {
            val (headerRef, otpViewRef, autoDetectingRef,buttonRef, timerRef, termsRef) = createRefs()

            HeaderUI(
                mobileNumber = mobileNumber,
                modifier = Modifier.constrainAs(headerRef) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                }
            )
            OtpView(
                otp = otp,
                onOtpChanged = onOtpChanged,
                modifier = Modifier.constrainAs(otpViewRef) {
                    top.linkTo(headerRef.bottom, margin = 40.dp)
                    start.linkTo(parent.start)
                }
            )

            AutoDetectingUI(
                modifier = Modifier.constrainAs(autoDetectingRef) {
                    top.linkTo(otpViewRef.bottom, margin = 12.dp)
                    start.linkTo(parent.start)
                }
            )

            VerifyOtpButton(
                verifyOtp = verifyOtp,
                enabled = otp.value.length == 4,
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(buttonRef) {
                        bottom.linkTo(termsRef.top, margin = 8.dp)
                    }
            )

            TimerOtpUI(
                timer = timer,
                modifier = Modifier
                    .constrainAs(timerRef) {
                        start.linkTo(parent.start)
                        bottom.linkTo(parent.bottom)
                    }
                    .graphicsLayer {
                        alpha = if (timer.value == 0) 0f else 1f
                    }
            )

            ResendOtpUI(
                onClick = resendOtp,
                modifier = Modifier
                    .constrainAs(termsRef) {
                        bottom.linkTo(parent.bottom)
                        start.linkTo(parent.start)
                    }
                    .graphicsLayer {
                        alpha = if (timer.value == 0) 1f else 0f
                    }
            )

        }
    }
}

@Composable
private fun AutoDetectingUI(modifier: Modifier = Modifier) {
    val loadingDots = remember {
        val text = "Auto-detecting otp"
        val maxCount = 4
        flow {
            var count = 0
            while (true) {
                emit(buildString {
                    append(text)
                    repeat(count) {
                        append(".")
                    }
                })
                delay(600)
                count = (count + 1) % (maxCount + 1)
            }
        }
    }.collectAsState(initial = "")
    Text(
        text = loadingDots.value,
        style = AppTypography._12.semiBold().copy(
            letterSpacing = 0.sp,
            lineHeight = 20.sp,
            color = LocalContentColor.current.copy(alpha = LocalContentAlpha.current),
        ),
        modifier = modifier,
    )
}

@Composable
private fun AppBar(
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {},
        actions = {},
        modifier = modifier
    )
}

@Composable
private fun HeaderUI(
    mobileNumber: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(string.verification_code),
            style = AppTypography._20.semiBold(AppColors.White)
        )
        Spacer(modifier = Modifier.requiredHeight(Dimens._8))
        Text(
            text = stringResource(string.msg_otp_sent, mobileNumber),
            style = AppTypography._14.medium(AppColors.White).copy(lineHeight = 20.sp),
            modifier = Modifier.padding(end = Dimens._48)
        )
    }
}

@Composable
private fun VerifyOtpButton(
    enabled: Boolean,
    verifyOtp: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppButton(
        onClick = {
            verifyOtp()
        },
        enabled = enabled,
        modifier = modifier,
        contentPadding = PaddingValues(Dimens._12)
    ) {
        Text(
            text = "Verify and Proceed",
            style = AppTypography._16.semiBold(color = MaterialTheme.colors.primary)
        )
    }
}

@Composable
private fun TimerOtpUI(timer: State<Int>, modifier: Modifier = Modifier) {
    val plainText = stringResource(string.resend_otp_timer)
    val annotatedText = buildAnnotatedString {
        append(plainText)
        withStyle(
            style = SpanStyle(
                color = MaterialTheme.colors.secondary,
                fontWeight = FontWeight.Medium
            )
        ) {
            append(" 00:%02d".format(timer.value))
        }
    }
    Text(
        text = annotatedText,
        style = AppTypography._12.copy(
            letterSpacing = 0.sp,
            lineHeight = 20.sp,
            color = LocalContentColor.current.copy(alpha = LocalContentAlpha.current),
        ),
        modifier = modifier
    )
}

@Composable
private fun ResendOtpUI(
    onClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scope = rememberCoroutineScope()
    val plainText = stringResource(string.didnt_receive_code)
    val annotatedText = buildAnnotatedString {
        append(plainText)
        withStyle(
            style = SpanStyle(
                color = MaterialTheme.colors.secondary,
                fontWeight = FontWeight.Medium
            )
        ) {
            append(" Resend OTP")
        }
    }
    ClickableText(
        text = annotatedText,
        modifier = modifier,
        style = AppTypography._12.copy(
            letterSpacing = 0.sp,
            lineHeight = 20.sp,
            color = LocalContentColor.current.copy(alpha = LocalContentAlpha.current),
        )
    ) { offset ->
        // We check if there is an *URL* annotation attached to the text
        // at the clicked position
        if (offset > plainText.length) {
            scope.launch {
                onClick()
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun OtpScreenUIPreview() {
    MakeMyWinTheme {
        Surface(color = MaterialTheme.colors.primary) {
            VerifyOtpScreenUI(
                mobileNumber = "",
                otp = remember { mutableStateOf("") },
                onOtpChanged = {},
                verifyOtp = {},
                resendOtp = {},
                timer = rememberMutableState(30),
            )
        }
    }
}