package com.eviort.cabeuser.NTActivity

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.provider.Settings
import android.text.Spannable
import android.text.SpannableString
import android.text.TextPaint
import android.text.method.HideReturnsTransformationMethod
import android.text.method.LinkMovementMethod
import android.text.method.PasswordTransformationMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.util.Log
import android.view.View
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.android.volley.*
import com.android.volley.toolbox.JsonObjectRequest
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.Task
import com.google.firebase.iid.FirebaseInstanceId
import com.google.firebase.iid.InstanceIdResult
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTCircularImageView
import com.eviort.cabeuser.NTCustomView.NTEditText
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.ConnectionHelper
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTHelper.SharedHelper.getKey
import com.eviort.cabeuser.NTHelper.SharedHelper.putKey
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import com.hbb20.CountryCodePicker
import org.json.JSONException
import org.json.JSONObject
import java.util.regex.Pattern


class ActivitySignUp : AppCompatActivity() {
    var context: Context = this@ActivitySignUp
    var TAG = "ActivitySignUp"
    var signup_username: NTEditText? = null
    var signup_password: NTEditText? = null
    var signup_confirm_password: NTEditText? = null
    var signup_mail: NTEditText? = null
    var signup_phone: NTEditText? = null
    var signup_firstname: NTEditText? = null
    var signup_lastname: NTEditText? = null
    var signup_refer_code: NTEditText? = null
    var dial_code: CountryCodePicker? = null
    var i_agree: NTTextView? = null
    var tv_signUp: NTButton? = null
    var btn_terms: NTButton? = null
    var show_hide_signin_passowrd: ImageView? = null
    var show_hide_confirm_passowrd: ImageView? = null
    var loadingDialog: LoadingDialog? = null
    var imgBack: ImageView? = null
    var utils = Utilities()
    var device_token: String? = null
    var device_UDID: String? = null
    var isInternet: Boolean? = null
    var helper: ConnectionHelper? = null
    var check_tc: CheckBox? = null
    var progile_img: NTCircularImageView? = null

    var selectedImageUri: Uri? = null
    var selectedImageBitmap: Bitmap? = null
    var imageFrom: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)
        device_UDID = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
        loadingDialog = LoadingDialog(this@ActivitySignUp)
        //        isInternet = helper.isConnectingToInternet();
        findViewElements()
        GetToken()
        Utilities.setLocale(this, SharedHelper.getKey(this, "lang"))

        /*val spannableString = SpannableString(getString(R.string.terms_ser))
        val clickableSpan: ClickableSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
                Toast.makeText(this@ActivitySignUp, "Clicked!", Toast.LENGTH_SHORT).show()
            }
            override fun updateDrawState(ds: TextPaint) {
                ds.isUnderlineText = false
            }
        }
        val start = 23
        val end = 39
        spannableString.setSpan(clickableSpan, start, end, 0)
        val colorSpan = ForegroundColorSpan(ContextCompat.getColor(this,R.color.text_color_link))
        spannableString.setSpan(colorSpan, start, end, Spannable.SPAN_INCLUSIVE_INCLUSIVE)
        i_agree!!.text = spannableString
        i_agree!!.setMovementMethod(LinkMovementMethod.getInstance())*/

        imgBack!!.setOnClickListener { onBackPressed() }
        tv_signUp!!.setOnClickListener {
            val ps = Pattern.compile(".*[0-9].*")
            val firstName = ps.matcher(signup_firstname!!.text.toString())
            val lastName = ps.matcher(signup_lastname!!.text.toString())
            if (signup_firstname!!.text.toString() == "") {
                signup_firstname!!.error = getString(R.string.first_name_empty)
            } else if (signup_lastname!!.text.toString() == "") {
                signup_lastname!!.error = getString(R.string.last_name_empty)
            } else if (signup_mail!!.text.toString().isEmpty() || signup_mail!!.text.toString()
                    .equals(getString(R.string.sample_mail_id), ignoreCase = true)
            ) {
                signup_mail!!.error = getString(R.string.email_validation)
            } else if (!Utilities.isValidEmail(signup_mail!!.text.toString())) {
                signup_mail!!.error = getString(R.string.not_valid_email)
            } else if (!android.util.Patterns.PHONE.matcher(signup_phone!!.text.toString())
                    .matches()
            ) {
                signup_phone!!.error = getString(R.string.not_valid_mobile)
            } else if (signup_phone!!.text.toString() == "") {
                signup_phone!!.error = getString(R.string.mobile_number_empty)
            }
//            else if(signup_password!!.text!!.length<5){
//                Toast.makeText(context,"Password should be 6 letters", Toast.LENGTH_LONG).show()
//            }else if(signup_confirm_password!!.text!!.length<5){
//                Toast.makeText(context,"Confrim Password should be 6 letters", Toast.LENGTH_LONG).show()
//            }
            else if (!check_tc!!.isChecked) {
                Toast.makeText(context, getString(R.string.terms_conditon_msg), Toast.LENGTH_LONG)
                    .show()
            }
            /*else if (imageFrom == ""){
                Toast.makeText(context,getString(R.string.profile_img_err), Toast.LENGTH_LONG).show()
            }*/
            else {
                if (signup_password!!.text!!.toString()
                        .equals(signup_confirm_password!!.text!!.toString(), ignoreCase = false)
                ) {
                    putKey(context, "first_name", signup_firstname!!.text.toString())
                    putKey(context, "last_name", signup_lastname!!.text.toString())
                    putKey(context, "email", signup_mail!!.text.toString())
                    putKey(context, "mobile", signup_phone!!.text.toString())
                    putKey(context, "password", signup_password!!.text.toString())
                    putKey(context, "confrim_password", signup_confirm_password!!.text.toString())

                    signupotp()
                } else {
                    Toast.makeText(
                        context,
                        "Password and confrim password differs",
                        Toast.LENGTH_LONG
                    ).show()
                }

            }
        }

        btn_terms!!.setOnClickListener {
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(URLHelper.TERMS_URL))
            startActivity(browserIntent)
        }
        show_hide_confirm_passowrd!!.setOnClickListener { v -> ShowHidePass(v) }
        show_hide_signin_passowrd!!.setOnClickListener { v -> ShowHidePass(v) }

        progile_img!!.setOnClickListener {
            selectImage()
        }
    }

    private fun selectImage() {
        val options = arrayOf<CharSequence>(
            getString(R.string.take_photo),
            getString(R.string.gal_txt),
            getString(R.string.cancel)
        )
//        val options = arrayOf<CharSequence>(getString(R.string.gal_txt), getString(R.string.cancel))
        val builder = AlertDialog.Builder(this)
        builder.setTitle(getString(R.string.add_photo))
        builder.setItems(options) { dialog, item ->
            if (options[item] == getString(R.string.take_photo)) {
                if (ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.CAMERA
                    ) != PackageManager.PERMISSION_GRANTED
                ) {
                    ActivityCompat.requestPermissions(
                        this,
                        arrayOf(
                            Manifest.permission.CAMERA,
                            Manifest.permission.WRITE_EXTERNAL_STORAGE
                        ),
                        556
                    )
                } else {
                    val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    if (intent.resolveActivity(packageManager) != null) {
                        startActivityForResult(intent, 556)
                    }
                }
            } else if (options[item] == getString(R.string.gal_txt)) {
                val intent =
                    Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                startActivityForResult(intent, 555)

            } else if (options[item] == getString(R.string.cancel)) {
                dialog.dismiss()
            }
        }
        builder.show()
    }

    private fun signupotp() {
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()

//        ["mobile": "9786151521", "first_name": "haja", "login_by": "manual", "client_id": "4",
//        "device_id": "C7DDE8A3-DF86-4372-8BE8-B029C0ABD091", "last_name": "nathim", "dial_code": "+677",
//        "device_token": ":-u--xae2e2V1", "client_secret": "TQv0ykTvZkHjntEYrclrpaBZUOkbXfquQfZdplQ0",
//        "email": "haja@ngfot.com", "otp": "123456", "device_type": "ios"]

        try {
            `object`.put("dial_code", dial_code!!.selectedCountryCodeWithPlus.toString())
            `object`.put("mobile", signup_phone!!.text.toString())
//            `object`.put("email", signup_mail!!.text.toString())
            // `object`.put("password", signup_password!!.text.toString())
            // `object`.put("password_confirmation", signup_confirm_password!!.text.toString())

        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.LOGIN_OTP, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
            Method.POST, URLHelper.LOGIN_OTP, `object`,
            Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Log.i("LOGIN_OTP_RES", response.toString())
                try {
                    if (response.getString("success") == "1") {
                        val otp = response.optString("otp")
                        if (otp.isNotBlank()) Toast.makeText(this, otp, Toast.LENGTH_SHORT)
                            .show()

                        val mainIntent = Intent(this@ActivitySignUp, ActivitySignIn::class.java)
                        mainIntent.putExtra("signup_firstname", signup_firstname!!.text.toString())
                        mainIntent.putExtra("signup_lastname", signup_lastname!!.text.toString())
                        mainIntent.putExtra("signup_mail", signup_mail!!.text.toString())
                        mainIntent.putExtra("signup_phone", signup_phone!!.text.toString())
                        mainIntent.putExtra(
                            "dial_code",
                            dial_code!!.selectedCountryCodeWithPlus.toString()
                        )
                        mainIntent.putExtra("otp", response.getString("otp").toString())
                        mainIntent.putExtra("isfromCardActivity", true)

                        if (imageFrom == "gallery") {
                            mainIntent.putExtra("selectedImageType", "gallery")
                            mainIntent.putExtra("selectedImageUri", selectedImageUri)
                        } else if (imageFrom == "camera") {
                            mainIntent.putExtra("selectedImageType", "camera")
                            mainIntent.putExtra("selectedImageUri", selectedImageBitmap)
                        }
                        startActivity(mainIntent)
                        overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
                    } else {
                        Utilities.commonAlert(context, response.optString("message"))
                    }
                } catch (e: java.lang.Exception) {
                    e.printStackTrace()
                }
            },
            Response.ErrorListener { error ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                try {
                    if (error is TimeoutError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_network_timeout),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is NoConnectionError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_no_network),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is AuthFailureError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_auth_failure),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is ServerError) {
                        //   Toast.makeText(context, context.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                    } else if (error is NetworkError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_network),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is ParseError) {
                        //  Toast.makeText(context, context.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
                    } else {
                        try {
                            val err_response = JSONObject(error.toString())
                            Utilities.showCustomAlert(
                                context,
                                Utilities.ALERT_ERROR,
                                resources.getString(R.string.app_name),
                                err_response.optString("message")
                            )
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(
                        context,
                        context.getString(R.string.something_went_wrong),
                        Toast.LENGTH_LONG
                    ).show()
                }

            }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = java.util.HashMap<String, String>()
                headers["X-localization"] = SharedHelper.getKey(context, "lang")!!
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "" + SharedHelper.getKey(context, "token_type")
                    .toString() + " " + SharedHelper.getKey(context, "access_token")
                System.out.println(
                    "PassengerAPI Token : " + SharedHelper.getKey(
                        context,
                        "token_type"
                    ).toString() + " " + SharedHelper.getKey(context, "access_token")
                )
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    private fun getotp() {

        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("dial_code", dial_code!!.selectedCountryCodeWithPlus.toString())
            `object`.put("mobile", signup_phone?.text.toString())
            `object`.put("email", signup_mail!!.text.toString())

//            SharedHelper.putKey(context, "mobilenumber", signup_phone!!.getText().toString())
//             object.put("dial_code", selected_country_code);
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.LOGIN_OTP, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
            Method.POST, URLHelper.LOGIN_OTP, `object`,
            Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Utilities.print("SignInResponse", response.toString())
                try {
                    if (response.getString("success") == "1") {
                        val signInIntent =
                            Intent(this@ActivitySignUp, ActivitySignIn::class.java)
                        signInIntent.putExtra("isfromCardActivity", true)
                        startActivity(signInIntent)
                        overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
                    } else {

                        Utilities.commonAlert(context, response.optString("message"))
                    }
                } catch (e: java.lang.Exception) {

                    e.printStackTrace()
                }
            },
            Response.ErrorListener { error ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()

                try {
                    if (error is TimeoutError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_network_timeout),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is NoConnectionError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_no_network),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is AuthFailureError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_auth_failure),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is ServerError) {
                        //    Toast.makeText(context, context.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                    } else if (error is NetworkError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_network),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is ParseError) {
                        //  Toast.makeText(context, context.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
                    } else {
                        try {
                            val err_response = JSONObject(error.toString())
                            Utilities.showCustomAlert(
                                context,
                                Utilities.ALERT_ERROR,
                                resources.getString(R.string.app_name),
                                err_response.optString("message")
                            )
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(
                        context,
                        context.getString(R.string.something_went_wrong),
                        Toast.LENGTH_LONG
                    ).show()
                }

            }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = java.util.HashMap<String, String>()
                headers["X-localization"] = SharedHelper.getKey(context, "lang")!!
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "" + SharedHelper.getKey(context, "token_type")
                    .toString() + " " + SharedHelper.getKey(context, "access_token")
                System.out.println(
                    "PassengerAPI Token : " + SharedHelper.getKey(
                        context,
                        "token_type"
                    ).toString() + " " + SharedHelper.getKey(context, "access_token")
                )
                return headers
            }
        }


        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    private fun getSignUpData(
        Card_Token: String,
        Card_last4: String,
        Card_brand: String,
        Card_cardid: String
    ) {
        if (getKey(context, "device_token") == null || getKey(context, "device_token")!!
                .isEmpty()
        ) {
            FirebaseInstanceId.getInstance().instanceId
                .addOnCompleteListener(object : OnCompleteListener<InstanceIdResult> {

                    override fun onComplete(task: Task<InstanceIdResult>) {
                        if (!task!!.isSuccessful) {
                            Log.w("SIGNUP", "getInstanceId failed", task.exception)
                            return
                        }


                        // Get new Instance ID token
                        val access_token = task.result.token
                        putKey(context, "device_token", access_token)
                    }
                })
        }
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("device_type", "android")
            `object`.put("device_token", getKey(context, "device_token"))
            `object`.put("device_id", device_UDID)
            `object`.put("login_by", "manual")
            `object`.put("first_name", signup_firstname!!.text.toString())
            `object`.put("last_name", signup_lastname!!.text.toString())
            `object`.put("email", signup_mail!!.text.toString())
            `object`.put("dial_code", dial_code!!.selectedCountryCodeWithPlus.toString())
            `object`.put("mobile", signup_phone!!.text.toString())
            //            object.put("password", signup_confirm_password);
//            object.put("refferal_code", signup_referral_code);
            //  object.put("password_confirmation", signup_confirm_password);
            `object`.put("stripe_token", Card_Token)
            `object`.put("last4", Card_last4)
            `object`.put("brand", Card_brand)
            `object`.put("card_id", Card_cardid)

        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.SIGNUP, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
            Method.POST, URLHelper.SIGNUP, `object`,
            Response.Listener { response ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Utilities.printAPI_Response(response.toString())
                if (response != null) {
                    if (response.optString("success") == "1") {

                        //                        addCardToAccount(Card_Token,Card_cardid,Card_last4,Card_brand);
                        Toast.makeText(
                            context,
                            context.getString(R.string.Successfull_signup),
                            Toast.LENGTH_LONG
                        ).show()
                        putKey(context, "signup_number", signup_phone!!.text.toString())
                        putKey(context, "user_name_Signup", signup_firstname!!.text.toString())
                        //
                        val signInIntent =
                            Intent(this@ActivitySignUp, ActivitySignIn::class.java)
                        signInIntent.putExtra("isfromCardActivity", true)
                        startActivity(signInIntent)
                        overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
                    } else {
                        Utilities.commonAlert(context, response.optString("message"))
                    }
                }
            },
            Response.ErrorListener { error ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                try {
                    var json: String? = null
                    var Message: String
                    val response = error.networkResponse
                    if (response != null && response.data != null) {
                        try {
                            val errorObj = JSONObject(String(response.data))
                            println(
                                "PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString(
                                    "error"
                                )
                            )
                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
                                try {
                                    displayMessage(errorObj.optString("message"))
                                } catch (e: java.lang.Exception) {
                                    displayMessage(getString(R.string.something_went_wrong))
                                }
                            } else if (response.statusCode == 401) {
                                displayMessage(getString(R.string.something_went_wrong))
                                // displayMessage(errorObj.optString("message"));
                                //                            refreshAccessToken("PAST_TRIPS");
                            } else if (response.statusCode == 422) {
                                json = NTApplication.trimMessage(String(response.data))
                                if (json !== "" && json != null) {
                                    displayMessage(json)
                                } else {
                                    displayMessage(getString(R.string.please_try_again))
                                }
                            } else if (response.statusCode == 503) {
                                displayMessage(getString(R.string.server_down))
                            } else {
                                displayMessage(getString(R.string.please_try_again))
                            }
                        } catch (e: java.lang.Exception) {
                            displayMessage(getString(R.string.something_went_wrong))
                        }
                    } else {
                        displayMessage(getString(R.string.please_try_again))
                    }
                } catch (e: java.lang.Exception) {
                    e.printStackTrace()
                    Toast.makeText(
                        context,
                        context.getString(R.string.something_went_wrong),
                        Toast.LENGTH_LONG
                    ).show()
                }
            }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                headers["X-localization"] = "en"
                headers["Content-Type"] = "application/json"
                headers["X-Requested-With"] = "XMLHttpRequest"
                //                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token"));
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    private fun displayMessage(optString: String) {
        Toast.makeText(context, "" + optString, Toast.LENGTH_SHORT).show()
    }

    private fun isValidEmail(email: String): Boolean {
        val EMAIL_PATTERN = ("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$")
        val pattern = Pattern.compile(EMAIL_PATTERN)
        val matcher = pattern.matcher(email)
        return matcher.matches()
    }

    private fun findViewElements() {
        tv_signUp = findViewById<View>(R.id.tv_signUp) as NTButton
        btn_terms = findViewById<View>(R.id.btn_terms) as NTButton
        signup_firstname = findViewById<View>(R.id.signup_user_firstname) as NTEditText
        signup_lastname = findViewById<View>(R.id.signup_user_lastname) as NTEditText

        dial_code = findViewById<View>(R.id.dial_code) as CountryCodePicker
        i_agree = findViewById<View>(R.id.i_agree) as NTTextView
//        signup_confirm_password = findViewById<View>(R.id.signup_confirm_password) as NTEditText
        signup_mail = findViewById<View>(R.id.signup_mail) as NTEditText
        signup_phone = findViewById<View>(R.id.signup_phone) as NTEditText
        imgBack = findViewById<View>(R.id.imgBack) as ImageView
        //check box
        check_tc = findViewById<View>(R.id.chk_terms) as CheckBox
        progile_img = findViewById<View>(R.id.progile_img) as NTCircularImageView
        show_hide_signin_passowrd = findViewById<View>(R.id.show_hide_signin_passowrd) as ImageView
        show_hide_confirm_passowrd =
            findViewById<View>(R.id.show_hide_confirm_passowrd) as ImageView
        signup_password = findViewById<View>(R.id.signup_password) as NTEditText
        signup_confirm_password = findViewById<View>(R.id.signup_confirm_password) as NTEditText


    }

    override fun onResume() {
        super.onResume()
    }

    override fun onBackPressed() {
        try {
            super@ActivitySignUp.onBackPressed()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun GetToken() {
        try {
            if (SharedHelper.getKey(context, "device_token") != "" && SharedHelper.getKey(
                    context,
                    "device_token"
                ) != null
            ) {
                device_token = SharedHelper.getKey(context, "device_token")
                Utilities.print(TAG, "GCM Registration Token: $device_token")
            } else {
                device_token = "COULD NOT GET FCM TOKEN"
                Utilities.print(TAG, "Failed to complete token refresh: $device_token")
            }
        } catch (e: Exception) {
            device_token = "COULD NOT GET FCM TOKEN"
            Utilities.print(TAG, "Failed to complete token refresh")
        }
        try {
            device_UDID = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
            Utilities.print(TAG, "Device UDID:$device_UDID")
        } catch (e: Exception) {
            device_UDID = "COULD NOT GET UDID"
            e.printStackTrace()
            Utilities.print(TAG, "Failed to complete device UDID")
        }
    }

    fun ShowHidePass(view: View) {
        if (view.id == R.id.show_hide_signin_passowrd) {
            if (signup_password!!.transformationMethod == PasswordTransformationMethod.getInstance()) {
                show_hide_signin_passowrd!!.setImageResource(R.drawable.ic_icon_eye_show)
                //Show Password
                signup_password!!.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
            } else {
                show_hide_signin_passowrd!!.setImageResource(R.drawable.ic_eye_icon_hide)
                signup_password!!.setSelection(signup_password!!.text!!.length)

                //Hide Password
                signup_password!!.transformationMethod = PasswordTransformationMethod.getInstance()
            }
        } else if (view.id == R.id.show_hide_confirm_passowrd) {
            if (signup_confirm_password!!.transformationMethod == PasswordTransformationMethod.getInstance()) {
                show_hide_confirm_passowrd!!.setImageResource(R.drawable.ic_icon_eye_show)
                signup_confirm_password!!.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
            } else {
                show_hide_confirm_passowrd!!.setImageResource(R.drawable.ic_eye_icon_hide)
                signup_confirm_password!!.setSelection(signup_confirm_password!!.text!!.length)

                //Hide Password
                signup_confirm_password!!.transformationMethod =
                    PasswordTransformationMethod.getInstance()
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 555 && resultCode == RESULT_OK) {
            if (data != null) {
                imageFrom = "gallery"
                selectedImageUri = data.data
                progile_img!!.setImageURI(selectedImageUri)
            }
        } else if (requestCode == 556 && resultCode == RESULT_OK) {
            imageFrom = "camera"
            selectedImageBitmap = data?.extras!!["data"] as Bitmap?
            progile_img!!.setImageBitmap(selectedImageBitmap)
        }
    }
}