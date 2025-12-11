package com.otavio.catapiddm.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import com.otavio.catapiddm.databinding.FragmentTabsBinding

class TabsFragment : Fragment() {

    private lateinit var b: FragmentTabsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        b = FragmentTabsBinding.inflate(inflater, container, false)

        val adapter = TabsPagerAdapter(requireActivity())
        b.viewPagerTabs.adapter = adapter

        TabLayoutMediator(b.tabLayout, b.viewPagerTabs) { tab, position ->
            tab.text = when (position) {
                0 -> "Explore"
                1 -> "Detalhes"
                else -> ""
            }
        }.attach()

        return b.root
    }
}
