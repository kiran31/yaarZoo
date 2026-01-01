package com.kiran.yaarzoo.ui.post

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kiran.yaarzoo.data.model.GenericResponse
import com.kiran.yaarzoo.data.model.PostListResponse
import com.kiran.yaarzoo.data.repository.PostRepository
import com.kiran.yaarzoo.util.NetworkResult
import com.kiran.yaarzoo.util.Prefs
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostListViewModel @Inject constructor(
    private val repo: PostRepository,
    private val ctx: Context
): ViewModel() {

    private val _posts = MutableStateFlow<NetworkResult<PostListResponse>>(NetworkResult.Empty)
    val posts: StateFlow<NetworkResult<PostListResponse>> = _posts

    private val _action = MutableStateFlow<NetworkResult<GenericResponse>>(NetworkResult.Empty)
    val action: StateFlow<NetworkResult<GenericResponse>> = _action

    private var lastPostId: String? = null

    fun loadPosts(afterPostId: String? = null, append: Boolean = false) {
        val token = Prefs.getToken(ctx) ?: return
        viewModelScope.launch {
            repo.getPosts(token, afterPostId).collect { result ->
                when (result) {
                    is NetworkResult.Success -> {
                        val newList = result.data.data ?: emptyList()

                        lastPostId = newList.lastOrNull()?.postId ?: lastPostId

                        if (append) {
                            val currentList =
                                ( (_posts.value as? NetworkResult.Success)?.data?.data ).orEmpty()
                            val merged = currentList + newList
                            _posts.value = NetworkResult.Success(
                                result.data.copy(data = merged)
                            )
                        } else {
                            _posts.value = result
                        }
                    }
                    else -> {
                        _posts.value = result
                    }
                }
            }
        }
    }

    fun loadNextPage() {
        val nextAfter = lastPostId ?: return
        loadPosts(afterPostId = nextAfter, append = true)
    }

    fun react(postId: String, reaction: String) {
        val token = Prefs.getToken(ctx) ?: return
        viewModelScope.launch {
            repo.addReaction(token, postId, reaction).collect {
                _action.value = it
            }
        }
    }

    fun comment(postId: String, text: String) {
        val token = Prefs.getToken(ctx) ?: return
        viewModelScope.launch {
            repo.addComment(token, postId, text).collect {
                _action.value = it
            }
        }
    }
}