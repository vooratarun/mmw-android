package com.makemywin.app.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.custom.AppImage
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.normal
import com.makemywin.app.utils.Dimens

@Composable
fun ErrorPlaceHolder(
    modifier: Modifier = Modifier,
    throwable: Throwable = Throwable()
) {
    Column(
        modifier = modifier.background(AppColors.Green10),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppImage(
            model = painterResource(id = R.drawable.ic_nothing_found),
            modifier = Modifier.fillMaxWidth().padding(Dimens.marginScreen).padding(bottom = Dimens._24)
        )
        Text(
            text = "Something went wrong, please try again later, we'll fix it soon.",
            maxLines = 2,
            textAlign = TextAlign.Center,
            style = AppTypography._16.normal(),
            modifier = Modifier.padding(Dimens.marginScreen)
        )
    }

}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun EmptyListPlaceHolder(
    modifier: Modifier = Modifier,
    message: String = "Oops! No results found.",
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppImage(
            model = painterResource(id = R.drawable.ic_nothing_found),
            modifier = Modifier.fillMaxWidth().padding(Dimens.marginScreen).padding(bottom = Dimens._24)
        )
        Text(
            text = message,
            maxLines = 2,
            textAlign = TextAlign.Center,
            style = AppTypography._16.normal(),
            modifier = Modifier.padding(Dimens.marginScreen)
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun NoInternetPlaceHolder() {
    Column(
        modifier = Modifier.background(AppColors.Green10),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AppImage(
            model = painterResource(id = R.drawable.img_no_internet),
            modifier = Modifier.fillMaxWidth().padding(Dimens.marginScreen).padding(bottom = Dimens._24)
        )
        Text(
            text = "Could not connect to internet, please check your connection",
            maxLines = 2,
            textAlign = TextAlign.Center,
            style = AppTypography._16.normal(),
            modifier = Modifier.padding(Dimens.marginScreen)
        )
    }
}
