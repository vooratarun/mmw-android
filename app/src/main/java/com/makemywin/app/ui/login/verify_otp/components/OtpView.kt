package com.makemywin.app.ui.login.verify_otp.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun OtpView(
    otp: State<String>,
    onOtpChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusRequester = remember { FocusRequester() }
    val keyboard = LocalSoftwareKeyboardController.current
    Box(modifier = modifier) {
        TextField(
            value = otp.value,
            onValueChange = {
                onOtpChanged(it)
            },
            modifier = modifier
                .size(0.dp)
                .focusRequester(focusRequester),
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number
            )
        )
        Row(
            modifier = Modifier.wrapContentWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            (0 until 4).map { index ->
                OtpCell(
                    modifier = Modifier
                        .size(48.dp)
                        .clickable {
                            focusRequester.requestFocus()
                            keyboard?.show()
                        },
                    value = otp.value.getOrNull(index)?.toString() ?: "",
                    isCursorVisible = otp.value.length == index
                )
                Spacer(modifier = Modifier.size(8.dp))
            }
        }
    }
}

@Composable
private fun OtpCell(
    value: String,
    isCursorVisible: Boolean,
    modifier: Modifier = Modifier,
) {
    val scope = rememberCoroutineScope()
    val (cursorSymbol, setCursorSymbol) = remember { mutableStateOf("") }

    LaunchedEffect(key1 = cursorSymbol, isCursorVisible) {
        if (isCursorVisible) {
            scope.launch {
                delay(350)
                setCursorSymbol(if (cursorSymbol.isEmpty()) "|" else "")
            }
        }
    }

    Card(
        modifier = modifier,
        elevation = Dimens._0,
        shape = RoundedCornerShape(30),
        border = BorderStroke(Dimens._1, Color.DarkGray),
    ) {
        Column(
            modifier = Modifier.background(MaterialTheme.colors.primary),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                modifier = Modifier,
                text = if (isCursorVisible) cursorSymbol else value,
                style = AppTypography._24.medium(color = AppColors.White),
                textAlign = TextAlign.Center
            )
        }

    }
}

@Preview
@Composable
private fun OtpViewPreview() {
    MakeMyWinTheme {
        Surface(
            color = MaterialTheme.colors.primary,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            val otpView = rememberMutableState(value = "")
            OtpView(
                otpView,
                onOtpChanged = {
                    otpView.value = it
                }
            )
        }
    }
}