package com.makemywin.app.ui.my_matches.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.my_matches.models.MyMatchTab
import com.makemywin.app.ui.my_matches.models.MyMatchTab.Completed
import com.makemywin.app.ui.my_matches.models.MyMatchTab.Live
import com.makemywin.app.ui.my_matches.models.MyMatchTab.Upcoming
import com.makemywin.app.utils.Dimens

@Composable
fun MyMatchesPlaceHolder(
    selectedTab: MyMatchTab,
    onClick: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
            .padding(Dimens.marginScreen)
    ) {
        val (imageRef,taglineRef,buttonRef) = createRefs()
        val guideline50 = createGuidelineFromTop(0.5f)

        Image(
            painter = painterResource(id = drawable.ic_empty_list_placeholder),
            contentDescription = "placeholder",
            modifier = Modifier.constrainAs(imageRef){
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                bottom.linkTo(guideline50)
            }
        )
        val message = when (selectedTab) {
            Upcoming -> stringResource(id = string.placeholder_empty_upcoming_message)
            Live -> stringResource(id = string.placeholder_empty_live_message)
            Completed -> stringResource(id = string.placeholder_empty_completed_message)
        }
        Text(
            text = message,
            style = AppTypography._16.semiBold(),
            textAlign = TextAlign.Center,
            modifier = Modifier.constrainAs(taglineRef){
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                top.linkTo(guideline50, margin = 40.dp)
            }
        )
        AppButton(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth().constrainAs(buttonRef){
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                top.linkTo(taglineRef.bottom, margin = 40.dp)
            },
            contentPadding = PaddingValues(Dimens._12),
        ) {
            Text(
                text = stringResource(string.view_upcoming_matches),
                style = AppTypography._16.semiBold(),
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun MyMatchesPlaceHolderPreview() {
    MakeMyWinTheme {
        Surface {
            MyMatchesPlaceHolder(
                Upcoming,
                onClick = {}
            )
        }
    }
}
