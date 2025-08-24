package com.makemywin.app.ui.transactions

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.makemywin.app.R.drawable
import com.makemywin.app.models.Transaction
import com.makemywin.app.preview.sampleTransactionList
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.Label
import com.makemywin.app.ui.utils.AppGradients
import com.makemywin.app.utils.DateFormats
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.safeParse

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun TransactionsItem(
    transaction: Transaction,
    onNeedHelpClicked: (String) -> Unit,
    onDownloadInvoiceClicked: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var isExpanded by remember { mutableStateOf(false) }


    Column(
        modifier = modifier
            .background(
                if (isExpanded)
                    AppGradients.Gray.horizontalGradient
                else
                    SolidColor(MaterialTheme.colors.primary)
            )
            .clickable(onClick = { isExpanded = !isExpanded })
            .padding(
                top = Dimens._12,
                start = Dimens.marginScreen,
                end = Dimens.marginScreen
            ),

        ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = transaction.txnMessage,
                style = AppTypography._14.medium(),
            )
            ColourEncodedAmountText(transaction)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens._8),
            verticalAlignment = Alignment.CenterVertically
        ) {

            val date = DateFormats.ServerDateTimeFormat
                .safeParse(transaction.createdAt)
            date?.let {
                val dayMonthAndDate = DateFormats.DateTimeFormat.format(it)
                val dateString = dayMonthAndDate.format(it)
                Text(
                    text = dateString,
                    style = AppTypography._12.medium(),
                    modifier = Modifier.alpha(0.7f)
                )
            }

            when (transaction.txnStatus) {
                "pending", "create" ->
                    Surface(
                        color = AppColors.Transparent,
                        contentColor = AppColors.Yellow
                    ) {
                        Label(
                            text = "PENDING",
                            dotColor = AppColors.Yellow,
                            modifier = Modifier.padding(start = Dimens._12)
                        )
                    }
                "fail" -> Surface(
                    color = AppColors.Transparent,
                    contentColor = AppColors.Red100
                ) {
                    Label(
                        text = "FAILED",
                        dotColor = AppColors.Red100,
                        modifier = Modifier.padding(start = Dimens._12)
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))
            Image(
                painter = painterResource(id = if (isExpanded)
                    drawable.ic_arrow_top else drawable.ic_arrow_bottom
                ),
                contentDescription = "down arrow"
            )
        }

        AnimatedVisibility(visible = isExpanded) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = Dimens._8, bottom = Dimens._20),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column {
                    Text(
                        text = "Transaction ID",
                        style = AppTypography._12.normal(),
                        modifier = Modifier.alpha(0.7f)
                    )
                    Text(
                        modifier = Modifier.padding(top = Dimens._6),
                        text = transaction.id,
                        style = AppTypography._14.medium(),
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clickable { onNeedHelpClicked(transaction.id) }) {
                    Image(
                        painter = painterResource(id = drawable.ic_help),
                        contentDescription = "down arrow"
                    )
                    Text(
                        modifier = Modifier.padding(top = Dimens._4),
                        text = "Need Help",
                        style = AppTypography._14.medium(),
                    )
                }

            }
        }
        if (isExpanded.not()) {
            Divider(modifier = Modifier
                .fillMaxWidth()
                .alpha(0.6f)
                .padding(top = Dimens._12),
                color = AppColors.Gray10,
                thickness = 1.dp)
        }
    }

}

@Composable
fun TransactionsHeader(month: String) {
    Row(
        modifier = Modifier
            .background(AppColors.Black)
            .fillMaxWidth()
            .padding(top = Dimens._12)
            .padding(vertical = Dimens._4, horizontal = Dimens.marginScreen),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            modifier = Modifier.alpha(0.8f),
            text = month,
            style = AppTypography._12.medium(),
        )
    }
}

@Composable
private fun ColourEncodedAmountText(transaction: Transaction) {
    val textColour = when {
        transaction.txnStatus == "fail" -> AppColors.Red100
        transaction.txnStatus == "pending" || transaction.txnStatus == "create" ->
            AppColors.Yellow
        transaction.symbol == "positive" -> AppColors.Green80
        else -> AppColors.White
    }
    val symbol = if (transaction.symbol == "positive") "+" else "-"
    Text(
        text = "$symbol ₹${transaction.amount.getDisplayAmount()}",
        style = AppTypography._16.semiBold(textColour),
    )
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun TransactionsItemPreview() {
    MakeMyWinTheme {
        Surface(
            color = MaterialTheme.colors.primary

        ) {

            TransactionsItem(
                transaction = sampleTransactionList[3],
                onNeedHelpClicked = {},
                onDownloadInvoiceClicked = {}
            )
        }

    }
}
