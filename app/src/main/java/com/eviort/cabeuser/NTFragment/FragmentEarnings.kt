package com.eviort.cabeuser.NTFragment

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.*
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.JsonObjectRequest
import com.eviort.cabeuser.NTActivity.ActivityAddCard
import com.eviort.cabeuser.NTActivity.ActivityBegin
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTEditText
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.ConnectionHelper
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTHelper.SharedHelper.getKey
import com.eviort.cabeuser.NTHelper.SharedHelper.putKey
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTModel.CardDetails
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.NTUtilites.Utilities.showCustomAlert
import com.eviort.cabeuser.R
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.text.DecimalFormat
import java.util.*

class FragmentEarnings : Fragment(), View.OnClickListener {
    var activity: Activity? = null
    var mycontext: Context? = null
    var txt_see_all: LinearLayout? = null
    var cashout_details: ImageView? = null
    var driver_wallet_label: TextView? = null
    var last_date: NTTextView? = null

    var barEntries: ArrayList<*>? = null
    var today: NTBoldTextView? = null
    var historyListTodayAdapter: HistoryTodayListAdapter? = null
    var rcvtodayCompleted: RecyclerView? = null
    var isInternet: Boolean? = null
    var rootView: View? = null
    var backArrow: ImageView? = null

    var date: ArrayList<*>? = null
    var earnings: ArrayList<*>? = null
    var helper: ConnectionHelper? = null
    var ic_dropdown: ImageView? = null
    var TotalEarnings=""
    var tv_total_earnings: NTBoldTextView? = null
    var utilities = Utilities()
    var ll_earnings_detail: LinearLayout? = null
    var ll_cashout_detail: LinearLayout? = null
    var ll_earnings: LinearLayout? = null
    var lnrtimeperiod: LinearLayout? = null
    var error_title: NTTextView? = null
    var errorLayout: RelativeLayout? = null
    var payout_button: NTButton? = null
    private var spinnerSelected = "0"
    private var spinnerTouch = 0
    //recharge
    var money_et: NTEditText? = null
    var bt_money_one: NTButton? = null
    var bt_money_two: NTButton? = null
    var bt_money_three: NTButton? = null
    var cardArrayList: ArrayList<CardDetails>? = null
    private var loadingDialog: LoadingDialog? = null
    private val ADD_CARD_CODE = 435
    var card_Add_or_not: String? = null


    override fun onAttach(context: Context) {
        super.onAttach(context)
        this.mycontext = context
    }

    override fun onAttach(activity: Activity) {
        super.onAttach(activity)
        this.activity = activity
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        cardArrayList = ArrayList()
        rootView = inflater.inflate(R.layout.fragment_earnings, container, false)
        rootView?.setFocusableInTouchMode(true)
        rootView?.requestFocus()
        rootView?.setOnKeyListener(View.OnKeyListener { v, keyCode, event ->
            if (event.action == KeyEvent.ACTION_DOWN) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    return@OnKeyListener true
                }
            }
            false
        })
        FragmentHome.isRunning = false
        findViewByIdAndInitialize()
        setOnclicklisteners()

        gettodayCompletedList()


        return rootView
    }

    private fun setOnclicklisteners() {
        txt_see_all!!.setOnClickListener(this)
        backArrow!!.setOnClickListener(this)
        payout_button!!.setOnClickListener(this)
        bt_money_one!!.setOnClickListener(this)
        bt_money_two!!.setOnClickListener(this)
        bt_money_three!!.setOnClickListener(this)
    }


    fun findViewByIdAndInitialize() {
        helper = ConnectionHelper(requireActivity())
        backArrow = rootView!!.findViewById<View>(R.id.backArrow) as ImageView

        last_date = rootView!!.findViewById<View>(R.id.last_date) as NTTextView
        payout_button = rootView!!.findViewById<View>(R.id.payout_button) as NTButton

        rcvtodayCompleted = rootView!!.findViewById<View>(R.id.rcvtodayCompleted) as RecyclerView
        tv_total_earnings = rootView!!.findViewById<View>(R.id.tv_total_earnings) as NTBoldTextView
        error_title = rootView!!.findViewById<View>(R.id.error_title) as NTTextView

        ll_earnings = rootView!!.findViewById<View>(R.id.ll_earnings) as LinearLayout

        ll_earnings_detail = rootView!!.findViewById<View>(R.id.ll_earnings_detail) as LinearLayout
        ll_cashout_detail = rootView!!.findViewById<View>(R.id.ll_cashout_detail) as LinearLayout
        txt_see_all = rootView!!.findViewById<View>(R.id.txt_see_all) as LinearLayout
        isInternet = helper!!.isConnectingToInternet
        //reacharge
        money_et = rootView!!.findViewById<View>(R.id.money_et) as NTEditText
        bt_money_one = rootView!!.findViewById<View>(R.id.bt_money_one) as NTButton
        bt_money_two = rootView!!.findViewById<View>(R.id.bt_money_two) as NTButton
        bt_money_three = rootView!!.findViewById<View>(R.id.bt_money_three) as NTButton
    }

    fun displayMessage(toastString: String?) {
        Snackbar.make(requireView(), toastString!!, Snackbar.LENGTH_SHORT)
            .setAction("Action", null).show()
    }

    fun GoToBeginActivity() {
        putKey(activity!!, "loggedIn", getString(R.string.False))
        val mainIntent = Intent(activity, ActivityBegin::class.java)
        mainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
        startActivity(mainIntent)
        activity!!.finish()
    }

    override fun onDetach() {
        super.onDetach()
    }

    override fun onClick(v: View) {
        val id = v.id
        when (id) {
            R.id.txt_see_all -> {
                ll_earnings!!.visibility = View.GONE
                driver_wallet_label!!.visibility = View.GONE
                lnrtimeperiod!!.visibility = View.VISIBLE
                ll_earnings_detail!!.visibility = View.VISIBLE
                ic_dropdown!!.visibility = View.VISIBLE
                backArrow!!.visibility = View.VISIBLE
            }
            R.id.backArrow -> {
                hidekeyboard()
                requireActivity().onBackPressed()
            }
            R.id.bt_money_one -> {
                money_et!!.setText( bt_money_one!!.text.toString())
                putKey(requireActivity(), "AddMoney", bt_money_one!!.text.toString())
            }
            R.id.bt_money_two -> {
                money_et!!.setText(bt_money_two!!.text.toString())
                putKey(requireActivity(), "AddMoney", bt_money_two!!.text.toString())
            }
            R.id.bt_money_three -> {
                money_et!!.setText(bt_money_three!!.text.toString())
                putKey(requireActivity(), "AddMoney", bt_money_three!!.text.toString())
            }
            R.id.payout_button -> {
                if(money_et!!.text!!.length>0 && !money_et!!.text!!.equals("0")){
                    val old_balance= getKey(requireContext(), "wallet_balance")?.toDouble()
                    Log.e("wallet_",""+old_balance)
                    if (old_balance != null) {
                        if (old_balance < 0.0) {
                            val answer: Double = Math.abs(old_balance)
                            val decimal_format = DecimalFormat("####.00")
                            val money_ett= money_et!!.text?.toString()
                            val final = money_ett!!.toDouble() - answer
                            Log.e("wallet_decimal",""+final)
                            val total = decimal_format.format(final)
                            putKey(requireActivity(), "totalMoney", total.toString())
                        }else if(old_balance<0){
                            val answer: Double = Math.abs(old_balance)
                            val decimal_format = DecimalFormat("####.00")
                            val final = Integer.parseInt(money_et!!.text.toString()) - answer
                            Log.e("wallet_int",""+final)
                            val total = decimal_format.format(final)
                            putKey(requireActivity(), "totalMoney", total.toString())
                        }else if (old_balance>0.0){
                            val answer: Double = Math.abs(old_balance)
                            val decimal_format = DecimalFormat("####.00")
                            val money_ett= money_et!!.text?.toString()
                            val final = money_ett!!.toDouble() + answer
                            Log.e("wallet_decimal",""+final)
                            val total = decimal_format.format(final)
                            putKey(requireActivity(), "totalMoney", total.toString())
                        }else{
                            val answer: Double = Math.abs(old_balance)
                            val decimal_format = DecimalFormat("####.00")
                            val final = Integer.parseInt(money_et!!.text.toString()) + answer
                            Log.e("wallet_Int",""+final)
                            val total = decimal_format.format(final)
                            putKey(requireActivity(), "totalMoney", total.toString())
                        }
                    }

                    if (cardArrayList!!.size > 0) {
                        showChooser()
                    } else {
                        GoToAddCard()
                    }
                }
                else{
                    Toast.makeText(activity, requireActivity().getString(R.string.add_money_to), Toast.LENGTH_LONG).show()
                }
            }
        }
    }


    private fun gettodayCompletedList(){
        println("PassengerAPI Header: " + "X-Requested-With : XMLHttpRequest " + "Authorization : " + getKey(mycontext!!, "token_type") + " " + getKey(mycontext!!, "access_token"))
        Utilities.PrintAPI_URL(URLHelper.WALLET_HISTORY, "GET")
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.WALLET_HISTORY, null, Response.Listener { response ->
            Utilities.printAPI_Response(response.toString())
            if (response != null) {
                try{
                    val jsonArray = response.getJSONArray("data")
                    tv_total_earnings!!.text = getKey(activity!!, "currency") + " " + response.optString("wallet_balance")
                    cardList
                    historyListTodayAdapter = HistoryTodayListAdapter(getActivity(), jsonArray, last_date!!)
                    //  recyclerView.setHasFixedSize(true);
                    val mLayoutManager: RecyclerView.LayoutManager =
                        LinearLayoutManager(requireActivity().applicationContext)
                    rcvtodayCompleted!!.layoutManager = mLayoutManager
                    rcvtodayCompleted!!.itemAnimator = DefaultItemAnimator()
                    if (historyListTodayAdapter != null && historyListTodayAdapter!!.itemCount > 0) {
                        error_title!!.visibility = View.GONE
                        rcvtodayCompleted!!.adapter = historyListTodayAdapter
                    } else {
                        error_title!!.visibility = View.VISIBLE
                        rcvtodayCompleted!!.visibility = View.GONE
                    }
                }catch (e:Exception){
                    e.printStackTrace()
                }
            } else {
                error_title!!.visibility = View.VISIBLE
                rcvtodayCompleted!!.visibility = View.GONE
            }

        }, Response.ErrorListener { error ->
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
                    if (error is NoConnectionError) {
                        displayMessage(getString(R.string.oops_connect_your_internet))
                    } else if (error is NetworkError) {
                        displayMessage(getString(R.string.oops_connect_your_internet))
                    } else if (error is TimeoutError) {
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
    }


    inner class HistoryTodayListAdapter(
        private val activity: FragmentActivity?,
        var jsonArray: JSONArray,
        var lastdate:NTTextView
    ) : RecyclerView.Adapter<HistoryTodayListAdapter.MyViewHolder>() {
        override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): MyViewHolder {
            val itemView = LayoutInflater.from(viewGroup.context)
                .inflate(R.layout.layout_wallet_history_list, viewGroup, false)
            return MyViewHolder(itemView)
        }

        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            try {
//                if (jsonArray.optJSONObject(position) != null) {
//                    Picasso.with(activity).load(jsonArray.optJSONObject(position).optString("static_map")).placeholder(R.drawable.placeholder).error(R.drawable.placeholder).into(holder.tripImg);
//                }
                lastdate!!.text =utilities.parseDateMonth1(jsonArray.optJSONObject(0).optString("created"))

//                holder.date.text = jsonArray.optJSONObject(position).optString("created")
                holder.amount.text = "$ "+jsonArray.optJSONObject(position).optString("amount")
                holder.mode.text = jsonArray.optJSONObject(position).optString("mode")
                holder.date.text = utilities.parseDateMonth(jsonArray.optJSONObject(position).optString("created"))

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        override fun getItemCount(): Int {
            return jsonArray.length()
        }

        inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            var date: NTBoldTextView
            var amount: NTBoldTextView
            var mode: NTBoldTextView


            init {
                date = itemView.findViewById<View>(R.id.date) as NTBoldTextView
                amount = itemView.findViewById<View>(R.id.amount) as NTBoldTextView
                mode = itemView.findViewById<View>(R.id.mode) as NTBoldTextView

            }
        }
    }

    //add money
    private fun showChooser() {
        val cardsList = arrayOfNulls<String>(cardArrayList!!.size)
        for (i in cardArrayList!!.indices) {
            cardsList[i] = "XXXX-XXXX-XXXX-" + cardArrayList!!.get(i).last_four
        }
        val builderSingle = context?.let { AlertDialog.Builder(it, R.style.MyAlertDialogTheme) }
        builderSingle!!.setTitle(resources.getString(R.string.available_cards))
        builderSingle!!.setSingleChoiceItems(cardsList, 0, null)
        val arrayAdapter = context?.let {
            ArrayAdapter<String>(
                    it,
                    R.layout.custom_card_tv
            )
        }
        for (j in cardArrayList!!.indices) {
            var card = ""
            card = "XXXX-XXXX-XXXX-" + cardArrayList!!.get(j).last_four
            arrayAdapter!!.add(card)
        }
        builderSingle.setPositiveButton(
                "Ok"
        ) { dialog, which ->
            dialog.dismiss()
            val selectedPosition =
                    (dialog as AlertDialog).listView.checkedItemPosition
            Log.e("Items clicked===>", "" + selectedPosition)
            // cardInfo = cardArrayList!!.get(selectedPosition)
            addMoney(cardArrayList!!.get(selectedPosition).card_id.toString())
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

    private fun GoToAddCard() {
        val mainIntent = Intent(activity, ActivityAddCard::class.java)
        startActivityForResult(mainIntent, ADD_CARD_CODE)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == ADD_CARD_CODE) {
            if (resultCode == Activity.RESULT_OK) {
                val result = data!!.getBooleanExtra("isAdded", false)
                val card_id = data!!.getStringExtra("cardid")

                Log.e("amount",""+getKey(requireActivity(),"totalMoney"))
                tv_total_earnings!!.text =getKey(requireContext(), "currency") + " " +  getKey(requireActivity(), "totalMoney")
                addMoney(getKey(requireActivity(),"cardid")!!)
            }
        }
    }

    private fun addMoney(cardid: String) {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("amount", money_et!!.text)
            `object`.put("card_id", cardid)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.ADD_WALLET_MONEY, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.ADD_WALLET_MONEY, `object`, Response.Listener { response ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            money_et!!.setText("")
            putKey(requireActivity(), "AddMoney", "")
            passengerDetails
            if(response.optString("message").equals("Wallet amount not added!!")){
                showCustomAlert(requireActivity(), Utilities.ALERT_WARNING, "OOPS!!", response.optString("message"))
            }else{
                showCustomAlert(requireActivity(), Utilities.ALERT_SUCCESS, getResources().getString(R.string.congratulation).uppercase(), "Amount added to wallet")
            }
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
                headers["X-localization"] = SharedHelper.getKey(activity!!, "lang")!!
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "Bearer " + getKey(requireActivity(), "access_token")
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    val cardList: Unit
        get() {
            loadingDialog = LoadingDialog(requireActivity())
            if (loadingDialog != null) loadingDialog!!.showDialog()
            Utilities.PrintAPI_URL(URLHelper.CARD_PAYMENT_LIST, "GET")
            val jsonArrayRequest: JsonArrayRequest = object : JsonArrayRequest(URLHelper.CARD_PAYMENT_LIST, Response.Listener { response ->
                Utilities.printAPI_Response(" Response Size = " + response!!.length())
                Utilities.printAPI_Response(response.toString() + " Response Size = " + response.length())
                if (response != null && response.length() > 0) {
                    cardArrayList = ArrayList()
                    for (jsonObject in getArrayListFromJSONArray(response)) {
                        val gson = Gson()
                        val card = gson.fromJson(jsonObject.toString(), CardDetails::class.java)
                        card.selected = "false"
                        card.selected = "true"
                        cardArrayList!!.add(card)
                    }
                }else{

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
                                    // displayMessage(errorObj.optString("message"))
                                } catch (e: Exception) {
                                    //  displayMessage(getString(R.string.something_went_wrong))
                                }
                            } else if (response.statusCode == 401) {
//                            refreshAccessToken("PAYMENT_LIST");
                            } else if (response.statusCode == 422) {
                                json = NTApplication.trimMessage(String(response.data))
                                if (json !== "" && json != null) {
                                    // displayMessage(json)
                                } else {
                                    //   displayMessage(getString(R.string.please_try_again))
                                }
                            } else if (response.statusCode == 503) {
                                //  displayMessage(getString(R.string.server_down))
                            } else {
                                //   displayMessage(getString(R.string.please_try_again))
                            }
                        } catch (e: Exception) {
                            // displayMessage(getString(R.string.something_went_wrong))
                        }
                    } else {
                        if (error is NoConnectionError) {
                            // displayMessage(getString(R.string.oops_connect_your_internet))
                        } else if (error is NetworkError) {
                            //   displayMessage(getString(R.string.oops_connect_your_internet))
                        } else if (error is TimeoutError) {
                            // getCardList();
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
                    headers["X-localization"] = getKey(requireActivity(), "lang")!!
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(context!!, "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonArrayRequest)
        }
    //overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
    private val passengerDetails: Unit
        private get() {
            Utilities.PrintAPI_URL(URLHelper.GET_PROFILE_DETAILS, "GET")
            if (loadingDialog != null) loadingDialog!!.showDialog()
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.GET_PROFILE_DETAILS, null, Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                if (response != null) {
                    putKey(requireActivity(), "loggedIn", "true")
                    gettodayCompletedList()
                    //tv_total_earnings!!.text = response.optString("currency") + " " + response.optString("wallet_balance")+".00"
                    putKey(requireActivity(), "wallet_balance", response.optString("wallet_balance"))
                    putKey(requireActivity(), "user_name", response.optString("first_name"))
                    putKey(requireActivity(), "user_mail", response.optString("email"))
                    putKey(requireActivity(), "user_mobile", response.optString("mobile"))
                    putKey(requireActivity(), "user_gender", response.optString("gender"))
                    putKey(requireActivity(), "user_picture", response.optString("picture"))
                    putKey(requireActivity(), "currency", response.optString("currency"))
                    putKey(requireActivity(), "contact_number", response.optString("contact_number"))
                    //overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
                }
            }, Response.ErrorListener { error ->
                try {
                    if (error is TimeoutError) {
                        Toast.makeText(activity, requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
                    } else if (error is NoConnectionError) {
                        Toast.makeText(activity, requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
                    } else if (error is AuthFailureError) {
                        Toast.makeText(activity, requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
                    } else if (error is ServerError) {
                        Toast.makeText(activity, requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                    } else if (error is NetworkError) {
                        Toast.makeText(activity, requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
                    } else if (error is ParseError) {
                        Toast.makeText(activity, requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
                    } else {
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(activity, resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
                }
            }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    headers["X-localization"] = "en"
                    headers["Content-Type"] = "application/json"
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }


    fun hidekeyboard() {
        val view = requireActivity().currentFocus
        if (view != null) {
            val inputManager = requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            inputManager.hideSoftInputFromWindow(view.windowToken, InputMethodManager.HIDE_NOT_ALWAYS)
        }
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

}

