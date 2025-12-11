package com.otavio.catapiddm.ui.dialog

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import coil.load
import com.otavio.catapiddm.databinding.DialogCatinfoBinding

class CatInfoDialog(private val url: String) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val b = DialogCatinfoBinding.inflate(layoutInflater)

        b.imageView.load(url)

        return AlertDialog.Builder(requireContext())
            .setView(b.root)
            .setPositiveButton("Fechar") { d, _ -> d.dismiss() }
            .create()
    }
}
