package com.maria.task.ui

import androidx.annotation.StringRes
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(fa: FragmentActivity) : FragmentStateAdapter(fa) {

    private val fragmentList = mutableListOf<Fragment>()
    private val titleList = mutableListOf<Int>()

    fun addFragment(fragment: Fragment, @StringRes title: Int) {
        fragmentList.add(fragment)
        titleList.add(title)
    }

    fun getTitle(position: Int): Int {
        return titleList[position]
    }

    override fun getItemCount(): Int {
        return fragmentList.size
    }

    override fun createFragment(position: Int): Fragment {
        return fragmentList[position]
    }
}