package com.otavio.catapiddm.ui.explore

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.otavio.catapiddm.databinding.FragmentExploreBinding

class ExploreFragment : Fragment() {

    private lateinit var b: FragmentExploreBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, s: Bundle?): View {
        b = FragmentExploreBinding.inflate(inflater, container, false)
        return b.root
    }
}
