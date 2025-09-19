package com.eviort.cabeuser.NTFragment

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.*
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.android.volley.*
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.JsonObjectRequest
import com.google.gson.Gson
import com.eviort.cabeuser.NTActivity.ActivityAddCard
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTEditText
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTHelper.SharedHelper.getKey
import com.eviort.cabeuser.NTHelper.SharedHelper.putKey
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTModel.CardDetails
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.NTUtilites.Utilities.showCustomAlert
import com.eviort.cabeuser.R
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.util.*

/**
 * A simple [Fragment] subclass.
 */
class FragmentWallet : Fragment(), View.OnClickListener {
    var backArrow: ImageView? = null
    var rootview: View? = null
    var money_et: NTEditText? = null
    var utils = Utilities()
    private val ADD_CARD_CODE = 435
    private var loadingDialog: LoadingDialog? = null
    var balance_amount: NTBoldTextView? = null
    var bt_money_one: NTButton? = null
    var bt_money_two: NTButton? = null
    var bt_money_three: NTButton? = null
    var add_fund_button: NTButton? = null
    var sug1:String ?=null
    var sug2:String ?=null
    var sug3:String ?=null

    var cardArrayList: ArrayList<CardDetails>? = null
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        requireActivity().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        // Inflate the layout for this fragment
        cardArrayList = ArrayList()
        rootview = inflater.inflate(R.layout.fragment_wallet, container, false)

        rootview!!.setFocusableInTouchMode(true)
        rootview!!.requestFocus()
        rootview!!.setOnKeyListener(View.OnKeyListener { v, keyCode, event ->
            if (event.action == KeyEvent.ACTION_DOWN) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    return@OnKeyListener true
                }
            }
            false
        })
        WalletSuggest
        cardList
        findViewById()
        setListeners()

        balance_amount!!.text = getKey(requireContext(), "currency") + " " + getKey(requireContext(), "wallet_balance")
       // money_et!!.setText(getKey(requireContext(), "currency") + " " + "0")
        backArrow!!.setOnClickListener {
            hidekeyboard()
            requireActivity().onBackPressed() }
        return rootview
    }

    private fun setListeners() {
        bt_money_one!!.setOnClickListener(this)
        bt_money_two!!.setOnClickListener(this)
        bt_money_three!!.setOnClickListener(this)
        add_fund_button!!.setOnClickListener(this)
    }

    private fun findViewById() {
        backArrow = rootview!!.findViewById<View>(R.id.frg_wallet_backArrow) as ImageView
        money_et = rootview!!.findViewById<View>(R.id.money_et) as NTEditText
        bt_money_one = rootview!!.findViewById<View>(R.id.bt_money_one) as NTButton
        bt_money_two = rootview!!.findViewById<View>(R.id.bt_money_two) as NTButton
        bt_money_three = rootview!!.findViewById<View>(R.id.bt_money_three) as NTButton
        balance_amount = rootview!!.findViewById<View>(R.id.balance_amount) as NTBoldTextView
        add_fund_button = rootview!!.findViewById<View>(R.id.add_fund_button) as NTButton
    }
    private val WalletSuggest: Unit
        private get() {
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URLHelper.GET_WALLET_SUGGEST, null, Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())

                        bt_money_one !!.text = response.optString("currency") + " " + response.optString("wallet_suggestion1")
                        bt_money_two !!.text = response.optString("currency") + " " + response.optString("wallet_suggestion2")
                        bt_money_three!!.text = response.optString("currency") + " " + response.optString("wallet_suggestion3")

                        sug1=  response.optString("wallet_suggestion1")
                        sug2=   response.optString("wallet_suggestion2")
                        sug3=   response.optString("wallet_suggestion3")
            }, Response.ErrorListener { error ->
                try {
                    Utilities.commonAlert(getActivity(), error.toString())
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
                    headers["Authorization"] = "Bearer " + getKey(requireActivity(), "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }
    override fun onClick(v: View) {
        val id = v.id
        when (id) {
            R.id.bt_money_one -> {
                money_et!!.setText(sug1)
                putKey(requireActivity(), "AddMoney", bt_money_one!!.text.toString())
            }
            R.id.bt_money_two -> {
                money_et!!.setText( sug2)
                putKey(requireActivity(), "AddMoney", bt_money_two!!.text.toString())
            }
            R.id.bt_money_three -> {
                money_et!!.setText( sug3)
                putKey(requireActivity(), "AddMoney", bt_money_three!!.text.toString())
            }
            R.id.add_fund_button -> {
if(money_et!!.text!!.length>0 && !money_et!!.text!!.equals("0")){
               // addMoney()

    //  payByPayPal(update_amount);
    if (cardArrayList!!.size > 0) {
        showChooser()
    } else {
        GoToAddCard()
    }
            }else{
    Toast.makeText(activity, requireActivity().getString(R.string.add_money_to), Toast.LENGTH_LONG).show()

}            }
        }
    }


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
                if (result) {
                    cardList
                }
            }
        }
    }
    private fun addMoney(cardid: String) {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {

            //  object.put("complaint_type", enquire_type);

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
                showCustomAlert(requireActivity(), Utilities.ALERT_SUCCESS, getResources().getString(R.string.congratulation).uppercase(), response.optString("message"))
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
                    balance_amount!!.text = response.optString("currency") + " " + response.optString("wallet_balance")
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
//                        Toast.makeText(activity, requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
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
                    headers["X-localization"] = SharedHelper.getKey(activity!!, "lang")!!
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