package com.kiran.yaarzoo.ui

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.kiran.yaarzoo.databinding.ActivityLoginBinding
import com.kiran.yaarzoo.ui.post.PostListActivity
import com.kiran.yaarzoo.util.NetworkResult
import com.kiran.yaarzoo.util.Prefs
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val vm: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val u = binding.etUsername.text.toString().trim()
            val p = binding.etPassword.text.toString().trim()
            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Enter credentials", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            vm.login(u, p)
        }

        lifecycleScope.launchWhenStarted {
            vm.state.collectLatest { state ->
                when (state) {
                    is NetworkResult.Loading -> {
                        binding.progress.visibility = View.VISIBLE
                    }
                    is NetworkResult.Success -> {
                        binding.progress.visibility = View.GONE
                        val token = state.data.accessToken
                        if (!token.isNullOrEmpty()) {
                            Prefs.saveToken(this@LoginActivity, token)
                            startActivity(Intent(this@LoginActivity, PostListActivity::class.java))
                            finish()
                        } else {
                            Toast.makeText(this@LoginActivity, "Login failed", Toast.LENGTH_SHORT).show()
                        }
                    }
                    is NetworkResult.Error -> {
                        binding.progress.visibility = View.GONE
                        Toast.makeText(this@LoginActivity, state.message ?: "Error", Toast.LENGTH_SHORT).show()
                    }
                    else -> {}
                }
            }
        }
    }
}