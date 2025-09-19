package com.eviort.cabeuser.NTAdapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentStatePagerAdapter
import com.eviort.cabeuser.NTFragment.FragmentHistory
import com.eviort.cabeuser.NTFragment.FragmentPastTrips
import com.eviort.cabeuser.NTFragment.FragmentUpComingTrips

class SampleFragmentPagerAdapterr     //    public CharSequence getPageTitle(int position) {
//        // Generate title based on item position
//        return tabTitles[position];
//    }
(private val tabTitles: Array<String>, private val supportFragmentManager: FragmentManager, private val fragmentHistory: FragmentHistory) : FragmentStatePagerAdapter(supportFragmentManager) {
    val PAGE_COUNT = 2
    override fun getCount(): Int {
        return PAGE_COUNT
    }

    override fun getItem(position: Int): Fragment {
        return when (position) {
            0 -> FragmentPastTrips()
            1 -> FragmentUpComingTrips()
            else -> FragmentPastTrips()
        }
    } //    @Override
}