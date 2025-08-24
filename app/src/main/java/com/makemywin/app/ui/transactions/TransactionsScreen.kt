package com.makemywin.app.ui.transactions

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.makemywin.app.theme.MakeMyWinTheme
import com.ramcosta.composedestinations.annotation.Destination

@Destination("transactions")
@Composable
fun TransactionsScreen() {

    val context = LocalContext.current
    val viewModel: TransactionsViewModel = hiltViewModel()
    val transactionListState = viewModel.transactionFlow.collectAsLazyPagingItems()
    TransactionsUI(
        transactionListState = transactionListState,
        selectedTabState = viewModel.selectedTabFlow.collectAsState(),
        onTabSelected = viewModel::onTabSelected,
        onNeedHelpClicked = { onNeedHelpClicked(context, it) },
        onDownloadInvoiceClicked = { onDownloadInvoiceClicked(it) },
        onRefresh = { transactionListState.refresh() }
    )
}

private fun onNeedHelpClicked(context: Context, id: String) {
    context.startActivity(
        Intent(Intent.ACTION_SENDTO).apply {
            val subject = "User Transaction query: $id"
            data = Uri.parse("mailto:support@makemywin.com?subject=$subject")
        }
    )
}

private fun onDownloadInvoiceClicked(id: String) {

}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun TransactionsScreenUIPreview() {
    MakeMyWinTheme {
        TransactionsScreen()
    }
}