package com.eviort.cabeuser.NTActivity

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.AttributeSet
import android.util.Base64
import android.util.Log
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.view.inputmethod.InputMethodManager
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import com.android.volley.*
import com.android.volley.toolbox.JsonObjectRequest
import com.google.android.gms.auth.api.Auth
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.google.android.gms.auth.api.phone.SmsRetrieverClient
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.api.GoogleApiClient
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.Task
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.iid.FirebaseInstanceId
import com.google.firebase.iid.InstanceIdResult
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.*
import com.eviort.cabeuser.NTHelper.AppHelper
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTHelper.SharedHelper.putKey
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTHelper.VolleyMultipartRequest
import com.eviort.cabeuser.NTUtilites.OtpReceivedInterface
import com.eviort.cabeuser.NTUtilites.SmsBroadcastReceiver
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import com.hbb20.CountryCodePicker
import org.json.JSONException
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.util.regex.Pattern


class ActivitySignIn : AppCompatActivity(), GoogleApiClient.ConnectionCallbacks,
    GoogleApiClient.OnConnectionFailedListener, OtpReceivedInterface {

    //sign_in_otp
    var lnrTitle: LinearLayout? = null
    var otp_layout: RelativeLayout? = null
    var signin_backArrow: ImageView? = null
    var backArrow: ImageView? = null

    //otp
    var text1: NTEditText? = null
    var text2: NTEditText? = null
    var text3: NTEditText? = null
    var text4: NTEditText? = null
    var text5: NTEditText? = null
    var text6: NTEditText? = null
    var nextbtn: NTButtonBold? = null
    var stripe_token: String? = null
    var last4: String? = null
    var brand: String? = null
    var card_id: String? = null

    //signin_phone
    var signup_click_layout: LinearLayout? = null
    var phone_layout: RelativeLayout? = null
    var signin_phone: NTEditText? = null
    var countryPicker: CountryCodePicker? = null
    var signin_btn: NTButtonBold? = null
    var btn_signup: NTButton? = null

    //strings
    var mGoogleApiClient: GoogleApiClient? = null
    private val RESOLVE_HINT = 2
    var mSmsBroadcastReceiver: SmsBroadcastReceiver? = null
    var android_id: String? = null
    var secret: String? = null
    val VERSION_GMS_V8_MAX = 10200000
    var device_UDID: String? = null
    var device_token: String? = null
    var str_getotp = ""
    var str_otp = ""
    var email = ""
    var mailId_alert: String? = null
    var loadingDialog: LoadingDialog? = null
    var utils = Utilities()
    var context: Context = this@ActivitySignIn

    //forgotpass
    var et_current_password: NTEditText? = null
    var fromActivity: Boolean? = null
    var signinfrommain: Boolean? = null
    var remember_checkbox: CheckBox? = null

    //signup
    var signup_mail: String? = null
    var signin_password: NTEditText? = null
    var show_hide_signin_passowrd: ImageView? = null
    var sign_in_otp_img: ImageView? = null
    var test_profile: ImageView? = null
    var signup_phone: String? = null
    var signup_firstname: String? = null
    var signup_lastname: String? = null
    var dial_code: String? = null

    var selectedImageUri: Uri? = null
    var selectedImageBitmap: Bitmap? = null

    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signin)

        Utilities.setLocale(this, SharedHelper.getKey(this, "lang"))

        loadingDialog = LoadingDialog(this@ActivitySignIn)
        //GetToken()
        FirebaseInstanceId.getInstance().instanceId
            .addOnCompleteListener(object : OnCompleteListener<InstanceIdResult> {

                override fun onComplete(task: Task<InstanceIdResult>) {
                    if (!task.isSuccessful) {
                        Log.w("SIGNUP", "getInstanceId failed", task.exception)
                        return
                    }
                    // Get new Instance ID token
                    val access_token = task.result.token
                    device_token = access_token
                }
            })

        //  device_token=SharedHelper.getKey(context, "device_token")
        device_UDID = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)

        Log.e("status_device", "" + device_token)
        findViewElements()
        show_hide_signin_passowrd!!.setOnClickListener { v ->
            if (signin_password!!.transformationMethod == PasswordTransformationMethod.getInstance()) {
                show_hide_signin_passowrd!!.setImageResource(R.drawable.ic_icon_eye_show)
                //Show Password
                signin_password!!.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
            } else {
                show_hide_signin_passowrd!!.setImageResource(R.drawable.ic_eye_icon_hide)
                signin_password!!.setSelection(signin_password!!.text!!.length)

                //Hide Password
                signin_password!!.transformationMethod = PasswordTransformationMethod.getInstance()
            }
        }

        try {
            val intent = intent
            if (intent != null) {
                signup_firstname = getIntent().extras!!.getString("signup_firstname")
                signup_lastname = getIntent().extras!!.getString("signup_lastname")
                signup_mail = getIntent().extras!!.getString("signup_mail")
                signup_phone = getIntent().extras!!.getString("signup_phone")
                dial_code = getIntent().extras!!.getString("dial_code")
                str_otp = getIntent().extras!!.getString("otp").toString()

                if (getIntent().extras!!.getString("selectedImageType") == "gallery") {

                    selectedImageUri = getIntent().getParcelableExtra("selectedImageUri")
                    test_profile!!.setImageURI(selectedImageUri)
//                    sign_in_otp_img!!.setImageURI(selectedImageUri)

                } else if (getIntent().extras!!.getString("selectedImageType") == "camera") {

                    selectedImageBitmap = getIntent().getParcelableExtra("selectedImageUri")
                    test_profile!!.setImageBitmap(selectedImageBitmap)
//                    sign_in_otp_img!!.setImageBitmap(selectedImageBitmap)

                }
            }
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }

        //ll_timer!!.visibility=View.INVISIBLE

        signin_backArrow!!.setOnClickListener {
            val mainIntent = Intent(this@ActivitySignIn, ActivityBegin::class.java)
            mainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(mainIntent)
            finish()
        }
        backArrow!!.setOnClickListener { onBackPressed() }

        signin_btn!!.setOnClickListener {
            if (signin_phone!!.text.toString().isEmpty()) {
                signin_phone!!.error = getString(R.string.mobile_validation)
            }
//            else if (signin_password!!.text.toString().isEmpty()) {
//                signin_password!!.error = getString(R.string.enter_your_password)
//            }
            else {
                signinfrommain = true
                fromActivity = false
                putKey(context, "signup_number", signin_phone!!.text.toString())
//                verifyotp()
                login()
            }
        }

        try {
            @SuppressLint("PackageManagerGetSignatures") val info = packageManager.getPackageInfo(
                "com.taxihits.passenger",
                PackageManager.GET_SIGNATURES
            )
            for (signature in info.signatures) {
                val md = MessageDigest.getInstance("SHA")
                md.update(signature.toByteArray())
                Log.e("KeyHashloginOTP:", Base64.encodeToString(md.digest(), Base64.DEFAULT))
            }
        } catch (ignored: PackageManager.NameNotFoundException) {
        } catch (ignored: NoSuchAlgorithmException) {
        }

        try {
            val intent = intent
            if (intent != null) {
                if (getIntent().extras!!.getBoolean("isfromCardActivity")) {
                    phone_layout!!.visibility = View.GONE
                    otp_layout!!.visibility = View.VISIBLE
                    text1!!.setText("")
                    text2!!.setText("")
                    text3!!.setText("")
                    text4!!.setText("")
                    text5!!.setText("")
                    text6!!.setText("")

                    //getotp()
                    card_id = getIntent().extras!!.getString("card_id")
                    brand = getIntent().extras!!.getString("brand")
                    last4 = getIntent().extras!!.getString("last4")
                    stripe_token = getIntent().extras!!.getString("stripe_token")
                    //signupotp()
                    fromActivity = true
                } else {
                    fromActivity = false
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }


        // init broadcast receiver
        mSmsBroadcastReceiver = SmsBroadcastReceiver()
        //set google api client for hint request
        //set google api client for hint request
        mGoogleApiClient = GoogleApiClient.Builder(this)
            .addConnectionCallbacks(this)
            .enableAutoManage(this, this)
            .addApi(Auth.CREDENTIALS_API)
            .build()
        mSmsBroadcastReceiver!!.setOnOtpListeners(this)
        val intentFilter = IntentFilter()
        intentFilter.addAction(SmsRetriever.SMS_RETRIEVED_ACTION)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            applicationContext.registerReceiver(
                mSmsBroadcastReceiver,
                intentFilter,
                Context.RECEIVER_EXPORTED
            )
        } else {
            applicationContext.registerReceiver(mSmsBroadcastReceiver, intentFilter)
        }

        nextbtn?.setOnClickListener {
            //To verify the Otp
            str_getotp =
                text1!!.text.toString() + text2!!.text.toString() + text3!!.text.toString() + text4!!.text.toString() + text5!!.text.toString() + text6!!.text.toString()
            if (str_getotp.length < 6) {
                Toast.makeText(context, "Please Enter OTP", Toast.LENGTH_LONG).show()
            } else {
                try {
                    if (intent.extras?.getBoolean("isfromCardActivity") == true) {
                        getSignUpData()
//                        dpWithSignup()
                    } else {
                        verifyotp()
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    verifyotp()
                }
            }
        }


        text1!!.addTextChangedListener(GenericTextWatcher(text1!!, text2))
        text2!!.addTextChangedListener(GenericTextWatcher(text2!!, text3))
        text3!!.addTextChangedListener(GenericTextWatcher(text3!!, text4))
        text4!!.addTextChangedListener(GenericTextWatcher(text4!!, text5))
        text5!!.addTextChangedListener(GenericTextWatcher(text5!!, text6))
        text6!!.addTextChangedListener(GenericTextWatcher(text6!!, null))


        text1!!.setOnKeyListener(GenericKeyEvent(text1!!, null))
        text2!!.setOnKeyListener(GenericKeyEvent(text2!!, text1))
        text3!!.setOnKeyListener(GenericKeyEvent(text3!!, text2))
        text4!!.setOnKeyListener(GenericKeyEvent(text4!!, text3))
        text5!!.setOnKeyListener(GenericKeyEvent(text5!!, text4))
        text6!!.setOnKeyListener(GenericKeyEvent(text6!!, text5))


        btn_signup!!.setOnClickListener {
            hideSoftKeyboard(this@ActivitySignIn)
            val signInIntent = Intent(this@ActivitySignIn, ActivityForgotPassword::class.java)
            startActivity(signInIntent)
            overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
        }
//
//        signup_click_layout!!.setOnClickListener {
//            val si = Intent(this@ActivitySignIn, ActivitySignUp::class.java)
//            startActivity(si)
//        }
    }

    fun hideSoftKeyboard(activity: Activity) {
        try {
            val inputMethodManager =
                activity.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            inputMethodManager.hideSoftInputFromWindow(activity.currentFocus!!.windowToken, 0)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    class GenericKeyEvent internal constructor(
        private val currentView: EditText,
        private val previousView: EditText?
    ) : View.OnKeyListener {
        override fun onKey(p0: View?, keyCode: Int, event: KeyEvent?): Boolean {
            if (event!!.action == KeyEvent.ACTION_DOWN && keyCode == KeyEvent.KEYCODE_DEL && currentView.id != R.id.text1 && currentView.text.isEmpty()) {
                //If current is empty then previous EditText's number will also be deleted
                previousView!!.text = null
                previousView.requestFocus()
                return true
            }
            return false
        }
    }

    class GenericTextWatcher internal constructor(
        private val currentView: View,
        private val nextView: View?
    ) : TextWatcher {
        override fun afterTextChanged(editable: Editable) { // TODO Auto-generated method stub
            val text = editable.toString()
            when (currentView.id) {
                R.id.text1 -> if (text.length == 1) nextView!!.requestFocus()
                R.id.text2 -> if (text.length == 1) nextView!!.requestFocus()
                R.id.text3 -> if (text.length == 1) nextView!!.requestFocus()
                R.id.text4 -> if (text.length == 1) nextView!!.requestFocus()
                R.id.text5 -> if (text.length == 1) nextView!!.requestFocus()
                //R.id.text6 -> if (text.length == 1) nextView!!.requestFocus()
                //You can use EditText4 same as above to hide the keyboard
            }
        }

        override fun beforeTextChanged(
            arg0: CharSequence,
            arg1: Int,
            arg2: Int,
            arg3: Int
        ) { // TODO Auto-generated method stub
        }

        override fun onTextChanged(
            arg0: CharSequence,
            arg1: Int,
            arg2: Int,
            arg3: Int
        ) { // TODO Auto-generated method stub
        }
    }

    private fun verifyotp() {
        str_getotp =
            text1!!.text.toString() + text2!!.text.toString() + text3!!.text.toString() + text4!!.text.toString() + text5!!.text.toString() + text6!!.text.toString()

        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            if (signinfrommain == true) {
//                `object`.put("password", signin_password!!.text.toString())
                `object`.put("mobile", signin_phone!!.text.toString())
                `object`.put("device_id", device_UDID)
                `object`.put("device_token", device_token)
                `object`.put("device_type", "android")
                `object`.put("client_id", URLHelper.client_id)
                `object`.put("client_secret", URLHelper.client_secret)
                `object`.put("otp", str_getotp)
                `object`.put("login_by", "manual")
            } else {
                `object`.put("password", signin_password!!.text.toString())
                `object`.put("mobile", SharedHelper.getKey(context, "signup_number"))
                `object`.put("device_id", device_UDID)
                `object`.put("device_token", device_token)
                `object`.put("device_type", "android")
                `object`.put("client_id", URLHelper.client_id)
                `object`.put("client_secret", URLHelper.client_secret)
            }
        } catch (e: JSONException) {
            e.printStackTrace()
        }

        Log.i("VERIFY_OTP_REQUEST", `object`.toString())
        Utilities.PrintAPI_URL(
            URLHelper.VERIFY_OTP,
            `object`.toString() + "Value = " + `object`.toString()
        )
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
            Method.POST,
            URLHelper.VERIFY_OTP,
            `object`,
            Response.Listener { response ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Utilities.printAPI_Response(response.toString())
                Log.i("VERIFY_OTP_RESPONSE", response.toString())
                if (response != null) {
                    if (response.optString("success") == "0") {
                        Utilities.commonAlert(context, response.optString("message"))
                    } else {
                        putKey(context, "signup_first", "first")
                        putKey(
                            this@ActivitySignIn,
                            "access_token",
                            response.optString("access_token")
                        )
                        putKey(this@ActivitySignIn, "fromnew", "yes")
                        putKey(this@ActivitySignIn, "loggedIn", "true")
                        putKey(this@ActivitySignIn, "token_type", response.optString("token_type"))
                        passengerDetails

                        val otpPage = Intent(this@ActivitySignIn, MainActivity::class.java)
                        startActivity(otpPage)
                    }
                }
            },
            Response.ErrorListener { error ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Log.d("VERIFY_OTP_ERR", "verifyotp-----------------------: " + error.toString())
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
                        // Toast.makeText(context, context.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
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
                val headers = HashMap<String, String>()
                headers["X-localization"] = SharedHelper.getKey(context, "lang")!!
                headers["Content-Type"] = "application/json"
                headers["X-Requested-With"] = "XMLHttpRequest"
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }


    private fun getotp() {
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            val gmsVersion: Int = getGmsVersion(applicationContext)
            Log.d("TAG", "GMS Version: $gmsVersion")
            secret = URLHelper.server_client_secret

            if (gmsVersion < VERSION_GMS_V8_MAX) {
                secret = URLHelper.server_client_secret_v8
            }

            var number = SharedHelper.getKey(context, "signup_number")
            var dialcode = SharedHelper.getKey(context, "dial_code")

            Log.d("TAG", "value224 : $number")
            if (signinfrommain == true) {
                `object`.put("dial_code", countryPicker?.selectedCountryCodeWithPlus.toString())
                `object`.put("mobile", signin_phone?.text.toString())
            } else {
                `object`.put("dial_code", countryPicker?.selectedCountryCodeWithPlus.toString())
                `object`.put("mobile", SharedHelper.getKey(context, "mobile"))
            }
//            SharedHelper.putKey(context, "mobilenumber", signup_phone!!.getText().toString())
//             object.put("dial_code", selected_country_code);
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.LOGIN_WITH_OTP, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
            Method.POST, URLHelper.LOGIN_WITH_OTP, `object`,
            Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Utilities.print("SignInResponse", response.toString())
                try {
                    if (response.getString("success") == "1") {
                        /*  ll_timer!!.visibility = View.VISIBLE
                          txt_timer1?.let { it1 -> reverseTimer(120, it1) }*/
                        phone_layout!!.visibility = View.GONE
                        otp_layout!!.visibility = View.VISIBLE
                        text1!!.setText("")
                        text2!!.setText("")
                        text3!!.setText("")
                        text4!!.setText("")
                        text5!!.setText("")
                        text6!!.setText("")
                        text5!!.clearFocus()

                        // startSMSListener()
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
                        //Toast.makeText(context, context.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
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
                val headers = HashMap<String, String>()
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

    class ClearFocusEditText : TextInputEditText {
        constructor(context: Context) : super(context)
        constructor(context: Context, attrs: AttributeSet) : super(context, attrs)
        constructor(context: Context, attrs: AttributeSet, defStyleAttr: Int) : super(
            context,
            attrs,
            defStyleAttr
        )

        override fun onKeyPreIme(keyCode: Int, event: KeyEvent?): Boolean {
            if (keyCode == KeyEvent.KEYCODE_BACK) {
                clearFocus()
            }

            return super.onKeyPreIme(keyCode, event)
        }
    }

    private fun getSignUpData() {
        putKey(this@ActivitySignIn, "fromnew", "yes")
        FirebaseInstanceId.getInstance().instanceId
            .addOnCompleteListener(object : OnCompleteListener<InstanceIdResult> {
                override fun onComplete(task: Task<InstanceIdResult>) {
                    if (!task.isSuccessful) {
                        Log.w("SIGNUP", "getInstanceId failed", task.exception)
                        return
                    }
                    // Get new Instance ID token
                    val access_token = task.result.token
                    putKey(context, "device_token", access_token)
                }
            })

        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {

            `object`.put("otp", str_getotp)
            `object`.put("device_type", "android")
            `object`.put("device_token", SharedHelper.getKey(context, "device_token"))
            `object`.put("device_id", device_UDID)
            `object`.put("login_by", "manual")
            `object`.put("first_name", SharedHelper.getKey(context, "first_name"))
            `object`.put("last_name", SharedHelper.getKey(context, "last_name"))
            `object`.put("email", SharedHelper.getKey(context, "email"))
            `object`.put("dial_code", SharedHelper.getKey(context, "dial_code"))
//            `object`.put("password", SharedHelper.getKey(context, "password"))
//            `object`.put("password_confirmation", SharedHelper.getKey(context, "confrim_password"))
            `object`.put("mobile", SharedHelper.getKey(context, "mobile"))
            `object`.put("client_id", URLHelper.client_id)
            `object`.put("client_secret", URLHelper.client_secret)
            `object`.put("picture", SharedHelper.getKey(context, "user_dp"))
            /* `object`.put("stripe_token", Card_Token)
             `object`.put("last4", Card_last4)
             `object`.put("brand", Card_brand)
             `object`.put("card_id", Card_cardid)*/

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
                        putKey(
                            this@ActivitySignIn,
                            "user_name",
                            SharedHelper.getKey(context, "first_name")
                        )
                        putKey(this@ActivitySignIn, "loggedIn", "true")
                        putKey(this@ActivitySignIn, "token_type", response.optString("token_type"))
                        putKey(
                            this@ActivitySignIn,
                            "access_token",
                            response.optString("access_token")
                        )
                        //passengerDetails
                        Toast.makeText(
                            context,
                            context.getString(R.string.Successfull_signup),
                            Toast.LENGTH_LONG
                        ).show()
                        putKey(
                            context,
                            "signup_number",
                            signin_phone!!.text.toString()
                        )
                        //add card
                        val signInIntent =
                            Intent(this@ActivitySignIn, ActivityAddCardSignUp::class.java)
                        signInIntent.putExtra("signup_firstname", signup_firstname!!.toString())
                        signInIntent.putExtra("signup_lastname", signup_lastname!!.toString())
                        signInIntent.putExtra("signup_mail", signup_mail!!.toString())
                        signInIntent.putExtra("signup_phone", signup_phone!!.toString())
                        signInIntent.putExtra("dial_code", dial_code!!.toString())
                        startActivity(signInIntent)
                        overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
//                        passengerDetails
//
//                        val otpPage = Intent(this@ActivitySignIn, MainActivity::class.java)
//                        startActivity(otpPage)

                    } else {
                        if (response.optString("message").equals("COULD NOT GET FCM TOKEN")) {
                            GetToken()
                        } else {
                            Utilities.commonAlert(context, response.optString("message"))
                        }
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

    private fun dpWithSignup() {
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val volleyMultipartRequest: VolleyMultipartRequest = object :
            VolleyMultipartRequest(Method.POST, URLHelper.SIGNUP, Response.Listener { response ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                if (response != null) {
                    val res = String(response.data)
                    Utilities.print("DP_With_Signupdata", "" + res)
                    try {
                        val jsonObject = JSONObject(res)
                        if (jsonObject.optString("success") == "1") {
                            putKey(
                                this@ActivitySignIn,
                                "user_name",
                                SharedHelper.getKey(context, "first_name")
                            )
                            putKey(this@ActivitySignIn, "loggedIn", "true")
                            putKey(
                                this@ActivitySignIn,
                                "token_type",
                                jsonObject.optString("token_type")
                            )
                            putKey(
                                this@ActivitySignIn,
                                "access_token",
                                jsonObject.optString("access_token")
                            )
                            //passengerDetails
                            Toast.makeText(
                                context,
                                context.getString(R.string.Successfull_signup),
                                Toast.LENGTH_LONG
                            ).show()
                            putKey(context, "signup_number", signin_phone!!.text.toString())

                            val signInIntent =
                                Intent(this@ActivitySignIn, ActivityAddCardSignUp::class.java)
                            signInIntent.putExtra("signup_firstname", signup_firstname!!.toString())
                            signInIntent.putExtra("signup_lastname", signup_lastname!!.toString())
                            signInIntent.putExtra("signup_mail", signup_mail!!.toString())
                            signInIntent.putExtra("signup_phone", signup_phone!!.toString())
                            signInIntent.putExtra("dial_code", dial_code!!.toString())
                            startActivity(signInIntent)
                            overridePendingTransition(R.anim.slide_in, R.anim.slide_out)

                        } else {
                            if (jsonObject.optString("message").equals("COULD NOT GET FCM TOKEN")) {
                                GetToken()
                            } else {
                                Utilities.commonAlert(context, jsonObject.optString("message"))
                            }
                        }
                    } catch (e: JSONException) {
                        e.printStackTrace()
                        displayMessage(getString(R.string.something_went_wrong))
                    }
                }

            }, Response.ErrorListener { error ->
                try {
                    if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                    var json: String? = null
                    var Message: String
                    val response = error.networkResponse
                    if (response != null && response.data != null) {
                        try {
                            val errorObj = JSONObject(String(response.data))
                            if (response.javaClass == TimeoutError::class.java) {
                                return@ErrorListener
                            }
                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
                                try {
                                    displayMessage(errorObj.optString("message"))
                                } catch (e: Exception) {
                                    displayMessage(getString(R.string.something_went_wrong))
                                }
                            } else if (response.statusCode == 401) {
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
                        } catch (e: Exception) {
                            displayMessage(getString(R.string.something_went_wrong))
                        }
                    } else {
                        if (error is NoConnectionError) {
                            displayMessage(getString(R.string.oops_connect_your_internet))
                        } else if (error is NetworkError) {
                            displayMessage(getString(R.string.oops_connect_your_internet))
                        } else if (error is TimeoutError) {

                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    displayMessage(getString(R.string.something_went_wrong))
                }
            }) {
            @Throws(AuthFailureError::class)
            public override fun getParams(): Map<String, String> {
                val params: MutableMap<String, String> = java.util.HashMap()
                params["otp"] = str_getotp
                params["device_type"] = "android"
                params["device_token"] = SharedHelper.getKey(context, "device_token").toString()
                params["device_id"] = device_UDID.toString()
                params["login_by"] = "manual"
                params["first_name"] = SharedHelper.getKey(context, "first_name").toString()
                params["last_name"] = SharedHelper.getKey(context, "last_name").toString()
                params["email"] = SharedHelper.getKey(context, "email").toString()
                params["dial_code"] = SharedHelper.getKey(context, "dial_code").toString()
                params["mobile"] = SharedHelper.getKey(context, "mobile").toString()
                params["client_id"] = URLHelper.client_id.toString()
                params["client_secret"] = URLHelper.client_secret.toString()
                Log.i("SignupData_params", params.toString())
                return params
            }

            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = java.util.HashMap<String, String>()
                headers["X-Requested-With"] = "XMLHttpRequest"
                return headers
            }

            @Throws(AuthFailureError::class)
            override fun getByteData(): Map<String, DataPart> {

                val params: MutableMap<String, DataPart> = java.util.HashMap()
                params["picture"] = DataPart(
                    "userImage.jpg",
                    AppHelper.getFileDataFromDrawable(test_profile!!.drawable),
                    "image/jpeg"
                )
                return params

            }
        }
        NTApplication.getInstance().addToRequestQueue(volleyMultipartRequest)
    }

    private fun getBytes(inputStream: InputStream?): ByteArray {
        val byteBuffer = ByteArrayOutputStream()
        val bufferSize = 1024
        val buffer = ByteArray(bufferSize)

        var len: Int
        while (inputStream?.read(buffer).also { len = it!! } != -1) {
            byteBuffer.write(buffer, 0, len)
        }

        return byteBuffer.toByteArray()
    }


    private fun displayMessage(optString: String) {
        Toast.makeText(context, "" + optString, Toast.LENGTH_SHORT).show()
    }

    private fun startSMSListener() {

        val mClient: SmsRetrieverClient = SmsRetriever.getClient(this)
        val mTask: Task<Void> = mClient.startSmsRetriever()
        mTask.addOnSuccessListener {

            Toast.makeText(this@ActivitySignIn, "SMS Retriever starts", Toast.LENGTH_LONG).show()
        }
        mTask.addOnFailureListener {

            Toast.makeText(this@ActivitySignIn, "Error", Toast.LENGTH_LONG).show()
        }
    }

    private fun getGmsVersion(context: Context): Int {
        try {
            return context.packageManager
                .getPackageInfo("com.google.android.gms", 0).versionCode
        } catch (e: PackageManager.NameNotFoundException) {
            e.printStackTrace()
        }
        return VERSION_GMS_V8_MAX
    }

    fun GetToken() {
        try {
            if (SharedHelper.getKey(context, "device_token") != "" && SharedHelper.getKey(
                    context,
                    "device_token"
                ) != null
            ) {
                device_token = SharedHelper.getKey(context, "device_token")
                Utilities.print("TAG", "GCM Registration Token: $device_token")
            } else {
                device_token = "COULD NOT GET FCM TOKEN"
                Utilities.print("TAG", "Failed to complete token refresh: $device_token")
            }
        } catch (e: Exception) {
            device_token = "COULD NOT GET FCM TOKEN"
            Utilities.print("TAG", "Failed to complete token refresh")
        }
        try {
            device_UDID = Settings.Secure.getString(contentResolver, Settings.Secure.ANDROID_ID)
            Utilities.print("TAG", "Device UDID:$device_UDID")
        } catch (e: Exception) {
            device_UDID = "COULD NOT GET UDID"
            e.printStackTrace()
            Utilities.print("TAG", "Failed to complete device UDID")
        }
    }

    private fun isValidEmail(email: String): Boolean {
        val EMAIL_PATTERN = ("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
                + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$")
        val pattern = Pattern.compile(EMAIL_PATTERN)
        val matcher = pattern.matcher(email)
        return matcher.matches()
    }

    private fun login() {
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("mobile", signin_phone!!.text.toString().trim())
            `object`.put("dial_code", countryPicker?.selectedCountryCodeWithPlus.toString())
            /*            `object`.put("device_type", "android")
                        `object`.put("device_id", device_UDID)
                        `object`.put("device_token", device_token)*/
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(
            URLHelper.LOGIN_WITH_OTP,
            `object`.toString() + "Value = " + `object`.toString()
        )
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
            Method.POST,
            URLHelper.LOGIN_WITH_OTP,
            `object`,
            Response.Listener { response ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Utilities.printAPI_Response(response.toString())
                if (response != null) {
                    if (response.optString("success") == "0") {
                        Utilities.commonAlert(context, response.optString("message"))
                    } else {
                        str_otp = response.optString("otp")
                        val otp = response.optString("message")
                       if (otp.isNotBlank()) Toast.makeText(context, otp, Toast.LENGTH_SHORT).show()
                        phone_layout!!.visibility = View.GONE
                        otp_layout!!.visibility = View.VISIBLE
                        text1!!.setText("")
                        text2!!.setText("")
                        text3!!.setText("")
                        text4!!.setText("")
                        text5!!.setText("")
                        text6!!.setText("")
                        text5!!.clearFocus()
//                    SharedHelper.putKey(this@ActivitySignIn, "loggedIn", "true")
//                    SharedHelper.putKey(this@ActivitySignIn, "token_type", response.optString("token_type"))
//                    SharedHelper.putKey(this@ActivitySignIn, "access_token", response.optString("access_token"))
//
//                    val otpPage = Intent(this@ActivitySignIn, MainActivity::class.java)
//                    startActivity(otpPage)
//
//                    passengerDetails
                    }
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
                        //Toast.makeText(context, context.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                    } else if (error is NetworkError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_network),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is ParseError) {
                        //   Toast.makeText(context, context.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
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
                val headers = HashMap<String, String>()
                headers["X-localization"] = SharedHelper.getKey(context, "lang")!!
                headers["Content-Type"] = "application/json"
                headers["X-Requested-With"] = "XMLHttpRequest"
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    /* Intent mainIntent = new Intent(ActivitySignIn.this, MainActivity.class);
                    startActivity(mainIntent);
                  overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
                  finish();*/
    private val passengerDetails: Unit
        private get() {
            Utilities.PrintAPI_URL(URLHelper.GET_PROFILE_DETAILS, "GET")
            if (loadingDialog != null) loadingDialog!!.showDialog()
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
                URLHelper.GET_PROFILE_DETAILS,
                null,
                Response.Listener { response ->
                    Utilities.printAPI_Response(response.toString())
                    if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                    if (response != null) {
                        putKey(this@ActivitySignIn, "loggedIn", "true")
                        putKey(
                            this@ActivitySignIn,
                            "wallet_balance",
                            response.optString("wallet_balance")
                        )
                        putKey(this@ActivitySignIn, "user_name", response.optString("first_name"))
                        putKey(this@ActivitySignIn, "user_mail", response.optString("email"))
                        putKey(this@ActivitySignIn, "user_mobile", response.optString("mobile"))
                        putKey(this@ActivitySignIn, "user_gender", response.optString("gender"))
                        putKey(this@ActivitySignIn, "user_picture", response.optString("picture"))
                        putKey(
                            this@ActivitySignIn,
                            "corporate_status",
                            response.optString("corporate_status")
                        )
                        putKey(
                            this@ActivitySignIn,
                            "corporate_user_id",
                            response.optString("corporate_user_id")
                        )
                        putKey(
                            this@ActivitySignIn,
                            "corporate_name",
                            response.optString("corporate")
                        )
                        putKey(
                            this@ActivitySignIn,
                            "corporate_ridedays",
                            response.optString("corporate_ridedays")
                        )
                        putKey(
                            this@ActivitySignIn,
                            "corporate_email",
                            response.optString("corporate_email")
                        )
                        putKey(
                            this@ActivitySignIn,
                            "corporate_phone",
                            response.optString("corporate_phone")
                        )
                        putKey(context, "currency", response.optString("currency"))
                        /* Intent mainIntent = new Intent(ActivitySignIn.this, MainActivity.class);
                          startActivity(mainIntent);
                        overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
                        finish();*/
                        if (response.optString("corporate_status").equals("0")) {
                            putKey(this@ActivitySignIn, "corporate", "0")
                        }
                    }
                },
                Response.ErrorListener { error ->
                    try {
                        if (error is TimeoutError) {
                            Toast.makeText(
                                this@ActivitySignIn,
                                this@ActivitySignIn.getString(R.string.error_network_timeout),
                                Toast.LENGTH_LONG
                            ).show()
                        } else if (error is NoConnectionError) {
                            Toast.makeText(
                                this@ActivitySignIn,
                                this@ActivitySignIn.getString(R.string.error_no_network),
                                Toast.LENGTH_LONG
                            ).show()
                        } else if (error is AuthFailureError) {
                            Toast.makeText(
                                this@ActivitySignIn,
                                this@ActivitySignIn.getString(R.string.error_auth_failure),
                                Toast.LENGTH_LONG
                            ).show()
                        } else if (error is ServerError) {
                            // Toast.makeText(this@ActivitySignIn, this@ActivitySignIn.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                        } else if (error is NetworkError) {
                            Toast.makeText(
                                this@ActivitySignIn,
                                this@ActivitySignIn.getString(R.string.error_network),
                                Toast.LENGTH_LONG
                            ).show()
                        } else if (error is ParseError) {
                            // Toast.makeText(this@ActivitySignIn, this@ActivitySignIn.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
                        } else {
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                        Toast.makeText(
                            this@ActivitySignIn,
                            resources.getString(R.string.something_went_wrong),
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    headers["X-localization"] = SharedHelper.getKey(context, "lang")!!
                    headers["Content-Type"] = "application/json"
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] = "" + SharedHelper.getKey(
                        this@ActivitySignIn,
                        "token_type"
                    ) + " " + SharedHelper.getKey(this@ActivitySignIn, "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }

    fun showForgetPasswordDialog() {
        val builder = AlertDialog.Builder(context)
        val inflater = context.getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val layout = inflater.inflate(R.layout.layout_change_password, null)
        builder.setCancelable(false)
        builder.setView(layout)
        builder.create()
        val alertDialog = builder.create()
        val tv_password_title = layout.findViewById<View>(R.id.tv_password_title) as NTBoldTextView
        val img_exit = layout.findViewById<View>(R.id.img_exit) as ImageView
        val btn_save = layout.findViewById<View>(R.id.btn_save) as NTButton
        et_current_password = layout.findViewById<View>(R.id.et_current_password) as NTEditText
        val tl_current_password =
            layout.findViewById<View>(R.id.tl_current_password) as TextInputLayout
        val tl_change_password =
            layout.findViewById<View>(R.id.tl_change_password) as TextInputLayout
        val tl_confirm_password =
            layout.findViewById<View>(R.id.tl_confirm_password) as TextInputLayout
        tv_password_title.text = "Forget Password"
        tl_current_password.hint = "Enter MailId"
        tl_change_password.visibility = View.GONE
        tl_confirm_password.visibility = View.GONE
        email = et_current_password!!.text.toString().trim { it <= ' ' }
        img_exit.setOnClickListener { alertDialog.dismiss() }
        btn_save.setOnClickListener {
            email = et_current_password!!.text.toString().trim { it <= ' ' }
            forgetPassword(email)
            alertDialog.dismiss()
        }
        alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        alertDialog.window!!.attributes.windowAnimations = R.style.dialog_animation
        alertDialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        alertDialog.show()
    }

    private fun forgetPassword(email: String) {
        if (loadingDialog != null) loadingDialog!!.showDialog()
        val `object` = JSONObject()
        try {
            `object`.put("email", email)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.FORGET_PASSWORD, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
            Method.POST,
            URLHelper.FORGET_PASSWORD,
            `object`,
            Response.Listener { response ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Utilities.printAPI_Response(response.toString())
                showResetPasswordDialog(response.optString("message"))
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
                        // Toast.makeText(context, context.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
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
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                headers["X-localization"] = SharedHelper.getKey(context, "lang")!!
                headers["Content-Type"] = "application/json"
                headers["X-Requested-With"] = "XMLHttpRequest"
                //                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(context, "access_token"));
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    fun showResetPasswordDialog(msg: String?) {
        val builder = AlertDialog.Builder(context)
        val inflater = context.getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val layout = inflater.inflate(R.layout.layout_reset_password, null)
        builder.setCancelable(false)
        builder.setView(layout)
        builder.create()
        val alertDialog = builder.create()
        val tv_resetDesc: NTTextView
        val img_exit = layout.findViewById<View>(R.id.img_exit) as ImageView
        val btn_save = layout.findViewById<View>(R.id.btn_save) as NTButton
        val et_confirm_password: NTEditText
        val new_password: String
        val confirm_password: String
        tv_resetDesc = layout.findViewById<View>(R.id.tv_resetDesc) as NTTextView
        et_confirm_password = layout.findViewById<View>(R.id.et_change_password) as NTEditText
        val tl_current_password =
            layout.findViewById<View>(R.id.tl_change_password) as TextInputLayout
        tv_resetDesc.text = msg
        confirm_password = et_confirm_password.text.toString().trim { it <= ' ' }
        img_exit.setOnClickListener { alertDialog.dismiss() }
        btn_save.setOnClickListener { resetPassword(confirm_password) }
        alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        alertDialog.window!!.attributes.windowAnimations = R.style.dialog_animation
        alertDialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        alertDialog.show()
    }

    private fun resetPassword(confirm_password: String) {
//        if (loadingDialog != null)
//            loadingDialog.showDialog();
        val `object` = JSONObject()
        try {
            `object`.put("id", confirm_password)
            `object`.put("password", confirm_password)
            `object`.put("password_confirmation", confirm_password)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        Utilities.PrintAPI_URL(URLHelper.RESET_PASSWORD, `object`.toString())
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
            Method.POST,
            URLHelper.RESET_PASSWORD,
            `object`,
            Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                //                if ((loadingDialog != null) && (loadingDialog.isShowing()()))
//                    loadingDialog.hideDialog();
            },
            Response.ErrorListener { error ->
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
                        //Toast.makeText(context, context.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                    } else if (error is NetworkError) {
                        Toast.makeText(
                            context,
                            context.getString(R.string.error_network),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is ParseError) {
                        //   Toast.makeText(context, context.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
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
                val headers = HashMap<String, String>()
                headers["X-localization"] = SharedHelper.getKey(context, "lang")!!
                headers["Content-Type"] = "application/json"
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] =
                    "" + SharedHelper.getKey(context, "token_type") + " " + SharedHelper.getKey(
                        context,
                        "access_token"
                    )
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }


    private fun findViewElements() {
        //sign-in-otp
        lnrTitle = findViewById<View>(R.id.lnrTitle) as LinearLayout
        otp_layout = findViewById<View>(R.id.signin_otp_layout) as RelativeLayout
        signin_backArrow = findViewById<View>(R.id.signin_backArrow) as ImageView
        backArrow = findViewById<View>(R.id.backArrow) as ImageView
        text1 = findViewById<View>(R.id.text1) as NTEditText
        text2 = findViewById<View>(R.id.text2) as NTEditText
        text3 = findViewById<View>(R.id.text3) as NTEditText
        text4 = findViewById<View>(R.id.text4) as NTEditText
        text5 = findViewById<View>(R.id.text5) as NTEditText
        text6 = findViewById<View>(R.id.text6) as NTEditText
        nextbtn = findViewById<View>(R.id.sign_in_next_btn) as NTButtonBold
        //signin-phone
//        signup_click_layout=findViewById<View>(R.id.signup_click_layout) as LinearLayout
        phone_layout = findViewById<View>(R.id.signin_phone_layout) as RelativeLayout
        signin_phone = findViewById<View>(R.id.signin_phone) as NTEditText
        countryPicker = findViewById<View>(R.id.countryPicker) as CountryCodePicker
        signin_btn = findViewById<View>(R.id.sign_in_btn) as NTButtonBold
        btn_signup = findViewById<View>(R.id.btn_signup) as NTButton
        //signin_mail = findViewById<View>(R.id.signin_mail) as NTEditText
        signin_password = findViewById<View>(R.id.signin_password) as NTEditText
        show_hide_signin_passowrd = findViewById<View>(R.id.show_hide_signin_passowrd) as ImageView
        sign_in_otp_img = findViewById<View>(R.id.sign_in_otp_img) as ImageView
        test_profile = findViewById<View>(R.id.test_profile) as ImageView
    }

    override fun onBackPressed() {
        Log.e("status", "" + fromActivity)
        if (fromActivity == true) {
            val mainIntent = Intent(this@ActivitySignIn, ActivitySignUp::class.java)
            mainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(mainIntent)
            finish()
        } else {
            phone_layout!!.visibility = View.VISIBLE
            otp_layout!!.visibility = View.GONE
        }
    }

    companion object {
        var SIGNIN_REQUEST_CODE = 101
    }

    override fun onConnected(p0: Bundle?) {

    }

    override fun onConnectionSuspended(p0: Int) {

    }

    override fun onConnectionFailed(p0: ConnectionResult) {

    }

    override fun onOtpReceived(otp: String?) {

    }

    override fun onOtpTimeout() {

    }


}