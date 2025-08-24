package com.makemywin.app.ui.contests.join_contest.success

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R
import com.makemywin.app.components.AppButton
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens

@Composable
fun JoinContestSuccessScreenUI(
    onGoToMyMatchesClicked: suspend () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(AppColors.Black)
            .fillMaxSize()
            .padding(horizontal = Dimens.marginScreen),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(id = R.drawable.ic_deposit_success),
            contentDescription = "success image",
            modifier = Modifier.fillMaxWidth()
        )
        Text(text = "Success!",
            textAlign = TextAlign.Center,
            style = AppTypography._24.semiBold(color = MaterialTheme.colors.onPrimary),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens._20))
        Text(
            text = "You have successfully joined the contest",
            textAlign = TextAlign.Center,
            style = AppTypography._14.medium(color = MaterialTheme.colors.onPrimary),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens._12))
        AppButton(
            onClick = { onGoToMyMatchesClicked() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens._40),
            contentPadding = PaddingValues(Dimens._12)
        ) {
            Text(
                text = "Go to My Matches",
                style = AppTypography._16.semiBold(color = AppColors.Black)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun JoinContestSuccessUIPreview() {
    MakeMyWinTheme {
        JoinContestSuccessScreenUI(
            onGoToMyMatchesClicked = {}
        )
    }
}