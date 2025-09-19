package com.eviort.cabeuser.NTFragment

import android.app.Activity
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.*
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.JsonObjectRequest
import com.google.gson.Gson
import com.eviort.cabeuser.NTActivity.ActivityAddCard
import com.eviort.cabeuser.NTActivity.MainActivity
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper.getKey
import com.eviort.cabeuser.NTHelper.SharedHelper.putKey
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTModel.CardDetails
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.io.UnsupportedEncodingException
import java.util.*

class FragmentNavigationPayment : Fragment(), View.OnClickListener {
    private val ADD_CARD_CODE = 435
    var addCard: NTBoldTextView? = null
    var activity: Activity? = null
    var mycontext: Context? = null
    var backArrow: ImageView? = null
    var rv_cardList: ListView? = null
    var listItems: ArrayList<JSONObject>? = null
    var paymentAdapter: NewPaymentListAdapter? = null
    private var cardArrayList: ArrayList<CardDetails>? = null

    //    PaymentCardAdapter adapter;
    var btn_bookNow: NTButton? = null
    var btn_bookLater: NTButton? = null
    var btnPendingDew: NTButton? = null
    var loadingDialog: LoadingDialog? = null
    var utils = Utilities()
    var cashLayout: LinearLayout? = null
    var card_layout: LinearLayout? = null
    var walletLayout: LinearLayout? = null
    var deleteCard = JSONObject()
    var cashSelector: ImageView? = null
    var cardSelector: ImageView? = null
    var walletSelector: ImageView? = null
    var cashstatues: String? = null
    var linear_payment: LinearLayout? = null
    override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val rootview = inflater.inflate(R.layout.fragment_payment, container, false)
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
        mycontext = getActivity()
        activity = getActivity()
        btn_bookNow = rootview.findViewById<View>(R.id.btn_bookNow) as NTButton
        btn_bookLater = rootview.findViewById<View>(R.id.btn_bookLater) as NTButton
        btn_bookNow!!.visibility = View.GONE
        btn_bookLater!!.visibility = View.GONE
        linear_payment = rootview.findViewById<View>(R.id.linear_payment) as LinearLayout
        addCard = rootview.findViewById<View>(R.id.addCard) as NTBoldTextView
        backArrow = rootview.findViewById<View>(R.id.backArrow) as ImageView
        rv_cardList = rootview.findViewById<View>(R.id.rv_cardList) as ListView
        cashSelector = rootview.findViewById<View>(R.id.cashSelector) as ImageView
        cardSelector = rootview.findViewById<View>(R.id.cardSelector) as ImageView
        walletSelector = rootview.findViewById<View>(R.id.walletSelector) as ImageView

//        btnPendingDew = (NTButton) rootview.findViewById(R.id.btnPendingDew);
        cashLayout = rootview.findViewById<View>(R.id.cash_layout) as LinearLayout
        card_layout = rootview.findViewById<View>(R.id.card_layout) as LinearLayout
        walletLayout = rootview.findViewById<View>(R.id.wallet_layout) as LinearLayout

//        adapter = new PaymentCardAdapter(getActivity());
//        rv_cardList.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
//        rv_cardList.setAdapter(adapter);
        addCard!!.setOnClickListener(this)
        btn_bookNow!!.setOnClickListener(this)
        btn_bookLater!!.setOnClickListener(this)
        backArrow!!.setOnClickListener(this)
        cashLayout!!.setOnClickListener(this)
        card_layout!!.setOnClickListener(this)
        walletLayout!!.setOnClickListener(this)

        availablePaymentMode

        rv_cardList!!.onItemClickListener = OnItemClickListener { parent, view, position, id ->
            try {
                val `object` = JSONObject(listItems!![position].toString())
                Utilities.print("MyTest", "" + listItems!![position])

                /* CardInfo cardInfo = new CardInfo();
                    cardInfo.setLastFour(object.optString("last_four"));
                    cardInfo.setCardId(object.optString("card_id"));
                    cardInfo.setCardType(object.optString("brand"));
                    Intent intent = new Intent();
                    intent.putExtra("card_info", cardInfo);
                    getActivity().setResult(RESULT_OK, intent);
                    getActivity().finish();*/
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }
        return rootview
    }

    private fun GoToAddCard() {
        val mainIntent = Intent(activity, ActivityAddCard::class.java)
        startActivityForResult(mainIntent, ADD_CARD_CODE)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        try {
            if (requestCode == ADD_CARD_CODE) {
                if (resultCode == Activity.RESULT_OK) {
                        cardList
                }
            }
        }catch (e:Exception){
            e.printStackTrace()
            cardList
        }
    }

    override fun onResume() {
//        cardList
        super.onResume()

    }
    override fun onClick(v: View) {
        val id = v.id
        when (id) {
            R.id.backArrow -> requireActivity().supportFragmentManager.popBackStack()
            R.id.addCard -> GoToAddCard()
            R.id.btn_bookNow -> if (getKey(requireActivity(), "loggedIn").equals("true", ignoreCase = true)) {
                sendTripRequest()
            } else {
                Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, "GUEST USER", "Kindly Login to your account for Booking service")
            }
            R.id.btn_bookLater -> {
            }
            R.id.cash_layout -> {
                cashstatues = "cash"
                putKey(requireActivity(), "cashstatues", "cash")
                cardSelector!!.visibility = View.GONE
                cashSelector!!.visibility = View.VISIBLE
                walletSelector!!.visibility = View.GONE
                FragmentHome.txt_paymode_mode!!.text = "cash"
            }
            R.id.wallet_layout -> {
                              cashstatues = "wallet";
                putKey(requireActivity(), "cashstatues", "wallet")
                //Utilities.dispalyDialog(getActivity(), resources.getString(R.string.app_name), resources.getString(R.string.demo_error))
                cardSelector!!.visibility = View.GONE
                cashSelector!!.visibility = View.GONE
                walletSelector!!.visibility = View.VISIBLE
            }
            R.id.card_layout -> {
                if(paymentAdapter==null){
//                    Toast.makeText(mycontext, mycontext!!.getString(R.string.Enter_your_card), Toast.LENGTH_LONG).show()
                    try {
                        val builder = androidx.appcompat.app.AlertDialog.Builder(requireContext())
                        val inflater = context!!.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
                        builder.setMessage(getString(R.string.Enter_your_card))
                                .setTitle(getString(R.string.app_name))
                                .setCancelable(true)
                                .setIcon(R.mipmap.ic_launcher)
                                .setPositiveButton(getString(R.string.ok), DialogInterface.OnClickListener { dialog, id ->
                                    dialog.dismiss()
                                    val i = Intent(context, ActivityAddCard::class.java)
                                    startActivity(i)
                                    (context as Activity).overridePendingTransition(0, 0)
                                })
                        val alert = builder.create()
                        alert.show()
                    } catch (e: java.lang.Exception) {
                        e.printStackTrace()
                    }


                }
                else{
                    cashstatues = "card";
                    putKey(requireActivity(), "cashstatues", "card")
                    //Utilities.dispalyDialog(getActivity(), resources.getString(R.string.app_name), resources.getString(R.string.demo_error))
                    cardSelector!!.visibility = View.VISIBLE
                    cashSelector!!.visibility=View.GONE
                    walletSelector!!.visibility=View.GONE
                    FragmentHome.txt_paymode_mode!!.text = getString(R.string.Card_name)
                    if(FragmentHome.viewPagerAdapter==null){

                    }else{
                        FragmentHome.viewPagerAdapter!!.notifyDataSetChanged()

                    }
                    utils.showAlert(getActivity(), resources.getString(R.string.Select_your_card))
                }
            }
        }
    }

    private inner class PaymentCardAdapter(private val activity: FragmentActivity) : RecyclerView.Adapter<PaymentCardAdapter.MyViewHolder>() {
        override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): MyViewHolder {
            val itemView = LayoutInflater.from(viewGroup.context)
                    .inflate(R.layout.layout_card_list, viewGroup, false)
            return MyViewHolder(itemView)
        }

        override fun onBindViewHolder(myViewHolder: MyViewHolder, i: Int) {
            myViewHolder.img_delete.setOnClickListener {
                try {
                    val builder = AlertDialog.Builder(context!!)
                    val inflater = context!!.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
                    builder.setMessage(R.string.delete_card)
                            .setTitle(mycontext!!.getString(R.string.app_name))
                            .setCancelable(true)
                            .setIcon(R.mipmap.ic_launcher)
                            .setPositiveButton("Yes") { dialog, id -> dialog.dismiss() }.setNegativeButton("No") { dialog, which -> dialog.dismiss() }
                    val alert = builder.create()
                    alert.show()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

        override fun getItemCount(): Int {
            return 2
        }

        inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            var img_delete: ImageView

            init {
                img_delete = itemView.findViewById<View>(R.id.img_delete) as ImageView
            }
        }
    }

    private fun sendTripRequest() {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("s_latitude", getKey(requireActivity(), "s_latitude"))
            `object`.put("s_longitude", getKey(requireActivity(), "s_longitude"))
            `object`.put("s_address", getKey(requireActivity(), "s_address"))
            `object`.put("d_latitude", getKey(requireActivity(), "d_latitude"))
            `object`.put("d_longitude", getKey(requireActivity(), "d_longitude"))
            `object`.put("d_address", getKey(requireActivity(), "d_address"))
            //  object.put("service_type", SharedHelper.getKey(getActivity(), "service_type"));
            `object`.put("message", "")
            `object`.put("schedule_date", "")
            `object`.put("schedule_time", "")
            `object`.put("payment_mode", "CASH")
            if (getKey(requireActivity(), "handicap_access") == null || getKey(requireActivity(), "handicap_access")!!.isEmpty()) {
                `object`.put("handicap_access", 0)
            } else {
                `object`.put("handicap_access", 1)
            }
            if (getKey(requireActivity(), "travel_pet") == null || getKey(requireActivity(), "travel_pet")!!.isEmpty()) {
                `object`.put("travel_pet", 0)
            } else {
                `object`.put("travel_pet", 1)
            }
            if (getKey(requireActivity(), "station_wagon") == null || getKey(requireActivity(), "station_wagon")!!.isEmpty()) {
                `object`.put("station_wagon", 0)
            } else {
                `object`.put("station_wagon", 1)
            }
            if (getKey(requireActivity(), "fixed_rate") == null || getKey(requireActivity(), "fixed_rate")!!.isEmpty()) {
                `object`.put("fixed_rate", 0)
            } else {
                `object`.put("fixed_rate", 1)
            }
            if (getKey(requireActivity(), "ladies_only") == null || getKey(requireActivity(), "ladies_only")!!.isEmpty()) {
                `object`.put("ladies_only", 0)
            } else {
                `object`.put("ladies_only", 1)
            }
            if (getKey(requireActivity(), "booster_seat") == null || getKey(requireActivity(), "booster_seat")!!.isEmpty()) {
                `object`.put("booster_seat", 0)
            } else {
                `object`.put("booster_seat", 1)
            }
            if (getKey(requireActivity(), "corporate") == null || getKey(requireActivity(), "corporate")!!.isEmpty()) {
                `object`.put("corporate", 0)
            } else {
                `object`.put("corporate", 1)
            }
            if (getKey(requireActivity(), "corporate") == null || getKey(requireActivity(), "corporate")!!.isEmpty()) {
                `object`.put("corporate", 0)
            } else {
                `object`.put("corporate", 1)
            }

            //object.put("handicap_access", SharedHelper.getKey(getActivity(), "handicap_access"));
            // object.put("travel_pet", SharedHelper.getKey(getActivity(), "travel_pet"));
            //object.put("station_wagon", SharedHelper.getKey(getActivity(), "station_wagon"));
            //object.put("fixed_rate", SharedHelper.getKey(getActivity(), "fixed_rate"));
            //object.put("handicap_access",SharedHelper.getKey(getActivity(), "handicap_access"));
            //object.put("corporate", SharedHelper.getKey(getActivity(), "corporate"));
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.SEND_TRIP_REQUEST, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.SEND_TRIP_REQUEST, `object`, Response.Listener { response ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            Utilities.printAPI_Response(response.toString())
            if (response != null) {
                Utilities.printAPI_Response(response.toString())
                putKey(requireActivity(), "handicap_access", "0")
                putKey(requireActivity(), "travel_pet", "0")
                putKey(requireActivity(), "station_wagon", "0")
                putKey(requireActivity(), "fixed_rate", "1")
                putKey(requireActivity(), "corporate", "0")
                val mainIntent = Intent(getActivity(), MainActivity::class.java)
                mainIntent.putExtra("message", response.optString("message"))
                startActivity(mainIntent)
                requireActivity().overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
                requireActivity().finish()
            }
        }, Response.ErrorListener { error ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            try {
                if (error is TimeoutError) {
                    Toast.makeText(mycontext, mycontext!!.getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
                } else if (error is NoConnectionError) {
                    Toast.makeText(mycontext, mycontext!!.getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
                } else if (error is AuthFailureError) {
                    Toast.makeText(mycontext, mycontext!!.getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
                } else if (error is ServerError) {
                    Toast.makeText(mycontext, mycontext!!.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                } else if (error is NetworkError) {
                    Toast.makeText(mycontext, mycontext!!.getString(R.string.error_network), Toast.LENGTH_LONG).show()
                } else if (error is ParseError) {
//                    Toast.makeText(mycontext, mycontext!!.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
                } else {
                    try {
                      /*  val responseBody = String(error.networkResponse.data, "utf-8")
                        val data = JSONObject(responseBody)
                        val errorMessage = data.optString("error")
                        utils.showAlert(getActivity(), errorMessage)*/
                        utils.showAlert(getActivity(), "Try Again Later")
                    } catch (e: JSONException) {
                        utils.showAlert(getActivity(), "Try Again Later")
                    } catch (errorr: UnsupportedEncodingException) {
                        utils.showAlert(getActivity(), "Try Again Later")
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
            }
        }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                headers["X-localization"] = "en"
                headers["Content-Type"] = "application/json"
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "" + getKey(mycontext!!, "token_type") + " " + getKey(mycontext!!, "access_token")
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    //                            refreshAccessToken("PAYMENT_LIST");
    val availablePaymentMode: Unit
        get() {
            loadingDialog = LoadingDialog(requireActivity())
            if (loadingDialog != null) loadingDialog!!.showDialog()
            Utilities.PrintAPI_URL(URLHelper.LIST_AVAILABLE_PAYMENT_MODE, "GET")
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.LIST_AVAILABLE_PAYMENT_MODE, null, Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                if (response != null) {
                    if (response.optString("cash").equals("1", ignoreCase = true)) {
                        cashstatues = "cash"
                        cashSelector!!.visibility = View.VISIBLE
                        cashLayout!!.visibility = View.VISIBLE
                    } else {
                        cashLayout!!.visibility = View.GONE
                    }
                    if (response.optString("card").equals("1", ignoreCase = true)) {
                        card_layout!!.visibility = View.VISIBLE
                        addCard!!.visibility = View.VISIBLE
                        rv_cardList!!.isEnabled = true
                        linear_payment!!.visibility = View.VISIBLE
                    } else {
                        card_layout!!.visibility = View.GONE
                        addCard!!.visibility = View.GONE
                        rv_cardList!!.isEnabled = false
                        linear_payment!!.visibility = View.GONE
                    }
                    if (response.optString("wallet").equals("1", ignoreCase = true)) {

                        walletSelector!!.visibility = View.GONE
                        walletLayout!!.visibility = View.VISIBLE
                    } else {
                        walletLayout!!.visibility = View.GONE
                    }

                    cardList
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
//                            refreshAccessToken("PAYMENT_LIST");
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
                            cardList
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
                }
            }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    headers["X-localization"] = getKey(mycontext!!, "lang")!!
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + getKey(mycontext!!, "token_type") + " " + getKey(mycontext!!, "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }//                            refreshAccessToken("PAYMENT_LIST");//empty_text.setVisibility(View.VISIBLE);//empty_text.setVisibility(View.GONE);

    //empty_text.setVisibility(View.VISIBLE);
    val cardList: Unit
        get() {
            loadingDialog = LoadingDialog(requireActivity())
            if (loadingDialog != null) loadingDialog!!.showDialog()
            Utilities.PrintAPI_URL(URLHelper.CARD_PAYMENT_LIST, "GET")
            val jsonArrayRequest: JsonArrayRequest = object : JsonArrayRequest(URLHelper.CARD_PAYMENT_LIST, Response.Listener { response ->
                Utilities.printAPI_Response(" Response Size = " + response!!.length())
                Utilities.printAPI_Response(response.toString() + " Response Size = " + response.length())
                if (response != null && response.length() > 0) {
                    listItems = getArrayListFromJSONArray(response)
                    if (listItems!!.isEmpty()) {
                        //empty_text.setVisibility(View.VISIBLE);
                        rv_cardList!!.visibility = View.GONE
                    } else {
                        //empty_text.setVisibility(View.GONE);
                        rv_cardList!!.visibility = View.VISIBLE
                        cardArrayList = ArrayList()
                        for (jsonObject in listItems!!) {
                            val gson = Gson()
                            val card = gson.fromJson(jsonObject.toString(), CardDetails::class.java)
                            card.selected = "false"
                            card.selected = "true"
                            cardArrayList!!.add(card)
                        }
                        Log.e("", "onResponse: " + cardArrayList.toString())
                        paymentAdapter = NewPaymentListAdapter(requireContext(), cardArrayList!!, requireActivity())
                        rv_cardList!!.adapter = paymentAdapter
                    }
                } else {

                    //empty_text.setVisibility(View.VISIBLE);
                    rv_cardList!!.visibility = View.GONE
                }
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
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
//                            refreshAccessToken("PAYMENT_LIST");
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
                            cardList
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
                }
            }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    headers["X-localization"] = getKey(mycontext!!, "lang")!!
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + getKey(mycontext!!, "token_type") + " " + getKey(mycontext!!, "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonArrayRequest)
        }

    private fun getArrayListFromJSONArray(jsonArray: JSONArray?): ArrayList<JSONObject> {
        val aList = ArrayList<JSONObject>()
        try {
            if (jsonArray != null) {
                for (i in 0 until jsonArray.length()) {
                    aList.add(jsonArray.getJSONObject(i))
                }
            }
        } catch (je: JSONException) {
            je.printStackTrace()
        }
        return aList
    }

    inner class NewPaymentListAdapter(var mycontext: Context, var list: List<CardDetails>, var activity: Activity) : ArrayAdapter<CardDetails?>(mycontext, R.layout.payment_list_item, list) {
        var utils = Utilities()
        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            val inflater = mycontext.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            val itemView = inflater.inflate(R.layout.payment_list_item, parent, false)
            val paymentTypeImg = itemView.findViewById<View>(R.id.paymentTypeImg) as ImageView
            val btnDeleteCard = itemView.findViewById<View>(R.id.btnDeleteCard) as ImageView
            val cardNumber = itemView.findViewById<View>(R.id.cardNumber) as NTTextView
            try {
                if (list[position].brand.equals("MASTER", ignoreCase = true)) {
                    paymentTypeImg.setImageResource(R.drawable.icon_card_black)
                } else if (list[position].brand.equals("MasterCard", ignoreCase = true)) {
                    paymentTypeImg.setImageResource(R.drawable.ic_master_card)
                } else if (list[position].brand.equals("Visa", ignoreCase = true)) {
                    paymentTypeImg.setImageResource(R.drawable.visa)
                }
                cardNumber.text = "xxxx - xxxx - xxxx - " + list[position].last_four
                btnDeleteCard.setOnClickListener {
                    try {
                        DeleteCardDailog(list[position].card_id)
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
            itemView.setOnClickListener {
                try {
                    putKey(requireActivity(), "cardid",list[position].card_id)

                    FragmentHome.txt_paymode_mode!!.text = "card"
                    cardSelector!!.visibility = View.VISIBLE
                    cashSelector!!.visibility=View.GONE
                    walletSelector!!.visibility=View.GONE
                    requireActivity().supportFragmentManager.popBackStack()
                    putKey(requireActivity(), "cashstatues", "card")
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            return itemView
        }
    }

    private fun DeleteCardDailog(card_id: String?) {
        val builder = AlertDialog.Builder(mycontext!!, R.style.NTDialogTheme)
        builder.setMessage(getString(R.string.are_you_sure))
                .setCancelable(false)
                .setPositiveButton(getString(R.string.yes)) { dialog, id -> deleteCard(card_id) }
                .setNegativeButton(getString(R.string.no)) { dialog, id -> dialog.dismiss() }
        val alert = builder.create()
        alert.show()
    }


    private fun deleteCard(
        card_id: String?
    ) {
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("card_id", card_id)
            `object`.put("_method", "DELETE")
        } catch (e: Exception) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.DELETE_CARD_FROM_ACCOUNT_API, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
            Method.POST, URLHelper.DELETE_CARD_FROM_ACCOUNT_API, `object`,
            Response.Listener { response ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                // utils.printAPI_Response(response.toString());
                if (response != null) {
                    if (response.optString("success") == "1") {
                        try {
                            cardList
                        } catch (e1: java.lang.Exception) {
                            e1.printStackTrace()
                        }
                    } else {
                        Utilities.commonAlert(context, response.optString("message"))
                    }
                }
            },
            Response.ErrorListener { error ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                try {
                    var json: String? = null
                    var Message: String
                    val response = error.networkResponse
                    if (response != null && response.data != null) {
                        try {
                            val errorObj = JSONObject(String(response.data))
                            println(
                                "PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString(
                                    "error"
                                )
                            )
                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
                                try {
                                    displayMessage(errorObj.optString("message"))
                                } catch (e: java.lang.Exception) {
                                    displayMessage(getString(R.string.something_went_wrong))
                                }
                            } else if (response.statusCode == 401) {
                                displayMessage(getString(R.string.something_went_wrong))
                                // displayMessage(errorObj.optString("message"));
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
                        } catch (e: java.lang.Exception) {
                            displayMessage(getString(R.string.something_went_wrong))
                        }
                    } else {
                       // displayMessage(getString(R.string.please_try_again))
                        cardList
                    }
                } catch (e: java.lang.Exception) {
                    e.printStackTrace()
                    Toast.makeText(
                        context,
                        requireContext().getString(R.string.something_went_wrong),
                        Toast.LENGTH_LONG
                    ).show()
                }
            }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                headers["X-localization"] = "en"
                headers["Content-Type"] = "application/json"
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "" + getKey(context!!, "token_type") + " " + getKey(
                    context!!, "access_token"
                )
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    fun displayMessage(msg: String?) {
        Toast.makeText(getActivity(), msg, Toast.LENGTH_SHORT).show()
    }
}