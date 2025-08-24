package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class Referral(
    val referralUrl: String,
    val bannerUrl: String,
    val referrals: List<ReferralItem>,
    val constants: ReferralConstants,
    val shareMessage: ShareMessage,
    val referralKey: String
)

@Keep
@Serializable
data class ReferralItem(
    val status: String,
    val colorCode: String = "#454545",
    val name: String,
    val credits: String,
)

@Keep
@Serializable
data class ShareMessage(
    val text: String,
    val imageUrl: String
)

@Keep
@Serializable
data class ReferralConstants(
    val maxCreditsAllowed: String,
    val referralBonus: String,
    val referredUserBonus: String,
    val minDepositForReferral: String,
)