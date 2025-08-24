package com.makemywin.app.ui.on_boarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.makemywin.app.R.dimen
import com.makemywin.app.R.drawable
import com.makemywin.app.R.string
import com.makemywin.app.components.AppButton
import com.makemywin.app.components.PagerIndicator
import com.makemywin.app.theme.AppColors
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.bold
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens

@Composable
fun OnBoardingScreenUI(
    modifier: Modifier = Modifier,
    navigateToLogin: suspend () -> Unit,
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
            .padding(
                horizontal = dimensionResource(id = dimen.spacing_layout_horizontal),
                vertical = dimensionResource(id = dimen.spacing_layout_vertical)
            )
    ) {
        val (buttonRef, headerRef, imagePagerRef) = createRefs()
        Column(
            modifier = Modifier.constrainAs(headerRef) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            },
            horizontalAlignment = Alignment.Start,
        ) {
            Text(
                text = stringResource(string.hello),
                style = AppTypography._34.bold(),
                textAlign = TextAlign.Start,
            )
            Spacer(modifier = Modifier.height(Dimens._12))
            Text(
                text = stringResource(string.onboarding_tagline),
                style = AppTypography._16.medium(color = AppColors.Gray20),
                textAlign = TextAlign.Start,
            )
        }
        AppButton(
            onClick = navigateToLogin,
            modifier = Modifier.constrainAs(buttonRef) {
                bottom.linkTo(parent.bottom)
                centerHorizontallyTo(parent)
                width = Dimension.fillToConstraints
            }
        ) {
            Text(
                text = stringResource(string.lets_get_started),
                style = AppTypography._16.semiBold()
            )
        }

        ImagePager(modifier = Modifier.constrainAs(imagePagerRef) {
            linkTo(
                top = headerRef.bottom,
                bottom = buttonRef.top,
                bias = .5f
            )
        })
    }
}

@OptIn(ExperimentalPagerApi::class)
@Composable
private fun ImagePager(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val pagerState = rememberPagerState()
        HorizontalPager(
            count = 3,
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) {
            PagerItem(
                painter = painterResource(id = drawable.ic_on_boarding_1),
                text = "Enjoy the freedom for your money"
            )
        }
        Spacer(modifier = Modifier.height(Dimens._16))
        PagerIndicator(
            selectedIndex = pagerState.currentPage,
            count = pagerState.pageCount,
        )
    }
}

@Composable
private fun PagerItem(
    painter: Painter,
    text: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painter,
            contentDescription = "On boarding slides",
            modifier = Modifier
                .fillMaxWidth(.9f)

        )
        Spacer(modifier = Modifier.height(Dimens._48))
        Text(
            text = text,
            style = AppTypography._20.semiBold(),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun OnBoardingScreenUIPreview() {
    MakeMyWinTheme {
        Surface(color = MaterialTheme.colors.primary) {
            OnBoardingScreenUI {

            }
        }

    }
}