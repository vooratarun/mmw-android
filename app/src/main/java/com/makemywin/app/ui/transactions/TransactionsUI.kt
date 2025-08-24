package com.makemywin.app.ui.transactions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.items
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import com.makemywin.app.models.Transaction
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.EmptyListPlaceHolder
import com.makemywin.app.ui.common.GradientTabRow
import com.makemywin.app.ui.transactions.model.TransactionTab
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.safeParse
import kotlinx.coroutines.flow.flowOf

@Composable
fun TransactionsUI(
    transactionListState: LazyPagingItems<Transaction>,
    selectedTabState: State<TransactionTab>,
    onRefresh: () -> Unit,
    onNeedHelpClicked: (String) -> Unit,
    onDownloadInvoiceClicked: (String) -> Unit,
    onTabSelected: (TransactionTab) -> Unit,
    modifier: Modifier = Modifier,
) {

    CommonScaffold(
        appBar = {
            Column {
                TopAppBar(
                    elevation = Dimens._0,
                    navigationIcon = {
                        BackIcon()
                    },
                    title = {
                        Text(
                            text = "All Transactions",
                            style = AppTypography._16.semiBold()
                        )
                    },
                )

                TabLayout(
                    selectedTabState = selectedTabState,
                    onTabSelected = onTabSelected
                )
            }

        },
        modifier = modifier,
        backgroundColor = MaterialTheme.colors.primary
    ) {

        SwipeRefresh(
            state = rememberSwipeRefreshState(isRefreshing = transactionListState.loadState.refresh is LoadState.Loading),
            onRefresh = onRefresh
        ) {
            transactionListState.apply {
                if(this.itemCount>0) {
                    TransactionsList(
                        transactionListState = this,
                        onNeedHelpClicked = onNeedHelpClicked,
                        onDownloadInvoiceClicked = onDownloadInvoiceClicked
                    )
                }else {
                    when {
                        loadState.refresh is LoadState.Loading -> {
                            EmptyListState()
                        }
                        loadState.refresh is LoadState.Error -> {
                            EmptyListState()
                        }
                        loadState.append is LoadState.Error -> {
                            EmptyListState()
                        }
                    }
                }
            }

        }

    }

}

@Composable
private fun TransactionsList(
    transactionListState: LazyPagingItems<Transaction>,
    onNeedHelpClicked: (String) -> Unit,
    onDownloadInvoiceClicked: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        contentPadding = PaddingValues(bottom = Dimens._100),
        modifier = modifier.fillMaxSize(),
    ) {
        var lastTransactionMonth: String? = null

        items(transactionListState) { txn ->
            txn?.let { transaction ->
                val date = DateFormats.ServerDateTimeFormat
                    .safeParse(transaction.createdAt)
                val monthYear = date?.let { DateFormats.MonthYearFormat.format(it).uppercase() }

//                if (lastTransactionMonth != monthYear) {
//                    this@LazyColumn.stickyHeader {
//                        if (monthYear != null) {
//                            TransactionsHeader(monthYear)
//                        }
//                    }
//                }
                TransactionsItem(
                    transaction = transaction,
                    onNeedHelpClicked = onNeedHelpClicked,
                    onDownloadInvoiceClicked = onDownloadInvoiceClicked
                )
                lastTransactionMonth = monthYear
            }
        }
    }
}

@Composable
private fun EmptyListState(modifier: Modifier = Modifier.fillMaxSize()) {
    EmptyListPlaceHolder(modifier, message = "No transaction to show")
}

private val tabsList = listOf(
    TransactionTab.All,
    TransactionTab.Deposit,
    TransactionTab.Withdraw,
    TransactionTab.Success,
    TransactionTab.Fail,
)

@Composable
fun TabLayout(
    selectedTabState: State<TransactionTab>,
    onTabSelected: (TransactionTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val tabsNames = listOf(
        "All", "Deposit", "Withdraw", "Success", "Fail"
    )
    GradientTabRow(
        selectedTabIndex = tabsList.indexOf(selectedTabState.value),
        tabTextList = tabsNames,
        onTabSelected = { onTabSelected(tabsList[it]) },
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun TransactionsScreenUIPreview() {
    MakeMyWinTheme {
        TransactionsUI(
            transactionListState = flowOf(PagingData.from(listOf<Transaction>())).collectAsLazyPagingItems(),
            selectedTabState = rememberMutableState(value = TransactionTab.Deposit),
            onTabSelected = { },
            onNeedHelpClicked = {},
            onDownloadInvoiceClicked = {},
            onRefresh = {}
        )
    }
}