package com.otavio.catapiddm.ui

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.otavio.catapiddm.ui.details.DetailsFragment
import com.otavio.catapiddm.ui.explore.ExploreFragment

class TabsPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ExploreFragment()
            1 -> DetailsFragment()
            else -> ExploreFragment()
        }
    }
}
