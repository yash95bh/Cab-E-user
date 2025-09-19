package com.eviort.cabeuser.NTFragment

import android.content.Context
import android.os.Bundle
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.*
import android.widget.AdapterView.OnItemSelectedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.AuthFailureError
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTEditText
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

class FragmentSupport : Fragment(), OnItemSelectedListener, View.OnClickListener {
    var spinnerEnquiryType: Spinner? = null
    var enquiryLabel: NTTextView? = null
    var imgBack: ImageView? = null
    var enquire_desc: NTEditText? = null
    var btn_sendEnquiry: NTButton? = null
    var btnEnquiry_img: NTButton? = null
    var utils = Utilities()
    private var loadingDialog: LoadingDialog? = null
    var str_enquiry_type: Array<String?> = emptyArray()
    var enquire_type = 0
    var rootview: View? = null
    var recyclerView: RecyclerView? = null
    var ticketAdapter: TicketAdapter? = null
    override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        rootview = inflater.inflate(R.layout.fragment_support, container, false)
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
        enquiryLabel = rootview?.findViewById<View>(R.id.enquiryLabel) as NTTextView
        recyclerView = rootview?.findViewById<View>(R.id.recyclerView) as RecyclerView
        enquire_desc = rootview?.findViewById<View>(R.id.enquire_desc) as NTEditText
        spinnerEnquiryType = rootview?.findViewById<View>(R.id.spinnerEnquiryType) as Spinner
        imgBack = rootview?.findViewById<View>(R.id.backArrow) as ImageView
        btn_sendEnquiry = rootview?.findViewById<View>(R.id.btn_sendEnquiry) as NTButton
        btnEnquiry_img = rootview?.findViewById<View>(R.id.btnEnquiry_img) as NTButton
        spinnerEnquiryType!!.onItemSelectedListener = this
        str_enquiry_type = arrayOf(requireActivity().resources.getString(R.string.please_select), requireActivity().resources.getString(R.string.driver_behaviour), requireActivity().resources.getString(R.string.driving_skills), requireActivity().resources.getString(R.string.lost_property), requireActivity().resources.getString(R.string.trip_charges))
        //Creating the ArrayAdapter instance having the country list
        val aa: ArrayAdapter<*> = ArrayAdapter<Any?>(requireActivity(), android.R.layout.simple_spinner_item, str_enquiry_type)
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        //Setting the ArrayAdapter data on the Spinner
        spinnerEnquiryType!!.adapter = aa
        imgBack!!.setOnClickListener(this)
        btn_sendEnquiry!!.setOnClickListener(this)
        btnEnquiry_img!!.setOnClickListener(this)
        enquiryList
        return rootview
    }

    override fun onClick(view: View) {
        val id = view.id
        when (id) {
            R.id.backArrow -> {
                hidekeyboard()
                requireActivity().onBackPressed()
            }
            R.id.btn_sendEnquiry -> if(enquire_desc!!.text!!.length>0){sendEnquiry()}else{
                Toast.makeText(activity, resources.getString(R.string.enquiry_field), Toast.LENGTH_LONG).show()
            }
            R.id.btnEnquiry_img -> {
            }
        }
    }

    override fun onItemSelected(parent: AdapterView<*>?, view: View, position: Int, id: Long) {
        enquire_type = position
        if (position == 1) {
            enquiryLabel!!.text = getString(R.string.driver_behaviourLbl)
        } else if (position == 2) {
            enquiryLabel!!.text = getString(R.string.driving_skillLbl)
        } else if (position == 3) {
            enquiryLabel!!.text = getString(R.string.lost_propertyLbl)
        } else if (position == 4) {
            enquiryLabel!!.text = getString(R.string.trip_chargeLbl)
        }
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {}
    private fun sendEnquiry() {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {

            //  object.put("complaint_type", enquire_type);
            `object`.put("enquiry", enquire_desc!!.text.toString())
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.SUPPORT, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.SUPPORT, `object`, Response.Listener { response ->
            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
            enquire_desc!!.setText("")
            Utilities.commonAlert(activity, response.optString("message"))
            enquiryList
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
                headers["X-localization"] = getKey(requireActivity(), "lang")!!
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "Bearer " + getKey(requireActivity(), "access_token")
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    //  recyclerView.setHasFixedSize(true);
    private val enquiryList: Unit
        private get() {
            loadingDialog = LoadingDialog(requireActivity())
            if (loadingDialog != null) loadingDialog!!.showDialog()
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URLHelper.SUPPORT_LIST, null, Response.Listener { response ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                if (response != null) {
                    ticketAdapter = TicketAdapter(activity, response.optJSONArray("message"))
                    //  recyclerView.setHasFixedSize(true);
                    val mLayoutManager: RecyclerView.LayoutManager = LinearLayoutManager(requireActivity().applicationContext)
                    recyclerView!!.layoutManager = mLayoutManager
                    recyclerView!!.itemAnimator = DefaultItemAnimator()
                    if (ticketAdapter != null && ticketAdapter!!.itemCount > 0) {
                        recyclerView!!.adapter = ticketAdapter
                    } else {
                    }
                } else {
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
                    headers["X-localization"] = getKey(requireActivity(), "lang")!!
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "Bearer " + getKey(requireActivity(), "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }

    inner class TicketAdapter(private val activity: FragmentActivity?, var jsonArray: JSONArray) : RecyclerView.Adapter<TicketAdapter.MyViewHolder>() {
        override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): MyViewHolder {
            val itemView = LayoutInflater.from(viewGroup.context)
                    .inflate(R.layout.layout_ticket_status, viewGroup, false)
            return MyViewHolder(itemView)
        }

        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            try {
                if (jsonArray.optJSONObject(position).optString("status") != null &&
                        !jsonArray.optJSONObject(position).optString("status").equals("", ignoreCase = true)) {
                    val status = jsonArray.optJSONObject(position).optString("status")
                    when (status) {
                        "0" -> {
                            holder.ticket_status.text = getString(R.string.ticket_open)
                            holder.ticket_status.setTextColor(resources.getColor(R.color.red))
                            if (!jsonArray.optJSONObject(position).optString("created_at", "").isEmpty()) {
                                val form = jsonArray.optJSONObject(position).optString("created_at")
                                try {
                                    holder.ticketDate.text = utils.parseDateToddMMyyyyT(form)
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }
                        }
                        "1" -> {
                            holder.ticket_status.text = getString(R.string.ticket_inprogress)
                            holder.ticket_status.setTextColor(resources.getColor(R.color.quantum_orange))
                            if (!jsonArray.optJSONObject(position).optString("created_at", "").isEmpty()) {
                                val form = jsonArray.optJSONObject(position).optString("created_at")
                                try {
                                    holder.ticketDate.text = utils.parseDateToddMMyyyyT(form)
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }
                        }
                        "2" -> {
                            holder.ticket_status.text = getString(R.string.ticket_closed)
                            holder.ticket_status.setTextColor(resources.getColor(R.color.green))
                            if (!jsonArray.optJSONObject(position).optString("created_at", "").isEmpty()) {
                                val form = jsonArray.optJSONObject(position).optString("created_at")
                                try {
                                    holder.ticketDate.text = utils.parseDateToddMMyyyyT(form)
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }
                        }
                    }
                }
                holder.ticket_id.text = jsonArray.optJSONObject(position).optString("ticket_id")
                // holder.enquiry_des.setText(jsonArray.optJSONObject(position).optString("enquiry"));
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        override fun getItemCount(): Int {
            return jsonArray.length()
        }

        inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            var ticket_status: NTBoldTextView
            var ticketDate: NTBoldTextView
            var ticket_id: NTBoldTextView
            var enquiry_des: NTTextView

            init {
                ticketDate = itemView.findViewById<View>(R.id.ticketDate) as NTBoldTextView
                ticket_id = itemView.findViewById<View>(R.id.ticket_id) as NTBoldTextView
                enquiry_des = itemView.findViewById<View>(R.id.enquiry_des) as NTTextView
                ticket_status = itemView.findViewById<View>(R.id.ticket_status) as NTBoldTextView
                itemView.setOnClickListener { }
            }
        }
    }

    fun hidekeyboard() {
        val view = requireActivity().currentFocus
        if (view != null) {
            val inputManager = requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            inputManager.hideSoftInputFromWindow(view.windowToken, InputMethodManager.HIDE_NOT_ALWAYS)
        }
    }
}