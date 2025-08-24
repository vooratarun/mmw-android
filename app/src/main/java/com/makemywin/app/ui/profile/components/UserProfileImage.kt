package com.makemywin.app.ui.profile.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import coil.compose.rememberAsyncImagePainter
import com.makemywin.app.R.drawable
import com.makemywin.app.custom.AppImage

@Composable
fun UserProfileImage(
    imageUrl: String,
    modifier: Modifier = Modifier,
) {
    val defaultImagePainter = painterResource(id = drawable.ic_user)
    AppImage(
        model = rememberAsyncImagePainter(
            model = imageUrl,
            error = defaultImagePainter,
            placeholder = defaultImagePainter
        ),
        contentDescription = "Profile Image",
        modifier = modifier.clip(CircleShape)
    )
}

