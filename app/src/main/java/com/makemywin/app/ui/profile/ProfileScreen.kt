package com.makemywin.app.ui.profile

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.BuildConfig
import com.makemywin.app.analytics.AnalyticsHelper.getAppAnalytics
import com.makemywin.app.analytics.models.EventName.ADD_CASH
import com.makemywin.app.analytics.models.EventName.ALL_TRANSACTIONS
import com.makemywin.app.analytics.models.EventName.CAMERA
import com.makemywin.app.analytics.models.EventName.CONTACT_US
import com.makemywin.app.analytics.models.EventName.EDIT_PROFILE
import com.makemywin.app.analytics.models.EventName.LOGOUT
import com.makemywin.app.analytics.models.EventName.MMW_FAIR_PLAY
import com.makemywin.app.analytics.models.EventName.WITHDRAW
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.ui.deposit.DepositActivity
import com.makemywin.app.ui.destinations.AboutUsScreenDestination
import com.makemywin.app.ui.destinations.EditProfileScreenDestination
import com.makemywin.app.ui.destinations.FairPlayScreenDestination
import com.makemywin.app.ui.destinations.HelpCentreScreenDestination
import com.makemywin.app.ui.destinations.TransactionsScreenDestination
import com.makemywin.app.ui.destinations.WinningsScreenDestination
import com.makemywin.app.utils.getDataOrNull
import com.makemywin.app.utils.rememberMutableState
import com.moengage.core.MoECoreHelper
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination(route = "profile")
@Composable
fun ProfileScreen(
    destinationsNavigator: DestinationsNavigator,
) {
    val context = LocalContext.current
    val profileViewModel = hiltViewModel<ProfileViewModel>()
    val analytics = getAppAnalytics()
    val profileState = profileViewModel.profileFlow.collectAsState()
    val needRefresh = rememberMutableState(value = false)
    LaunchedEffect(key1 = needRefresh.value){
        profileViewModel.refresh()
    }
    ProfileScreenUI(
        userInfoState = profileState,
        openDestination = destinationsNavigator::navigate,
        onCameraClick = {
            analytics.sendEventForAnalytics(USER_CLICK, CAMERA)
        },
        onLogoutClick = {
            analytics.sendEventForAnalytics(USER_CLICK, LOGOUT)
            MoECoreHelper.logoutUser(context)
            profileViewModel.logout()
        },
        onAddCashClick = {
            analytics.sendEventForAnalytics(USER_CLICK, ADD_CASH)
            DepositActivity.launch(context, depositAmount = 0)
        },
        onHelpCentreClick = { onHelpCentreClick(destinationsNavigator) },
        onAboutUsClick = { onAboutUsClick(destinationsNavigator) },
        onContactUsClick = {
            analytics.sendEventForAnalytics(USER_CLICK, CONTACT_US)
            onContactUsClick(context, profileState.value.getDataOrNull()?.mobileNo ?: "") },
        onFairPlayClick = {
            analytics.sendEventForAnalytics(USER_CLICK, MMW_FAIR_PLAY)
            onFairPlayClick(destinationsNavigator) },
        onTransactionHistoryClick = {
            analytics.sendEventForAnalytics(USER_CLICK, ALL_TRANSACTIONS)
            onTransactionHistoryClick(destinationsNavigator)
        },
        onWithdrawClick = {
            analytics.sendEventForAnalytics(USER_CLICK, WITHDRAW)
            onWithdrawClick(destinationsNavigator)
        },
        onEditClick = {
            needRefresh.value = false
            analytics.sendEventForAnalytics(USER_CLICK, EDIT_PROFILE)
            onEditClick(navigator = destinationsNavigator)
        }
    )
}

private fun onHelpCentreClick(
    destinationsNavigator: DestinationsNavigator,
) {
    destinationsNavigator.navigate(
        direction = HelpCentreScreenDestination()
    )
}

private fun onAboutUsClick(
    destinationsNavigator: DestinationsNavigator,
) {
    destinationsNavigator.navigate(
        direction = AboutUsScreenDestination()
    )
}

private fun onEditClick(
    navigator: DestinationsNavigator
) {
    navigator.navigate(EditProfileScreenDestination)
}

@SuppressLint("HardwareIds")
private fun onContactUsClick(
    context: Context,
    userMobileNumber: String,
) {
    context.startActivity(
        Intent(Intent.ACTION_SENDTO).apply {
            val subject = "User query: $userMobileNumber"
            val content = "_________________________________\n" +
                "             DIAGNOSTIC INFO         \n" +
                "_________________________________\n" +
                "VersionName : ${BuildConfig.VERSION_NAME}\n" +
                "VersionCode : ${BuildConfig.VERSION_CODE}\n" +
                "BuildType   : ${BuildConfig.BUILD_TYPE}\n" +
                "DeviceId    : ${Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)}\n" +
                "_________________________________\n\n\n"
            this.putExtra(Intent.EXTRA_TEXT,content)
            data = Uri.parse("mailto:support@makemywin.com?subject=$subject&body=$content")
       }
    )

}

private fun onFairPlayClick(
    destinationsNavigator: DestinationsNavigator,
) {
    destinationsNavigator.navigate(
        direction = FairPlayScreenDestination()
    )
}

private fun onTransactionHistoryClick(
    destinationsNavigator: DestinationsNavigator,
) {
    destinationsNavigator.navigate(
        direction = TransactionsScreenDestination()
    )
}

private fun onWithdrawClick(
    destinationsNavigator: DestinationsNavigator,
) {
    destinationsNavigator.navigate(
        direction = WinningsScreenDestination
//        direction = WithdrawScreenDestination()
    )
}
