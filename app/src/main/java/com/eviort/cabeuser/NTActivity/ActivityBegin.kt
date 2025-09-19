package com.eviort.cabeuser.NTActivity

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.location.LocationRequest
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTButtonBold
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R

class ActivityBegin : AppCompatActivity() {
    //var btn_english: NTButton? = null
    ////var btn_swahali: NTButton? = null
    var btn_signin: NTButtonBold? = null
    var btn_signup: NTButtonBold? = null
    var btn_skip: NTButton? = null
    var context: Context = this@ActivityBegin
    var errorLayout: LinearLayout? = null
    //var mainLayout_activity_begin1: FrameLayout? = null
    var mainLayout_activity_begin: FrameLayout? = null

    var mainLayout: FrameLayout? = null

    var utils = Utilities()
    private val mLocationRequest: LocationRequest? = null
    private val UPDATE_INTERVAL = (10 * 1000).toLong()
    private val FASTEST_INTERVAL: Long = 2000
    var msg: String? = null
    var Internet: Boolean? = null
    var Location: Boolean? = null
    var locationReceiver: BroadcastReceiver? = null
    var connectivityReceiver: BroadcastReceiver? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_begin)

      /*  btn_english = findViewById<View>(R.id.btn_english) as NTButton
        btn_swahali = findViewById<View>(R.id.btn_swahali) as NTButtonBold*/
        btn_signup = findViewById<View>(R.id.btn_signup) as NTButtonBold
        btn_signin = findViewById<View>(R.id.btn_signin) as NTButtonBold
        btn_skip = findViewById<View>(R.id.btn_skip) as NTButton
        mainLayout_activity_begin = findViewById<View>(R.id.mainLayout_activity_begin) as FrameLayout
        //mainLayout_activity_begin1 = findViewById<View>(R.id.mainLayout_activity_begin1) as FrameLayout

        mainLayout = findViewById<View>(R.id.mainLayout_activity_begin) as FrameLayout

        errorLayout = findViewById<View>(R.id.network_error_activity_begin) as LinearLayout
        btn_signin!!.setOnClickListener {
            val signInIntent = Intent(this@ActivityBegin, ActivitySignIn::class.java)
            startActivity(signInIntent)
            overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
        }

        btn_signup!!.setOnClickListener {
            val signInIntent = Intent(this@ActivityBegin, ActivitySignUp::class.java)
            startActivity(signInIntent)
            overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
        }

      /*  btn_english!!.setOnClickListener {
            mainLayout_activity_begin!!.visibility=View.VISIBLE
            mainLayout_activity_begin1!!.visibility=View.GONE
        }

        btn_swahali!!.setOnClickListener {
            mainLayout_activity_begin!!.visibility=View.VISIBLE
            mainLayout_activity_begin1!!.visibility=View.GONE
        }*/
    }

    override fun onStart() {
        super.onStart()
    }

    override fun onStop() {
        super.onStop()
    }

    override fun onResume() {
        super.onResume()
//        btn_signup!!.background = resources.getDrawable(R.drawable.rounded_button_primary)
//        btn_signup!!.setTextColor(resources.getColor(R.color.white))
//        btn_signin!!.background = resources.getDrawable(R.drawable.rounded_button_primary)
//        btn_signin!!.setTextColor(resources.getColor(R.color.white))
    }

    override fun onPause() {
        super.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
    }

    override fun onBackPressed() {
        try {
            super@ActivityBegin.onBackPressed()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}