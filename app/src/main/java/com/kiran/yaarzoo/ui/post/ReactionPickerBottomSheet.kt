package com.kiran.yaarzoo.ui.post

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.kiran.yaarzoo.R

class ReactionPickerBottomSheet(
    private val onPick: (String) -> Unit
) : BottomSheetDialogFragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.bottomsheet_reaction_picker, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        fun setClick(id: Int, type: String) {
            view.findViewById<LinearLayout>(id).setOnClickListener {
                onPick(type)
                dismiss()
            }
        }
        setClick(R.id.btnLike, "Like")
        setClick(R.id.btnLove, "Love")
        setClick(R.id.btnHaha, "HaHa")
        setClick(R.id.btnWow, "Wow")
        setClick(R.id.btnSad, "Sad")
        setClick(R.id.btnAngry, "Angry")
    }
}
