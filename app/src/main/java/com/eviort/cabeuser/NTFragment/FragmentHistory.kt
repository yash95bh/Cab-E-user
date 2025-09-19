package com.eviort.cabeuser.NTFragment

import android.content.Context
import android.os.Bundle
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import androidx.viewpager.widget.ViewPager
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener
import com.google.android.material.tabs.TabLayout.TabLayoutOnPageChangeListener
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R

class FragmentHistory : Fragment(), View.OnClickListener {
    private var viewPager: ViewPager? = null
    private var tabLayout: TabLayout? = null
    private var tabTitles: Array<String>? = null
    var backArrow: ImageView? = null
    var mycontext: Context? = null
    var strTag: String? = null
    var dashBoard: FrameLayout? = null
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val rootview = inflater.inflate(R.layout.fragment_history, container, false)
        rootview.isFocusableInTouchMode = true
        rootview.requestFocus()
        rootview.setOnKeyListener(View.OnKeyListener { v, keyCode, event ->
            if (event.action == KeyEvent.ACTION_DOWN) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    return@OnKeyListener true
                }
            }
            false
        })
        Utilities.setLocale(getActivity(), SharedHelper.getKey(context!!, "lang"))

        mycontext = activity
        viewPager = rootview.findViewById<View>(R.id.viewpager) as ViewPager
        tabLayout = rootview.findViewById<View>(R.id.sliding_tabs) as TabLayout
        backArrow = rootview.findViewById<View>(R.id.backArrow) as ImageView
        dashBoard = rootview.findViewById<View>(R.id.dashBoard) as FrameLayout
        tabLayout!!.setupWithViewPager(viewPager)
        backArrow!!.setOnClickListener(this)
        val bundle = this.arguments
        if (bundle != null) {
            strTag = bundle.getString("strTag")
        }
        viewPager!!.beginFakeDrag()
        tabLayout!!.addTab(tabLayout!!.newTab().setText(R.string.action_trips))
        // tabLayout.addTab(tabLayout.newTab().setText(R.string.upcoming_trips));
        tabLayout!!.tabGravity = TabLayout.GRAVITY_FILL
        tabLayout!!.tabMode = TabLayout.MODE_FIXED
        val frag: Fragment = FragmentPastTrips()
        val ft = requireActivity().supportFragmentManager.beginTransaction()
        ft.replace(R.id.dashBoard, frag)
        ft.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN)
        ft.commit()

        //  tabTitles = new String[]{getString(R.string.past_trips), getString(R.string.upcoming_trips)};

//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
//            viewPager.setAdapter(new SampleFragmentPagerAdapterr(tabTitles, ((AppCompatActivity) getActivity()).getSupportFragmentManager(),
//                    this));
//        }
        if (tabLayout!!.tabCount > 0) {
            viewPager!!.addOnPageChangeListener(TabLayoutOnPageChangeListener(tabLayout))
        } else {
            Toast.makeText(activity, "Tab Count Error ", Toast.LENGTH_SHORT).show()
        }
        tabLayout!!.addOnTabSelectedListener(object : OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                viewPager!!.setCurrentItem(tab.position, true)
                println("Tab Position:" + tab.position)
                var fragment: Fragment? = null
                fragment = when (tab.position) {
                    0 -> FragmentPastTrips()
                    1 -> FragmentUpComingTrips()
                    else -> FragmentPastTrips()
                }
                val ft = activity!!.supportFragmentManager.beginTransaction()
                ft.replace(R.id.dashBoard, fragment)
                ft.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN)
                ft.commit()
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {
                viewPager!!.setCurrentItem(tab.position, true)
                println("Tab Position:" + tab.position)
                var fragment: Fragment? = null
                fragment = when (tab.position) {
                    0 -> FragmentPastTrips()
                    1 -> FragmentUpComingTrips()
                    else -> FragmentPastTrips()
                }
                val ft = activity!!.supportFragmentManager.beginTransaction()
                ft.replace(R.id.dashBoard, fragment!!)
                ft.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN)
                ft.commit()
            }
        })


//        if (strTag != null) {
//            if (strTag.equalsIgnoreCase("past")) {
//                viewPager.setCurrentItem(0);
//            } else {
//                viewPager.setCurrentItem(1);
//            }
//        }
        return rootview
    }

    override fun onClick(v: View) {
        val id = v.id
        when (id) {
            R.id.backArrow ->                // getActivity().getSupportFragmentManager().popBackStack();
                requireActivity().onBackPressed()
        }
    }
}