package com.makemywin.app.ui.common.playground

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import coil.compose.rememberAsyncImagePainter
import com.makemywin.app.R
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.MatchStatus
import com.makemywin.app.models.MatchStatus.upcoming
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.normal
import com.makemywin.app.theme.semiBold
import com.makemywin.app.utils.Dimens

@Composable
fun PlayerUI(
    name: String,
    color: Color,
    modifier: Modifier = Modifier,
    imageUrl: String? = null,
    credits: Float = -1f,
    labelText: String = "",
    pointsText: String = "",
    playing: Boolean? = null,
    matchStatus: MatchStatus = upcoming,
) {
    ConstraintLayout(modifier = modifier) {
        val (imageRef, nameRef, creditsRef, labelRef, dotRef) = createRefs()
        val placeholder = painterResource(id = R.drawable.placeholder_player)
        AppImage(
            model = rememberAsyncImagePainter(
                model = imageUrl,
                placeholder = placeholder,
                fallback = placeholder
            ),
            contentDescription = "Player",
            modifier = Modifier
                .constrainAs(imageRef) {
                    centerHorizontallyTo(parent)
                    top.linkTo(parent.top)
                }
                .size(43.dp)
        )
        Text(
            text = name,
            style = AppTypography._12.normal(color = contentColorFor(backgroundColor = color)),
            textAlign = TextAlign.Center,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier
                .fillMaxWidth()
                .background(color)
                .padding(Dimens._2)
                .constrainAs(nameRef) {
                    width = Dimension.matchParent
                    top.linkTo(imageRef.bottom)
                }
        )
        if (credits > -1f && matchStatus == upcoming) {
            Text(
                text = "$credits Credit",
                style = AppTypography._10.normal(color = MaterialTheme.colors.background),
                textAlign = TextAlign.Center,
                maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colors.onBackground.copy(alpha = 0f))
                    .padding(Dimens._2)
                    .constrainAs(creditsRef) {
                        width = Dimension.matchParent
                        top.linkTo(nameRef.bottom)
                    }
            )
        }
        if ((matchStatus!=upcoming && pointsText.isNotEmpty() )) {
            val points = if(labelText==" C ")pointsText.toDouble()*2 else if(labelText=="VC") pointsText.toDouble()*1.5 else pointsText
            Text(
                text = "$points Pts",
                style = AppTypography._10.normal(color = MaterialTheme.colors.background),
                textAlign = TextAlign.Center,
                maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colors.onBackground.copy(alpha = 0f))
                    .padding(Dimens._2)
                    .constrainAs(creditsRef) {
                        width = Dimension.matchParent
                        top.linkTo(nameRef.bottom)
                    }
            )
        }
        if (labelText.isNotBlank()) {
            Text(
                text = labelText,
                style = AppTypography._12.semiBold(color = MaterialTheme.colors.onPrimary),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .background(color = MaterialTheme.colors.primary, shape = CircleShape)
                    .padding(Dimens._2)
                    .constrainAs(labelRef) {
                        top.linkTo(parent.top)
                        end.linkTo(parent.end)
                    },
            )
        }
        if (playing != null) {
            val dotColor = if (playing) MaterialTheme.colors.secondary else MaterialTheme.colors.error
            Box(
                modifier = Modifier
                    .size(Dimens._6)
                    .background(color = dotColor, shape = CircleShape)
                    .constrainAs(dotRef) {
                        centerAround(nameRef.top)
                        centerAround(nameRef.start)
                    }
            )
        }

    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun PlayerUIPreview1() {
    MakeMyWinTheme {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colors.secondaryVariant)
                .width(100.dp)
                .padding(16.dp),
        ) {
            PlayerUI(
                name = "A Azmat",
                labelText = " C ",
                color = MaterialTheme.colors.primary,
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun PlayerUIPreview2() {
    MakeMyWinTheme {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colors.secondaryVariant)
                .width(100.dp)
                .padding(16.dp),
        ) {
            PlayerUI(
                name = "A Azmat",
                labelText = "VC",
                credits = 6.5f,
                playing = true,
                color = MaterialTheme.colors.primary,
            )
        }
    }
}
