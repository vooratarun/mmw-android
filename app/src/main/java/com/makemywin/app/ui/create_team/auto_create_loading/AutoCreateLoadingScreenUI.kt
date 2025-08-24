package com.makemywin.app.ui.create_team.auto_create_loading

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.constraintlayout.compose.ConstraintLayout
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec.RawRes
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.makemywin.app.R.raw
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.medium
import com.makemywin.app.theme.semiBold
import com.makemywin.app.ui.utils.rememberMutableHolder
import com.makemywin.app.utils.Dimens

@Composable
fun AutoCreateLoadingScreenUI(
    onLoadingCompleted: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isCompletedOnce = rememberMutableHolder(value = false)
    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
    ) {
        val (cardsRef, textOneRef, textTwoRef, loaderRef) = createRefs()

        val compositionCards by rememberLottieComposition(RawRes(raw.auto_create_anim))
        val compositionLoading by rememberLottieComposition(RawRes(raw.loading_progress))
        val progress by animateLottieCompositionAsState(
            composition = compositionLoading,
            iterations = if(isCompletedOnce.value) Int.MAX_VALUE else 1
        )

        LottieAnimation(
            composition = compositionCards,
            progress = progress,
            modifier = Modifier.constrainAs(cardsRef) {
                centerHorizontallyTo(parent)
                top.linkTo(parent.top)
                bottom.linkTo(textOneRef.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )
        Text(
            text = "Please wait...",
            modifier = Modifier.constrainAs(textOneRef) {
                centerHorizontallyTo(parent)
                bottom.linkTo(textTwoRef.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            },
            style = AppTypography._16.semiBold(),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Assembling the best team for you!",
            modifier = Modifier
                .constrainAs(textTwoRef) {
                    centerHorizontallyTo(parent)
                    bottom.linkTo(loaderRef.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .padding(top = Dimens._16),
            style = AppTypography._16.medium(),
            textAlign = TextAlign.Center
        )
        LottieAnimation(
            composition = compositionLoading,
            progress = if (isCompletedOnce.value) 1f else progress,
            modifier = Modifier.constrainAs(loaderRef) {
                centerHorizontallyTo(parent)
                bottom.linkTo(parent.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            },
        )
        LaunchedEffect(progress >= 1f) {
            if (progress == 1f && !isCompletedOnce.value) {
                isCompletedOnce.value = true
                onLoadingCompleted()
            }
        }

    }
}