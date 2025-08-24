package com.makemywin.app.ui.withdraw.success

import androidx.compose.runtime.Composable
import com.makemywin.app.ui.destinations.HomeScreenDestination
import com.makemywin.app.ui.destinations.TransactionsScreenDestination
import com.makemywin.app.ui.destinations.WithdrawScreenDestination
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator

@Destination("withdraw-success")
@Composable
fun WithdrawSuccessScreen(
    navigator: DestinationsNavigator,
    transactionId: String,
    amount: String,
) {
    WithdrawSuccessScreenUI(
        goToTransactionHistory = { navigateToHistory(navigator) },
        goToHome = { navigateToHome(navigator) },
        transactionId = transactionId,
        amount = amount
    )
}

private fun navigateToHistory(navigator: DestinationsNavigator) {
    navigator.navigate(
        direction = TransactionsScreenDestination,
        builder = {
            popUpTo(WithdrawScreenDestination.route){
                inclusive = true
            }
        }
    )
}

private fun navigateToHome(navigator: DestinationsNavigator) {
    navigator.popBackStack(route = HomeScreenDestination.route, inclusive = false)
}
