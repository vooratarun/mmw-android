package com.makemywin.app.ui.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec.RawRes
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.makemywin.app.R.raw
import com.makemywin.app.theme.MakeMyWinTheme

@Composable
fun SplashScreenUI(
    onAnimationComplete : () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colors.primary)
    ) {
        val composition by rememberLottieComposition(RawRes(raw.logo_splash))
        val progress by animateLottieCompositionAsState(composition)
        LottieAnimation(
            composition = composition,
            progress = progress,
            modifier = Modifier.align(Alignment.Center)
        )
        LaunchedEffect(progress == 1.0f){
            if(progress == 1.0f){
                onAnimationComplete()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview1() {
    MakeMyWinTheme {
        SplashScreenUI(onAnimationComplete = {})
    }
}

@Preview(showBackground = true, device = "spec:shape=Normal,width=1280,height=800,unit=dp,dpi=480")
@Composable
private fun SplashScreenPreview() {
    MakeMyWinTheme {
        SplashScreenUI(onAnimationComplete = {})
    }
}