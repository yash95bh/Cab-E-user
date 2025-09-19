package com.eviort.cabeuser.NTAdapter

import android.annotation.SuppressLint
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTModel.Datum
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import java.util.*

class ServiceListAdapter     // this.jsonArray = jsonArray ;
// this.ll_SourceDestLayout=ll_SourceDestLayout;
(
        private val activity: FragmentActivity, var serviceItem: ArrayList<Datum>, // private final JSONArray jsonArray;
        private val ll_service_detail: LinearLayout, private val rv_ServiceTypes: RecyclerView, private val imgMenu: ImageView
) : RecyclerView.Adapter<ServiceListAdapter.MyViewHolder>() {
    var service_detail_name: NTBoldTextView? = null
    var service_detail_description: NTTextView? = null
    var img_service_detail_type: ImageView? = null
    var tv_service_detail_total: NTBoldTextView? = null
    var txt_payment_label: NTTextView? = null
    var ll_price_details: LinearLayout? = null
    var btn_price_close: ImageView? = null
    var tv_seats: NTBoldTextView? = null
    var tv_minimun: NTBoldTextView? = null
    var tv_base: NTBoldTextView? = null
    var tv_per_mile: NTBoldTextView? = null
    var tv_per_minute: NTBoldTextView? = null
    var utils = Utilities()
    private var index = 0
    private var mItemClickListener: ItemClickListener? = null
    fun addItemClickListener(listener: ItemClickListener?) {
        mItemClickListener = listener
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): MyViewHolder {
        val itemView = LayoutInflater.from(viewGroup.context)
                .inflate(R.layout.service_type_list_item, viewGroup, false)
        return MyViewHolder(itemView)
    }

    override fun onBindViewHolder(myViewHolder: MyViewHolder, @SuppressLint("RecyclerView") i: Int) {

   //     SharedHelper.putKey(activity, "view_pager", "" + serviceItem[0].Id)

        myViewHolder.tv_serviceItem.text = serviceItem[i].serviceName
        myViewHolder.capacity.text = serviceItem[i].seatsAvailable.toString()
        myViewHolder.estimateprice.text = serviceItem[i].currency + " " + serviceItem[i].estimatedFare
        Log.d("TAG", "0-----------------------: "+serviceItem[2].Id)

        myViewHolder.serviceTiming.text = serviceItem[i].estimatedTime + " " +activity.resources.getString(R.string.dropoff)
        // SharedHelper.putKey(context, "service_type", "" + jsonArray.optJSONObject(position).optString("id"));
        // SharedHelper.putKey(activity, "service_type", "" + jsonArray.optJSONObject(i).optString("id"));
        //  SharedHelper.putKey(activity, "service_type", "" + jsonArray.optJSONObject(i).optString("id"));
        Glide.with(activity).load(serviceItem[i].serviceImage).apply(RequestOptions().placeholder(R.drawable.place_holder).dontAnimate().error(R.drawable.sedan)).into(myViewHolder.img_serviceItem)
        SharedHelper.putKey(activity, "service_type", "" + serviceItem[0].serviceId)
        SharedHelper.putKey(activity, "service_type_onclick", "" + serviceItem[0].serviceId)
        if (SharedHelper.getKey(activity, "service_type")!!.isEmpty() || SharedHelper.getKey(activity, "service_type_onclick")!!.isEmpty()) {
            SharedHelper.putKey(activity, "service_type", "" + serviceItem[0].serviceId)
            SharedHelper.putKey(activity, "service_type_onclick", "" + serviceItem[0].serviceId)
        }
        myViewHolder.itemView.setOnClickListener {
            SharedHelper.putKey(activity, "view_pager", "" + serviceItem[i].Id)

            SharedHelper.putKey(activity, "service_type_onclick", "" + serviceItem[i].serviceId)
            SharedHelper.putKey(activity, "service_type_onclick", "" + serviceItem[i].serviceId)
            SharedHelper.putKey(activity, "view_pager", "" + serviceItem[i].Id)
            Log.d("TAG", "onBindViewHolder----------------: "+ serviceItem[i].Id)
            if (mItemClickListener != null) {
                mItemClickListener!!.onItemClick(serviceItem.get(i))
//                  Toast.makeText(activity,"Clicked truee---->",Toast.LENGTH_SHORT).show();
                notifyDataSetChanged()
            }

            //    Log.d("service_type","" + jsonArray.optJSONObject(i).optString("id"));
            index = i

          /*  ll_service_detail.visibility = View.VISIBLE
            service_detail_name = ll_service_detail.findViewById<View>(R.id.service_detail_name) as NTBoldTextView
            service_detail_description = ll_service_detail.findViewById<View>(R.id.service_detail_description) as NTTextView
            img_service_detail_type = ll_service_detail.findViewById<View>(R.id.img_service_detail_type) as ImageView
            tv_service_detail_total = ll_service_detail.findViewById<View>(R.id.tv_service_detail_total) as NTBoldTextView
            txt_payment_label = ll_service_detail.findViewById<View>(R.id.txt_paymode_mode) as NTTextView*/

            /*   service_detail_name.setText(jsonArray.optJSONObject(i).optString("service_name"));
                service_detail_description.setText(jsonArray.optJSONObject(i).optString("description"));
                Glide.with(activity).load(jsonArray.optJSONObject(i).optString("description_image")).apply(new RequestOptions().placeholder(R.drawable.placeholder).dontAnimate().error(R.drawable.ic_sedan)).into(img_service_detail_type);
                tv_service_detail_total.setText(jsonArray.optJSONObject(i).optString("currency") + " " +jsonArray.optJSONObject(i).optString("estimated_fare"));
                tv_seats.setText(jsonArray.optJSONObject(i).optString("seats_available"));
                tv_minimun.setText(jsonArray.optJSONObject(i).optString("currency")+ " "+jsonArray.optJSONObject(i).optString("min_fare"));
                tv_base.setText(jsonArray.optJSONObject(i).optString("currency")+ " "+jsonArray.optJSONObject(i).optString("fare_base"));
                tv_per_mile.setText(jsonArray.optJSONObject(i).optString("currency")+ " "+jsonArray.optJSONObject(i).optString("distance_fare"));
                tv_per_minute.setText(jsonArray.optJSONObject(i).optString("currency")+ " "+jsonArray.optJSONObject(i).optString("base_dist"));*/

            // ll_SourceDestLayout.setVisibility(View.GONE);

        }
        if (i == index) {
            myViewHolder.itemView.setBackgroundColor(activity.resources.getColor(R.color.colorGreyMoreLighter))
        } else {
            myViewHolder.itemView.setBackgroundColor(activity.resources.getColor(android.R.color.white))
        }
    }

    override fun getItemCount(): Int {
        return serviceItem.size
        // return 4;
    }

    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tv_serviceItem: NTBoldTextView
        var img_serviceItem: ImageView
        var serviceTitle: NTTextView? = null
        var serviceTiming: NTTextView
        var capacity: NTTextView
        var serviceImg: ImageView? = null
        var estimateprice: NTBoldTextView
        var linearLayoutOfList: RelativeLayout
        var ll_service_bg: LinearLayout
        var service_fare_info: ImageView

        init {
            tv_serviceItem = itemView.findViewById<View>(R.id.tv_serviceItem) as NTBoldTextView
            img_serviceItem = itemView.findViewById<View>(R.id.img_serviceItem) as ImageView
            linearLayoutOfList = itemView.findViewById<View>(R.id.LinearLayoutOfList) as RelativeLayout
            ll_service_bg = itemView.findViewById<View>(R.id.ll_service_bg) as LinearLayout
            service_fare_info = itemView.findViewById<View>(R.id.service_fare_info) as ImageView

            serviceTiming = itemView.findViewById<View>(R.id.service_timing) as NTTextView
            estimateprice = itemView.findViewById<View>(R.id.estimateprice) as NTBoldTextView
            capacity = itemView.findViewById<View>(R.id.capacity) as NTTextView
        }
    }

    //Define your Interface method here
    interface ItemClickListener {
        fun onItemClick(data: Datum?)
    }
}