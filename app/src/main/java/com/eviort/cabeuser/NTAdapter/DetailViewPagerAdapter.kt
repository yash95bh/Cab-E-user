package com.eviort.cabeuser.NTAdapter

import android.app.Activity
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import androidx.viewpager2.widget.ViewPager2.*
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTFragment.FragmentHome.Companion.applied_promocode
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTModel.Datum
import com.eviort.cabeuser.R
import com.squareup.picasso.Picasso


class DetailViewPagerAdapter(
        private val serviceList: ArrayList<Datum>,
        private val activity: Activity,
        private val viewPager2: ViewPager2,
        private val ll_Service_detail:LinearLayout,
        private  val mClickListener :BtnClickListener,
        private val mClickCouponListner:BtnCouponClickListener,
        private val mClickAddPaymentListner:BtnAddPaymentClickListener
        ) : RecyclerView.Adapter<DetailViewPagerAdapter.DetailViewHolder>() {

    class DetailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val banner: ImageView = itemView.findViewById(R.id.img_service_detail_type)
        private val serviceName: NTBoldTextView = itemView.findViewById(R.id.service_detail_name)
        private val subtitle: NTTextView = itemView.findViewById(R.id.service_detail_description)
        private val total: NTBoldTextView = itemView.findViewById(R.id.tv_service_detail_total)

        private val fare_content: NTTextView = itemView.findViewById(R.id.fare_content)
         var close: ImageView = itemView.findViewById(R.id.btn_service_close)
        var next: ImageView = itemView.findViewById(R.id.img_next)
        var previous: ImageView = itemView.findViewById(R.id.img_previous)
        var ll_price_details = itemView.findViewById<android.view.View?>(R.id.ll_price_details) as LinearLayout?

        private val tv_seats = itemView.findViewById<android.view.View?>(R.id.tv_seats) as NTBoldTextView?
        private val  tv_minimun = ll_price_details!!.findViewById<android.view.View?>(R.id.tv_minimun) as NTBoldTextView?
        private val  tv_base = ll_price_details!!.findViewById<android.view.View?>(R.id.tv_base) as NTBoldTextView?
        private val  tv_per_mile = ll_price_details!!.findViewById<android.view.View?>(R.id.tv_per_mile) as NTBoldTextView?
        private val  distance_unit = ll_price_details!!.findViewById<android.view.View?>(R.id.distance_unit) as NTTextView?

        private val   tv_per_minute = ll_price_details!!.findViewById<android.view.View?>(R.id.tv_per_minute) as NTBoldTextView?
        var    txt_payment_label = itemView.findViewById<android.view.View?>(R.id.txt_payment_label) as NTBoldTextView?
        var  btn_price_close = itemView.findViewById<android.view.View?>(R.id.btn_price_close) as android.widget.ImageView?
        var  imgPaymentType = itemView.findViewById<android.view.View?>(R.id.imgPaymentType) as android.widget.ImageView?

        var  btn_service_detail_confirm = itemView.findViewById<android.view.View?>(R.id.btnRequestRideConfirmService) as NTButton?
        public  var  txt_apply_coupon = itemView.findViewById<android.view.View?>(R.id.txt_apply_coupon) as NTTextView?
        var  txt_change_coupon = itemView.findViewById<android.view.View?>(R.id.txt_change_coupon) as NTTextView?
        var btn_Payment= itemView.findViewById<android.view.View?>(R.id.btn_Payment) as NTTextView?
        var ll_payment_coupon=itemView.findViewById<android.view.View?>(R.id.ll_payment_coupon) as LinearLayout?
        var click_payment="0"
        fun bind(service: Datum) {

            Picasso.with(itemView.getContext())
                    .load(service.descriptionImage)
                    .into(banner)

            if(service.serviceId!!.toString()=="4"){
                /*val layoutParams = banner.layoutParams as LinearLayout.LayoutParams
                layoutParams.setMargins(0, 170, 0, 0)
                banner.layoutParams = layoutParams*/

                banner.setPadding(0,30,0,20)

                banner.scaleY= 1.3F

            }else if(service.serviceId!!.toString()=="5"){
              /*  val layoutParams = banner.layoutParams as LinearLayout.LayoutParams
                layoutParams.setMargins(0, 170, 0, 0)
                banner.layoutParams = layoutParams*/

                banner.setPadding(0,30,0,20)

                banner.scaleY= 1.3F

            }

            serviceName.text = service.serviceName
            subtitle.text = service.description
            fare_content.text = service.fareDescription
            tv_seats!!.text= service.seatsAvailable.toString()
            tv_minimun!!.text=service.currency +" "+service.minFare.toString()
            tv_base!!.text=service.currency +" "+service.fareBase.toString()
            tv_per_mile!!.text=service.currency +" "+service.distanceFare.toString()
            if (service.distanceUnit.toString()=="km"){
                distance_unit!!.text="Per "+"mile"
            }else{
                distance_unit!!.text="Per "+service.distanceUnit.toString()
            }
            tv_per_minute!!.text= service.currency +" "+ service.minFare.toString()
            total.text =service.currency +" "+ service.estimatedFare.toString()
            btn_Payment?.text = itemView.context.getString(R.string.invoice_cash)
            imgPaymentType?.setImageDrawable(
                    ContextCompat.getDrawable(
                            itemView.context, // Context
                            R.drawable.cash // Drawable
                    )
            )

                if (SharedHelper.getKey(itemView.getContext(), "corporate").equals("1")) {
                    ll_payment_coupon?.visibility=View.GONE
                }else{
                    ll_payment_coupon?.visibility=View.VISIBLE
                }
            if (SharedHelper.getKey(itemView.getContext(), "cashstatues").equals("")) {
                btn_Payment?.text = itemView.context.getString(R.string.invoice_cash)
                imgPaymentType?.setImageDrawable(
                    ContextCompat.getDrawable(
                        itemView.context, // Context
                        R.drawable.cash // Drawable
                    )
                )
            } else {
                if(SharedHelper.getKey(itemView.getContext(), "cashstatues").equals("cash")) {
                    btn_Payment?.text =itemView.context.getString(R.string.invoice_cash)
                    imgPaymentType?.setImageDrawable(
                        ContextCompat.getDrawable(
                            itemView.context, // Context
                            R.drawable.cash // Drawable
                        )
                    )
                }else if(SharedHelper.getKey(itemView.getContext(), "cashstatues").equals("card")){
                    btn_Payment?.text =
                        SharedHelper.getKey(itemView.getContext(), "cashstatues")
                    imgPaymentType?.setImageDrawable(
                        ContextCompat.getDrawable(
                            itemView.context, // Context
                            R.drawable.card // Drawable
                        )
                    )
                }else if(SharedHelper.getKey(itemView.getContext(), "cashstatues").equals("wallet")){
                    btn_Payment?.text =
                        SharedHelper.getKey(itemView.getContext(), "cashstatues")
                    imgPaymentType?.setImageDrawable(
                        ContextCompat.getDrawable(
                            itemView.context, // Context
                            R.drawable.wallet // Drawable
                        )
                    )
                }else{
                    btn_Payment?.text =
                        SharedHelper.getKey(itemView.getContext(), "cashstatues")
                    imgPaymentType?.setImageDrawable(
                        ContextCompat.getDrawable(
                            itemView.context, // Context
                            R.drawable.cash // Drawable
                        )
                    )
                }
            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DetailViewHolder {
        return DetailViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_detail_adapter, parent, false
            )
        )
    }

    override fun onBindViewHolder(holder: DetailViewHolder, position: Int) {
        Log.d("TAGD", "onBindViewHolder----------------: " + serviceList[position].Id)

        val serviceArgs: Datum = serviceList[position]
        holder.bind(serviceArgs)

        if (position == 0) {
            holder.previous.visibility = View.INVISIBLE;
        } else if (position == serviceList.size - 1) {
            holder.next.visibility = View.INVISIBLE;
        } else {
            holder.previous.visibility = View.VISIBLE;
            holder.next.visibility=View.VISIBLE;
        }

        if(applied_promocode!=null && (!applied_promocode!!.isEmpty())){
            Log.e("sttaus",""+applied_promocode)
            holder.txt_apply_coupon!!.text=applied_promocode
        }

        holder.close.setOnClickListener() {
          ll_Service_detail.visibility=View.GONE
        }
      holder.txt_payment_label!!.setOnClickListener(View.OnClickListener {
          holder.click_payment="1"
          Log.e("sttaus_pay",""+holder.click_payment)
          holder.ll_price_details!!.setVisibility(View.VISIBLE);
      })

        holder.btn_price_close!!.setOnClickListener(View.OnClickListener {
            holder.click_payment="0"
            Log.e("sttaus_pay",""+holder.click_payment)
            holder.ll_price_details!!.setVisibility(View.GONE);
        })
        holder.btn_service_detail_confirm!!.setOnClickListener(View.OnClickListener {
            if(holder.click_payment.equals("0")) {
                SharedHelper.putKey(activity, "service_type", "" + serviceList[position].serviceId)
                if (mClickListener != null) mClickListener.onBtnClick(position)
            }
        })
        holder.txt_apply_coupon!!.setOnClickListener(View.OnClickListener {
            if(holder.click_payment.equals("0")) {
                if (mClickCouponListner != null) mClickCouponListner.onBtnClick(position)
            }
        })
        holder.txt_change_coupon!!.setOnClickListener(View.OnClickListener {
            if (mClickCouponListner != null) mClickCouponListner.onBtnClick(position)
        })

        holder.next.setOnClickListener(View.OnClickListener {
         //   viewPager2.canScrollVertically(FOCUS_RIGHT)
            viewPager2.setCurrentItem(getItemofviewpager(+1), true);

        })
        holder.previous.setOnClickListener(View.OnClickListener {
          //  viewPager2.canScrollVertically(FOCUS_LEFT)
            viewPager2.setCurrentItem(getItemofviewpager(-1), true);
        })

        holder.btn_Payment!!.setOnClickListener(View.OnClickListener {
            if(holder.click_payment.equals("0")) {
                if (mClickAddPaymentListner != null) mClickAddPaymentListner.onBtnClick(position)
            }
        })

        viewPager2.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageScrollStateChanged(state: Int) {
                super.onPageScrollStateChanged(state)

                when (state) {
                    SCROLL_STATE_DRAGGING -> {
                     //  holder.close.drawable = null

                    }
                    SCROLL_STATE_IDLE -> {
                       // holder.close.drawable(R.drawable.ic_close)

                    }
                    SCROLL_STATE_SETTLING -> {
                       // holder.close.navigationIcon = null

                    }
                }
            }
        })
    }

    private fun getItemofviewpager(i: Int): Int {
        return viewPager2.getCurrentItem() + i
    }
    override fun getItemCount() = serviceList.size
    interface BtnClickListener {
        fun onBtnClick(position: Int)
    }

    interface BtnCouponClickListener {
        fun onBtnClick(position: Int)
    }

    interface BtnAddPaymentClickListener {
        fun onBtnClick(position: Int)
    }

}
