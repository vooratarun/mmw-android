package com.makemywin.app.ui.common

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.makemywin.app.components.AppButton
import com.makemywin.app.components.AppButtonOutlined
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens

@Composable
fun BottomButtons(
    positiveButtonText: String,
    onPositiveButtonClick: suspend () -> Unit,
    negativeButtonText: String,
    onNegativeButtonClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.marginScreen)
            .padding(top = Dimens._8)
            .padding(bottom = Dimens.marginScreen)
    ) {

        AppButtonOutlined(
            onClick = onNegativeButtonClick,
            contentPadding = PaddingValues(vertical = Dimens._12),
            modifier = Modifier
                .weight(1f)
        ) {
            Text(
                text = negativeButtonText,
                style = AppTypography._16.semiBold(color = MaterialTheme.colors.secondaryVariant),
            )
        }
        Spacer(modifier = Modifier.width(Dimens._16))
        AppButton(
            onClick = onPositiveButtonClick,
            contentPadding = PaddingValues(vertical = Dimens._12),
            modifier = Modifier
                .weight(1f)
        ) {
            Text(
                text = positiveButtonText,
                style = AppTypography._16.semiBold(color = Color.White),
            )
        }

    }
}