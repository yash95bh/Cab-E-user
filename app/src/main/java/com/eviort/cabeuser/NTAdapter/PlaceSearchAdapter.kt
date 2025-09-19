package com.eviort.cabeuser.NTAdapter

import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.eviort.cabeuser.Helper.KURLHelper

import com.eviort.cabeuser.NTActivity.MainActivity
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.KSharedHelper
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.R
import com.eviort.cabeuser.NTUtilites.KUtilities

import org.json.JSONArray


class PlaceSearchAdapter(placeArray: JSONArray, desc: String?,
                         alertDialog: AlertDialog?, activity: Activity?,searchRecyclerView: RecyclerView?, statuss: String, addressID: String?, mplaceListener :PlacesClickListener) : RecyclerView.Adapter<PlaceSearchAdapter.MyViewHolder>() {
    var jsonArray: JSONArray? = placeArray
    var desc: String? = desc
    var activity = activity
    var statuss = statuss
    var addressID = addressID
    var listener = mplaceListener
    var alertDialog: AlertDialog? = alertDialog
    var searchRecyclerView: RecyclerView? = searchRecyclerView
    var loadingDialog: LoadingDialog? = LoadingDialog(activity!!)

    var SharedHelper: KSharedHelper = KSharedHelper()
    var URLHelper: KURLHelper = KURLHelper()
    var utils = KUtilities()

//    fun PlaceSearchAdapter(place_array: JSONArray?, search_places: String?, alertDialog: AlertDialog?) {
//        this.jsonArray = place_array
//        this.s_d_address = search_places
//      //  this.mListener = listener
//        this.alertDialog = alertDialog
//    }

//
//    interface SearchListener {
//        // create an interface
//        fun SearchClick(position: String?, Value: String?, lat: String?, Long: String?)
//    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val itemView = LayoutInflater.from(parent.context)
                .inflate(R.layout.taxi_search_list_item,
                        parent,
                        false)
        return MyViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        try {
            holder.taxi__search_listitem_textview_subtitle?.setText(jsonArray!!.optJSONObject(position).getJSONObject("structured_formatting").optString("secondary_text"))

            holder.taxi__search_listitem_textview_title?.setText(jsonArray!!.optJSONObject(position).getJSONObject("structured_formatting").optString("main_text"))


            holder.search_card_view?.setOnClickListener(View.OnClickListener {
                try {

                    if (listener != null)

                        listener.onBtnClick(jsonArray!!.optJSONObject(position).optString("place_id"), desc, jsonArray!!.optJSONObject(position).getJSONObject("structured_formatting").optString("main_text") + jsonArray!!.optJSONObject(position).getJSONObject("structured_formatting").optString("secondary_text"))
                    hidekeyboard()
                   // searchRecyclerView!!.visibility=View.GONE
                    alertDialog!!.dismiss()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            })


        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun getItemCount(): Int {
        return jsonArray!!.length()
    }


    class MyViewHolder(itemView: View?) : RecyclerView.ViewHolder(itemView!!) {

        var search_card_view = itemView?.findViewById(R.id.search_card_view) as? LinearLayout
        var taxi__search_listitem_textview_subtitle = itemView?.findViewById(R.id.taxi__search_listitem_textview_subtitle) as? NTTextView
        var taxi__search_listitem_textview_title = itemView?.findViewById(R.id.taxi__search_listitem_textview_title) as? NTTextView
    }


    interface PlacesClickListener {
        fun onBtnClick(PLACE_ID: String, desc: String?, address: String)
    }
    private fun callFrage(fragment: Fragment, aBackStackName: String) {
        try {
            (activity as MainActivity).loadFragment(fragment, aBackStackName)
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
    }

    fun hidekeyboard() {
        // Check if no view has focus:
        val view = activity!!.currentFocus
        if (view != null) {
            val inputManager = activity!!.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            inputManager.hideSoftInputFromWindow(view.windowToken, InputMethodManager.HIDE_NOT_ALWAYS)
        }
        /*  InputMethodManager in = (InputMethodManager)activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        in.hideSoftInputFromWindow(activity.getCurrentFocus().getApplicationWindowToken(), 0);*/
    }
}