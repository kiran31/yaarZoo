package com.kiran.yaarzoo.ui.post

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.kiran.yaarzoo.R
import com.kiran.yaarzoo.data.model.PostItem
import com.kiran.yaarzoo.databinding.ActivityPostListBinding
import com.kiran.yaarzoo.util.CommentBottomSheet
import com.kiran.yaarzoo.util.NetworkResult
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest

@AndroidEntryPoint
class PostListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPostListBinding
    private val vm: PostListViewModel by viewModels()
    private lateinit var adapter: PostsAdapter
    private var isLoading = false
    private var currentPage = 1
    private var isLastPage = false


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPostListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        setupBottomNavClicks()
        observePosts()
        observeActions()

        vm.loadPosts()
    }

    private fun setupRecycler() {
        adapter = PostsAdapter { action, post ->
            when (action) {
                PostsAdapter.Action.LIKE -> {
                    vm.react(post.postId ?: "", "Like")
                }
                PostsAdapter.Action.COMMENT -> {
                    val dialog = CommentBottomSheet.newInstance(post.postId ?: "")
                    dialog.show(supportFragmentManager, "comment")
                }
                PostsAdapter.Action.REACTION_PICK -> {
                    showReactionPicker(post)
                }
                PostsAdapter.Action.OPTIONS -> {
                    showPostOptions(post)
                }
                PostsAdapter.Action.MEDIA -> {
                    openMedia(post)
                }
                PostsAdapter.Action.PROFILE -> {
                    Toast.makeText(this, "Open profile", Toast.LENGTH_SHORT).show()
                }
            }
        }

        val layoutManager = LinearLayoutManager(this)
        binding.rvPosts.layoutManager = layoutManager
        binding.rvPosts.adapter = adapter

        binding.rvPosts.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(rv, dx, dy)
                if (dy <= 0) return

                val total = layoutManager.itemCount
                val lastVisible = layoutManager.findLastVisibleItemPosition()

                if (!isLoading && !isLastPage && lastVisible >= total - 4) {
                    isLoading = true
                    vm.loadNextPage()
                }
            }
        })
    }

    private fun showReactionPicker(post: PostItem) {
        ReactionPickerBottomSheet { type ->
            vm.react(post.postId ?: "", type)
        }.show(supportFragmentManager, "reactionPicker")
    }

    private fun showPostOptions(post: PostItem) {
        PostOptionsBottomSheet { option ->
            when (option) {
                PostOptionsBottomSheet.Option.VIEW_POST -> {
                    Toast.makeText(this, "View post", Toast.LENGTH_SHORT).show()
                }
                PostOptionsBottomSheet.Option.COPY_LINK -> {
                    val url = "https://yaarzoo.com/post/${post.id}"
                    if (url.isNotEmpty()) {
                        val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        cm.setPrimaryClip(ClipData.newPlainText("post", url))
                        Toast.makeText(this, "Link copied", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this, "No link available", Toast.LENGTH_SHORT).show()
                    }
                }
                PostOptionsBottomSheet.Option.SAVE_POST -> {
                    Toast.makeText(this, "Save post", Toast.LENGTH_SHORT).show()
                }
                PostOptionsBottomSheet.Option.REPORT -> {
                    Toast.makeText(this, "Report post", Toast.LENGTH_SHORT).show()
                }
                PostOptionsBottomSheet.Option.CANCEL -> {
                    // nothing
                }
            }
        }.show(supportFragmentManager, "postOptions")
    }

    private fun openMedia(post: PostItem) {
        Toast.makeText(this, "Open media", Toast.LENGTH_SHORT).show()
    }

    private fun setupBottomNavClicks() {
        val container = binding.bottomNavContainer

        val home = container.findViewById<View>(R.id.navHome)
        val search = container.findViewById<View>(R.id.navSearch)
        val notify = container.findViewById<View>(R.id.navNotifications)
        val profile = container.findViewById<View>(R.id.navProfile)

        home.setOnClickListener {
            Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show()
        }
        search.setOnClickListener {
            Toast.makeText(this, "Search", Toast.LENGTH_SHORT).show()
        }
        notify.setOnClickListener {
            Toast.makeText(this, "Notifications", Toast.LENGTH_SHORT).show()
        }
        profile.setOnClickListener {
            Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show()
        }
    }


    private fun observePosts() {
        lifecycleScope.launchWhenStarted {
            vm.posts.collectLatest { state ->
                when (state) {
                    is NetworkResult.Loading -> {
                        isLoading = true
                        binding.progressBar.visibility = android.view.View.VISIBLE
                    }
                    is NetworkResult.Success -> {
                        binding.progressBar.visibility = android.view.View.GONE
                        isLoading = false
                        val list = state.data.data ?: emptyList()
                        adapter.submitList(list)
                        if (list.isEmpty()) isLastPage = true
                    }
                    is NetworkResult.Error -> {
                        binding.progressBar.visibility = android.view.View.GONE
                        isLoading = false
                        Toast.makeText(
                            this@PostListActivity,
                            state.message ?: "Error",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    else -> Unit
                }
            }
        }
    }

    private fun observeActions() {
        lifecycleScope.launchWhenStarted {
            vm.action.collectLatest { state ->
                when (state) {
                    is NetworkResult.Success -> {
                        isLastPage = false
                        vm.loadPosts()
                    }
                    is NetworkResult.Error -> {
                        Toast.makeText(
                            this@PostListActivity,
                            state.message ?: "Action failed",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    else -> Unit
                }
            }
        }
    }
}