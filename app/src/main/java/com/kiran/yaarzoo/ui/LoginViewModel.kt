package com.kiran.yaarzoo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kiran.yaarzoo.data.model.LoginResponse
import com.kiran.yaarzoo.data.repository.PostRepository
import com.kiran.yaarzoo.util.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repo: PostRepository
): ViewModel() {

    private val _state = MutableStateFlow<NetworkResult<LoginResponse>>(NetworkResult.Empty)
    val state: StateFlow<NetworkResult<LoginResponse>> = _state

    fun login(username: String, password: String) {
        viewModelScope.launch {
            repo.login(username, password).collect {
                _state.value = it
            }
        }
    }
}