package com.eviort.cabeuser.utils

import android.app.Activity
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.util.TypedValue
import com.eviort.cabeuser.R

object ViewUtils {
    @JvmStatic
    fun dp2px(context: Context, dp: Float): Int {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp,
                context.resources.displayMetrics))
    }

    @JvmStatic
    fun isDarkBackground(activity: Activity): Boolean {
        var color = activity.resources.getColor(R.color.bt_white)
        try {
            val background = activity.window.decorView.rootView.background
            if (background is ColorDrawable) {
                color = background.color
            }
        } catch (ignored: Exception) {
        }
        val luminance = 0.2126 * Color.red(color) + 0.7152 * Color.green(color) +
                0.0722 * Color.blue(color)
        return luminance < 128
    }
}