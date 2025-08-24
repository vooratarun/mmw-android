package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class OnBoardingInfoResponse(
    @SerialName("states")
    val states: List<StateInfo>,
)

@Keep
@Serializable
data class StateInfo(
    @SerialName("id")
    val id: String,
    @SerialName("name")
    val name: String,
) {
    companion object {
        val EMPTY = StateInfo("", "")
    }
}

@Keep
@Serializable
data class UpdateOnBoardingRequest(
    @SerialName("name")
    val name: String = "Optimus Prime",
    @SerialName("state_id")
    val stateId: String? = null,
    @SerialName("device_token")
    val deviceToken: String,
    @SerialName("dob")
    val dob: String,
    @SerialName("referralKey")
    val referralKey: String? = null,
)

@Keep
@Serializable
data class UpdateProfileRequest(
    @SerialName("name")
    val name: String?,
    @SerialName("email")
    val email: String?,
    @SerialName("dob")
    val dob: String,
    @SerialName("state_id")
    val stateId: String,
    @SerialName("gender")
    val gender: String,
    @SerialName("address")
    val address: UserAddress?,
)
@Keep
@Serializable
data class UserAddress(
    @SerialName("pin")
    val pin: String? = null,
    @SerialName("city")
    val city: String? = null,
    @SerialName("address_line")
    val addressLine: String? = null,
    @SerialName("country")
    val country: String? = null,
){
    fun getUserAddressLine() : String {
        return addressLine?:""
    }
    fun getUserAddressPin() : String {
        return pin?:""
    }
    fun getUserAddressCity() : String {
        return city?:""
    }
    fun getUserAddressCountry() : String {
        return country?:""
    }
}