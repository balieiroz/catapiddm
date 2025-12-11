package com.otavio.catapiddm.ui.details

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import coil.load
import com.otavio.catapiddm.databinding.FragmentDetailsBinding

class DetailsFragment : Fragment() {

    private lateinit var b: FragmentDetailsBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, s: Bundle?): View {
        b = FragmentDetailsBinding.inflate(inflater, container, false)

        val imageUrl = arguments?.getString("url")

        b.imgCatDetail.load(imageUrl)

        return b.root
    }
}
