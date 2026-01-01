package com.kiran.yaarzoo.ui.post

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.kiran.yaarzoo.R

class PostOptionsBottomSheet(
    private val onOptionSelected: (Option) -> Unit
) : BottomSheetDialogFragment() {

    enum class Option {
        VIEW_POST, COPY_LINK, SAVE_POST, REPORT, CANCEL
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.bottomsheet_post_options, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<TextView>(R.id.optViewPost).setOnClickListener {
            onOptionSelected(Option.VIEW_POST); dismiss()
        }
        view.findViewById<TextView>(R.id.optCopyLink).setOnClickListener {
            onOptionSelected(Option.COPY_LINK); dismiss()
        }
        view.findViewById<TextView>(R.id.optSavePost).setOnClickListener {
            onOptionSelected(Option.SAVE_POST); dismiss()
        }
        view.findViewById<TextView>(R.id.optReportPost).setOnClickListener {
            onOptionSelected(Option.REPORT); dismiss()
        }
        view.findViewById<TextView>(R.id.optCancel).setOnClickListener {
            onOptionSelected(Option.CANCEL); dismiss()
        }
    }
}
