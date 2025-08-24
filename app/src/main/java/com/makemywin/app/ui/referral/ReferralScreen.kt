package com.makemywin.app.ui.referral

import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.analytics.AnalyticsHelper
import com.makemywin.app.analytics.models.EventName.COPY_REFER_CODE
import com.makemywin.app.analytics.models.EventName.PROFILE_PICTURE
import com.makemywin.app.analytics.models.EventName.SHARE
import com.makemywin.app.analytics.models.EventType.USER_CLICK
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.ui.destinations.ProfileScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.makemywin.app.utils.copyTextToClipBoard
import com.makemywin.app.utils.getLocalBitmapUri
import com.makemywin.app.utils.openShareSheet
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.squareup.picasso.Picasso
import com.squareup.picasso.Picasso.LoadedFrom
import com.squareup.picasso.Target

@Destination("referral")
@Composable
fun ReferralScreen(
    navigator: DestinationsNavigator,
) {
    val viewModel: ReferralViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()
    val context = LocalContext.current
    val analytics = AnalyticsHelper.getAppAnalytics()

    ReferralScreenUI(
        referState = viewModel.allReferralTaskFlow.collectAsState(),
        isRefreshing = viewModel.isRefreshingFlow.collectAsState(),
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
        onRefresh = viewModel::refresh,
        onUserIconClick = {
            analytics.sendEventForAnalytics(USER_CLICK, PROFILE_PICTURE)
            onUserIconClick(navigator)
        },
        onCopyClicked = { copy ->
            analytics.sendEventForAnalytics(USER_CLICK, COPY_REFER_CODE)
            copyTextToClipBoard(context = context, copyText = copy)
        },
        onShareClicked = {  message, image ->
            analytics.sendEventForAnalytics(USER_CLICK, SHARE)
            Picasso.get().load(image).into(object : Target {
                override fun onBitmapLoaded(bitmap: Bitmap?, from: LoadedFrom?) {
                    val url = bitmap?.let { getLocalBitmapUri(context, it) }
                    openShareSheet(context, subject = message, message = message, url = url)
                }
                override fun onBitmapFailed(e: Exception?, errorDrawable: Drawable?) {}
                override fun onPrepareLoad(placeHolderDrawable: Drawable?) {}
            })
        }
    )
}

private fun onUserIconClick(navigator: DestinationsNavigator) {
    navigator.navigate(ProfileScreenDestination)
}

enum class ReferralScreenTab {
    Refer, Referred
}
