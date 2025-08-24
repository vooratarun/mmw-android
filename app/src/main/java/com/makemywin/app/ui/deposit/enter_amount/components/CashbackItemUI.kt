package com.makemywin.app.ui.deposit.enter_amount.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.CashbackItem
import com.makemywin.app.preview.sampleCashbackItems
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.utils.AppGradients.Green.crossGradient
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState

@Composable
fun CashbackItemUI(
    cashbackItem: CashbackItem,
    isSelected: State<Boolean>,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bgShape = RoundedCornerShape(topStart = Dimens._8, bottomEnd = Dimens._8)
    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .padding(Dimens._4)
                .background(
                    color = MaterialTheme.colors.secondaryVariant.copy(alpha = .1f),
                )
                .border(
                    width = Dimens._1,
                    brush = crossGradient,
                    shape = bgShape
                )
                .clip(bgShape)
                .clickable(onClick = onClick)
        ) {
            AmountInfo(
                title = stringResource(R.string.add).uppercase(),
                amount = cashbackItem.amount.amount.toInt()
            )
            AmountInfo(
                title = stringResource(R.string.get).uppercase(),
                amount = cashbackItem.finalAmount.amount.toInt(),
                modifier = Modifier
                    .background(
                        brush = crossGradient,
                        shape = bgShape
                    )
            )
        }
        if (isSelected.value) {
            AppImage(
                model = painterResource(id = R.drawable.ic_selected),
                contentDescription = "",
                modifier = Modifier.align(Alignment.TopEnd)
            )
        }
    }

}

@Composable
private fun AmountInfo(
    title: String,
    amount: Int,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = Dimens._16),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            style = AppTypography._12.medium()
        )
        Spacer(modifier = Modifier.height(Dimens._6))
        Text(
            text = "₹$amount",
            style = AppTypography._16.semiBold()
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
internal fun CashbackItemUIPreview() {
    MakeMyWinTheme {
        Surface(
            color = MaterialTheme.colors.primary,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Dimens.marginScreen),
                horizontalArrangement = Arrangement.spacedBy(Dimens._8)
            ) {
                sampleCashbackItems.forEach {
                    CashbackItemUI(
                        cashbackItem = it,
                        modifier = Modifier.weight(1f),
                        isSelected = rememberMutableState(value = it.amount.amount.toInt() == 1000),
                        onClick = {},
                    )
                }
            }
        }
    }
}
