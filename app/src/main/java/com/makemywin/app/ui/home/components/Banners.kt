package com.makemywin.app.ui.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.util.lerp
import coil.compose.rememberAsyncImagePainter
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.calculateCurrentOffsetForPage
import com.google.accompanist.pager.rememberPagerState
import com.makemywin.app.utils.Dimens
import com.makemywin.app.utils.rememberMutableState
import kotlinx.coroutines.delay
import kotlin.math.absoluteValue

@Composable
fun Banners(
    bannerUrls: List<Pair<String, Int>>,
    modifier: Modifier = Modifier,
) {
    val pagerState = rememberPagerState()
    LaunchedEffect(true) {
        repeat(Int.MAX_VALUE) {
            delay(3000)
            if(bannerUrls.isNotEmpty())
                pagerState.animateScrollToPage(it % bannerUrls.size)
        }
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        HorizontalPager(
            count = bannerUrls.size,
            state = pagerState,
            // Add 32.dp horizontal padding to 'center' the pages
            contentPadding = PaddingValues(horizontal = Dimens._32),
            modifier = modifier.fillMaxWidth()
        ) { page ->
            val slideImage = rememberMutableState(bannerUrls[page].first)
            Card(
                Modifier
                    .graphicsLayer {
                        // Calculate the absolute offset for the current page from the
                        // scroll position. We use the absolute value which allows us to mirror
                        // any effects for both directions
                        val pageOffset = calculateCurrentOffsetForPage(page).absoluteValue

                        // We animate the scaleX + scaleY, between 85% and 100%
                        lerp(
                            start = 0.85f,
                            stop = 1f,
                            fraction = 1f - pageOffset.coerceIn(0f, 1f)
                        ).also { scale ->
                            scaleX = scale
                            scaleY = scale
                        }

                        // We animate the alpha, between 50% and 100%
                        alpha = lerp(
                            start = 0.5f,
                            stop = 1f,
                            fraction = 1f - pageOffset.coerceIn(0f, 1f)
                        )
                    }
                    .height(Dp(bannerUrls[page].second.toFloat()/3))
            ) {
                Image(
                    painter = rememberAsyncImagePainter(model = slideImage.value),
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                )
            }
        }

        Spacer(modifier = Modifier.padding(Dimens._4))

        DotsIndicator(
            totalDots = bannerUrls.size,
            selectedIndex = pagerState.currentPage
        )

        Spacer(modifier = Modifier.padding(Dimens._4))
    }

}