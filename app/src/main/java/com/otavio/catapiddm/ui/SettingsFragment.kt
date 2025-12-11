package com.otavio.catapiddm.ui.settings

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.otavio.catapiddm.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private lateinit var b: FragmentSettingsBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, s: Bundle?): View {
        b = FragmentSettingsBinding.inflate(inflater, container, false)
        return b.root
    }
}
