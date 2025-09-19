package com.eviort.cabeuser.NTHelper;

import android.content.Context
import android.content.SharedPreferences
import android.content.SharedPreferences.Editor

class KSharedHelper {

    var sharedPreferences: SharedPreferences? = null
    var editor: Editor? = null

    fun putKey(context: Context, Key: String?, Value: String?) {
        sharedPreferences = context.getSharedPreferences("Cache", Context.MODE_PRIVATE)
        editor = sharedPreferences?.edit()
        editor?.putString(Key, Value)
        editor?.commit()
    }

    fun getKey(contextGetKey: Context, Key: String?): String? {
        sharedPreferences = contextGetKey.getSharedPreferences("Cache", Context.MODE_PRIVATE)
        return sharedPreferences?.getString(Key, "")
    }

    fun clearSharedPreferences(context: Context) {
        sharedPreferences = context.getSharedPreferences("Cache", Context.MODE_PRIVATE)
        sharedPreferences?.edit()?.clear()?.commit()
    }


}
