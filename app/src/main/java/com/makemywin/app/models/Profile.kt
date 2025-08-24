package com.makemywin.app.models

import androidx.annotation.Keep
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class UserInfo(
    @SerialName("id")
    val id: String,
    @SerialName("mobile_no")
    val mobileNo: String,
    @SerialName("name")
    val name: String? = null,
    @SerialName("email")
    val email: String? = null,
    @SerialName("dob")
    val dob: String? = null,
    @SerialName("address")
    val address: UserAddress? = UserAddress(),
    @SerialName("image_url")
    val imageUrl: String = "",
){
    fun getUserName() : String {
        return name?:""
    }
    fun getUserEmail() : String {
        return email?:""
    }
    fun getUserDob() : String {
        return dob?:""
    }
}

enum class UserGender {
    Male, Female, Other
}