package com.eviort.cabeuser.NTFragment

import android.accounts.NetworkErrorException
import android.os.Bundle
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.*
import com.android.volley.toolbox.JsonObjectRequest
import com.google.gson.JsonObject
import com.koushikdutta.async.future.FutureCallback
import com.koushikdutta.ion.Ion
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper.getKey
import com.eviort.cabeuser.NTHelper.URLHelper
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
class FragmentOffers : Fragment() {
    var offerRecycleView: RecyclerView? = null
    var rootview: View? = null
    var offerAdapter: FragmentOfferAdapter? = null
    var backarrow: ImageView? = null
    //var offersListener: offersListener? = null
    var ll_errorLayout: LinearLayout? = null
    var loadingDialog: LoadingDialog? = null
    var utils = Utilities()
    var promcode: String? = null
    override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
    ): View? {
        rootview = inflater.inflate(R.layout.fragment_offers, container, false)
        rootview?.setFocusableInTouchMode(true)
        rootview?.requestFocus()
        rootview?.setOnKeyListener(View.OnKeyListener { v, keyCode, event ->
            if (event.action == KeyEvent.ACTION_DOWN) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    return@OnKeyListener true
                }
            }
            false
        })
        declarationId(rootview)
        promoCode
        backarrow!!.setOnClickListener { requireActivity().onBackPressed() }
        return rootview
    }

    //                    offerAdapter = new FragmentOfferAdpter(getActivity(),jsonArray);
//                    offerRecycleView.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
//                    offerRecycleView.setAdapter(offerAdaapter);
    private val promoCode: Unit
        private get() {
            loadingDialog = LoadingDialog(requireActivity())
            if (loadingDialog != null) loadingDialog!!.showDialog()
            Utilities.PrintAPI_URL(URLHelper.PROMOCODE_LIST, "GET")
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URLHelper.PROMOCODE_LIST, null, Response.Listener { response ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Utilities.printAPI_Response(response.toString())
                try {
                    if (response != null) {
                        val jsonArray = response.getJSONArray("promocode")
                        offerAdapter = FragmentOfferAdapter(requireActivity(), jsonArray)
                        offerRecycleView!!.layoutManager = LinearLayoutManager(activity, LinearLayoutManager.VERTICAL, false)
                        offerRecycleView!!.adapter = offerAdapter
                        if (offerAdapter != null && offerAdapter!!.itemCount > 0) {
                            ll_errorLayout!!.visibility = View.GONE
                            offerRecycleView!!.adapter = offerAdapter
                        } else {
                            offerRecycleView!!.visibility = View.GONE
                            ll_errorLayout!!.visibility = View.VISIBLE
                        }
                    } else {
                        offerRecycleView!!.visibility = View.GONE
                        ll_errorLayout!!.visibility = View.VISIBLE
                    }


//                    offerAdapter = new FragmentOfferAdpter(getActivity(),jsonArray);
//                    offerRecycleView.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
//                    offerRecycleView.setAdapter(offerAdaapter);
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            }, Response.ErrorListener { error ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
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
                    headers["X-localization"] = "en"
                    headers["Content-Type"] = "application/json"
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }

    private fun sendToServer() {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val json = JsonObject()
        json.addProperty("promocode", "" + promcode)
        Utilities.PrintAPI_URL(URLHelper.APPLY_PROMOCODE, json.toString())
        Ion.with(this)
                .load(URLHelper.APPLY_PROMOCODE)
                .addHeader("X-localization", getKey(requireContext(), "lang"))
                .addHeader("X-Requested-With", "XMLHttpRequest")
                .addHeader("Authorization", getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token"))
                .setJsonObjectBody(json)
                .asString()
                .withResponse()
                .setCallback(FutureCallback { e, response ->
                    try {
                        if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                        // response contains both the headers and the string result
                        if (e != null) {
                            if (e is NetworkErrorException) {
                                displayMessage(getString(R.string.oops_connect_your_internet))
                            }
                            if (e is TimeoutException) {
                                sendToServer()
                            }
                            return@FutureCallback
                        }
                        if (response.headers.code() == 200) {
                            Utilities.print("AddCouponRes", "" + response.result)
                            try {
                                val jsonObject = JSONObject(response.result)
                                if (jsonObject.optString("code") == "promocode_applied") {
                                    utils.showAlert(activity, getString(R.string.coupon_added))
                                    promoCode
                                } else if (jsonObject.optString("code") == "promocode_expired") {
                                    utils.showAlert(activity, getString(R.string.expired_coupon))
                                } else if (jsonObject.optString("code") == "promocode_already_in_use") {
                                    utils.showAlert(activity, getString(R.string.already_in_use_coupon))
                                } else {
                                    utils.showAlert(activity, getString(R.string.not_vaild_coupon))
                                }
                            } catch (e1: JSONException) {
                                e1.printStackTrace()
                            }
                        } else {
                            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                            Utilities.print("AddCouponErr", "" + response.result)
                            if (response.headers.code() == 401) {
//                                    refreshAccessToken("SEND_TO_SERVER");
                            } else Toast.makeText(activity, getString(R.string.not_vaild_coupon), Toast.LENGTH_SHORT).show()
                        }
                    } catch (e1: Exception) {
                        e1.printStackTrace()
                    }
                })
    }

    private fun declarationId(rootview: View?) {
        ll_errorLayout = rootview!!.findViewById<View>(R.id.ll_errorLayout) as LinearLayout
        offerRecycleView = rootview.findViewById<View>(R.id.frg_offers_recycleView) as RecyclerView
        backarrow = rootview.findViewById<View>(R.id.frg_offer_backArrow) as ImageView
    }

  /*  interface offersListener {
        constructor(promoCode: String?)
    }*/

    inner class FragmentOfferAdapter(private val activity: FragmentActivity, private val jsonArray: JSONArray) : RecyclerView.Adapter<FragmentOfferAdapter.MyViewHolder>() {
        var utils = Utilities()
        override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): MyViewHolder {
            val itemView = LayoutInflater.from(viewGroup.context)
                    .inflate(R.layout.layout_offer_list, viewGroup, false)
            return MyViewHolder(itemView)
        }

        override fun onBindViewHolder(myViewHolder: MyViewHolder, i: Int) {
            Utilities.print("Title: ", " Promo Code :" + jsonArray.optJSONObject(i).optString("promo_code")
                    + " Discount: " + jsonArray.optJSONObject(i).optString("discount")
                    + " Discount Type: " + jsonArray.optJSONObject(i).optString("discount_type")
                    + " Usage : " + jsonArray.optJSONObject(i).optString("use_count")
                    + " Starting at :" + jsonArray.optJSONObject(i).optString("starting_at")
                    + " End at :" + jsonArray.optJSONObject(i).optString("expiration")
                    + " Description :" + jsonArray.optJSONObject(i).optString("description"))
            myViewHolder.btv_promoTitle.text = jsonArray.optJSONObject(i).optString("promo_code")
            val discount_type = jsonArray.optJSONObject(i).optString("discount_type")
            promcode = jsonArray.optJSONObject(i).optString("promo_code")
            println("Prococde " + jsonArray.optJSONObject(i).optString("promo_code"))
            if (discount_type.equals("percent")) {
                myViewHolder.btv_price.text = jsonArray.optJSONObject(i).optString("discount") + " %"
            } else {
                myViewHolder.btv_price.text = "$ " + jsonArray.optJSONObject(i).optString("discount")
            }
            myViewHolder.btv_usage_count.text = "Usage Count: " + jsonArray.optJSONObject(i).optString("use_count")
            myViewHolder.tv_startDate.text = "Start : " + jsonArray.optJSONObject(i).optString("starting_at")
            myViewHolder.tv_endDate.text = "Expiry : " + jsonArray.optJSONObject(i).optString("expiration")
            myViewHolder.tv_description.text = jsonArray.optJSONObject(i).optString("description")

            /*    myViewHolder.btv_promoTitle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ClipboardManager manager = (ClipboardManager) activity.getSystemService(CLIPBOARD_SERVICE);
                    ClipData clipData = ClipData.newPlainText("text", myViewHolder.btv_promoTitle.getText());
                    if (manager != null) {
                        manager.setPrimaryClip(clipData);
                    }
                }
            });*/
        }

        override fun getItemCount(): Int {
            return jsonArray.length()
        }

        inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            var btv_promoTitle: NTBoldTextView
            var btv_price: NTBoldTextView
            var btv_usage_count: NTBoldTextView
            var tv_startDate: NTTextView
            var tv_endDate: NTTextView
            var tv_description: NTTextView
            var btn_apply_promo: NTButton

            init {
                btn_apply_promo = itemView.findViewById<View>(R.id.btn_apply_promo) as NTButton
                btv_promoTitle = itemView.findViewById<View>(R.id.btv_promoTitle) as NTBoldTextView
                btv_price = itemView.findViewById<View>(R.id.btv_price) as NTBoldTextView
                btv_usage_count = itemView.findViewById<View>(R.id.btv_usage_count) as NTBoldTextView
                tv_startDate = itemView.findViewById<View>(R.id.tv_startDate) as NTTextView
                tv_endDate = itemView.findViewById<View>(R.id.tv_endDate) as NTTextView
                tv_description = itemView.findViewById<View>(R.id.tv_description) as NTTextView
            }
        }
    }

    fun displayMessage(msg: String?) {
        Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
    }
}