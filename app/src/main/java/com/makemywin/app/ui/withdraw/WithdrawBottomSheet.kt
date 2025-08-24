package com.makemywin.app.ui.withdraw

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.makemywin.app.R.drawable
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BottomSheet
import com.makemywin.app.ui.utils.AppPathEffects
import com.makemywin.app.ui.utils.dashedBorder
import com.makemywin.app.utils.Dimens
import kotlinx.coroutines.delay
import java.util.concurrent.TimeUnit

@Composable
fun WithdrawBottomSheet(
    amount: String,
    upiId: String,
    onDismiss: () -> Unit,
) {
    BottomSheet(
        onDismiss = onDismiss
    ) {
        WithdrawBottomSheetUI(
            amount = amount,
            upiId = upiId,
        )
    }

}

@Composable
private fun WithdrawBottomSheetUI(
    amount: String,
    upiId: String,
) {

    var currentTime by remember { mutableStateOf(300L) }
    LaunchedEffect(key1 = currentTime) {
        if (currentTime > 0) {
            delay(1000L)
            currentTime -= 1L
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(Dimens.marginScreen),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            modifier = Modifier
                .padding(top = Dimens._12),
            text = "Withdrawal Started",
            style = AppTypography._16.semiBold(color = AppColors.Black)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens._32),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Card(
                border = BorderStroke(
                    width = Dimens._1,
                    color = AppColors.Gray85
                )
            ) {

                Text(
                    modifier = Modifier
                        .padding(vertical = Dimens._12, horizontal = Dimens._20),
                    text = "₹$amount",
                    style = AppTypography._16.semiBold(color = AppColors.Black)
                )
            }

            Divider(
                color = AppColors.Gray85,
                thickness = 1.dp,
                modifier = Modifier
                    .height(1.dp)
                    .width(Dimens._64)
            )

            Box(
                modifier = Modifier
                    .size(Dimens._16)
                    .background(AppColors.Green90, CircleShape)
            )
            Canvas(
                modifier = Modifier
                    .height(1.dp)
                    .width(Dimens._64)
            ) {

                drawLine(
                    color = AppColors.Gray85,
                    start = Offset(0f, 0f),
                    end = Offset(size.width, 0f),
                    pathEffect = AppPathEffects.dottedLine
                )
            }

            Card(
                modifier = Modifier.dashedBorder(
                    BorderStroke(
                        width = .5f.dp,
                        color = AppColors.Gray85
                    ),
                    shape = MaterialTheme.shapes.medium, 3.dp, 3.dp
                )
            ) {

                Image(
                    painterResource(id = drawable.ic_upi_dark),
                    contentDescription = "",
                    modifier = Modifier.padding(Dimens._12)
                )
            }

        }

        Text(
            modifier = Modifier
                .alpha(0.8f)
                .padding(top = Dimens._12),
            style = AppTypography._16.medium(),
            textAlign = TextAlign.Center,
            text = upiId,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.padding(Dimens._36),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = AppColors.Green90,
                    modifier = Modifier.size(140.dp),
                    progress = currentTime / 300f,
                    strokeWidth = Dimens._16
                )
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    val millis = currentTime * 1000
                    val text = String.format("%d:%02d\nmins",
                        TimeUnit.MILLISECONDS.toMinutes(millis),
                        TimeUnit.MILLISECONDS.toSeconds(millis) -
                            TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millis))
                    )
                    Text(
                        text = text,
                        style = AppTypography._16.semiBold(AppColors.Black)
                    )
                }
            }
        }

        Text(
            modifier = Modifier
                .alpha(0.7f)
                .padding(horizontal = Dimens._48),
            style = AppTypography._12.normal(),
            textAlign = TextAlign.Center,
            text = "Money sent to UPI account. We'll inform you once we get response from your UPI account. You can wait or go play games.",
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun WithdrawBottomSheetUIPreview() {
    MakeMyWinTheme {
        WithdrawBottomSheetUI(
            amount = "1000",
            "upiId@upi"
        )
    }
}
