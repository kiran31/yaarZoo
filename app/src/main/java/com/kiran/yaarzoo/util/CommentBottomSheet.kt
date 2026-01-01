package com.kiran.yaarzoo.util

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.viewModels
import androidx.fragment.app.activityViewModels
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.kiran.yaarzoo.databinding.FragmentCommentBinding
import com.kiran.yaarzoo.ui.post.PostListViewModel

class CommentBottomSheet : BottomSheetDialogFragment() {

    private var _binding: FragmentCommentBinding? = null
    private val binding get() = _binding!!
    private lateinit var postId: String
    private val vm: PostListViewModel by activityViewModels()

    companion object {
        private const val ARG_POST = "arg_post"
        fun newInstance(postId: String) = CommentBottomSheet().apply {
            arguments = Bundle().apply { putString(ARG_POST, postId) }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        postId = arguments?.getString(ARG_POST) ?: ""
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCommentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnSend.setOnClickListener {
            val text = binding.etComment.text.toString().trim()
            if (text.isEmpty()) {
                Toast.makeText(requireContext(), "Enter comment", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            vm.comment(postId, text)
            Toast.makeText(requireContext(), "Comment sent", Toast.LENGTH_SHORT).show()
            dismiss()
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}