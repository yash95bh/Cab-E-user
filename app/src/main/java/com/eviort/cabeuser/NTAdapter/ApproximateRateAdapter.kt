package com.eviort.cabeuser.NTAdapter

import android.content.Context
import android.util.DisplayMetrics
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTCircularImageView
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import org.json.JSONArray

class ApproximateRateAdapter(private val fragmentHome: FragmentActivity, private val jsonArray: JSONArray) : RecyclerView.Adapter<ApproximateRateAdapter.MyViewHolder>() {
    var utils = Utilities()
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): MyViewHolder {
        val itemView = LayoutInflater.from(viewGroup.context)
                .inflate(R.layout.layout_approximate_list, viewGroup, false)
        val displayMetrics = DisplayMetrics()
        val windowmanager = fragmentHome.applicationContext.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        windowmanager.defaultDisplay.getMetrics(displayMetrics)
        val deviceWidth = displayMetrics.widthPixels
        val item_width = deviceWidth - deviceWidth / 100 * 10
        itemView.layoutParams = RecyclerView.LayoutParams(item_width, RecyclerView.LayoutParams.WRAP_CONTENT)
        return MyViewHolder(itemView)
    }

    override fun onBindViewHolder(myViewHolder: MyViewHolder, i: Int) {
        Utilities.print("Title: ", "" + jsonArray.optJSONObject(i).optString("estimated_fare") + " image: " + jsonArray.optJSONObject(i).optString("service_image"))
        Glide.with(fragmentHome).load(jsonArray.optJSONObject(i).optString("service_image"))
                .apply(RequestOptions().placeholder(R.drawable.placeholder).dontAnimate().error(R.drawable.placeholder)).into(myViewHolder.img_serviceImage)
        myViewHolder.btv_serviceType.text = jsonArray.optJSONObject(i).optString("service_name")
        myViewHolder.tv_distance.text = jsonArray.optJSONObject(i).optString("distance") + "  " + jsonArray.optJSONObject(i).optString("distance_unit")
        myViewHolder.tv_time.text = jsonArray.optJSONObject(i).optString("time")
        myViewHolder.tv_taxPrice.text = jsonArray.optJSONObject(i).optString("tax_price")
        myViewHolder.tv_basePrice.text = jsonArray.optJSONObject(i).optString("base_price")
        myViewHolder.tv_estimatedFare.text = jsonArray.optJSONObject(i).optString("estimated_fare")
    }

    override fun getItemCount(): Int {
        return jsonArray.length()
    }

    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tv_estimatedFare: NTTextView
        var tv_distance: NTTextView
        var tv_time: NTTextView
        var tv_taxPrice: NTTextView
        var tv_basePrice: NTTextView
        var img_serviceImage: NTCircularImageView
        var btv_serviceType: NTBoldTextView

        init {
            img_serviceImage = itemView.findViewById<View>(R.id.img_serviceImage) as NTCircularImageView
            btv_serviceType = itemView.findViewById<View>(R.id.btv_serviceType) as NTBoldTextView
            tv_distance = itemView.findViewById<View>(R.id.tv_distance) as NTTextView
            tv_time = itemView.findViewById<View>(R.id.tv_time) as NTTextView
            tv_taxPrice = itemView.findViewById<View>(R.id.tv_taxPrice) as NTTextView
            tv_basePrice = itemView.findViewById<View>(R.id.tv_basePrice) as NTTextView
            tv_estimatedFare = itemView.findViewById<View>(R.id.tv_estimatedFare) as NTTextView
        }
    }
}