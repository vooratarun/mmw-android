package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class BannerDTO(
    @SerialName("banners")
    val banners: List<Banner>,
)

@Keep
@Serializable
data class Banner(
    @SerialName("img_url")
    val imgUrl: String,
    @SerialName("meta")
    val imageMeta: ImageMeta
)

@Keep
@Serializable
data class ImageMeta(
    @SerialName("height")
    val height: Int = 1
)