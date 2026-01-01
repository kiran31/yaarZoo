package com.kiran.yaarzoo.data.model

import com.google.gson.annotations.SerializedName

data class GenericResponse(
    @SerializedName("api_status") val apiStatus: Int?,
    @SerializedName("message") val message: String?,
    @SerializedName("action") val action: String?,
    @SerializedName("code") val code: Int?
)