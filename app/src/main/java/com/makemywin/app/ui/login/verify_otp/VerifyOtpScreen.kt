package com.makemywin.app.ui.login.verify_otp

import android.annotation.SuppressLint
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavOptionsBuilder
import com.makemywin.app.ui.NavGraphs
import com.makemywin.app.ui.destinations.BasicInfoScreenDestination
import com.makemywin.app.ui.destinations.HomeScreenDestination
import com.makemywin.app.utils.auth.LaunchOtpListener
import com.makemywin.app.utils.safeTry
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@SuppressLint("HardwareIds")
@Destination("verify-otp", navGraph = "login")
@Composable
fun VerifyOtpScreen(
    @Suppress("UNUSED_PARAMETER") otpId: String, // accessed in viewModel
    mobileNumber: String,
    navigator: DestinationsNavigator,
) {
    val viewModel = hiltViewModel<VerifyOtpViewModel>()
    val otp = viewModel.otpFlow.collectAsState()
    val countdownTimer = viewModel.countdownTimer.collectAsState()

    Surface(
        color = MaterialTheme.colors.primary
    ) {
        VerifyOtpScreenUI(
            timer = countdownTimer,
            mobileNumber = mobileNumber,
            otp = otp,
            onOtpChanged = viewModel::updateOtp,
            verifyOtp = {
                onVerifyOtpClicked(viewModel, navigator, mobileNumber)
            },
            resendOtp = {
                viewModel.resendOTP(mobileNumber)
            },
        )
    }

    LaunchOtpListener {
        viewModel.updateOtp(it)
        onVerifyOtpClicked(viewModel, navigator, mobileNumber)
    }
}

private suspend fun onVerifyOtpClicked(
    viewModel: VerifyOtpViewModel,
    navigator: DestinationsNavigator,
    mobileNumber: String,
) {
    safeTry {
        viewModel.onVerifyOtpClicked()

        if (viewModel.isBasicInfoSaved()) {
        val options: NavOptionsBuilder.() -> Unit = {
            popUpTo(NavGraphs.login.route) {
                inclusive = true
            }
        }

        // Sending User Login Event
        viewModel.analytics.setUserLoginEvent(
            mobileNumber = mobileNumber
        )
        navigator.navigate(direction = HomeScreenDestination(), builder = options)

        } else {
            navigator.navigate(direction = BasicInfoScreenDestination())
        }
    }
}
