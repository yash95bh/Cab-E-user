package com.eviort.cabeuser.utils

import android.app.Activity
import com.eviort.cabeuser.R

enum class ExpirationDateDialogTheme(private var mItemTextColor: Int, private val mItemInverseTextColor: Int, private var mItemDisabledTextColor: Int) {
    LIGHT(R.color.bt_black_87, R.color.bt_white_87, R.color.bt_black_38), DARK(R.color.bt_white_87, R.color.bt_black_87, R.color.bt_white_38);

    var itemTextColor = 0
        private set
    var itemInvertedTextColor = 0
        private set
    var itemDisabledTextColor = 0
        private set
    var selectedItemBackground = 0
        private set

    companion object {
        fun detectTheme(activity: Activity): ExpirationDateDialogTheme {
            var theme: ExpirationDateDialogTheme
            theme = if (ViewUtils.isDarkBackground(activity)) {
                DARK
            } else {
                LIGHT
            }
            theme!!.mItemTextColor = activity.resources.getColor(theme.mItemTextColor)
            theme.itemInvertedTextColor = ColorUtils.getColor(activity,
                    "textColorPrimaryInverse", theme.mItemInverseTextColor)
            theme!!.mItemDisabledTextColor = activity.resources
                    .getColor(theme.mItemDisabledTextColor)
            theme.selectedItemBackground = ColorUtils.getColor(activity, "colorAccent",
                    R.color.bt_blue)
            return theme
        }
    }
}