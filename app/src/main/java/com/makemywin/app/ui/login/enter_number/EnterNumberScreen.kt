package com.makemywin.app.ui.login.enter_number

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.R.string
import com.makemywin.app.ui.destinations.VerifyOtpScreenDestination
import com.makemywin.app.ui.utils.showToast
import com.makemywin.app.utils.auth.LaunchPhoneNumberHintRequest
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import kotlinx.coroutines.launch

@Destination("enter-number", navGraph = "login", start = true)
@Composable
fun EnterNumberScreen(navigator: DestinationsNavigator) {
    val loginViewModel: EnterNumberViewModel = hiltViewModel()

    Surface(
        color = MaterialTheme.colors.primary,
    ) {
        val numberState = loginViewModel.mobileNumberFlow.collectAsState()
        val uriHandler = LocalUriHandler.current
        val  tncUrl = stringResource(id = string.tnc_url)
        EnterNumberScreenUI(
            numberState = numberState,
            onNumberChanged = loginViewModel::updateMobileNumber,
            onSendOtpClicked = {
                onSendOtpClicked(viewModel = loginViewModel, navigator = navigator)
            },
            onTermAndConditionClicked = {
                uriHandler.openUri(tncUrl)
            },
            onProdSelected = {
                loginViewModel.selectProd()
                showToast("Restart app and proceed with PRODUCTION ENV,")
            },
            onStagingSelected = {
                loginViewModel.selectStaging()
                showToast("Restart app and proceed with STAGING ENV.")
            }
        )
    }

    val launchPhoneNumberHint = remember {
        loginViewModel.mobileNumberFlow.value.isBlank()
    }
    if (launchPhoneNumberHint) {
        val coroutineScope = rememberCoroutineScope()
        LaunchPhoneNumberHintRequest(
            onNumberSelected = {
                // updating number and redirecting to otp screen
                loginViewModel.updateMobileNumber(it)
                coroutineScope.launch {
                    onSendOtpClicked(viewModel = loginViewModel, navigator = navigator)
                }
            }
        )
    }
}

private suspend fun onSendOtpClicked(
    viewModel: EnterNumberViewModel,
    navigator: DestinationsNavigator,
) {
    val otpId = viewModel.fetchOtpId()
    if (otpId.isBlank()) return

    navigator.navigate(
        VerifyOtpScreenDestination(
            otpId = otpId,
            mobileNumber = viewModel.mobileNumberFlow.value
        )
    )
}
