package com.makemywin.app.ui.profile.innerScreens.fairPlay

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.custom.AppImage
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.profile.components.ProfileItem
import com.makemywin.app.utils.Dimens

@Composable
fun FairPlayScreenUI() {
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
                text = stringResource(string.mmw_fair_play),
                style = AppTypography._16.semiBold()
            )
        },
        modifier = modifier
    )
}

@Composable
private fun Body(modifier: Modifier = Modifier) {

    Column(modifier = modifier.padding(Dimens.marginScreen)) {

        AppImage(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens._32),
            model = painterResource(id = drawable.ic_fair_play_color),
            contentDescription = "fair play"
        )
        Text(
            modifier = Modifier.padding(top = Dimens._20),
            text = stringResource(string.mmw_fair_play_desc),
            style = AppTypography._14.normal()
        )
        Card(modifier = modifier.padding(top = Dimens._16)) {
            Column {
                ProfileItem(
                    title = stringResource(string.real_player),
                    description = stringResource(string.real_player_desc),
                )
                ProfileItem(
                    title = stringResource(string.no_cheat),
                    description = stringResource(string.no_cheat_desc),
                )
                ProfileItem(
                    title = stringResource(string.sec_priv),
                    description = stringResource(string.sec_priv_desc),
                )
                ProfileItem(
                    title = stringResource(string.secure_paym),
                    description = stringResource(string.secure_paym_desc),
                )
            }
        }
        Spacer(modifier = Modifier.weight(1f))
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
private fun FairPlayScreenUIPreview() {
    MakeMyWinTheme {
        FairPlayScreenUI(

        )
    }
}
