package com.makemywin.app.ui.deposit.payment_screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource 
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.utils.Dimens

@Composable
fun PaymentScreenUI(
    amount: String,
    availableUpiApps: ArrayList<String>,
    startDeposit: (Int, String, String) -> Unit,// amount, cashbackId, upiAppId
    cashbackId: String,
) {
    val phonePeId = "com.phonepe.app"
    val googlePayId = "com.google.android.apps.nbu.paisa.user"
    val amazonPayId = "in.amazon.mShop.android.shopping"
    val paytmId = "net.one97.paytm"

    Scaffold(
        topBar = {
            AppBar()
        },
        backgroundColor = MaterialTheme.colors.primary
    ) {

        Card(
            border = BorderStroke(
                width = Dimens._1,
                color = AppColors.Gray10
            ),
            modifier = Modifier.padding(Dimens.marginScreen)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppColors.BlueishGray)
                    .padding(vertical = Dimens._16),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                if (availableUpiApps.contains(paytmId)) {
                    PaymentModeItem(
                        name = "Paytm UPI",
                        amount = amount,
                        cashbackId = cashbackId,
                        image = R.drawable.ic_paytm,
                        appId = paytmId,
                        startDeposit = startDeposit
                    )
                    Divider(color = AppColors.Gray80, modifier = Modifier
                        .fillMaxWidth(0.92f)
                        .padding(bottom = Dimens._8)
                        .height(Dimens._1))
                }
                if (availableUpiApps.contains(phonePeId)) {
                    PaymentModeItem(
                        name = "PhonePe",
                        image = R.drawable.ic_phonepe,
                        amount = amount,
                        appId = phonePeId,
                        startDeposit = startDeposit,
                        cashbackId = cashbackId
                    )
                    Divider(color = AppColors.Gray80, modifier = Modifier
                        .fillMaxWidth(0.92f)
                        .padding(bottom = Dimens._8)
                        .height(Dimens._1))
                }
                if (availableUpiApps.contains(googlePayId)) {
                    PaymentModeItem(
                        name = "Google Pay UPI",
                        image = R.drawable.ic_gpay,
                        amount = amount,
                        appId = googlePayId,
                        startDeposit = startDeposit,
                        cashbackId = cashbackId
                    )
                    Divider(color = AppColors.Gray80, modifier = Modifier
                        .fillMaxWidth(0.92f)
                        .padding(bottom = Dimens._8)
                        .height(Dimens._1))
                }
                if (availableUpiApps.contains(amazonPayId)) {
                    PaymentModeItem(
                        name = "Amazon Pay UPI",
                        image = R.drawable.ic_amazonpay,
                        amount = amount,
                        appId = amazonPayId,
                        startDeposit = startDeposit,
                        cashbackId = cashbackId
                    )
                }
            }
        }
    }
}

@Composable
private fun PaymentModeItem(
    name: String,
    image: Int,
    amount: String,
    appId: String,
    startDeposit: (Int, String, String) -> Unit,
    cashbackId: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens._16)
            .padding(vertical = Dimens._14)
            .clickable { startDeposit(amount.toInt(), cashbackId, appId) },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppImage(
                model = image,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(Dimens._32)
            )
            Spacer(modifier = Modifier.width(Dimens._12))
            Text(
                text = name,
                style = AppTypography._14.medium(color = AppColors.White),
            )
        }
        AppImage(
            model = painterResource(id = R.drawable.ic_right_arrow),
            colorFilter = ColorFilter.tint(AppColors.Gray10),
            modifier = Modifier
                .size(Dimens._32)
                .padding(Dimens._6)
        )
    }
}

@Composable
private fun AppBar(
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = stringResource(id = string.payment_methods)
                    )
                }
                Row(
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = Dimens.marginScreen)
                ) {
                    AppImage(
                        model = painterResource(id = R.drawable.ic_payment_screen),
                        modifier = Modifier.height(Dimens._32)
                    )
                }
            }

        },
        modifier = modifier
    )
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
internal fun DepositScreenUIPreview() {
    MakeMyWinTheme {
        PaymentScreenUI(
            amount = "10",
            availableUpiApps = ArrayList(),
            startDeposit = { _, _, _ -> },
            cashbackId = ""
        )
    }
}
