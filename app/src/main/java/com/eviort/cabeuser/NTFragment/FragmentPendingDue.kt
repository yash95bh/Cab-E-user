package com.eviort.cabeuser.NTFragment

import android.accounts.NetworkErrorException
import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import com.android.volley.*
import com.android.volley.toolbox.JsonObjectRequest
import com.koushikdutta.async.future.FutureCallback
import com.koushikdutta.ion.Ion
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper.getKey
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTModel.CardInfo
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*
import java.util.concurrent.TimeoutException

/**
 * A simple [Fragment] subclass.
 */
class FragmentPendingDue : Fragment() {
    var backArrow: ImageView? = null
    var ll_errorLayout: LinearLayout? = null
    var error_title: NTBoldTextView? = null
    var error_description: NTTextView? = null
    var loadingDialog: LoadingDialog? = null
    var utilities = Utilities()
    private var cardInfoArrayList: ArrayList<CardInfo>? = null
    private var cardInfo: CardInfo? = null
    private val currency = ""
    var llpayDue: LinearLayout? = null
    var btnPayPendingDue: NTButton? = null
    var tv_pending_due: NTBoldTextView? = null
    var tv_ride_status: NTBoldTextView? = null
    var tv_booking_id: NTTextView? = null
    var tv_booking_date: NTTextView? = null
    var tv_pick_loc: NTTextView? = null
    var tv_drop_loc: NTTextView? = null
    override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_pending_due, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        backArrow = view.findViewById<View>(R.id.backArrow) as ImageView
        ll_errorLayout = view.findViewById<View>(R.id.ll_errorLayout) as LinearLayout
        error_title = view.findViewById<View>(R.id.error_title) as NTBoldTextView
        error_description = view.findViewById<View>(R.id.error_description) as NTTextView
        llpayDue = view.findViewById<View>(R.id.llpayDue) as LinearLayout
        btnPayPendingDue = view.findViewById<View>(R.id.btnPayPendingDue) as NTButton
        tv_ride_status = view.findViewById<View>(R.id.tv_ride_status) as NTBoldTextView
        tv_pending_due = view.findViewById<View>(R.id.tv_pending_due) as NTBoldTextView
        tv_booking_id = view.findViewById<View>(R.id.tv_booking_id) as NTTextView
        tv_booking_date = view.findViewById<View>(R.id.tv_booking_date) as NTTextView
        tv_pick_loc = view.findViewById<View>(R.id.tv_pick_loc) as NTTextView
        tv_drop_loc = view.findViewById<View>(R.id.tv_drop_loc) as NTTextView
        cardInfoArrayList = ArrayList()
        pendingDewDetails
        btnPayPendingDue!!.setOnClickListener {
            if (cardInfoArrayList != null && cardInfoArrayList!!.size > 0) {
                showChooser()
            } else {
                Utilities.commonAlert(activity, "Add Card to pay your Pending Dues")
            }
        }
        backArrow!!.setOnClickListener { requireActivity().onBackPressed() }
    }

    val pendingDewDetails: Unit
        get() {
            loadingDialog = LoadingDialog(requireActivity())
            if (loadingDialog != null) loadingDialog!!.showDialog()
            Utilities.PrintAPI_URL(URLHelper.GET_PENDING_DUE_DETAILS + " " + getKey(requireActivity(), "access_token"), "GET")
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.GET_PENDING_DUE_DETAILS, null, Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                if (response != null) {
                    if (response.optString("message").equals("0", ignoreCase = true)) {
                        ll_errorLayout!!.visibility = View.VISIBLE
                        llpayDue!!.visibility = View.GONE
                        error_title!!.text = resources.getString(R.string.due_title)
                        error_description!!.text = resources.getString(R.string.due_description)
                    } else {
                        ll_errorLayout!!.visibility = View.GONE
                        llpayDue!!.visibility = View.VISIBLE
                        tv_pending_due!!.text = getKey(requireActivity(), "currency") + "" + response.optString("due_pending")
                        try {
                            if (response.getJSONObject("data") != null && response.getJSONObject("data").length() > 0) {
                                try {
                                    tv_ride_status!!.text = "For " + response.getJSONObject("data").getString("status") + " Trip"
                                    tv_booking_id!!.text = response.getJSONObject("data").getString("booking_id")
                                    tv_booking_date!!.text = response.getJSONObject("data").getString("created_at")
                                    tv_pick_loc!!.text = response.getJSONObject("data").getString("s_address")
                                    tv_drop_loc!!.text = response.getJSONObject("data").getString("d_address")
                                } catch (e: Exception) {
                                }
                            }
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                        cards
                    }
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
                        if (error is NoConnectionError) {
                            displayMessage(getString(R.string.oops_connect_your_internet))
                        } else if (error is NetworkError) {
                            displayMessage(getString(R.string.oops_connect_your_internet))
                        } else if (error is TimeoutError) {
                            pendingDewDetails
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(activity, resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
                }
            }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    headers["X-localization"] = getKey(requireActivity(), "lang")!!
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }//                                    refreshAccessToken("GET_CARDS");

    // response contains both the headers and the string result
    private val cards: Unit
        private get() {
            loadingDialog = LoadingDialog(requireActivity())
            if (loadingDialog != null) loadingDialog!!.showDialog()
            Utilities.PrintAPI_URL(URLHelper.CARD_PAYMENT_LIST, "GET")
            Ion.with(this)
                    .load(URLHelper.CARD_PAYMENT_LIST)
                    .addHeader("X-localization", getKey(requireActivity(), "lang"))
                    .addHeader("X-Requested-With", "XMLHttpRequest")
                    .addHeader("Authorization", getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token"))
                    .asString()
                    .withResponse()
                    .setCallback(FutureCallback { e, response ->
                        // response contains both the headers and the string result
                        if (response != null) {
                            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                            if (e != null) {
                                if (e is TimeoutException) {
                                    displayMessage(getString(R.string.please_try_again))
                                }
                                if (e is NetworkErrorException) {
                                    cards
                                }
                                return@FutureCallback
                            }
                            if (response.headers.code() == 200) {
                                try {
                                    val jsonArray = JSONArray(response.result)
                                    for (i in 0 until jsonArray.length()) {
                                        val cardObj = jsonArray.getJSONObject(i)
                                        val cardInfo = CardInfo()
                                        cardInfo.cardId = cardObj.optString("card_id")
                                        cardInfo.cardType = cardObj.optString("brand")
                                        cardInfo.lastFour = cardObj.optString("last_four")
                                        cardInfoArrayList!!.add(cardInfo)
                                    }
                                } catch (e1: JSONException) {
                                    e1.printStackTrace()
                                }
                            } else {
                                if (response.headers.code() == 401) {
//                                    refreshAccessToken("GET_CARDS");
                                }
                            }
                        }
                    })
        }

    private fun payPendingDue() {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("card_id", cardInfo!!.cardId)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.PAY_PENDING_DUE, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.PAY_PENDING_DUE, `object`, Response.Listener { response ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            Utilities.printAPI_Response(response.toString())
            Utilities.commonAlert(activity, response.optString("message"))
            ll_errorLayout!!.visibility = View.VISIBLE
            llpayDue!!.visibility = View.GONE
        }, Response.ErrorListener { error ->
            try {
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                var json: String? = null
                var Message: String
                val response = error.networkResponse
                if (response != null && response.data != null) {
                    try {
                        val errorObj = JSONObject(String(response.data))
                        println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
                        if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
                            try {
                                utilities.showAlert(activity, errorObj.optString("error"))
                            } catch (e: Exception) {
                                utilities.showAlert(activity, getString(R.string.something_went_wrong))
                            }
                        } else if (response.statusCode == 401) {
//                            refreshAccessToken("PAYMENT_LIST");
                        } else if (response.statusCode == 422) {
                            json = NTApplication.trimMessage(String(response.data))
                            if (json !== "" && json != null) {
                                utilities.showAlert(activity, json)
                            } else {
                                utilities.showAlert(activity, getString(R.string.please_try_again))
                            }
                        } else if (response.statusCode == 503) {
                            utilities.showAlert(activity, getString(R.string.server_down))
                        } else {
                            utilities.showAlert(activity, getString(R.string.please_try_again))
                        }
                    } catch (e: Exception) {
                        utilities.showAlert(activity, getString(R.string.something_went_wrong))
                    }
                } else {
                    if (error is NoConnectionError) {
                        utilities.showAlert(activity, getString(R.string.oops_connect_your_internet))
                    } else if (error is NetworkError) {
                        utilities.showAlert(activity, getString(R.string.oops_connect_your_internet))
                    } else if (error is TimeoutError) {
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(activity, resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
            }
        }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                headers["X-localization"] = getKey(requireActivity(), "lang")!!
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    private fun showChooser() {
        val cardsList = arrayOfNulls<String>(cardInfoArrayList!!.size)
        for (i in cardInfoArrayList!!.indices) {
            cardsList[i] = "XXXX-XXXX-XXXX-" + cardInfoArrayList!![i].lastFour
        }
        val builderSingle = AlertDialog.Builder(activity, R.style.NTDialogTheme)
        builderSingle.setTitle(getString(R.string.add_money_using))
        builderSingle.setSingleChoiceItems(cardsList, 0, null)
        val arrayAdapter = ArrayAdapter<String>(
                requireActivity(),
                R.layout.custom_tv)
        for (j in cardInfoArrayList!!.indices) {
            var card = ""
            card = "XXXX-XXXX-XXXX-" + cardInfoArrayList!![j].lastFour
            arrayAdapter.add(card)
        }
        builderSingle.setPositiveButton("Ok") { dialog, which ->
            dialog.dismiss()
            val selectedPosition = (dialog as AlertDialog).listView.checkedItemPosition
            Log.e("Items clicked===>", "" + selectedPosition)
            cardInfo = cardInfoArrayList!![selectedPosition]
            payPendingDue()
        }
        builderSingle.setNegativeButton(
                "cancel"
        ) { dialog, which -> dialog.dismiss() }
        //        builderSingle.setAdapter(
//                arrayAdapter,
//                new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//                        addMoney(cardInfoArrayList.get(which));
//                    }
//                });
        builderSingle.show()
    }

    fun displayMessage(toastString: String?) {
        Toast.makeText(activity, toastString, Toast.LENGTH_SHORT).show()
    }
}