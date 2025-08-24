package com.makemywin.app.ui.profile.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.Icon
import androidx.compose.material.LocalContentColor
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.makemywin.app.R.drawable
import com.makemywin.app.custom.AppImage
import com.makemywin.app.models.UserInfo
import com.makemywin.app.preview.sampleUserInfo
import com.makemywin.app.theme.AppTypography
import com.makemywin.app.theme.MakeMyWinTheme
import com.makemywin.app.theme.medium
import com.makemywin.app.utils.Dimens

@Composable
fun ProfileHeader(
    userInfo: UserInfo,
    onEditClick: () -> Unit,
    onCameraClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.marginScreen),
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Box {
            UserProfileImage(
                imageUrl = userInfo.imageUrl,
                modifier = Modifier.size(Dimens._60)
            )/*
            AppImage(
                model = painterResource(id = drawable.ic_camera),
                contentDescription = "Camera",
                modifier = Modifier
                    .background(
                        color = MaterialTheme.colors.secondaryVariant,
                        shape = CircleShape
                    )
                    .padding(Dimens._2)
                    .alpha(.8f)
                    .align(alignment = Alignment.BottomEnd)
                    .clickable(onClick = onCameraClick)
            )*/
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = Dimens.marginScreen)
        ) {
            Text(
                text = userInfo.getUserName(),
                style = AppTypography._20.medium(),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(Dimens._4))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = userInfo.mobileNo,
                    style = AppTypography._16.medium(color = LocalContentColor.current.copy(alpha = .7f))
                )
                Spacer(modifier = Modifier.width(Dimens._6))
                AppImage(
                    model = painterResource(id = drawable.ic_verified),
                    contentDescription = "verified"
                )
            }

        }
        Icon(
            painter = painterResource(id = drawable.ic_edit),
            contentDescription = "Edit",
            modifier = Modifier
                .clickable(onClick = onEditClick)
                .padding(vertical = Dimens._4)
        )
    }

}

@Preview(showBackground = true, backgroundColor = 0xfff)
@Composable
private fun ProfileHeaderPreview() {
    MakeMyWinTheme {
        Surface(color = MaterialTheme.colors.primary) {
            ProfileHeader(
                userInfo = sampleUserInfo[0],
                onEditClick = {},
                onCameraClick = {}
            )
        }
    }
}
