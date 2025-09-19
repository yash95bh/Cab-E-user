package com.eviort.cabeuser.NTAdapter

import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import android.view.ViewGroup
import android.view.LayoutInflater
import android.view.View
import com.eviort.cabeuser.R
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTUtilites.Utilities
import org.json.JSONArray

class FragmentOfferAdapter(private val activity: FragmentActivity, private val jsonArray: JSONArray) : RecyclerView.Adapter<FragmentOfferAdapter.MyViewHolder>() {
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
        if (discount_type.equals("percent")) {
            myViewHolder.btv_price.text = jsonArray.optJSONObject(i).optString("discount") + " %"
        } else {
            myViewHolder.btv_price.text = "$ " + jsonArray.optJSONObject(i).optString("discount")
        }
        myViewHolder.btv_usage_count.text = "Usage Count: " + jsonArray.optJSONObject(i).optString("use_count")
        myViewHolder.tv_startDate.text = "Start : " + jsonArray.optJSONObject(i).optString("starting_at")
        myViewHolder.tv_endDate.text = "Expiry : " + jsonArray.optJSONObject(i).optString("expiration")
        myViewHolder.tv_description.text = jsonArray.optJSONObject(i).optString("description")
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