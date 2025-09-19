package com.eviort.cabeuser.NTFragment


import android.annotation.SuppressLint
import android.content.ClipData
import android.content.Context.CLIPBOARD_SERVICE
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.text.ClipboardManager
import android.util.Log
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.android.volley.*
import com.android.volley.toolbox.JsonObjectRequest
import com.eviort.cabeuser.Helper.KURLHelper
import com.eviort.cabeuser.NTActivity.MainActivity
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTHelper.KSharedHelper
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTUtilites.KUtilities
import com.eviort.cabeuser.R
import org.json.JSONException
import org.json.JSONObject


class FragmentRefer : Fragment() {
    var txt_refer_code: TextView? = null
    var txt_copy_code: NTBoldTextView? = null
    var btn_invite_friends: NTButton? = null
    var utils = KUtilities()
    var SharedHelper: KSharedHelper = KSharedHelper()
    var URLHelper: KURLHelper = KURLHelper()

    var loadingDialog: LoadingDialog? = null
    var img_exit: ImageView? = null
    var device_token: String? = null
    var device_UDID: String? = null

    override fun onCreateView(
            inflater: LayoutInflater,
            container: ViewGroup?,
            savedInstanceState: Bundle?
    ): View? {

        // Inflate the layout for this fragment
        val view = inflater?.inflate(
                R.layout.fragment_refer_earn,
                container, false
        )
        view!!.setFocusableInTouchMode(true)
        view!!.requestFocus()
        view!!.setOnKeyListener(View.OnKeyListener { v, keyCode, event ->
            if (event.action == KeyEvent.ACTION_DOWN) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    return@OnKeyListener true
                }
            }
            false
        })
        Initialization(view!!)


        return view
    }

    fun Initialization(view: View) {

        img_exit = view.findViewById(R.id.img_exit) as? ImageView
        txt_refer_code = view.findViewById<View>(R.id.txt_refer_code) as TextView
        txt_copy_code = view.findViewById<View>(R.id.txt_copy_code) as NTBoldTextView

        btn_invite_friends = view.findViewById<View>(R.id.btn_invite_friends) as NTButton

        GetToken()
        Onclick()
        getreferalcode()
        loadingDialog = LoadingDialog(requireActivity())
    }

    fun Onclick() {
        img_exit?.setOnClickListener(clickListener)
        btn_invite_friends?.setOnClickListener(clickListener)
        txt_copy_code?.setOnClickListener(clickListener)

    }


    fun copyToClipBoard() {

        val sdk = Build.VERSION.SDK_INT
        if (sdk < Build.VERSION_CODES.HONEYCOMB) {
            val clipboard = activity?.getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.text = txt_refer_code?.text.toString()
            Toast.makeText(activity, resources.getString(R.string.copy), Toast.LENGTH_LONG).show()
        } else {
            val clipboard = activity?.getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager
            val clip = ClipData.newPlainText("text", txt_refer_code?.text.toString())
            clipboard.setPrimaryClip(clip)
            Toast.makeText(activity, resources.getString(R.string.copy), Toast.LENGTH_LONG).show()

        }

    }


    val clickListener = View.OnClickListener { view ->

        when (view.getId()) {

            R.id.btn_invite_friends -> btn_invite_friends()
            R.id.img_exit -> Back_Arrow()
            R.id.txt_copy_code -> copyToClipBoard()

        }
    }


    fun btn_invite_friends() {
        try {
            val sendIntent = Intent()
            sendIntent.action = Intent.ACTION_SEND
            val name = txt_refer_code?.text.toString()
          //  sendIntent.putExtra(Intent.EXTRA_TEXT, name)
             sendIntent.putExtra(Intent.EXTRA_SUBJECT,"Pikap User is the ride hailing app that pays its drivers more share of the rider fare. Sign up using my code "+ name +" for great offers on quality rides\n" +
                     "\n")
            sendIntent.type = "text/plain"
            startActivity(sendIntent)
        } catch (e: Exception) {
            activity?.let { utils.showCustomAlert(it, utils.ALERT_WARNING, resources.getString(R.string.app_name), resources.getString(R.string.share_error)) }
            e.printStackTrace()
        }
    }


    fun Back_Arrow() {


      //  startActivity(Intent(activity, MainActivity::class.java))
     requireActivity().onBackPressed();
    }


    fun getreferalcode() {
       // loadingDialog = LoadingDialog(requireActivity())
      //  if (loadingDialog != null) loadingDialog!!.showDialog()

       // Log.e("GetPostAPI", "" + URLHelper.UserProfile + "?device_type=android&device_id=" + device_UDID + "&device_token=" + device_token)


        utils.PrintAPI_URL(URLHelper.UserProfile, "GET")
        val jsonObjectRequest: JsonObjectRequest = object :
                JsonObjectRequest(
                        URLHelper.UserProfile,
                        null,
                        object : Response.Listener<JSONObject?> {

                            @SuppressLint("WrongConstant")
                            override fun onResponse(response: JSONObject?) {

                              //  if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                                utils.printAPI_Response(response.toString())
                                try {
                                    if(response?.optString("refferal_code").equals("null")){
                                        txt_refer_code?.text =""
                                    }else {
                                        txt_refer_code?.text = response?.optString("refferal_code")
                                    }
                                } catch (e: JSONException) {
                                    e.printStackTrace()
                                }
                            }
                        },
                        Response.ErrorListener {
                            //if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                        }) {
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                headers["X-localization"] = "en"
                headers["Content-Type"] = "application/json"
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] = "" + activity?.let {
                    SharedHelper.getKey(
                            it,
                            "token_type"
                    )
                } + " " + activity?.let { SharedHelper.getKey(it, "access_token") }
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }


    fun GetToken() {
        try {
            if (SharedHelper.getKey(requireContext(), "device_token") != "" && SharedHelper.getKey(requireContext(), "device_token") != null) {
                device_token = SharedHelper.getKey(requireContext(), "device_token")
                Log.i("TAG", "GCM Registration Token: $device_token")
            } else {
                device_token = "COULD NOT GET FCM TOKEN"
                Log.i("TAG", "Failed to complete token refresh: $device_token")
            }
        } catch (e: java.lang.Exception) {
            device_token = "COULD NOT GET FCM TOKEN"
            Log.d("TAG", "Failed to complete token refresh", e)
        }
        try {
            device_UDID = Settings.Secure.getString(activity?.contentResolver, Settings.Secure.ANDROID_ID)

            Log.i("TAG", "Device UDID:$device_UDID")
        } catch (e: java.lang.Exception) {
            device_UDID = "COULD NOT GET UDID"
            e.printStackTrace()
            Log.d("TAG", "Failed to complete device UDID")
        }
    }


    private fun callFrage(fragment: Fragment?, aBackStackName: String?) {
        try {
            (context as MainActivity).loadFragment(fragment, aBackStackName)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


}
