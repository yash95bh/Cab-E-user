package com.eviort.cabeuser.NTUtilites;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Geocoder;
import android.media.Ringtone;
import android.os.Build;
import android.provider.Settings;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;

import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.eviort.cabeuser.NTCustomView.NTBoldTextView;
import com.eviort.cabeuser.NTCustomView.NTTextView;
import com.eviort.cabeuser.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Utilities {


    public static boolean showLog = true;
    static boolean isDebugmode = true;
    public static AlertDialog alertmDialog;
    public static final int ENABLE_NETWORK = 1;
    public static final int ENABLE_LOCATION = 2;
    public static int LAYOUT_VALUE = 0;
    public static final int ALERT_SUCCESS = 0;
    public static final int ALERT_ERROR = 1;
    public static final int ALERT_WARNING = 2;
    public static boolean onMap = true;
    public static boolean clearSound;
    public static Ringtone r;
    public String OK;
    public String getCompleteAddressString(Context context, double LATITUDE, double LONGITUDE) {
        String strAdd = "";
        Geocoder geocoder = new Geocoder(context, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(LATITUDE, LONGITUDE, 1);
            if (addresses != null) {
                Log.e("Utilis", "My Current: " + addresses.toString());
                Address returnedAddress = addresses.get(0);
                StringBuilder strReturnedAddress = new StringBuilder("");
                if (returnedAddress.getMaxAddressLineIndex() > 0) {

                    for (int i = 0; i < returnedAddress.getMaxAddressLineIndex(); i++) {
                        strReturnedAddress.append(returnedAddress.getAddressLine(i)).append(", ");
                    }
                } else {
                    strReturnedAddress.append(returnedAddress.getAddressLine(0)).append("");
                }
                strAdd = strReturnedAddress.toString();
                Log.w("Utilis My Current", "" + strReturnedAddress.toString());
            } else {
                Log.w("Utilis My Current", "No Address returned!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.w("Utilis My Current", "Canont get Address!");
        }
        return strAdd;
    }


    public static void print(String tag, String message) {
        if (showLog) {
            Log.v(tag, message);
        }
    }



    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static void showCustomAlert(Context context, int msg_type, String title, final String desc) {
// public void showCustomAlert(Context context,String msg_type,String msg,String desc){

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
// Get the layout inflater
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        View layout = inflater.inflate(R.layout.layout_custom_alert, null);
        builder.setCancelable(false);
        builder.setView(layout);
        builder.create();

        final AlertDialog alertDialog = builder.create();
        ImageView imageView = (ImageView) layout.findViewById(R.id.alert_image);
        NTBoldTextView alert_title = (NTBoldTextView) layout.findViewById(R.id.alert_title);
        NTTextView alert_desc = (NTTextView) layout.findViewById(R.id.alert_desc);
        NTBoldTextView btnOk = (NTBoldTextView) layout.findViewById(R.id.btnOk);
        Drawable res = null;

        switch (msg_type) {
            case ALERT_ERROR:
                alert_title.setTextColor(context.getResources().getColor(R.color.red));

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    res = context.getDrawable(R.drawable.icon_error);
                }
                break;

            case ALERT_WARNING:
                alert_title.setTextColor(context.getResources().getColor(R.color.quantum_yellow));
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    res = context.getDrawable(R.drawable.icon_warning);
                }
                break;

            case ALERT_SUCCESS:
                alert_title.setTextColor(context.getResources().getColor(R.color.green));
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    res = context.getDrawable(R.drawable.icon_success);
                }
/*
                Glide.with(context)
                        .load(R.drawable.success_icon)
                        .into(imageView);*/
                break;
        }
        imageView.setImageDrawable(res);

       /* Glide.with(this)
                .load("IMAGE URL HERE")
                .into(imageView);
*/
        alert_title.setText(title);
        alert_desc.setText(desc);
        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                if (alertDialog != null && alertDialog.isShowing())
                    alertDialog.dismiss();
            }
        });


        alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        alertDialog.getWindow().getAttributes().windowAnimations = R.style.dialog_animation;
// alertDialog.getWindow().addFlags(WindowManager.LayoutParams.DIM_AMOUNT_CHANGED);
        alertDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        alertDialog.show();

    }

    public static void displayNetworkerror(final Context context, LinearLayout layout, int errorStatus) {

        Log.d("location error status", "" + errorStatus);

        GPSTracker appLocationService = new GPSTracker(context);
        LayoutInflater layoutInflater;
        View child = null;
        NTBoldTextView tvTitle;
        NTTextView tvDescription;
        NTTextView btnTxt, btnNetwork;

        layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        child = layoutInflater.inflate(R.layout.layout_error, layout, false);
        layout.addView(child);

        tvTitle = (NTBoldTextView) child.findViewById(R.id.error_title);
        tvDescription = (NTTextView) child.findViewById(R.id.error_description);
        btnTxt = (NTTextView) child.findViewById(R.id.tap_to_location_enable);
        btnNetwork = (NTTextView) child.findViewById(R.id.tap_to_network_enable);

        switch (errorStatus) {
            case ENABLE_NETWORK:
                child.findViewById(R.id.error_image).setBackgroundResource(R.drawable.no_internet);
                tvTitle.setText(context.getResources().getString(R.string.no_internet));
                tvDescription.setText(context.getResources().getString(R.string.no_internet_desc));
                btnTxt.setVisibility(View.GONE);
                btnNetwork.setVisibility(View.VISIBLE);

                btnNetwork.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent i = new Intent(Settings.ACTION_WIRELESS_SETTINGS);
                        context.startActivity(i);
                    }
                });

                break;

            case ENABLE_LOCATION:

                child.findViewById(R.id.error_image).setBackgroundResource(R.drawable.no_internet);

                tvTitle.setText(context.getResources().getString(R.string.no_loc_service));
                tvDescription.setText(context.getResources().getString(R.string.no_loc_service_desc));
                btnTxt.setVisibility(View.VISIBLE);
                btnNetwork.setVisibility(View.GONE);

                btnTxt.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                        context.startActivity(intent);
                    }
                });
                break;
        }
    }

    public static void PrintAPI_URL(String url, String params) {

        if (isDebugmode) {
            Log.v("PassengerAPI", "URL: " + url + " Params: " + params);
        }
    }

    public static void printAPI_Response(String response) {

        if (isDebugmode) {
            Log.v("PassengerAPI", "Response: " + response);
        }
    }


    public static void dispalyDialog(final Context context, String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(message)
                .setTitle(title)
                .setCancelable(false)
                .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.dismiss();
                    }
                });
        AlertDialog alert = builder.create();
        alert.show();
    }

  /*  public boolean checktimings(String time) {

        String pattern = "HH:mm";
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);

        try {
            String currentTime = new SimpleDateFormat("HH:mm").format(Calendar.getInstance().getTime());
            Date date1 = sdf.parse(time);
            Date date2 = sdf.parse(currentTime);

            if (date1.after(date2)) {
                return true;
            } else {
                return false;
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
    }*/

    public String getMonth(String date) throws ParseException {
        Date d = new SimpleDateFormat("dd-MM-yyyy", Locale.ENGLISH).parse(date);
        Calendar cal = Calendar.getInstance();
        cal.setTime(d);
        String monthName = new SimpleDateFormat("MMM").format(cal.getTime());
        return monthName;
    }

    public void hideKeypad(Context context, View view) {
        // Check if no view has focus:
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) context.getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }



    public String parseDateToddMMyyyy(String time) {
        String inputPattern = "yyyy-MM-ddTHH:mm:ss";
        String outputPattern = "dd-MM-yyyy hh:mm a";
        SimpleDateFormat inputFormat = new SimpleDateFormat(inputPattern);
        SimpleDateFormat outputFormat = new SimpleDateFormat(outputPattern);

        Date date = null;
        String str = null;

        try {
            date = inputFormat.parse(time);
            str = outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return str;
    }

    public String getYear(){
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());

        int currentYear = calendar.get(Calendar.YEAR);
        int currentMonth = calendar.get(Calendar.MONTH) + 1;
        int currentDay = calendar.get(Calendar.DAY_OF_MONTH);

        return String.valueOf(currentYear);
    }
    public String parseDateToddMMYYY(String time) {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());

        int currentYear = calendar.get(Calendar.YEAR);
        int currentMonth = calendar.get(Calendar.MONTH) + 1;
        int currentDay = calendar.get(Calendar.DAY_OF_MONTH);



        String inputPattern = "dd MMM yyyy";
        String outputPattern = "dd-MM-yyyy";
        SimpleDateFormat inputFormat = new SimpleDateFormat(inputPattern);
        SimpleDateFormat outputFormat = new SimpleDateFormat(outputPattern);

        Date date = null;
        String str = null;

        try {
            date = inputFormat.parse(time +" "+currentYear);
            str = outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return str;
    }

    public boolean checktimings(String time) {

        String pattern = "dd MMM yyyy hh:mm";
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);

        try {

            Calendar mcurrentTime = Calendar.getInstance();
            String currentTime = new SimpleDateFormat("dd MMM yyyy HH:mm").format(mcurrentTime.getTime());
            Date date1 = sdf.parse(time);
            Date date2 = sdf.parse(currentTime);
            print("yesssssss"," "+date2);
            // Toast.makeText(this, ""+time, LENGTH_SHORT).show();

            //  assert date1 != null;
            if (date1.after(date2)) {
                return true;
            } else {
                return false;
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
    }
    public static Bitmap getBitmapFromVectorDrawable(Context context, int drawableId) {
        Drawable drawable = ContextCompat.getDrawable(context, drawableId);
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
            drawable = (DrawableCompat.wrap(drawable)).mutate();
        }

        Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(),
                drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);

        return bitmap;
    }

    public String parseDateToddMMyyyyT(String time) {
        String inputPattern = "yyyy-MM-dd'T'hh:mm:ss.SSSSSS'Z'";
        String outputPattern = "dd-MM-yyyy hh:mm a";
        SimpleDateFormat inputFormat = new SimpleDateFormat(inputPattern);
        SimpleDateFormat outputFormat = new SimpleDateFormat(outputPattern);

        Date date = null;
        String str = null;

        try {
            date = inputFormat.parse(time);
            str = outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return str;
    }
    public String parseDateMonth(String time) {
        String inputPattern = "yyyy-MM-dd";
        String outputPattern = "MMM dd";
        SimpleDateFormat inputFormat = new SimpleDateFormat(inputPattern);
        SimpleDateFormat outputFormat = new SimpleDateFormat(outputPattern);


        Date date = null;
        String str = null;

        try {
            date = inputFormat.parse(time);
            str = outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return str;
    }
    public String parseDateMonth1(String time) {
        String inputPattern = "yyyy-MM-dd";
        String outputPattern = "MMM dd yyyy";
        SimpleDateFormat inputFormat = new SimpleDateFormat(inputPattern);
        SimpleDateFormat outputFormat = new SimpleDateFormat(outputPattern);


        Date date = null;
        String str = null;

        try {
            date = inputFormat.parse(time);
            str = outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return str;
    }

    public void showAlert(Context context, String message) {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            builder.setMessage(message)
                    .setTitle(context.getString(R.string.app_name))
                    .setCancelable(true)
                    .setIcon(R.mipmap.ic_launcher)
                    .setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int id) {
                            dialog.dismiss();

                        }
                    });
            AlertDialog alert = builder.create();
            alert.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static boolean isAfterToday(int year, int month, int day) {
        Calendar today = Calendar.getInstance();
        Calendar myDate = Calendar.getInstance();

        myDate.set(year, month, day);

        if (myDate.before(today)) {
            return false;
        }
        return true;
    }

    public static boolean isValidEmail(String email) {
        String EMAIL_PATTERN = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    public static void setLocale(Context context, String language) {

        Locale locale = new Locale(language);
        Resources res = context.getResources();

        Configuration config = new Configuration(res.getConfiguration());

        Locale.setDefault(locale);
        config.locale = locale;
        //        context.getResources().updateConfiguration(config, null);
        context.getResources().updateConfiguration(config, context.getResources().getDisplayMetrics());

//        if (Build.VERSION.SDK_INT >= 17) {
//            config.setLocale(locale);
//            context = context.createConfigurationContext(config);
//        } else {
//            config.locale = locale;
//            res.updateConfiguration(config, res.getDisplayMetrics());
//        }

    }

    public void NTToast(Context context, String msg, int duration) {

        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View layout = null;

        //Getting the View object as defined in the customtoast.xml file
        layout = layoutInflater.inflate(R.layout.layout_custom_toast, null);
        NTTextView txtToast = (NTTextView) layout.findViewById(R.id.txt_toast);
        txtToast.setText(msg);
        //Creating the Toast object
        Toast toast = new Toast(context);
        toast.setDuration(duration);
        toast.setView(layout);//setting the view of custom toast layout
        toast.show();
    }

    public static void commonAlert(final Context mContext, String string) {
        if (alertmDialog != null) {
            alertmDialog.dismiss();
        }

        final AlertDialog.Builder alertDialog = new AlertDialog.Builder(mContext, R.style.AlertDialogCustom);
        // Setting Dialog Title
        alertDialog.setTitle("" + mContext.getResources().getString(R.string.message).toUpperCase());
        // Setting Dialog did not cancel while click back button
        alertDialog.setCancelable(true);
        // Setting Dialog Message
        alertDialog.setMessage("" + string);
        // On pressing Settings button
        alertDialog.setPositiveButton("" + mContext.getResources().getString(R.string.OK), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(final DialogInterface dialog, final int which) {
                alertmDialog.dismiss();
            }
        });

        alertmDialog = alertDialog.show();
    }
    public static void Congrats(final Context mContext, String string) {
        if (alertmDialog != null) {
            alertmDialog.dismiss();
        }

        final AlertDialog.Builder alertDialog = new AlertDialog.Builder(mContext, R.style.AlertDialogCustom);
        // Setting Dialog Title
        alertDialog.setTitle("" + mContext.getResources().getString(R.string.congratulation).toUpperCase());
        // Setting Dialog did not cancel while click back button
        alertDialog.setCancelable(true);
        // Setting Dialog Message
        alertDialog.setMessage("" + string);
        // On pressing Settings button
        alertDialog.setPositiveButton("" + mContext.getResources().getString(R.string.OK), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(final DialogInterface dialog, final int which) {
                alertmDialog.dismiss();
            }
        });

        alertmDialog = alertDialog.show();
    }

    public static float convertDpToPixel(float dp, Context context){
        return dp * ((float) context.getResources().getDisplayMetrics().densityDpi / DisplayMetrics.DENSITY_DEFAULT);
    }
    public static void displayNetworkerrorFragment(final Context context , int errorStatus){


        AlertDialog.Builder builder = new AlertDialog.Builder(context);
// Get the layout inflater
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        View layout = inflater.inflate(R.layout.layout_custom_alert, null);
        builder.setCancelable(false);
        builder.setView(layout);
        builder.create();

        final AlertDialog alertDialog = builder.create();
        NTBoldTextView alert_title = (NTBoldTextView) layout.findViewById(R.id.alert_title);
        NTTextView alert_desc = (NTTextView) layout.findViewById(R.id.alert_desc);
        NTBoldTextView btnOk = (NTBoldTextView) layout.findViewById(R.id.btnOk);
        Drawable res = null;

        switch (errorStatus)
        {
            case ENABLE_NETWORK :
                // child.findViewById(R.id.error_image).setBackgroundResource(R.drawable.no_internet);
                alert_title.setText(context.getResources().getString(R.string.no_internet));
                alert_desc.setText(context.getResources().getString(R.string.no_internet_desc));


                btnOk.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent i = new Intent(Settings.ACTION_WIRELESS_SETTINGS);
                        context.startActivity(i);
                        if (alertDialog != null && alertDialog.isShowing())
                            alertDialog.dismiss();
                    }
                });

                break;

            case ENABLE_LOCATION :



                alert_title.setText(context.getResources().getString(R.string.no_loc_service));
                alert_desc.setText(context.getResources().getString(R.string.no_loc_service_desc));

                btnOk.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                        context.startActivity(intent);
                        if (alertDialog != null && alertDialog.isShowing())
                            alertDialog.dismiss();
                    }
                });
                break;
        }




        alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        alertDialog.getWindow().getAttributes().windowAnimations = R.style.dialog_animation;
// alertDialog.getWindow().addFlags(WindowManager.LayoutParams.DIM_AMOUNT_CHANGED);
        alertDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        alertDialog.show();

    }
}
