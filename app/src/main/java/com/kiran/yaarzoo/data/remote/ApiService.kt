package com.kiran.yaarzoo.data.remote

import com.kiran.yaarzoo.data.model.GenericResponse
import com.kiran.yaarzoo.data.model.LoginResponse
import com.kiran.yaarzoo.data.model.PostListResponse
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    @FormUrlEncoded
    @POST("auth")
    suspend fun login(
        @Field("server_key") serverKey: String,
        @Field("username") username: String,
        @Field("password") password: String,
        @Field("device_type") deviceType: String = "phone"
    ): LoginResponse

    @FormUrlEncoded
    @POST("posts")
    suspend fun getPosts(
        @Query("access_token") accessToken: String,
        @Field("server_key") serverKey: String,
        @Field("type") type: String = "get_news_feed",
        @Field("limit") limit: String = "20",
        @Field("filter") filter: String? = "1",
        @Field("after_post_id") afterPostId: String? = null
    ): PostListResponse

    @FormUrlEncoded
    @POST("post-actions")
    suspend fun postAction(
        @Query("access_token") accessToken: String,
        @Field("server_key") serverKey: String,
        @Field("post_id") postId: String,
        @Field("action") action: String,
        @Field("reaction") reaction: String
    ): GenericResponse

    @FormUrlEncoded
    @POST("comments")
    suspend fun createComment(
        @Query("access_token") accessToken: String,
        @Field("server_key") serverKey: String,
        @Field("type") type: String,
        @Field("text") text: String,
        @Field("post_id") postId: String
    ): GenericResponse

}