package com.eviort.cabeuser.NTAdapter

import android.content.Context
import android.view.*
import android.view.GestureDetector.SimpleOnGestureListener
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTModel.NavigationDataModel
import com.eviort.cabeuser.R
import java.util.*

class NavigationAdapter(var context: Context, arrayList: ArrayList<NavigationDataModel>) : RecyclerView.Adapter<NavigationAdapter.ViewHolder>() {
    var arrayList = ArrayList<NavigationDataModel>()
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.custom_tv, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.navIcon.setImageResource(arrayList[position].icon)
        holder.rootView.setBackgroundColor(arrayList[position].color)
        holder.navTitle.text = arrayList[position].title
    }

    override fun getItemCount(): Int {
        return arrayList.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var navIcon: ImageView
        var navTitle: NTTextView
        var rootView: LinearLayout

        init {
            rootView = itemView.findViewById(R.id.rootView)
            navIcon = itemView.findViewById(R.id.navIcon)
            navTitle = itemView.findViewById(R.id.navTitle)
        }
    }

    val mGestureDetector = GestureDetector(context, object : SimpleOnGestureListener() {
        override fun onSingleTapUp(e: MotionEvent): Boolean {
            return true
        }
    })

    init {
        this.arrayList = arrayList
    }
}