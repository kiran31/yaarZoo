package com.kiran.yaarzoo.data.model

import com.google.gson.annotations.SerializedName

data class PostListResponse(
    @SerializedName("api_status") val apiStatus: Int?,
    @SerializedName("data") val data: List<PostItem>?
)

data class PostItem(
    @SerializedName("id") val id: String?,
    @SerializedName("post_id") val postId: String?,
    @SerializedName("postText") val postText: String?,
    @SerializedName("postFileThumb") val postFileThumb: String?,
    @SerializedName("postFile") val postFile: String?,
    @SerializedName("publisher") val publisher: Publisher?,
    @SerializedName("reaction") val reaction: Reaction?,
    @SerializedName("post_comments") val postComments: String? = null,
    @SerializedName("post_likes") val postLikes: String? = null,
    @SerializedName("post_time") val postTime: String? = null,
    @SerializedName("time_text") val timeText: String? = null
)

data class Publisher(
    @SerializedName("user_id") val userId: String?,
    @SerializedName("username") val username: String?,
    @SerializedName("avatar") val avatar: String?
)

data class Reaction(
    @SerializedName("Like") val like: Int?,
    @SerializedName("Love") val love: Int?,
    @SerializedName("HaHa") val haha: Int?,
    @SerializedName("Wow") val wow: Int?,
    @SerializedName("Sad") val sad: Int?,
    @SerializedName("Angry") val angry: Int?,
    @SerializedName("is_reacted") val isReacted: Boolean?,
    @SerializedName("type") val type: String?,
    @SerializedName("count") val count: Int?
)