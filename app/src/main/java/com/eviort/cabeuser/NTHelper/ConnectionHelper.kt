package com.eviort.cabeuser.NTHelper

import android.content.Context
import android.net.ConnectivityManager
import android.telephony.TelephonyManager
import android.widget.Toast

class ConnectionHelper(
        //Toast.makeText(context, "Oops ! Connect your Internet", Toast.LENGTH_LONG).show();
        private val context: Context
) {
    //POOR // Bandwidth under 150 kbps.
    // MODERATE // Bandwidth between 150 and 550 kbps.
    // GOOD // Bandwidth over 2000 kbps.
    //EXCELLENT // Bandwidth over 2000 kbps.
    // UNKNOWN // connection quality cannot be found.
    val isConnectingToInternet: Boolean
        get() {
            val connectivity = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val networkInfo = connectivity.activeNetworkInfo
            return if (networkInfo != null && networkInfo.isConnectedOrConnecting) {
                true
            } else {
                //Toast.makeText(context, "Oops ! Connect your Internet", Toast.LENGTH_LONG).show();
                false
            }
        }// Bandwidth between 600-1400 kbps

    // Other list of various subtypes you can check for and their bandwidth limits
    // TelephonyManager.NETWORK_TYPE_1xRTT       ~ 50-100 kbps
    // TelephonyManager.NETWORK_TYPE_CDMA        ~ 14-64 kbps
    // TelephonyManager.NETWORK_TYPE_HSDPA       ~ 2-14 Mbps
    // TelephonyManager.NETWORK_TYPE_HSPA        ~ 700-1700 kbps
    // TelephonyManager.NETWORK_TYPE_HSUPA       ~ 1-23 Mbps
    // TelephonyManager.NETWORK_TYPE_UMTS        ~ 400-7000 kbps
    // TelephonyManager.NETWORK_TYPE_UNKNOWN     ~ Unknown
// Bandwidth between 400-1000 kbps// Bandwidth between 50-100 kbps// Bandwidth between 100 kbps and below// check NetworkInfo subtype
    // do something
    val isBandwidthgood: Unit
        get() {
            val connectivity = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val info = connectivity.activeNetworkInfo
            if (info!!.type == ConnectivityManager.TYPE_WIFI) {
                // do something
            } else if (info.type == ConnectivityManager.TYPE_MOBILE) {
                // check NetworkInfo subtype
                if (info.subtype == TelephonyManager.NETWORK_TYPE_GPRS) {
                    // Bandwidth between 100 kbps and below
                    Toast.makeText(context, "Bandwidth low", Toast.LENGTH_LONG).show()
                } else if (info.subtype == TelephonyManager.NETWORK_TYPE_EDGE) {
                    // Bandwidth between 50-100 kbps
                    Toast.makeText(context, "Bandwidth ok", Toast.LENGTH_LONG).show()
                } else if (info.subtype == TelephonyManager.NETWORK_TYPE_EVDO_0) {
                    Toast.makeText(context, "Bandwidth better", Toast.LENGTH_LONG).show()
                    // Bandwidth between 400-1000 kbps
                } else if (info.subtype == TelephonyManager.NETWORK_TYPE_EVDO_A) {
                    // Bandwidth between 600-1400 kbps
                    Toast.makeText(context, "Bandwidth good", Toast.LENGTH_LONG).show()
                }

                // Other list of various subtypes you can check for and their bandwidth limits
                // TelephonyManager.NETWORK_TYPE_1xRTT       ~ 50-100 kbps
                // TelephonyManager.NETWORK_TYPE_CDMA        ~ 14-64 kbps
                // TelephonyManager.NETWORK_TYPE_HSDPA       ~ 2-14 Mbps
                // TelephonyManager.NETWORK_TYPE_HSPA        ~ 700-1700 kbps
                // TelephonyManager.NETWORK_TYPE_HSUPA       ~ 1-23 Mbps
                // TelephonyManager.NETWORK_TYPE_UMTS        ~ 400-7000 kbps
                // TelephonyManager.NETWORK_TYPE_UNKNOWN     ~ Unknown
            }
        }
}