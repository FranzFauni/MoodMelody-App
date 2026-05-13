package com.example.moodmelody

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.DialogFragment

class InfoDialogFragment : DialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.dialog_info, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Close the modal when button is tapped
        view.findViewById<Button>(R.id.btnCloseModal).setOnClickListener {
            dismiss()
        }
    }

    override fun onStart() {
        super.onStart()
        // Make the modal nice and wide
        dialog?.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.92).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        // Round the corners
        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
    }
}