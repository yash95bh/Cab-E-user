package com.eviort.cabeuser.NTUtilites

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.location.Address
import android.location.Geocoder
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import com.eviort.cabeuser.R
import android.view.inputmethod.InputMethodManager
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AlertDialog.Builder

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*
import java.util.regex.Matcher
import java.util.regex.Pattern


class KUtilities {
    var showLog = true
    internal var isDebugmode = true
    var alertmDialog: AlertDialog? = null
    val ENABLE_NETWORK = 1
    val ENABLE_LOCATION = 2
    var LAYOUT_VALUE = 0
    val ALERT_SUCCESS = 0
    val ALERT_ERROR = 1
    val ALERT_WARNING = 2


    fun getCompleteAddressString(
        context: Context?,
        LATITUDE: Double,
        LONGITUDE: Double
    ): String {
        var strAdd = ""
        val geocoder = Geocoder(context!!, Locale.getDefault())
        try {
            val addresses: List<Address>? =
                geocoder.getFromLocation(LATITUDE, LONGITUDE, 1)
            if (addresses != null) {
                Log.e("Utilis", "My Current: $addresses")
                val returnedAddress = addresses[0]
                val strReturnedAddress = StringBuilder("")
                if (returnedAddress.maxAddressLineIndex > 0) {
                    for (i in 0 until returnedAddress.maxAddressLineIndex) {
                        strReturnedAddress.append(returnedAddress.getAddressLine(i)).append(", ")
                    }
                } else {
                    strReturnedAddress.append(returnedAddress.getAddressLine(0)).append("")
                }
                strAdd = strReturnedAddress.toString()
                Log.w("Utilis My Current", "" + strReturnedAddress.toString())
            } else {
                Log.w("Utilis My Current", "No Address returned!")
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Log.w("Utilis My Current", "Canont get Address!")
        }
        return strAdd
    }


    fun print(tag: String?, message: String?) {
        if (showLog) {
            Log.v(tag, message.toString())
        }
    }



    fun showCustomAlert(
        context: Context,
        msg_type: Int,
        title: String?,
        desc: String?
    ) {
// public void showCustomAlert(Context context,String msg_type,String msg,String desc){


//        val builder = Builder(context)
//// Get the layout inflater
//
//
//        val inflater =
//            context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
//        val layout: View = inflater.inflate(R.layout.layout_custom_alert, null)
//        builder.setCancelable(false)
//        builder.setView(layout)
//        builder.create()
//        val alertDialog = builder.create()
//
//        val alert_title = layout.findViewById<View>(
//            R.id.alert_title
//        ) as NTBoldTextView
//        val alert_desc = layout.findViewById<View>(
//            R.id.alert_desc
//        ) as NTTextView
//        val btnOk = layout.findViewById<View>(
//            R.id.btnOk
//        ) as NTBoldTextView
//        var res: Drawable? = null
//        when (msg_type) {
//            ALERT_ERROR -> {
//                alert_title.setTextColor(
//                    context.resources.getColor(
//                        R.color.red
//                    )
//                )
//
//            }
//            ALERT_WARNING -> {
//                alert_title.setTextColor(context.resources.getColor(R.color.quantum_yellow))
//
//            }
//            ALERT_SUCCESS -> {
//                alert_title.setTextColor(context.resources.getColor(R.color.green))
//
///*
//                Glide.with(context)
//                        .load(R.drawable.success_icon)
//                        .into(imageView);*/
//            }
//        }
//
//
//        /* Glide.with(this)
//                .load("IMAGE URL HERE")
//                .into(imageView);
//*/
//
//        alert_title.text = title
//        alert_desc.text = desc
//        btnOk.setOnClickListener { if (alertDialog != null && alertDialog.isShowing) alertDialog.dismiss() }
//        alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        alertDialog.window!!.attributes.windowAnimations = R.style.dialog_animation
//// alertDialog.getWindow().addFlags(WindowManager.LayoutParams.DIM_AMOUNT_CHANGED);
//        alertDialog.window!!.setBackgroundDrawableResource(color.transparent)
//        alertDialog.show()
        // alertDialog.getWindow()?.setLayout(800, 900);

        val builder = Builder(context!!)
        builder.setMessage(desc)
            .setTitle(title)
            .setCancelable(false)
            .setPositiveButton("ok") { dialog, id -> dialog.dismiss() }
        val alert = builder.create()
        alert.show()

    }


    fun PrintAPI_URL(url: String, params: String) {
        if (isDebugmode) {
            Log.v("PassengerAPI", "URL: $url Params: $params")
        }
    }

    fun printAPI_Response(response: String) {
        if (isDebugmode) {
            Log.v("PassengerAPI", "Response: $response")
        }
    }


    fun dispalyDialog(
        context: Context?,
        title: String?,
        message: String?
    ) {
        val builder = Builder(context!!)
        builder.setMessage(message)
            .setTitle(title)
            .setCancelable(false)
            .setPositiveButton("ok") { dialog, id -> dialog.dismiss() }
        val alert = builder.create()
        alert.show()
    }

    fun checktimings(time: String?): Boolean {
        val pattern = "HH:mm"
        val sdf = SimpleDateFormat(pattern)
        try {
            val currentTime: String =
                SimpleDateFormat("HH:mm").format(Calendar.getInstance().time)
            val date1: Date = sdf.parse(time)
            val date2: Date? = sdf.parse(currentTime)
            return if (date1.after(date2)) {
                true
            } else {
                false
            }
        } catch (e: ParseException) {
            e.printStackTrace()
        }
        return false
    }

    @Throws(ParseException::class)
    fun getMonth(date: String?): String {
        val d: Date? = SimpleDateFormat("dd-MM-yyyy", Locale.ENGLISH).parse(date)
        val cal: Calendar = Calendar.getInstance()
        cal.time = d
        return SimpleDateFormat("MMM").format(cal.time)
    }

    fun hideKeypad(context: Context, view: View?) {
        // Check if no view has focus:

        if (view != null) {
            val imm =
                context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    fun showAlert(context: Context, message: String?) {
        try {
            val builder =
                Builder(context)
            val inflater =
                context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
            builder.setMessage(message)
                .setTitle(context.getString(R.string.app_name))
                .setCancelable(true)
                .setIcon(R.mipmap.ic_launcher)
                .setPositiveButton(
                    "OK"
                ) { dialog, id -> dialog.dismiss() }
            val alert = builder.create()
            alert.show()
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
    }

    fun isAfterToday(year: Int, month: Int, day: Int): Boolean {
        val today: Calendar = Calendar.getInstance()
        val myDate: Calendar = Calendar.getInstance()
        myDate.set(year, month, day)
        return if (myDate.before(today)) {
            false
        } else true
    }

    fun isValidEmail(email: String?): Boolean {
        val EMAIL_PATTERN = ("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$")
        val pattern: Pattern = Pattern.compile(EMAIL_PATTERN)
        val matcher: Matcher = pattern.matcher(email)
        return matcher.matches()
    }

    fun setLocale(context: Context, language: String?) {
        val locale = Locale(language)
        val res: Resources = context.resources
        val config = Configuration(res.configuration)
        Locale.setDefault(locale)
        config.locale = locale
//        context.getResources().updateConfiguration(config, null);
        context.resources.updateConfiguration(config, context.resources.displayMetrics)

//        if (Build.VERSION.SDK_INT >= 17) {
//            config.setLocale(locale);
//            context = context.createConfigurationContext(config);
//        } else {
//            config.locale = locale;
//            res.updateConfiguration(config, res.getDisplayMetrics());
//        }


    }

//    public void NTToast(Context context ,String msg,int duration){
//
//        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//        View layout = null ;
//
//        //Getting the View object as defined in the customtoast.xml file
//        layout = layoutInflater.inflate(R.layout.layout_custom_toast,null);
//        NTTextView txtToast = (NTTextView) layout.findViewById(R.id.txt_toast);
//        txtToast.setText(msg);
//        //Creating the Toast object
//        Toast toast = new Toast(context);
//        toast.setDuration(duration);
//        toast.setView(layout);//setting the view of custom toast layout
//        toast.show();
//    }
//
//    public static void commonAlert(final Context mContext, String string) {
//        if (alertmDialog != null) {
//            alertmDialog.dismiss();
//        }
//
//        final AlertDialog.Builder alertDialog = new AlertDialog.Builder(mContext, R.style.AlertDialogCustom);
//        // Setting Dialog Title
//        alertDialog.setTitle("" + mContext.getResources().getString(R.string.message).toUpperCase());
//        // Setting Dialog did not cancel while click back button
//        alertDialog.setCancelable(true);
//        // Setting Dialog Message
//        alertDialog.setMessage("" + string);
//        // On pressing Settings button
//        alertDialog.setPositiveButton("" + mContext.getResources().getString(R.string.OK), new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(final DialogInterface dialog, final int which) {
//                alertmDialog.dismiss();
//            }
//        });
//
//        alertmDialog = alertDialog.show();
//    }


//    public void NTToast(Context context ,String msg,int duration){
//
//        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//        View layout = null ;
//
//        //Getting the View object as defined in the customtoast.xml file
//        layout = layoutInflater.inflate(R.layout.layout_custom_toast,null);
//        NTTextView txtToast = (NTTextView) layout.findViewById(R.id.txt_toast);
//        txtToast.setText(msg);
//        //Creating the Toast object
//        Toast toast = new Toast(context);
//        toast.setDuration(duration);
//        toast.setView(layout);//setting the view of custom toast layout
//        toast.show();
//    }
//
//    public static void commonAlert(final Context mContext, String string) {
//        if (alertmDialog != null) {
//            alertmDialog.dismiss();
//        }
//
//        final AlertDialog.Builder alertDialog = new AlertDialog.Builder(mContext, R.style.AlertDialogCustom);
//        // Setting Dialog Title
//        alertDialog.setTitle("" + mContext.getResources().getString(R.string.message).toUpperCase());
//        // Setting Dialog did not cancel while click back button
//        alertDialog.setCancelable(true);
//        // Setting Dialog Message
//        alertDialog.setMessage("" + string);
//        // On pressing Settings button
//        alertDialog.setPositiveButton("" + mContext.getResources().getString(R.string.OK), new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(final DialogInterface dialog, final int which) {
//                alertmDialog.dismiss();
//            }
//        });
//
//        alertmDialog = alertDialog.show();
//    }


}
