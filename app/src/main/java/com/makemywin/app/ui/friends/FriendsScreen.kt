package com.makemywin.app.ui.friends

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.makemywin.app.custom.activityViewModel
import com.makemywin.app.ui.destinations.ProfileScreenDestination
import com.makemywin.app.ui.wallet.balance_card.WalletViewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination("friends")
@Composable
fun FriendsScreen(
    navigator: DestinationsNavigator,
) {
    val viewModel: FriendsViewModel = hiltViewModel()
    val walletViewModel: WalletViewModel = activityViewModel()

    FriendsScreenUI(
        balanceInfo = walletViewModel.balanceFlow.collectAsState(),
        onUserIconClick = { onUserIconClick(navigator = navigator) },
        modifier = Modifier
    )
}

private fun onUserIconClick(navigator: DestinationsNavigator) {
    navigator.navigate(ProfileScreenDestination)
}
