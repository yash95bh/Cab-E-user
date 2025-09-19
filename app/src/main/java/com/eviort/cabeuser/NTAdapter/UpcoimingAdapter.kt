package com.eviort.cabeuser.NTAdapter

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.Toast
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.*
import com.android.volley.toolbox.JsonObjectRequest
import com.eviort.cabeuser.NTActivity.MainActivity
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTEditText
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import org.json.JSONArray
import org.json.JSONObject
import java.util.*

class UpcoimingAdapter(private val activity: FragmentActivity, jsonArray: JSONArray) : RecyclerView.Adapter<UpcoimingAdapter.MyViewHolder>() {
    var loadingDialog: LoadingDialog?
    private val jsonArray: JSONArray
    var utils = Utilities()
    var context: Context? = null
    var id: String? = null
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): MyViewHolder {
        val itemView = LayoutInflater.from(viewGroup.context)
                .inflate(R.layout.custom_coiming_trip, viewGroup, false)
        return MyViewHolder(itemView)
    }

    override fun onBindViewHolder(myViewHolder: MyViewHolder, i: Int) {

        /*   utils.print("Title: ", " Promo Code :" + jsonArray.optJSONObject(i).optString("promo_code")
                + " Discount: " + jsonArray.optJSONObject(i).optString("discount")
                + " Discount Type: " + jsonArray.optJSONObject(i).optString("discount_type")
                + " Usage : " + jsonArray.optJSONObject(i).optString("use_count")
                + " Starting at :" + jsonArray.optJSONObject(i).optString("starting_at")
                + " End at :" + jsonArray.optJSONObject(i).optString("expiration")
                + " Description :" + jsonArray.optJSONObject(i).optString("description"));
*/
        Utilities.printAPI_Response("aRRAY sIZE = " + jsonArray.length())
        myViewHolder.saddress.text = jsonArray.optJSONObject(i).optString("s_address")
        myViewHolder.daddress.text = jsonArray.optJSONObject(i).optString("d_address")
        myViewHolder.car_name.text = jsonArray.optJSONObject(i).optString("name")
        if (jsonArray.optJSONObject(i).optString("status").equals("COMPLETED", ignoreCase = true)) {
            myViewHolder.statues.setTextColor(Color.parseColor("#09ac3d"))
            myViewHolder.statues.text = jsonArray.optJSONObject(i).optString("status")
            myViewHolder.cancel.visibility = View.GONE
            myViewHolder.tripDate.text = "Date : " + utils.parseDateToddMMyyyy(jsonArray.optJSONObject(i).optString("finished_at"))
        } else {
            if (jsonArray.optJSONObject(i).optString("schedule_at").equals("", ignoreCase = true) || jsonArray.optJSONObject(i).optString("schedule_at").equals("null", ignoreCase = true)) {
                myViewHolder.tripDate.text = "Date : " + utils.parseDateToddMMyyyy(jsonArray.optJSONObject(i).optString("created_at"))
            } else {
                myViewHolder.tripDate.text = "Date : " + utils.parseDateToddMMyyyy(jsonArray.optJSONObject(i).optString("schedule_at"))
            }

            // myViewHolder.statues.setTextColor(Color.parseColor("#09ac3d"));
            myViewHolder.cancel.visibility = View.VISIBLE
            myViewHolder.statues.text = jsonArray.optJSONObject(i).optString("status")
        }
        myViewHolder.booking_id.text = "Booking Id : " + jsonArray.optJSONObject(i).optString("booking_id")
        myViewHolder.cancel.setOnClickListener {
            showCancelAlert()
            id = jsonArray.optJSONObject(i).optString("id")
        }
    }

    override fun getItemCount(): Int {
        return jsonArray.length()
    }

    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tripDate: NTBoldTextView
        var statues: NTBoldTextView
        var car_name: NTBoldTextView
        var booking_id: NTBoldTextView
        var saddress: NTTextView
        var daddress: NTTextView
        var edit: NTButton? = null
        var cancel: NTButton

        init {
            saddress = itemView.findViewById<View>(R.id.srcAddress) as NTTextView
            daddress = itemView.findViewById<View>(R.id.destAddress) as NTTextView
            statues = itemView.findViewById<View>(R.id.tripstatus) as NTBoldTextView
            car_name = itemView.findViewById<View>(R.id.car_name) as NTBoldTextView
            tripDate = itemView.findViewById<View>(R.id.tripDate) as NTBoldTextView
            booking_id = itemView.findViewById<View>(R.id.booking_id) as NTBoldTextView

            // edit = (NTButton) itemView.findViewById(R.id.edit);
            cancel = itemView.findViewById<View>(R.id.cancel) as NTButton
        }
    }

    private fun showCancelAlert() {
        val builder4 = AlertDialog.Builder(activity)
        val inflater4 = activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val layout4 = inflater4.inflate(R.layout.layout_alert_dialog, null)
        builder4.setCancelable(false)
        builder4.setView(layout4)
        builder4.create()
        val alertDialog4 = builder4.create()
        val tv_alert_title2 = layout4.findViewById<View>(R.id.tv_alert_title) as NTTextView
        val tv_alert_desc2 = layout4.findViewById<View>(R.id.tv_alert_desc) as NTTextView
        val tv_alert_positive = layout4.findViewById<View>(R.id.tv_alert_positive) as NTTextView
        val tv_alert_negative = layout4.findViewById<View>(R.id.tv_alert_negative) as NTTextView
        tv_alert_title2.text = activity.getString(R.string.cancel_ride)
        tv_alert_desc2.text = activity.getString(R.string.cancel_ride_desc)
        tv_alert_positive.text = activity.getString(R.string.ok)
        tv_alert_negative.text = activity.getString(R.string.cancel)
        tv_alert_positive.setOnClickListener {
            showreasonDialog()
            alertDialog4.dismiss()
        }
        tv_alert_negative.setOnClickListener { alertDialog4.dismiss() }
        alertDialog4.requestWindowFeature(Window.FEATURE_NO_TITLE)
        alertDialog4.window!!.attributes.windowAnimations = R.style.dialog_animation
        alertDialog4.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        alertDialog4.show()
    }

    private fun showreasonDialog() {
        val builder = AlertDialog.Builder(activity, R.style.NTDialogTheme)
        val view = LayoutInflater.from(activity).inflate(R.layout.cancel_dialog, null)
        val reasonEtxt = view.findViewById<View>(R.id.reason_etxt) as NTEditText
        val submitBtn = view.findViewById<View>(R.id.submit_btn) as NTButton
        builder.setIcon(R.drawable.logo)
                .setTitle(R.string.app_name)
                .setView(view)
                .setCancelable(true)
        val alert = builder.create()
        submitBtn.setOnClickListener {
            alert.dismiss()
            cancelRequest(reasonEtxt.text.toString())
        }
        alert.show()
    }

    fun cancelRequest(reason: String?) {
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("request_id", id)
            `object`.put("cancel_reason", reason)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.CANCEL_TRIP, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.CANCEL_TRIP, `object`, Response.Listener { response ->
            Utilities.printAPI_Response(response.toString())
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            val mainIntent = Intent(activity, MainActivity::class.java)
            mainIntent.putExtra("message", response.optString("message"))
            activity.startActivity(mainIntent)
            activity.overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
            activity.finish()
        }, Response.ErrorListener { error ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            try {
                try {
                    var json: String? = null
                    var Message: String
                    val response = error.networkResponse
                    if (response != null && response.data != null) {
                        try {
                            val errorObj = JSONObject(String(response.data))
                            println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
                                try {
                                    utils.showAlert(activity, errorObj.optString("message"))
                                } catch (e: Exception) {
                                    utils.showAlert(activity, activity.resources.getString(R.string.something_went_wrong))
                                }
                            } else if (response.statusCode == 401) {
//                            refreshAccessToken("PAST_TRIPS");
                            } else if (response.statusCode == 422) {
                                json = NTApplication.trimMessage(String(response.data))
                                if (json !== "" && json != null) {
                                    utils.showAlert(activity, json)
                                } else {
                                    utils.showAlert(activity, activity.resources.getString(R.string.please_try_again))
                                }
                            } else if (response.statusCode == 503) {
                                utils.showAlert(activity, activity.resources.getString(R.string.server_down))
                            } else {
                                utils.showAlert(activity, activity.resources.getString(R.string.please_try_again))
                            }
                        } catch (e: Exception) {
                            utils.showAlert(activity, activity.resources.getString(R.string.something_went_wrong))
                        }
                    } else {
                        if (error is NoConnectionError) {
                            utils.showAlert(activity, activity.resources.getString(R.string.oops_connect_your_internet))
                        } else if (error is NetworkError) {
                            utils.showAlert(activity, activity.resources.getString(R.string.oops_connect_your_internet))
                        } else if (error is TimeoutError) {
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(activity, activity.resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(context, context!!.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
            }
        }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                //headers["X-localization"] = SharedHelper.getKey(activity, "lang")
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "" + SharedHelper.getKey(activity, "token_type") + " " + SharedHelper.getKey(activity, "access_token")
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    init {
        loadingDialog = LoadingDialog(activity)
        this.jsonArray = jsonArray
    }
}