package com.eviort.cabeuser.NTActivity

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.AuthFailureError
import com.android.volley.Response
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.JsonObjectRequest
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTCircularImageView
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTHelper.SharedHelper.getKey
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import com.squareup.picasso.Picasso
import org.json.JSONException
import org.json.JSONObject
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*


class ActivityHistoryDetail : AppCompatActivity(), View.OnClickListener {
    var backArrow: ImageView? = null
    var lnrInvoice: LinearLayout? = null
    var booking_return: NTButton? = null
    var booking_same: NTButton? = null
    var tag: String? = ""
    var jsonObject: JSONObject? = null
    var loadingDialog: LoadingDialog? = null
    var help: NTTextView? = null
    var context: Context = this@ActivityHistoryDetail
    var activity: Activity = this@ActivityHistoryDetail
    var utilities = Utilities()
    var tripProviderRating: NTTextView? = null
    var tv_get_invoice: NTTextView? = null
    var tripProviderImg: NTCircularImageView? = null
    var tripProviderName: NTBoldTextView? = null
    var tripComments: NTBoldTextView? = null
    var payment_mode: NTBoldTextView? = null
    var tv_create_time: NTBoldTextView? = null
    var tv_totalFare: NTTextView? = null
    var tv_ridefare: NTTextView? = null
    var tv_coupon_savings: NTTextView? = null
    var tv_tipfare: NTTextView? = null
    var tv_totalAccessFee: NTTextView? = null

    var pay_mode: NTTextView? = null

    var tv_total_cash: NTTextView? = null
    //var tripservicetype: NTTextView? = null
    var tv_finish_time: NTTextView? = null
    var tv_total_bill: NTTextView? = null
    var tv_status: NTTextView? = null
    var tv_distance: NTTextView? = null
    var booking_id: NTTextView? = null
    var tv_service_name: NTTextView? = null
    var tripSource: NTTextView? = null
    var tripstart_at: NTTextView? = null
    var tripent_at: NTTextView? = null
    var tripDestination: NTTextView? = null
    @RequiresApi(Build.VERSION_CODES.Q)
    @SuppressLint("SimpleDateFormat")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history_detail)
        findViewByIdAndInitialize()
        try {
            val intent = intent
            val post_details = intent.getStringExtra("post_value")
            tag = intent.getStringExtra("tag")
            jsonObject = JSONObject(post_details)
            Log.i("HistoryDetailsssss",jsonObject.toString())
            try {
                val inputFormat = SimpleDateFormat("yyyy-MM-dd hh:mm a", Locale.US)
                val outputFormat = SimpleDateFormat("hh:mm a", Locale.US)
//                val outputFormat1 = SimpleDateFormat("yyyy EEE d MMM, h:mm a", Locale.US)
                val outputFormat1 = SimpleDateFormat("dd-MM-yy, h:mm a", Locale.US)
                val started_at = inputFormat.parse(jsonObject!!.optString("started_at"))
                val finished_at = inputFormat.parse(jsonObject!!.optString("finished_at"))
                val created_at = inputFormat.parse(jsonObject!!.optString("created_at"))
                tripstart_at!!.text =  outputFormat.format(started_at)
                tripent_at!!.text =  outputFormat.format(finished_at)
                tv_create_time!!.text =outputFormat1.format(created_at)
            } catch (e: ParseException) {
                e.printStackTrace()
                "Invalid Date"
            }
        } catch (e: Exception) {
            jsonObject = null
        }
        if (jsonObject != null) {
            if (tag.equals("past_trips", ignoreCase = true)) {
                pastTripDetail
            } else {
                upcomingDetails
            }
        }

        tripSource!!.setOnClickListener {
            tripSource!!.isSingleLine = !tripSource!!.isSingleLine
        }
        tripDestination!!.setOnClickListener {
            tripDestination!!.isSingleLine = !tripDestination!!.isSingleLine
        }
    }

    private fun findViewByIdAndInitialize() {
        backArrow = findViewById<View>(R.id.backArrow) as ImageView
        booking_return = findViewById<View>(R.id.booking_return) as NTButton
        booking_same = findViewById<View>(R.id.booking_same) as NTButton
       // tripservicetype = findViewById<View>(R.id.tripservicetype) as NTTextView
        tripSource = findViewById<View>(R.id.tripSource) as NTTextView
        tripstart_at = findViewById<View>(R.id.tripstart_at) as NTTextView
        tripent_at = findViewById<View>(R.id.tripent_at) as NTTextView
        tripDestination = findViewById<View>(R.id.tripDestination) as NTTextView
        payment_mode = findViewById<View>(R.id.payment_mode) as NTBoldTextView
        tripComments = findViewById<View>(R.id.tripComments) as NTBoldTextView
        booking_id = findViewById<View>(R.id.booking_id) as NTTextView
        tripProviderName = findViewById<View>(R.id.tripProviderName) as NTBoldTextView
        tripProviderImg = findViewById<View>(R.id.tripProviderImg) as NTCircularImageView
        help = findViewById<View>(R.id.help) as NTTextView
        tripProviderRating = findViewById<View>(R.id.tripProviderRating) as NTTextView
        tv_ridefare = findViewById<View>(R.id.tv_ridefare) as NTTextView
        tv_total_cash = findViewById<View>(R.id.tv_total_cash) as NTTextView
        pay_mode = findViewById<View>(R.id.pay_mode) as NTTextView

        tv_coupon_savings = findViewById<View>(R.id.tv_coupon_savings) as NTTextView
        tv_tipfare = findViewById<View>(R.id.tv_tipfare) as NTTextView
        tv_totalAccessFee= findViewById<View>(R.id.tv_totalAccessFee) as NTTextView
        try{

        }catch (e:NullPointerException){

        }
        tv_total_cash = findViewById<View>(R.id.tv_total_cash) as NTTextView
        tv_create_time = findViewById<View>(R.id.tv_create_time) as NTBoldTextView
        tv_total_bill = findViewById<View>(R.id.tv_total) as NTTextView
        tv_status = findViewById<View>(R.id.tv_status) as NTTextView
        tv_distance = findViewById<View>(R.id.tv_distance) as NTTextView
        tv_service_name = findViewById<View>(R.id.tv_service_name) as NTTextView
        tv_get_invoice = findViewById<View>(R.id.tv_get_invoice) as NTTextView
        tv_get_invoice!!.setOnClickListener(this)
        booking_return!!.setOnClickListener(this)
        booking_same!!.setOnClickListener(this)
        backArrow!!.setOnClickListener(this)
        help!!.setOnClickListener(this)
    }

    override fun onPause() {
        super.onPause()
    }

    override fun onBackPressed() {
        super.onBackPressed()
    }

    override fun onResume() {
        super.onResume()
    }

    //                            refreshAccessToken("PAST_TRIPS");
    val pastTripDetail: Unit
        get() {
            loadingDialog = LoadingDialog(activity)
            if (loadingDialog != null) loadingDialog!!.showDialog()
            Utilities.PrintAPI_URL(URLHelper.PAST_TRIP_DETAIL + jsonObject!!.optString("id"), "GET")
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.PAST_TRIP_DETAIL + jsonObject!!.optString("id"), null, Response.Listener { response ->
                Log.v("PAST_TRIP_DETAIL",URLHelper.PAST_TRIP_DETAIL + jsonObject!!.optString("id")+" .... "+response.toString())
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                if (response != null) {
                    tripSource!!.text = response.optString("s_address")
                    tripDestination!!.text = response.optString("d_address")
                    booking_id!!.text = response.optString("booking_id")
                    tripProviderRating!!.text = "Driver Rating " + " " + response.optString("provider_rated")
                    payment_mode!!.text = response.optString("payment_mode")
                    if (response.optString("comment") == null) {
                        tripComments!!.text = ""
                    } else {
                        tripComments!!.text = response.optString("comment")
                    }
                    tripProviderName!!.text = response.optString("driver_name")
                    if(response.optString("avatar")!="") {
                        Picasso.with(context).load(response.optString("avatar"))
                            .placeholder(R.drawable.ic_driver).error(R.drawable.ic_driver)
                            .into(tripProviderImg)
                    }

                    tv_ridefare!!.text = response.optJSONObject("payment").optString("currency") + " " + response.optJSONObject("payment").optString("base_fare")
                    //tv_total_cash!!.text = response.optJSONObject("payment").optString("currency") + " " + response.optJSONObject("payment").optString("cash")
                    pay_mode!!.text =  response.optJSONObject("payment").optString("payment_mode")

                    tv_coupon_savings!!.text = response.optJSONObject("payment").optString("currency") + " " + response.optJSONObject("payment").optString("discount")
                    tv_tipfare!!.text = response.optJSONObject("payment").optString("currency") + " " + response.optJSONObject("payment").optString("tip_fare")
                    tv_totalAccessFee!!.text = response.optJSONObject("payment").optString("currency") + " " + response.optJSONObject("payment").optString("extra_fare")
                    tv_total_bill!!.text = response.optJSONObject("payment").optString("currency") + " " + response.optJSONObject("payment").optString("total")
                    tv_status!!.text = response.optString("status")
                   // tripservicetype!!.text = response.optString("name")
                    tv_distance!!.text = response.optString("distance")
                    tv_service_name!!.text = response.optString("name")

//                    try {
//                        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSS'Z'")
//                        val outputFormat = SimpleDateFormat("hh:mm")
//                        tripstart_at!!.text = inputFormat.parse(response.optString("started_at"))
//                            ?.let { outputFormat.format(it) }
//                        tripent_at!!.text = inputFormat.parse(response.optString("finished_at"))
//                            ?.let { outputFormat.format(it) }
//
//                        val outputFormat1 = SimpleDateFormat("yyyy EEE d MMM, h:mm a", Locale.US)
//                        val date = inputFormat.parse(response.optString("created_at"))
//                        tv_create_time!!.text = outputFormat1.format(date)
//                    } catch (e: java.lang.Exception) {
//                        e.printStackTrace()
//                    }
                }
            }, Response.ErrorListener { error ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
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
                                    displayMessage(errorObj.optString("message"))
                                } catch (e: Exception) {
                                    displayMessage(getString(R.string.something_went_wrong))
                                }
                            } else if (response.statusCode == 401) {
//                            refreshAccessToken("PAST_TRIPS");
                            } else if (response.statusCode == 422) {
                                json = NTApplication.trimMessage(String(response.data))
                                if (json !== "" && json != null) {
                                    displayMessage(json)
                                } else {
                                    displayMessage(getString(R.string.please_try_again))
                                }
                            } else if (response.statusCode == 503) {
                                displayMessage(getString(R.string.server_down))
                            } else {
                                displayMessage(getString(R.string.please_try_again))
                            }
                        } catch (e: Exception) {
                            displayMessage(getString(R.string.something_went_wrong))
                        }
                    } else {
                        displayMessage(getString(R.string.please_try_again))
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(context, context.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
                }
            }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    //headers["X-localization"] = SharedHelper.getKey(context, "lang")
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }//                            refreshAccessToken("UPCOMING_TRIPS");

    //                if (response != null && response.length() > 0) {
//                    if (response.optJSONObject(0) != null) {
//                        Picasso.with(activity).load(response.optJSONObject(0).optString("static_map")).placeholder(R.drawable.placeholder).error(R.drawable.placeholder).into(tripImg);
////                    tripDate.setText(response.optJSONObject(0).optString("assigned_at"));
//                        paymentType.setText(response.optJSONObject(0).optString("payment_mode"));
//                        String form = response.optJSONObject(0).optString("schedule_at");
//                        JSONObject providerObj = response.optJSONObject(0).optJSONObject("provider");
//                        if (response.optJSONObject(0).optString("booking_id") != null &&
//                                !response.optJSONObject(0).optString("booking_id").equalsIgnoreCase("")) {
//                            booking_id.setText(response.optJSONObject(0).optString("booking_id"));
//                        }
//                        if (providerObj != null) {
//                            driver = new Driver();
//                            driver.setFname(providerObj.optString("first_name"));
//                            driver.setLname(providerObj.optString("last_name"));
//                            driver.setMobile(providerObj.optString("mobile"));
//                            driver.setEmail(providerObj.optString("email"));
//                            driver.setImg(providerObj.optString("avatar"));
//                            driver.setRating(providerObj.optString("rating"));
//                        }
//                        try {
//                            tripDate.setText(getDate(form) + "th " + getMonth(form) + " " + getYear(form) + "\n" + getTime(form));
//                        } catch (ParseException e) {
//                            e.printStackTrace();
//                        }
//                        if (response.optJSONObject(0).optString("payment_mode").equalsIgnoreCase("CASH")) {
//                            if (response.optJSONObject(0).optString("payment_id").equalsIgnoreCase("WALLET")) {
//                                paymentType.setText("WALLET");
//                                paymentTypeImg.setImageResource(R.drawable.wallet_icon);
//                            } else {
//                                paymentTypeImg.setImageResource(R.drawable.money_icon);
//                            }
//                        } else {
//                            paymentTypeImg.setImageResource(R.drawable.visa);
//                        }
//
//                        if (response.optJSONObject(0).optJSONObject("provider") != null) {
//                            if (response.optJSONObject(0).optJSONObject("provider").optString("avatar") != null)
//                                Picasso.with(activity).load(URLHelper.base + "storage/" + response.optJSONObject(0).optJSONObject("provider").optString("avatar"))
//                                        .placeholder(R.drawable.car_select).error(R.drawable.car_select).into(tripProviderImg);
//
//                            tripProviderRating.setRating(Float.parseFloat(response.optJSONObject(0).optJSONObject("provider").optString("rating")));
//                            tripProviderName.setText(response.optJSONObject(0).optJSONObject("provider").optString("first_name") + " " + response.optJSONObject(0).optJSONObject("provider").optString("last_name"));
//                        }
//
//                        if (response.optJSONObject(0).optString("s_address") == null || response.optJSONObject(0).optString("d_address") == null || response.optJSONObject(0).optString("d_address").equals("") || response.optJSONObject(0).optString("s_address").equals("")) {
//                            sourceAndDestinationLayout.setVisibility(View.GONE);
//                            viewLayout.setVisibility(View.GONE);
//                        } else {
//                            tripSource.setText(response.optJSONObject(0).optString("s_address"));
//                            tripDestination.setText(response.optJSONObject(0).optString("d_address"));
//                        }
//
//                        try {
//                            JSONObject serviceObj = response.optJSONObject(0).optJSONObject("service_type");
//                            if (serviceObj != null) {
////                            holder.car_name.setText(serviceObj.optString("name"));
//                                if (tag.equalsIgnoreCase("past_trips")) {
//                                    tripAmount.setText(SharedHelper.getKey(context, "currency") + serviceObj.optString("price"));
//                                } else {
//                                    tripAmount.setVisibility(View.GONE);
//                                }
//                                Picasso.with(activity).load(serviceObj.optString("image"))
//                                        .placeholder(R.drawable.loading).error(R.drawable.loading)
//                                        .into(tripProviderImg);
//                            }
//                        } catch (Exception e) {
//                            e.printStackTrace();
//                        }
//
//
//                    }
//                    if ((loadingDialog != null) && (loadingDialog.isShowing()()))
//                        loadingDialog.hideDialog();
//                    parentLayout.setVisibility(View.VISIBLE);
//
//                }
    val upcomingDetails: Unit
        get() {
            loadingDialog = LoadingDialog(activity)
            if (loadingDialog != null) loadingDialog!!.showDialog()
            Utilities.PrintAPI_URL(URLHelper.UPCOMING_TRIP_DETAILS + "?request_id=" + jsonObject!!.optString("id"), "GET")
            val jsonArrayRequest: JsonArrayRequest = object : JsonArrayRequest(URLHelper.UPCOMING_TRIP_DETAILS + "?request_id=" + jsonObject!!.optString("id"), Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                //                if (response != null && response.length() > 0) {
//                    if (response.optJSONObject(0) != null) {
//                        Picasso.with(activity).load(response.optJSONObject(0).optString("static_map")).placeholder(R.drawable.placeholder).error(R.drawable.placeholder).into(tripImg);
////                    tripDate.setText(response.optJSONObject(0).optString("assigned_at"));
//                        paymentType.setText(response.optJSONObject(0).optString("payment_mode"));
//                        String form = response.optJSONObject(0).optString("schedule_at");
//                        JSONObject providerObj = response.optJSONObject(0).optJSONObject("provider");
//                        if (response.optJSONObject(0).optString("booking_id") != null &&
//                                !response.optJSONObject(0).optString("booking_id").equalsIgnoreCase("")) {
//                            booking_id.setText(response.optJSONObject(0).optString("booking_id"));
//                        }
//                        if (providerObj != null) {
//                            driver = new Driver();
//                            driver.setFname(providerObj.optString("first_name"));
//                            driver.setLname(providerObj.optString("last_name"));
//                            driver.setMobile(providerObj.optString("mobile"));
//                            driver.setEmail(providerObj.optString("email"));
//                            driver.setImg(providerObj.optString("avatar"));
//                            driver.setRating(providerObj.optString("rating"));
//                        }
//                        try {
//                            tripDate.setText(getDate(form) + "th " + getMonth(form) + " " + getYear(form) + "\n" + getTime(form));
//                        } catch (ParseException e) {
//                            e.printStackTrace();
//                        }
//                        if (response.optJSONObject(0).optString("payment_mode").equalsIgnoreCase("CASH")) {
//                            if (response.optJSONObject(0).optString("payment_id").equalsIgnoreCase("WALLET")) {
//                                paymentType.setText("WALLET");
//                                paymentTypeImg.setImageResource(R.drawable.wallet_icon);
//                            } else {
//                                paymentTypeImg.setImageResource(R.drawable.money_icon);
//                            }
//                        } else {
//                            paymentTypeImg.setImageResource(R.drawable.visa);
//                        }
//
//                        if (response.optJSONObject(0).optJSONObject("provider") != null) {
//                            if (response.optJSONObject(0).optJSONObject("provider").optString("avatar") != null)
//                                Picasso.with(activity).load(URLHelper.base + "storage/" + response.optJSONObject(0).optJSONObject("provider").optString("avatar"))
//                                        .placeholder(R.drawable.car_select).error(R.drawable.car_select).into(tripProviderImg);
//
//                            tripProviderRating.setRating(Float.parseFloat(response.optJSONObject(0).optJSONObject("provider").optString("rating")));
//                            tripProviderName.setText(response.optJSONObject(0).optJSONObject("provider").optString("first_name") + " " + response.optJSONObject(0).optJSONObject("provider").optString("last_name"));
//                        }
//
//                        if (response.optJSONObject(0).optString("s_address") == null || response.optJSONObject(0).optString("d_address") == null || response.optJSONObject(0).optString("d_address").equals("") || response.optJSONObject(0).optString("s_address").equals("")) {
//                            sourceAndDestinationLayout.setVisibility(View.GONE);
//                            viewLayout.setVisibility(View.GONE);
//                        } else {
//                            tripSource.setText(response.optJSONObject(0).optString("s_address"));
//                            tripDestination.setText(response.optJSONObject(0).optString("d_address"));
//                        }
//
//                        try {
//                            JSONObject serviceObj = response.optJSONObject(0).optJSONObject("service_type");
//                            if (serviceObj != null) {
////                            holder.car_name.setText(serviceObj.optString("name"));
//                                if (tag.equalsIgnoreCase("past_trips")) {
//                                    tripAmount.setText(SharedHelper.getKey(context, "currency") + serviceObj.optString("price"));
//                                } else {
//                                    tripAmount.setVisibility(View.GONE);
//                                }
//                                Picasso.with(activity).load(serviceObj.optString("image"))
//                                        .placeholder(R.drawable.loading).error(R.drawable.loading)
//                                        .into(tripProviderImg);
//                            }
//                        } catch (Exception e) {
//                            e.printStackTrace();
//                        }
//
//
//                    }
//                    if ((loadingDialog != null) && (loadingDialog.isShowing()()))
//                        loadingDialog.hideDialog();
//                    parentLayout.setVisibility(View.VISIBLE);
//
//                }
            }, Response.ErrorListener { error ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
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
                                    displayMessage(errorObj.optString("message"))
                                } catch (e: Exception) {
                                    displayMessage(getString(R.string.something_went_wrong))
                                }
                            } else if (response.statusCode == 401) {
//                            refreshAccessToken("UPCOMING_TRIPS");
                            } else if (response.statusCode == 422) {
                                json = NTApplication.trimMessage(String(response.data))
                                if (json !== "" && json != null) {
                                    displayMessage(json)
                                } else {
                                    displayMessage(getString(R.string.please_try_again))
                                }
                            } else if (response.statusCode == 503) {
                                displayMessage(getString(R.string.server_down))
                            } else {
                                displayMessage(getString(R.string.please_try_again))
                            }
                        } catch (e: Exception) {
                            displayMessage(getString(R.string.something_went_wrong))
                        }
                    } else {
                        displayMessage(getString(R.string.please_try_again))
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(context, context.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
                }
            }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    //headers["X-localization"] = SharedHelper.getKey(context, "lang")
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonArrayRequest)
        }

    private fun getInvoice() {
        loadingDialog = LoadingDialog(activity)
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {

            //  object.put("complaint_type", enquire_type);
            `object`.put("request_id", jsonObject!!.optString("id"))
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.GET_INVOICE, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.GET_INVOICE, `object`, Response.Listener { response ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            Utilities.commonAlert(activity,  resources.getString(R.string.send_via_mail))
        }, Response.ErrorListener { error ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            try {
                Utilities.commonAlert(activity, error.toString())
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(activity, resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
            }
        }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                headers["X-localization"] = getKey(activity, "lang")!!
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "Bearer " + SharedHelper.getKey(activity, "access_token")
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    fun displayMessage(msg: String?) {
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
    }

    override fun onClick(v: View) {
        when (v.id) {
            R.id.backArrow -> onBackPressed()
            R.id.booking_return -> BookingReturnTrip("1")
            R.id.booking_same -> BookingReturnTrip("0")
            R.id.help -> {
                val helpSupport = Intent(Intent.ACTION_VIEW, Uri.parse(URLHelper.HELP_URL))
                startActivity(helpSupport)
            }
            R.id.tv_get_invoice -> getInvoice()
            else -> {
            }
        }
    }

    private fun BookingReturnTrip(trip_type: String) {
        loadingDialog = LoadingDialog(this@ActivityHistoryDetail)
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("request_id", jsonObject!!.optString("id"))
            `object`.put("trip_type", trip_type)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.REPEAT_REQUEST, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.REPEAT_REQUEST, `object`, Response.Listener { response ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            Utilities.PrintAPI_URL(URLHelper.REPEAT_REQUEST, response.toString())
            try {
                if (response.getString("success") == "1") {
                    showCustomAlert(this@ActivityHistoryDetail, Utilities.ALERT_SUCCESS, resources.getString(R.string.app_name), response.optString("message"))
                } else {
                    Utilities.showCustomAlert(this@ActivityHistoryDetail, Utilities.ALERT_WARNING, resources.getString(R.string.app_name), response.optString("message"))
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }, Response.ErrorListener { error ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            try {
                Utilities.commonAlert(this@ActivityHistoryDetail, error.toString())
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(this@ActivityHistoryDetail, resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
            }
        }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                //headers["X-localization"] = SharedHelper.getKey(this@ActivityHistoryDetail, "lang")
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "Bearer " + SharedHelper.getKey(this@ActivityHistoryDetail, "access_token")
                Utilities.PrintAPI_URL(URLHelper.REPEAT_REQUEST, headers.toString())
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    fun showCustomAlert(context: Context, msg_type: Int, title: String?, desc: String?) {
// public void showCustomAlert(Context context,String msg_type,String msg,String desc){
        val builder = AlertDialog.Builder(context)
        // Get the layout inflater
        val inflater = context.getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val layout = inflater.inflate(R.layout.layout_custom_alert, null)
        builder.setCancelable(false)
        builder.setView(layout)
        builder.create()
        val alertDialog = builder.create()
        val imageView = layout.findViewById<View>(R.id.alert_image) as ImageView
        val alert_title = layout.findViewById<View>(R.id.alert_title) as NTBoldTextView
        val alert_desc = layout.findViewById<View>(R.id.alert_desc) as NTTextView
        val btnOk = layout.findViewById<View>(R.id.btnOk) as NTBoldTextView
        var res: Drawable? = null
        when (msg_type) {
            Utilities.ALERT_ERROR -> {
                alert_title.setTextColor(context.resources.getColor(R.color.red))
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    res = context.getDrawable(R.drawable.icon_error)
                }
            }
            Utilities.ALERT_WARNING -> {
                alert_title.setTextColor(context.resources.getColor(R.color.quantum_yellow))
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    res = context.getDrawable(R.drawable.icon_warning)
                }
            }
            Utilities.ALERT_SUCCESS -> {
                alert_title.setTextColor(context.resources.getColor(R.color.green))
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    res = context.getDrawable(R.drawable.icon_success)
                }
            }
        }
        imageView.setImageDrawable(res)

        /* Glide.with(this)
                .load("IMAGE URL HERE")
                .into(imageView);
*/alert_title.text = title
        alert_desc.text = desc
        btnOk.setOnClickListener {
            if (alertDialog != null && alertDialog.isShowing()) alertDialog.dismiss()
            val mainIntent = Intent(this@ActivityHistoryDetail, MainActivity::class.java)
            startActivity(mainIntent)
            overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
        }
        alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        alertDialog.window!!.attributes.windowAnimations = R.style.dialog_animation
        // alertDialog.getWindow().addFlags(WindowManager.LayoutParams.DIM_AMOUNT_CHANGED);
        alertDialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        alertDialog.show()
    }
}