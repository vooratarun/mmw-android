package com.makemywin.app.ui.profile.innerScreens.helpCentre

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Card
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R.string
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.profile.components.ProfileItem
import com.makemywin.app.utils.Dimens

@Composable
fun HelpCentreUI() {
    CommonScaffold(
        appBar = { AppBar() },
        body = { HelpItems() }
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
                text = stringResource(string.help_centre),
                style = AppTypography._16.semiBold()
            )
        },
        modifier = modifier
    )
}

@Composable
private fun HelpItems(modifier: Modifier = Modifier) {

    Card(modifier = modifier.padding(Dimens.marginScreen)) {
        Column {

            ProfileItem(
                title = stringResource(string.what_and_how),
                description = stringResource(string.what_and_how_desc),
            )
            ProfileItem(
                title = stringResource(string.under_18),
                description = stringResource(string.under_18_desc),
            )
            ProfileItem(
                title = stringResource(string.multiple_account),
                description = stringResource(string.multiple_account_desc),
            )
            ProfileItem(
                title = stringResource(string.delete_account),
                description = stringResource(string.delete_account_desc),
            )
            ProfileItem(
                title = stringResource(string.info_secure),
                description = stringResource(string.info_secure_desc),
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun HelpCentreUIPreview() {
    MakeMyWinTheme {
        HelpCentreUI(

        )
    }
}
