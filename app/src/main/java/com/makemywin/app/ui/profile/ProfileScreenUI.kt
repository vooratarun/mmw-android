package com.makemywin.app.ui.profile

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.IntrinsicSize.Max
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Card
import androidx.compose.material.LocalContentColor
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.BuildConfig
import com.makemywin.app.R
import com.makemywin.app.R.string
import com.makemywin.app.models.UserInfo
import com.makemywin.app.preview.sampleUserInfo
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.common.BackIcon
import com.makemywin.app.ui.common.CommonScaffold
import com.makemywin.app.ui.common.Render
import com.makemywin.app.ui.profile.ProfileBottomSheets.ChangePicture
import com.makemywin.app.ui.profile.ProfileBottomSheets.None
import com.makemywin.app.ui.profile.ProfileBottomSheets.SignOutConfirmation
import com.makemywin.app.ui.profile.components.ProfileHeader
import com.makemywin.app.ui.profile.components.ProfileItem
import com.makemywin.app.ui.profile.dialogs.LogoutDialog
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.TaskState
import com.makemywin.app.utils.rememberMutableState
import com.makemywin.app.utils.rememberTaskStateSuccess
import com.ramcosta.composedestinations.spec.Direction

@Composable
fun ProfileScreenUI(
    userInfoState: State<TaskState<UserInfo>>,
    openDestination: (Direction) -> Unit,
    onAddCashClick: () -> Unit,
    onCameraClick: () -> Unit,
    onEditClick: () -> Unit,
    onHelpCentreClick: () -> Unit,
    onAboutUsClick: () -> Unit,
    onContactUsClick: () -> Unit,
    onFairPlayClick: () -> Unit,
    onTransactionHistoryClick: () -> Unit,
    onWithdrawClick: () -> Unit,
    onLogoutClick: suspend () -> Unit,
) {
    val bottomSheetState = rememberMutableState(value = None)
    CommonScaffold(
        appBar = { AppBar() },
        appBarExtra = {
            userInfoState.Render {
                AppBarExtra(
                    userInfo = it,
                    onEditClick = onEditClick,
                    onCameraClick = {
                        bottomSheetState.value = ChangePicture
                    },
                )
            }
        },
        body = {
            Body(
                openDestination = openDestination,
                onAddCashClick = onAddCashClick,
                onLogoutClick = {
                    bottomSheetState.value = SignOutConfirmation
                },
                onHelpCentreClick = onHelpCentreClick,
                onAboutUsClick = onAboutUsClick,
                onContactUsClick = onContactUsClick,
                onFairPlayClick = onFairPlayClick,
                onWithdrawClick = onWithdrawClick,
                onTransactionHistoryClick = onTransactionHistoryClick
            )
        }
    )
    val onDismiss = remember(bottomSheetState) {
        {
            bottomSheetState.value = None
        }
    }
    when (bottomSheetState.value) {
        SignOutConfirmation -> {
            LogoutDialog(
                logout = onLogoutClick,
                onDismiss = onDismiss
            )
        }
        ChangePicture -> {

        }
        None -> {}
    }
}

@Composable
private fun AppBar(modifier: Modifier = Modifier) {
    TopAppBar(
        navigationIcon = {
            BackIcon()
        },
        title = {
            Text(
                text = stringResource(string.settings),
                style = AppTypography._16.semiBold()
            )
        },
        modifier = modifier
    )
}

@Composable
private fun AppBarExtra(
    userInfo: UserInfo,
    onEditClick: () -> Unit,
    onCameraClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ProfileHeader(
        userInfo = userInfo,
        onEditClick = onEditClick,
        onCameraClick = onCameraClick,
        modifier = modifier.padding(top = Dimens._8, bottom = Dimens._20),
    )
}

@Composable
private fun Body(
    openDestination: (Direction) -> Unit,
    onLogoutClick: suspend () -> Unit,
    onAddCashClick: () -> Unit,
    onTransactionHistoryClick: () -> Unit,
    onWithdrawClick: () -> Unit,
    onHelpCentreClick: () -> Unit,
    onAboutUsClick: () -> Unit,
    onContactUsClick: () -> Unit,
    onFairPlayClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Dimens.marginScreen),
    ) {
        MoneySection(
            onAddCashClick = onAddCashClick,
            onWithdrawClick = onWithdrawClick,
            onTransactionHistoryClick = onTransactionHistoryClick
        )
        HelpSection(onHelpCentreClick, onAboutUsClick, onContactUsClick, onFairPlayClick)
        LogoutSection(onLogoutClick = onLogoutClick)
        BottomSection(openDestination = openDestination)
        Spacer(modifier = Modifier.height(Dimens._60))
    }
}

@Composable
private fun Title(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        style = AppTypography._14.medium(
            LocalContentColor.current.copy(alpha = .7f)
        ),
        modifier = modifier.padding(
            top = Dimens._20,
            bottom = Dimens._12
        )
    )
}

@Composable
private fun MoneySection(
    onAddCashClick: () -> Unit,
    onWithdrawClick: () -> Unit,
    onTransactionHistoryClick: () -> Unit,
) {
    Title(text = stringResource(string.money))
    Card {
        Column {
            ProfileItem(
                title = stringResource(string.add_cash),
                icon = painterResource(id = R.drawable.ic_add_cash),
                onClick = onAddCashClick
            )
            ProfileItem(
                title = stringResource(string.transaction_history),
                icon = painterResource(id = R.drawable.ic_transaction_history),
                onClick = onTransactionHistoryClick
            )
            ProfileItem(
                title = stringResource(string.withdrawals),
                icon = painterResource(id = R.drawable.ic_withdraw_money),
                onClick = onWithdrawClick
            )
        }
    }
}

@Composable
private fun HelpSection(
    onHelpCentreClick: () -> Unit,
    onAboutUsClick: () -> Unit,
    onContactUsClick: () -> Unit,
    onFairPlayClick: () -> Unit,
) {
    Title(text = stringResource(string.help))
    Card {
        Column {
            /*ProfileItem(
                title = stringResource(string.my_reported_issues),
                icon = painterResource(id = R.drawable.ic_my_issues)
            )*/
            ProfileItem(
                title = stringResource(string.help_centre),
                icon = painterResource(id = R.drawable.ic_help_centre),
                onClick = onHelpCentreClick
            )
            ProfileItem(
                title = stringResource(string.about_us),
                icon = painterResource(id = R.drawable.ic_about_us),
                onClick = onAboutUsClick
            )
            ProfileItem(
                title = stringResource(string.contact_us),
                icon = painterResource(id = R.drawable.ic_contact_us),
                onClick = onContactUsClick
            )
            ProfileItem(
                title = stringResource(string.mmw_fair_play),
                icon = painterResource(id = R.drawable.ic_fair_play),
                onClick = onFairPlayClick
            )
        }
    }
}

@Composable
private fun LogoutSection(
    onLogoutClick: suspend () -> Unit,
) {
    Spacer(modifier = Modifier.height(Dimens.marginScreen))
    Card {
        ProfileItem(
            title = stringResource(string.logout),
            icon = painterResource(id = R.drawable.ic_logout),
            onClick = onLogoutClick
        )
    }
}

@Composable
private fun BottomSection(
    openDestination: (Direction) -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    val  tncUrl = stringResource(id = string.tnc_url)
    val  privacyUrl = stringResource(id = string.tnc_url)
    Spacer(modifier = Modifier.height(Dimens.marginScreen))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(Max)
            .alpha(.7f),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(string.terms_and_conditions),
            style = AppTypography._14.medium(),
            textDecoration = TextDecoration.Underline,
            modifier = Modifier
                .weight(1f)
                .clickable {
                    uriHandler.openUri(
                        Uri
                            .parse(tncUrl)
                            .toString()
                    )
                },
            textAlign = TextAlign.End
        )
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = Dimens._32)
                .width(Dimens._1)
                .background(color = LocalContentColor.current)
        )
        Text(
            text = stringResource(string.privacy_policy),
            style = AppTypography._14.medium(),
            textDecoration = TextDecoration.Underline,
            modifier = Modifier
                .weight(1f)
                .clickable {
                    uriHandler.openUri(
                        Uri
                            .parse(privacyUrl)
                            .toString()
                    )
                }
        )
    }
    Spacer(modifier = Modifier.height(Dimens._16))
    Text(
        text = "MMW ${BuildConfig.VERSION_NAME}",
        style = AppTypography._14.medium(),
        textDecoration = TextDecoration.Underline,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .alpha(.7f),
    )
}

private enum class ProfileBottomSheets {
    None, SignOutConfirmation, ChangePicture
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun ProfileScreenUIPreview() {
    MakeMyWinTheme {
        ProfileScreenUI(
            userInfoState = rememberTaskStateSuccess(value = sampleUserInfo[0]),
            onCameraClick = {},
            openDestination = {},
            onLogoutClick = {},
            onAddCashClick = {},
            onHelpCentreClick = {},
            onAboutUsClick = {},
            onContactUsClick = {},
            onFairPlayClick = {},
            onTransactionHistoryClick = {},
            onWithdrawClick = {},
            onEditClick = {}
        )
    }
}
