package com.makemywin.app.ui.profile.innerScreens.aboutUs

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.BuildConfig
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.LabelLarge
import com.makemywin.app.utils.Dimens

@Composable
fun AboutUsUI() {

    CommonScaffold(
        appBar = { AppBar() },
        body = { Body() }
    )
}

@Composable
private fun AppBar(modifier: Modifier = Modifier) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {
            Text(
                text = stringResource(string.about_us),
                style = AppTypography._16.semiBold()
            )
        },
        modifier = modifier
    )
}

@Composable
private fun Body(modifier: Modifier = Modifier) {

    Column(modifier = modifier.padding(Dimens.marginScreen)) {

        /// need to change logo
        AppImage(
            modifier = Modifier.fillMaxWidth(),
            model = painterResource(id = drawable.logo_about_us),
            contentDescription = "Logo"
        )

        Text(
            modifier = Modifier.padding(top = Dimens._24),
            text = stringResource(string.about_us_lengthy),
            style = AppTypography._14
        )
        Text(
            modifier = Modifier.padding(top = Dimens._12),
            text = stringResource(string.about_us_mail),
            style = AppTypography._14
        )

        Text(modifier = Modifier
            .padding(top = Dimens._24)
            .alpha(0.7f), text = stringResource(string.why_us),
            style = AppTypography._14)

        Text(modifier = Modifier.padding(top = Dimens._8), text = stringResource(string.unique_features),
            style = AppTypography._14.medium())


        LabelLarge(
            text = stringResource(id = string.winning_rate),
            dotColor = AppColors.Gray80,
            modifier = Modifier.padding(top = Dimens._12)
        )
        LabelLarge(
            text = stringResource(id = string.auto_create_desc),
            dotColor = AppColors.Gray80,
            modifier = Modifier.padding(top = Dimens._12)
        )
        LabelLarge(
            text = stringResource(id = string.instant_withdrawl),
            dotColor = AppColors.Gray80,
            modifier = Modifier.padding(top = Dimens._12)
        )

        Spacer(modifier = Modifier.weight(1f))
        Text(
            modifier = Modifier
                .padding(top = Dimens._24)
                .fillMaxWidth(),
            text = "MMW ${BuildConfig.VERSION_NAME}",
            style = AppTypography._14,
            textAlign = TextAlign.Center,
        )
        Image(
            modifier = Modifier
                .padding(vertical = Dimens._20)
                .fillMaxWidth(),
            painter = painterResource(id = drawable.ic_features_light),
            contentDescription = "winnings icon",
            alignment = Alignment.Center
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun AboutUsUIPreview() {
    MakeMyWinTheme {
        AboutUsUI(

        )
    }
}
