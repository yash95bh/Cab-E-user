package com.eviort.cabeuser.NTActivity

import android.app.Activity
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.*
import com.android.volley.toolbox.JsonObjectRequest
import com.google.android.gms.maps.SupportMapFragment
import com.google.firebase.iid.FirebaseInstanceId
import com.eviort.cabeuser.ForceUpdateChecker
import com.eviort.cabeuser.ForceUpdateChecker.OnUpdateNeededListener
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import pl.droidsonroids.gif.GifImageView
import java.util.*

class ActivitySplash : AppCompatActivity(), OnUpdateNeededListener {
    var isLogin = true
    var activity: Activity = this@ActivitySplash
    var context: Context = this@ActivitySplash
    var imageView: GifImageView? = null
    var loadingDialog: LoadingDialog? = null
    var utils = Utilities()
    var mverDialog: Dialog? = null
    var supportMapFragment: SupportMapFragment? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        /*SharedHelper.putKey(context, "lang", "es")
        Utilities.setLocale(context,SharedHelper.getKey(context,"lang"))*/
        //SharedHelper.putKey(applicationContext, "dial_code", "+677")
        SharedHelper.putKey(applicationContext, "TRIP_STATUS", "")
        SharedHelper.putKey(applicationContext, "fromnew", "no")
        SharedHelper.putKey(activity, "view_pager", "" + "0")

        try {
            loadingDialog = LoadingDialog(this@ActivitySplash)

            imageView = findViewById<View>(R.id.activity_splash_imageView) as GifImageView
            val animation = AnimationUtils.loadAnimation(applicationContext, R.anim.splash_screen_animation)
            imageView!!.startAnimation(animation)


            FirebaseInstanceId.getInstance().instanceId.addOnSuccessListener(this@ActivitySplash) { instanceIdResult ->
                val newToken = instanceIdResult.token
                SharedHelper.putKey(applicationContext, "device_token", "" + newToken)
                Log.e("newToken", newToken)
            }
            Handler().postDelayed({
                ForceUpdateChecker.with(activity).onUpdateNeeded(this).check()
                if (!ForceUpdateChecker.appUpdate) {
                    if (SharedHelper.getKey(context, "loggedIn").equals("true", ignoreCase = true)) {
                        passengerDetails
                    } else {
                        GoToBeginActivity()
                    }
                }
            }, SPLASH_TIME_OUT.toLong())
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onBackPressed() {
        try {
            super@ActivitySplash.onBackPressed()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private val passengerDetails: Unit
        private get() {
            Utilities.PrintAPI_URL(URLHelper.GET_PROFILE_DETAILS, "GET")
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.GET_PROFILE_DETAILS, null, Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                if (response != null) {
                    SharedHelper.putKey(context, "loggedIn", "true")
                    SharedHelper.putKey(context, "corporate_status", response.optString("corporate_status"))
                    SharedHelper.putKey(context, "corporate_user_id", response.optString("corporate_user_id"))
                    SharedHelper.putKey(context, "corporate_name", response.optString("corporate"))
                    SharedHelper.putKey(context, "corporate_ridedays", response.optString("corporate_ridedays"))
                    SharedHelper.putKey(context, "wallet_balance", response.optString("wallet_balance"))
                    SharedHelper.putKey(context, "user_name", response.optString("first_name"))
                    SharedHelper.putKey(context, "user_mail", response.optString("email"))
                    SharedHelper.putKey(context, "user_mobile", response.optString("mobile"))
                    SharedHelper.putKey(context, "user_picture", response.optString("picture"))
                    SharedHelper.putKey(context, "currency", response.optString("currency"))
                    SharedHelper.putKey(context, "contact_number", response.optString("contact_number"))
                    GoToMainActivity()
                }
            }, Response.ErrorListener { error ->
                Utilities.printAPI_Response(error.toString())
                try {
                    if (error is TimeoutError) {
                        Toast.makeText(context, context.getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
                    } else if (error is NoConnectionError) {
                        Toast.makeText(context, context.getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
                    } else if (error is AuthFailureError) {
                     //   Toast.makeText(context, context.getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
                    } else if (error is ServerError) {
                        //Toast.makeText(context, context.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                    } else if (error is NetworkError) {
                        Toast.makeText(context, context.getString(R.string.error_network), Toast.LENGTH_LONG).show()
                    } else if (error is ParseError) {
                     //   Toast.makeText(context, context.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
                    }
                    GoToBeginActivity()
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this@ActivitySplash, resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
                }
            }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    headers["X-localization"] = "en"
                    headers["Content-Type"] = "application/json"
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }
    private val mapkey: Unit
        private get() {
            Utilities.PrintAPI_URL(URLHelper.GET_MAP_KEY, "GET")
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.GET_MAP_KEY, null, Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                if (response != null) {
                    Log.e("Mapkey",response.optString("map_key"))
                    SharedHelper.putKey(context, "map_key", response.optString("android_key"))

                }
            }, Response.ErrorListener { error ->
                Utilities.printAPI_Response(error.toString())
                try {
                    if (error is TimeoutError) {
                        Toast.makeText(context, context.getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
                    } else if (error is NoConnectionError) {
                        Toast.makeText(context, context.getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
                    } else if (error is AuthFailureError) {
                       // Toast.makeText(context, context.getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
                    } else if (error is ServerError) {
                       // Toast.makeText(context, context.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                    } else if (error is NetworkError) {
                        Toast.makeText(context, context.getString(R.string.error_network), Toast.LENGTH_LONG).show()
                    } else if (error is ParseError) {
                      //  Toast.makeText(context, context.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
                    }
                    GoToBeginActivity()
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this@ActivitySplash, resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
                }
            }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    headers["X-localization"] = "en"
                    headers["Content-Type"] = "application/json"
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }

    private fun GoToMainActivity() {
        val mainIntent = Intent(activity, MainActivity::class.java)
        startActivity(mainIntent)
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
         overridePendingTransition(0, 0);
        finish()
    }

    private fun GoToBeginActivity() {
        val mainIntent = Intent(activity, ActivityBegin::class.java)
        mainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(mainIntent)
        activity.finish()
    }

    override fun onResume() {
        super.onResume()
    }

    companion object {
        private const val SPLASH_TIME_OUT = 3000
    }


    override fun onUpdateNeeded(updateUrl: String?) {
        versionAlert(activity, updateUrl)
    }

    fun versionAlert(mContext: Context, updateUrl: String?) {
        try {
            if (mverDialog != null) mverDialog!!.dismiss()
            val view = View.inflate(mContext, R.layout.netcon_lay, null)
            mverDialog =
                Dialog(mContext, R.style.NewDialog)
            mverDialog!!.setContentView(view)
            mverDialog!!.setCancelable(false)
            if (!mverDialog!!.isShowing()) mverDialog!!.show()
            val title_text: NTTextView = mverDialog!!.findViewById(R.id.title_text) as NTTextView
            val message_text: NTTextView =
                mverDialog!!.findViewById(R.id.message_text) as NTTextView
            val button_success =
                mverDialog!!.findViewById(R.id.button_success) as Button
            val button_failure =
                mverDialog!!.findViewById(R.id.button_failure) as Button
            val view_center_buttons =
                mverDialog!!.findViewById(R.id.view_center_buttons) as View
            view_center_buttons.visibility = View.GONE
            button_failure.visibility = View.GONE
            title_text.setText("" + activity.resources.getString(R.string.version_up_title))
            message_text.setText("" + activity.resources.getString(R.string.version_up_message))
            button_success.text = "" + activity.resources.getString(R.string.version_up_now)
            button_failure.text = "" + activity.resources.getString(R.string.version_up_later)
            button_success.setOnClickListener { // TODO Auto-generated method stub
                //                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + "com.unicotaxi.driver"));
                ////                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + mContext.getPackageName()));
                //                    mContext.startActivity(intent);
                redirectStore(updateUrl)
            }
            button_failure.setOnClickListener { // TODO Auto-generated method stub
                mverDialog!!.dismiss()
                finish()
            }
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
    }

    private fun redirectStore(updateUrl: String?) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(updateUrl))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
    }
}