package com.kiran.yaarzoo.data.model

import com.google.gson.annotations.SerializedName

data class LoginResponse(
    @SerializedName("api_status") val apiStatus: Int?,
    @SerializedName("access_token") val accessToken: String?,
    @SerializedName("user_id") val userId: String?
)