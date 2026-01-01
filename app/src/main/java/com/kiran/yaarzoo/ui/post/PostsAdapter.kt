package com.kiran.yaarzoo.ui.post

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kiran.yaarzoo.R
import com.kiran.yaarzoo.data.model.PostItem
import com.kiran.yaarzoo.databinding.ItemPostBinding

class PostsAdapter(
    private val callback: (Action, PostItem) -> Unit
) : ListAdapter<PostItem, PostsAdapter.VH>(DiffCallback()) {

    enum class Action {
        LIKE,
        COMMENT,
        OPTIONS,
        MEDIA,
        PROFILE,
        REACTION_PICK
    }

    class DiffCallback : DiffUtil.ItemCallback<PostItem>() {
        override fun areItemsTheSame(oldItem: PostItem, newItem: PostItem) =
            oldItem.postId == newItem.postId
        override fun areContentsTheSame(oldItem: PostItem, newItem: PostItem) =
            oldItem == newItem
    }

    inner class VH(private val b: ItemPostBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: PostItem) {
            b.tvUser.text = item.publisher?.username ?: "Unknown"
            b.tvText.text = item.postText ?: ""

            val time = item.timeText ?: item.postTime ?: ""
            b.tvTime.text = time

            val likesCount = item.reaction?.count
                ?: item.postLikes?.toIntOrNull()
                ?: 0
            b.tvLikes.text = "$likesCount Likes"

            val commentsCount = item.postComments?.toIntOrNull() ?: 0
            b.tvComments.text = "$commentsCount Comments"

            val avatar = item.publisher?.avatar
            if (!avatar.isNullOrEmpty()) {
                Glide.with(b.ivAvatar)
                    .load(avatar)
                    .circleCrop()
                    .into(b.ivAvatar)
            } else {
                b.ivAvatar.setImageResource(R.mipmap.ic_launcher)
            }

            val thumb = item.postFileThumb ?: item.postFile
            if (!thumb.isNullOrEmpty()) {
                b.ivThumb.visibility = View.VISIBLE
                Glide.with(b.ivThumb)
                    .load(thumb)
                    .placeholder(R.mipmap.ic_launcher)
                    .into(b.ivThumb)
            } else {
                b.ivThumb.visibility = View.GONE
            }

            b.btnLike.setOnClickListener { callback(Action.LIKE, item) }
            b.btnLike.setOnLongClickListener {
                callback(Action.REACTION_PICK, item)
                true
            }

            b.btnComment.setOnClickListener { callback(Action.COMMENT, item) }

            b.ivThumb.setOnClickListener {
                callback(Action.MEDIA, item)
            }

            b.ivMore.setOnClickListener {
                callback(Action.OPTIONS, item)
            }

            b.ivAvatar.setOnClickListener { callback(Action.PROFILE, item) }
            b.tvUser.setOnClickListener { callback(Action.PROFILE, item) }

            b.btnShare.setOnClickListener {
                callback(Action.OPTIONS, item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        getItem(position)?.let { holder.bind(it) }
    }
}