package com.makemywin.app.ui.referral

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.models.ReferralItem
import com.makemywin.app.preview.sampleReferral
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.utils.Dimens

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun ReferralItem(
    referralItem: ReferralItem,
    modifier: Modifier = Modifier,
) {
    ConstraintLayout(
        modifier = modifier
            .background(MaterialTheme.colors.primary)
            .padding(
                top = Dimens._12,
                start = Dimens.marginScreen,
                end = Dimens.marginScreen),
        ) {

        val (profilePicRef, nameRef, statusRef, dividerRef) = createRefs()
        val statusMargin = createGuidelineFromAbsoluteRight(0.35f)

        CircularInitialsText(
            name = referralItem.name,
            modifier = Modifier.constrainAs(profilePicRef){
                start.linkTo(parent.start)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
            })
        Text(
            text = referralItem.name,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(horizontal = Dimens._12)
                .constrainAs(nameRef){
                    start.linkTo(profilePicRef.end)
                    top.linkTo(profilePicRef.top)
                    bottom.linkTo(profilePicRef.bottom)
                },
            style = AppTypography._16.medium(color = AppColors.White),
        )
        Column(modifier = Modifier.padding(start = Dimens._12).constrainAs(statusRef){
            end.linkTo(parent.end)
            start.linkTo(statusMargin)
            top.linkTo(parent.top)
            bottom.linkTo(parent.bottom)
        }) {
            Text(
                text = referralItem.status,
                style = AppTypography._14.medium(color = AppColors.Green80),
            )
            if (referralItem.credits != "0"){
                Text(
                    text = "wohoo!! you got ₹${referralItem.credits}",
                    style = AppTypography._12.medium(color = AppColors.Green80)
                )
            }
        }

        Divider(modifier = Modifier.constrainAs(dividerRef){
            top.linkTo(profilePicRef.bottom)
        }
            .fillMaxWidth()
            .alpha(0.5f)
            .padding(top = Dimens._12),
            color = AppColors.Gray10,
            thickness = 1.dp)
    }

}

@Composable
private fun CircularInitialsText(name: String, modifier: Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .background(AppColors.Green80, shape = CircleShape)
            .size(40.dp)
    ) {
        Text(
            text = name.substring(0, 1),
            style = AppTypography._16.bold(),
            textAlign = TextAlign.Center,
            color = AppColors.Black)
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun TransactionsItemPreview() {
    MakeMyWinTheme {
        Surface(
            color = MaterialTheme.colors.primary

        ) {

            ReferralItem(
                referralItem = sampleReferral.referrals.first(),
            )
        }

    }
}
