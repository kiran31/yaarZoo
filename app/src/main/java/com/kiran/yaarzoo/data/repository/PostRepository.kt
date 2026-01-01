package com.kiran.yaarzoo.data.repository

import android.content.Context
import com.google.gson.Gson
import com.kiran.yaarzoo.R
import com.kiran.yaarzoo.data.model.GenericResponse
import com.kiran.yaarzoo.data.model.LoginResponse
import com.kiran.yaarzoo.data.model.PostListResponse
import com.kiran.yaarzoo.data.remote.ApiService
import com.kiran.yaarzoo.util.Constants
import com.kiran.yaarzoo.util.NetworkResult
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class PostRepository @Inject constructor(
    private val api: ApiService,
    @ApplicationContext private val appContext: Context
) {
    fun login(username: String, password: String): Flow<NetworkResult<LoginResponse>> = flow {
        emit(NetworkResult.Loading)

        if (Constants.MOCK_MODE) {
            val fake = LoginResponse(
                apiStatus = 200,
                accessToken = "token_12345",
                userId = "1001"
            )
            emit(NetworkResult.Success(fake))
            return@flow
        }

        try {
            val resp = api.login(Constants.SERVER_KEY, username, password, "phone")
            emit(NetworkResult.Success(resp))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e.localizedMessage))
        }
    }.flowOn(Dispatchers.IO)

    fun getPosts(token: String,  afterPostId: String? = null): Flow<NetworkResult<PostListResponse>> = flow {
        emit(NetworkResult.Loading)

        if (Constants.MOCK_MODE) {
            val context = appContext
            val json = context.resources.openRawResource(R.raw.mock_posts)
                .bufferedReader().use { it.readText() }

            val obj = Gson().fromJson(json, PostListResponse::class.java)
            emit(NetworkResult.Success(obj))
            return@flow
        }

        try {
            val resp = api.getPosts(
                token,
                Constants.SERVER_KEY,
                type = "get_news_feed",
                limit = "10",
                filter = "1",
                afterPostId = afterPostId
                )
            emit(NetworkResult.Success(resp))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e.localizedMessage))
        }
    }.flowOn(Dispatchers.IO)

    fun addReaction(token: String, postId: String, reaction: String): Flow<NetworkResult<GenericResponse>> = flow {
        emit(NetworkResult.Loading)

        if (Constants.MOCK_MODE) {
            val fake = GenericResponse(
                apiStatus = 200,
                message = "Reaction added",
                action = "reaction",
                code = 0
            )
            emit(NetworkResult.Success(fake))
            return@flow
        }

        try {
            val resp = api.postAction(token, Constants.SERVER_KEY, postId, "reaction", reaction)
            emit(NetworkResult.Success(resp))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e.localizedMessage))
        }
    }.flowOn(Dispatchers.IO)

    fun addComment(token: String, postId: String, text: String): Flow<NetworkResult<GenericResponse>> = flow {
        emit(NetworkResult.Loading)

        if (Constants.MOCK_MODE) {
            val fake = GenericResponse(
                apiStatus = 200,
                message = "Comment added",
                action = "comment",
                code = 0)
            emit(NetworkResult.Success(fake))
            return@flow
        }

        try {
            val resp = api.createComment(token, Constants.SERVER_KEY, "create", text, postId)
            emit(NetworkResult.Success(resp))
        } catch (e: Exception) {
            emit(NetworkResult.Error(e.localizedMessage))
        }
    }.flowOn(Dispatchers.IO)
}