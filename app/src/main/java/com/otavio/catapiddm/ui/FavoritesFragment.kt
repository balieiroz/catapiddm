package com.otavio.catapiddm.ui.favorites

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.otavio.catapiddm.databinding.FragmentFavoritesBinding

class FavoritesFragment : Fragment() {

    private lateinit var b: FragmentFavoritesBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, s: Bundle?): View {
        b = FragmentFavoritesBinding.inflate(inflater, container, false)
        return b.root
    }
}
