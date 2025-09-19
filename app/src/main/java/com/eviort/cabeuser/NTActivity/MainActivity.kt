package com.eviort.cabeuser.NTActivity

import android.Manifest
import android.app.Activity
import android.app.AlertDialog
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentSender
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.location.Location
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.text.Spannable
import android.text.SpannableString
import android.util.Log
import android.view.*
import android.widget.*
import android.widget.AdapterView.OnItemClickListener
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.*
import com.android.volley.toolbox.JsonObjectRequest
import com.eviort.cabeuser.NTAdapter.NavigationAdapter
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTCircularImageView
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTFragment.*
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTHelper.SharedHelper
import com.eviort.cabeuser.NTHelper.SharedHelper.getKey
import com.eviort.cabeuser.NTHelper.SharedHelper.putKey
import com.eviort.cabeuser.NTHelper.URLHelper
import com.eviort.cabeuser.NTModel.NavigationDataModel
import com.eviort.cabeuser.NTUtilites.CustomTypefaceSpan
import com.eviort.cabeuser.NTUtilites.GPSTracker
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.GooglePlayServicesUtil
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.*
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.tasks.Task
import com.google.android.material.navigation.NavigationView
import com.google.firebase.iid.FirebaseInstanceId
import com.squareup.picasso.Picasso
import java.util.*

class MainActivity : AppCompatActivity(), OnItemClickListener {
    var context: Context = this@MainActivity
    var activity: Activity = this@MainActivity
    var CURRENT_TAG = TAG_HOME
    private var navigationView: NavigationView? = null
    private var drawer: DrawerLayout? = null
    private var navHeader: RelativeLayout? = null
    private var imgProfile: NTCircularImageView? = null
    private var txtWebsite: TextView? = null

    private var txtCompanyName: NTTextView? = null
    private var txtName: NTBoldTextView? = null
    private val toolbar: Toolbar? = null
    private var mHandler: Handler? = null
    private var drawerToggle: ActionBarDrawerToggle? = null
    private val shouldLoadHomeFragOnBackPress = true
    var nav_header_view: View? = null
    var navListView: ListView? = null
    var layoutManager: LinearLayoutManager? = null
    private var customAdapter: CustomAdapter? = null
    var arrayList = ArrayList<NavigationDataModel>()
    var adapter: NavigationAdapter? = null
    private val mLocationRequest: LocationRequest? = null
    private val UPDATE_INTERVAL = (10 * 1000).toLong()
    private val FASTEST_INTERVAL: Long = 2000
    var msg: String? = null
    var utils = Utilities()
    var fragmentHomeback: FragmentHome? = null
    var frame1: LinearLayout? = null
    var mainLayout: LinearLayout? = null
    var errorLayout: LinearLayout? = null
    var gps: GPSTracker? = null
    var pManager: PackageManager? = null
    var mPermission = Manifest.permission.ACCESS_FINE_LOCATION
    var status = 0
    var locationReceiver: BroadcastReceiver? = null
    var logVal: String? = null
    var loadingDialog: LoadingDialog? = null
    var footer_container: LinearLayout? = null
    var supportMapFragment: SupportMapFragment? = null

    companion object {
        private const val TAG_HOME = "home"
        private const val TAG_PAYMENT = "payments"
        private const val REQUEST_CODE_PERMISSION = 2
        const val ALERT_SUCCESS = 0
        const val ALERT_ERROR = 1
        const val ALERT_WARNING = 2

    }

    //notification
    private lateinit var requestPermissionLauncher: ActivityResultLauncher<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Utilities.setLocale(this, SharedHelper.getKey(this, "lang"))
        mHandler = Handler()
        drawer = findViewById<View>(R.id.drawer_layout) as DrawerLayout
        navigationView = findViewById<View>(R.id.nav_view) as NavigationView
        mainLayout = findViewById<View>(R.id.mainActivity_mainLayout) as LinearLayout
        errorLayout = findViewById<View>(R.id.mainActivity_error_layout) as LinearLayout
        loadingDialog = LoadingDialog(this@MainActivity)
        navHeader = findViewById<View>(R.id.nav_header) as RelativeLayout
        txtCompanyName = findViewById<View>(R.id.txtCompanyName) as NTTextView
        frame1 = findViewById<View>(R.id.frame1) as LinearLayout
        //passengerDetails
        txtName = navHeader!!.findViewById<View>(R.id.usernameTxt) as NTBoldTextView
        txtWebsite = navHeader!!.findViewById<View>(R.id.status_txt) as TextView
        imgProfile = navHeader!!.findViewById<View>(R.id.img_profile) as NTCircularImageView
        nav_header_view = findViewById(R.id.nav_header_view) as View
        footer_container = findViewById<View>(R.id.footer_container) as LinearLayout
        logVal = getKey(this, "loggedIn")
        if (getKey(this, "fromnew").equals("yes")) {
            frame1!!.visibility = View.GONE

        }
        println("MainActivity logval=$logVal")

        loadHomeFragment()
        drawer!!.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED)
        fragmentHomeback = FragmentHome()
        footer_container!!.setOnClickListener {
            val downloadIntent = Intent(Intent.ACTION_VIEW, Uri.parse(URLHelper.DRIVER_APP_URL))
            startActivity(downloadIntent)
        }
        txtWebsite!!.text = resources.getString(R.string.view_profile)
        txtCompanyName!!.text = resources.getString(R.string.drive_with_aruride)
        // navigationView.setNavigationItemSelectedListener(this);
        nav_header_view!!.setOnClickListener {
            if (getKey(this@MainActivity, "loggedIn") == "true") {
                drawer!!.closeDrawers()
                val intentProfile = Intent(activity, ActivityProfile::class.java)
                intentProfile.putExtra("tag", "personal")
                startActivity(intentProfile)
            } else {
                drawer!!.closeDrawers()
                showCustomAlert(
                    context,
                    Utilities.ALERT_ERROR,
                    resources.getString(R.string.app_name),
                    "Login To Access Details."
                )
            }
        }
        try {
            FirebaseInstanceId.getInstance().instanceId.addOnSuccessListener(this@MainActivity) { instanceIdResult ->
                val newToken = instanceIdResult.token
                putKey(applicationContext, "device_token", "" + newToken)
                Log.e("newToken", newToken)
            }
            if (getKey(this@MainActivity, "loggedIn") == "true") {
                txtName!!.text = getKey(context, "user_name")
                if (getKey(context, "user_picture") != "" || getKey(
                        context,
                        "user_picture"
                    ) != URLHelper.base + "storage"
                ) {
                    Picasso.with(context)
                        .load(getKey(context, "user_picture"))
                        .placeholder(R.drawable.ic_driver) // optional
                        .error(R.drawable.ic_driver) // optional
                        .into(imgProfile)
                }
            } else {
                txtName!!.text = ""
                Picasso.with(context)
                    .load(R.drawable.ic_driver)
                    .placeholder(R.drawable.ic_driver) // optional
                    .error(R.drawable.ic_driver) // optional
                    .into(imgProfile)
            }
            navHeader!!.setOnClickListener {
                if (getKey(this@MainActivity, "loggedIn") == "true") {
                    drawer!!.closeDrawers()
                    val intentProfile = Intent(activity, ActivityProfile::class.java)
                    intentProfile.putExtra("tag", "personal")
                    startActivity(intentProfile)
                } else {
                    drawer!!.closeDrawers()
                    showCustomAlert(
                        context,
                        Utilities.ALERT_ERROR,
                        resources.getString(R.string.app_name),
                        "Login To Access Details."
                    )
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        drawer!!.fitsSystemWindows = true
        drawerToggle = ActionBarDrawerToggle(
            this,
            drawer,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawer!!.addDrawerListener(drawerToggle!!)
        drawerToggle!!.syncState()

        /*  getSupportActionBar().setDisplayHomeAsUpEnabled(true);*/pManager = packageManager
        try {
            if (ActivityCompat.checkSelfPermission(this, mPermission)
                != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this, arrayOf(mPermission),
                    REQUEST_CODE_PERMISSION
                )

                // If any permission above not allowed by user, this condition will
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        gps = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            GPSTracker(this@MainActivity)
        } else {
            GPSTracker(this@MainActivity)
        }
        if (gps!!.canGetLocation()) {
            status = GooglePlayServicesUtil
                .isGooglePlayServicesAvailable(applicationContext)
            if (status == ConnectionResult.SUCCESS) {
                val current_lattitude = gps!!.latitude
                val current_longitude = gps!!.longitude
                Log.d(
                    "dashlatlongon", "" + current_lattitude + "-"
                            + current_longitude
                )
            }
        } else {
            // gps!!.showSettingsAlert()
            /* showErrorLayout("GPS");*/
            requestDeviceLocationSettings();
        }
        val extras = intent.extras
        if (extras != null) {
            if (extras.getString("message") != null) {
                utils.showAlert(context, extras.getString("message"))
            }
            // and get whatever type user account id is
        }
        navListView = navHeader!!.findViewById(R.id.navListView)
        // navListView.setHasFixedSize(true);
        layoutManager = LinearLayoutManager(this)
        //navListView.setLayoutManager(layoutManager);

        // initArray();
        customAdapter = CustomAdapter(activity as MainActivity, data)
        navListView!!.setAdapter(customAdapter)
        navListView!!.setOnItemClickListener(this)
        /*  navListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(getApplicationContext(), arrayList.get(position).getTitle()+ " Clicked", Toast.LENGTH_SHORT).show();
            }
        });*/
        navListView!!.bringToFront()
        // setUpNavigationView();

        val actionBarDrawerToggle: ActionBarDrawerToggle = object : ActionBarDrawerToggle(
            this,
            drawer,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        ) {
            override fun onDrawerClosed(drawerView: View) {
                // Code here will be triggered once the drawer closes as we dont want anything to happen so we leave this blank
                super.onDrawerClosed(drawerView)
            }

            override fun onDrawerOpened(drawerView: View) {
                // Code here will be triggered once the drawer open as we dont want anything to happen so we leave this blank
                super.onDrawerOpened(drawerView)
                passengerDetails
                //loadNavHeader();
            }
        }

        // Sets up permissions request launcher.
        requestPermissionLauncher =
            registerForActivityResult(ActivityResultContracts.RequestPermission()) {
                //   refreshUI()
                if (it) {
                    // showDummyNotification()
                    loadHomeFragment()
                } else {
                    /*Snackbar.make(
                            findViewById<View>(android.R.id.content).rootView,
                            "Please grant Notification permission from App Settings",
                            Snackbar.LENGTH_LONG
                    ).show()*/
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
    }

    override fun onPause() {
        passengerDetails
        super.onPause()
    }

    override fun onResume() {
        super.onResume()
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        passengerDetails
    }

    private fun onLocationChanged(lastLocation: Location) {
        msg = "Updated Location: " +
                java.lang.Double.toString(lastLocation.latitude) + "," +
                java.lang.Double.toString(lastLocation.longitude)

        /* Log.d(" app lng","" + msg);
        Toast.makeText(getApplicationContext(),msg,Toast.LENGTH_SHORT).show();*/
        // You can now create a LatLng Object for use with maps
    }

    fun showLogoutDialog() {
        val builder3 = AlertDialog.Builder(this@MainActivity)
        val inflater3 = getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val layout3 = inflater3.inflate(R.layout.layout_alert, null)
        builder3.setCancelable(false)
        builder3.setView(layout3)
        builder3.create()
        val alertDialog3 = builder3.create()
        val tv_alert_title = layout3.findViewById<View>(R.id.tv_alert_title) as NTTextView
        val tv_alert_desc = layout3.findViewById<View>(R.id.tv_alert_desc) as NTTextView
        val tv_alert_okBtn = layout3.findViewById<View>(R.id.tv_alert_okBtn) as NTTextView
        val tv_alert_noBtn = layout3.findViewById<View>(R.id.tv_alert_noBtn) as NTTextView
        tv_alert_title.text = resources.getString(R.string.alert_logout_title)
        tv_alert_desc.text = resources.getString(R.string.logout_alert)
        tv_alert_okBtn.text = resources.getString(R.string.ok)
        tv_alert_noBtn.text = resources.getString(R.string.cancel)
        tv_alert_okBtn.setOnClickListener {
            putKey(activity, "loggedIn", "false")
            logout()
            alertDialog3.dismiss()
        }
        tv_alert_noBtn.setOnClickListener { alertDialog3.dismiss() }
        alertDialog3.requestWindowFeature(Window.FEATURE_NO_TITLE)
        alertDialog3.window!!.attributes.windowAnimations = R.style.dialog_animation
        alertDialog3.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        alertDialog3.show()
    }

    private fun logout() {
        if (loadingDialog != null) loadingDialog!!.showDialog()
        Utilities.PrintAPI_URL(URLHelper.LOGOUT, "GET")
        val jsonObjectRequest: JsonObjectRequest = object :
            JsonObjectRequest(Method.GET, URLHelper.LOGOUT, null, Response.Listener { response ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                Utilities.printAPI_Response(response.toString())

                //LocationServices.getFusedLocationProviderClient(activity).removeLocationUpdates()
                putKey(activity, "loggedIn", "false")
                val beginIntent = Intent(activity, ActivityBegin::class.java)
                beginIntent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK or
                        Intent.FLAG_ACTIVITY_NEW_TASK
                startActivity(beginIntent)
            }, Response.ErrorListener { error ->
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                try {
                    if (error is TimeoutError) {
                        Toast.makeText(
                            activity,
                            activity.getString(R.string.error_network_timeout),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is NoConnectionError) {
                        Toast.makeText(
                            activity,
                            activity.getString(R.string.error_no_network),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is AuthFailureError) {
                        //   Toast.makeText(activity, activity.getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
                    } else if (error is ServerError) {
                        // Toast.makeText(activity, activity.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                    } else if (error is NetworkError) {
                        Toast.makeText(
                            activity,
                            activity.getString(R.string.error_network),
                            Toast.LENGTH_LONG
                        ).show()
                    } else if (error is ParseError) {
                        //  Toast.makeText(activity, activity.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
                    } else {
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(
                        activity,
                        resources.getString(R.string.something_went_wrong),
                        Toast.LENGTH_LONG
                    ).show()
                }
            }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                headers["X-localization"] = SharedHelper.getKey(context!!, "lang")!!
                headers["Content-Type"] = "application/json"
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] =
                    "" + getKey(activity, "token_type") + " " + getKey(activity, "access_token")
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    fun loadHomeFragment() {

        if (supportFragmentManager.findFragmentByTag(CURRENT_TAG) != null) {
            drawer!!.closeDrawers()
            // show or hid the fab button
            return
        }

        val mPendingRunnable = Runnable { // update the main content by replacing fragments
            val fragment: Fragment = FragmentHome()
            // loadFragment(fragment, "Home");
            val transaction = supportFragmentManager.beginTransaction()
            transaction.add(R.id.frame, fragment)
            transaction.addToBackStack("Home")
            transaction.commit()
            errorLayout!!.visibility = View.GONE
        }

        // If mPendingRunnable is not null, then add to the message queue
        if (mPendingRunnable != null) {
            mHandler!!.post(mPendingRunnable)
        }
        drawer!!.closeDrawers()
        //invalidateOptionsMenu();
    }

    fun requestDeviceLocationSettings() {
        val locationRequest = LocationRequest.create().apply {
            interval = 10000
            fastestInterval = 5000
            priority = LocationRequest.PRIORITY_HIGH_ACCURACY
        }

        val builder = LocationSettingsRequest.Builder()
            .addLocationRequest(locationRequest)

        val client: SettingsClient = LocationServices.getSettingsClient(this)
        val task: Task<LocationSettingsResponse> = client.checkLocationSettings(builder.build())

        task.addOnSuccessListener { locationSettingsResponse ->
            // All location settings are satisfied. The client can initialize
            // location requests here.
            // ...
            val state = locationSettingsResponse.locationSettingsStates

            val label =
                "GPS >> (Present: ${state!!.isGpsPresent}  | Usable: ${state.isGpsUsable} ) \n\n" +
                        "Network >> ( Present: ${state!!.isNetworkLocationPresent} | Usable: ${state.isNetworkLocationUsable} ) \n\n" +
                        "Location >> ( Present: ${state!!.isLocationPresent} | Usable: ${state.isLocationUsable} )"
            Log.e("status", "" + "success_location")
            loadHomeFragment()
        }

        task.addOnFailureListener { exception ->
            if (exception is ResolvableApiException) {
                // Location settings are not satisfied, but this can be fixed
                // by showing the user a dialog.
                try {
                    // Show the dialog by calling startResolutionForResult(),
                    // and check the result in onActivityResult().
                    exception.startResolutionForResult(
                        this@MainActivity,
                        100
                    )
                } catch (sendEx: IntentSender.SendIntentException) {
                    // Ignore the error.
                    // textView.text = sendEx.message.toString()
                }
            }
        }
    }

    private fun applyFontToMenuItem(mi: MenuItem) {
        //Typeface font = Typeface.createFromAsset(getAssets(), "fonts/OpenSans-Regular.ttf");
        val customFont = ResourcesCompat.getFont(applicationContext, R.font.opensregular)
        val mNewTitle = SpannableString(mi.title)
        mNewTitle.setSpan(
            CustomTypefaceSpan("", customFont),
            0,
            mNewTitle.length,
            Spannable.SPAN_INCLUSIVE_INCLUSIVE
        )
        mi.title = mNewTitle
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        val id = item.itemId
        return if (id == R.id.action_settings) {
            true
        } else super.onOptionsItemSelected(item)
    }

    override fun onBackPressed() {
        if (fragmentManager.backStackEntryCount > 0) {
            fragmentManager.popBackStack()
        } else {
            try {
                val aCount = supportFragmentManager.backStackEntryCount
                val aBackStack = supportFragmentManager.getBackStackEntryAt(aCount - 1).name
                println("BACK STACK : $aBackStack")
                try {
                    if (aBackStack == "Payment") {
                        super.onBackPressed()
                        // loadFragment(new FragmentHome(), "Home");
                    } else if (aBackStack == "Home") {
                        return
                    } else if (aBackStack == "Address List") {
                        loadFragment(FragmentHome(), "Home")
                    } else {
                        // FragmentHome.llbottomsheet!!.visibility = View.VISIBLE
                        //  FragmentHome.llbottomsheet!!.gravity = Gravity.TOP
                        super.onBackPressed()
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadFragment(fragment: Fragment?, aBackstack: String?) {
        val fragmentHome = FragmentHome()
        val ft = supportFragmentManager.beginTransaction()
        //ft.hide(getSupportFragmentManager().findFragmentByTag("Home"));
        ft.hide(fragmentHome)
        ft.replace(R.id.frame, fragment!!)
        ft.addToBackStack(aBackstack)
        ft.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN)
        ft.commit()
    }


    fun showCustomAlert(context: Context, msg_type: Int, title: String?, desc: String) {
// public void showCustomAlert(Context context,String msg_type,String msg,String desc){
        val builder = androidx.appcompat.app.AlertDialog.Builder(context)
        // Get the layout inflater
        val inflater = context.getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val layout = inflater.inflate(R.layout.layout_custom_alert, null)
        builder.setCancelable(false)
        builder.setView(layout)
        builder.create()
        val alertDialog = builder.create()
        val imageView = layout.findViewById<View>(R.id.alert_image) as ImageView
        val alert_title = layout.findViewById<View>(R.id.alert_title) as NTBoldTextView
        val alert_desc = layout.findViewById<View>(R.id.alert_desc) as NTTextView
        val btnOk = layout.findViewById<View>(R.id.btnOk) as NTBoldTextView
        var res: Drawable? = null
        when (msg_type) {
            ALERT_ERROR -> {
                alert_title.setTextColor(context.resources.getColor(R.color.red))
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    res = context.getDrawable(R.drawable.icon_error)
                }
            }

            ALERT_WARNING -> {
                alert_title.setTextColor(context.resources.getColor(R.color.quantum_yellow))
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    res = context.getDrawable(R.drawable.icon_warning)
                }
            }

            ALERT_SUCCESS -> {
                alert_title.setTextColor(context.resources.getColor(R.color.green))
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    res = context.getDrawable(R.drawable.icon_success)
                }
            }
        }
        imageView.setImageDrawable(res)

        alert_title.text = title
        alert_desc.text = desc
        btnOk.setOnClickListener {
            if (desc == "Login To Access Details.") {
                val signInIntent = Intent(this@MainActivity, ActivitySignIn::class.java)
                startActivity(signInIntent)
                overridePendingTransition(R.anim.slide_in, R.anim.slide_out)
            }
            alertDialog.dismiss()
        }
        alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        alertDialog.window!!.attributes.windowAnimations = R.style.dialog_animation
        // alertDialog.getWindow().addFlags(WindowManager.LayoutParams.DIM_AMOUNT_CHANGED);
        alertDialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        alertDialog.show()
    }// optional

    // optional
    // optional
    // optional
    private val passengerDetails: Unit
        private get() {
            Utilities.PrintAPI_URL(URLHelper.GET_PROFILE_DETAILS, "GET")
            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(
                URLHelper.GET_PROFILE_DETAILS,
                null,
                Response.Listener { response ->
                    Utilities.printAPI_Response(response.toString())
                    if (response != null) {
                        putKey(context, "loggedIn", "true")
                        putKey(context, "wallet_balance", response.optString("wallet_balance"))
                        putKey(context, "user_name", response.optString("first_name"))
                        putKey(context, "user_mail", response.optString("email"))
                        putKey(context, "user_mobile", response.optString("mobile"))
                        putKey(context, "user_gender", response.optString("gender"))
                        putKey(context, "user_picture", response.optString("picture"))
                        putKey(context, "currency", response.optString("currency"))
                        putKey(context, "contact_number", response.optString("contact_number"))
                        if (getKey(this@MainActivity, "loggedIn") == "true") {
                            txtName!!.text = getKey(context, "user_name")
                            if (getKey(context, "user_picture") != "" || getKey(
                                    context,
                                    "user_picture"
                                ) != URLHelper.base + "storage"
                            ) {
                                Picasso.with(context)
                                    .load(getKey(context, "user_picture"))
                                    .placeholder(R.drawable.ic_driver) // optional
                                    .error(R.drawable.ic_driver) // optional
                                    .into(imgProfile)
                            }
                        } else {
                            txtName!!.text = ""
                            Picasso.with(context)
                                .load(R.drawable.ic_driver)
                                .placeholder(R.drawable.ic_driver) // optional
                                .error(R.drawable.ic_driver) // optional
                                .into(imgProfile)
                        }
                    }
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
                            //   Toast.makeText(context, context.getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
                        } else if (error is ServerError) {
                            //   Toast.makeText(context, context.getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
                        } else if (error is NetworkError) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.error_network),
                                Toast.LENGTH_LONG
                            ).show()
                        } else if (error is ParseError) {
//                        Toast.makeText(context, context.getString(R.string.error_parse), Toast.LENGTH_LONG).show()
                        } else {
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
                    headers["X-localization"] = SharedHelper.getKey(activity!!, "lang")!!
                    headers["Content-Type"] = "application/json"
                    headers["X-Requested-With"] = "XMLHttpRequest"
                    headers["Authorization"] =
                        "" + getKey(context, "token_type") + " " + getKey(context, "access_token")
                    return headers
                }
            }
            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
        }
    val data: List<NavigationDataModel>
        get() {
            val data: MutableList<NavigationDataModel> = ArrayList()
            val icons = intArrayOf(
                R.drawable.pro_yourtrips,
                R.drawable.pro_promocode,
                R.drawable.pro_payment,
                R.drawable.pro_wallet,
                R.drawable.pro_emergency,
                R.drawable.pro_settings,
                R.drawable.pro_language,
                R.drawable.pro_refer,
                R.drawable.pro_favadd,
                R.drawable.support,
                R.drawable.pro_notification,
                R.drawable.pro_logout
            )
            val titles = arrayOf(
                activity.resources.getString(R.string.action_trips),
                activity.resources.getString(R.string.action_promocode),
                activity.resources.getString(R.string.action_payment),
                activity.resources.getString(R.string.action_wallet),
                activity.resources.getString(R.string.action_emergency_contact),
                activity.resources.getString(R.string.action_settings),
//                    activity.resources.getString(R.string.action_language),
                activity.resources.getString(R.string.action_refer_earn),
                activity.resources.getString(R.string.action_favorite),
                activity.resources.getString(R.string.action_support),
                activity.resources.getString(R.string.action_notification),
                activity.resources.getString(R.string.action_logout)
            )
            var i = 0
            while (i < titles.size && i < icons.size) {
                val current = NavigationDataModel()
                current.icon = icons[i]
                current.title = titles[i]
                data.add(current)
                i++
            }
            return data
        }

    override fun onItemClick(parent: AdapterView<*>?, view: View, position: Int, id: Long) {
        when (position) {
            0 -> if (getKey(this@MainActivity, "loggedIn") == "false") {
                drawer!!.closeDrawers()
                showCustomAlert(
                    context,
                    Utilities.ALERT_ERROR,
                    resources.getString(R.string.app_name),
                    "Login To Access Details."
                )
            } else {
                drawer!!.closeDrawers()
                //FragmentHome.llbottomsheet!!.visibility = View.VISIBLE
                //  FragmentHome.llbottomsheet!!.gravity = Gravity.TOP
                //  BottomSheetBehavior.from(FragmentHome.homeBottomsheet).setState(BottomSheetBehavior.STATE_SETTLING);
                loadFragment(FragmentHistory(), "History")
            }

            1 -> if (getKey(this@MainActivity, "loggedIn") == "false") {
                drawer!!.closeDrawers()
                showCustomAlert(
                    context,
                    Utilities.ALERT_ERROR,
                    resources.getString(R.string.app_name),
                    "Login To Access Details."
                )
            } else {
                drawer!!.closeDrawers()
                loadFragment(FragmentOffers(), "Offers")
            }

            2 -> if (getKey(this@MainActivity, "loggedIn") == "false") {
                drawer!!.closeDrawers()
                showCustomAlert(
                    context,
                    Utilities.ALERT_ERROR,
                    resources.getString(R.string.app_name),
                    "Login To Access Details."
                )
            } else {
                drawer!!.closeDrawers()
                loadFragment(FragmentNavigationPayment(), "payment")
            }

            3 -> {
                drawer!!.closeDrawers()
                loadFragment(FragmentEarnings(), "Wallet")
            }

            4 -> {
                drawer!!.closeDrawers()
                loadFragment(FragmentEmergencyContact(), "Emergency")
            }

            5 -> {
                drawer!!.closeDrawers()
                loadFragment(FragmentAbout(), "About")
            }
            /*6-> {
                drawer!!.closeDrawers()
                loadFragment(FragmentLanguage(), "Language")
            }*/
            6 -> {
                drawer!!.closeDrawers()
                loadFragment(FragmentRefer(), "Refer")
            }
//            8 -> {
//                drawer!!.closeDrawers()
//                loadFragment(FragmentSupport(), "Support")
//            }
            7 -> {
                drawer!!.closeDrawers()
                loadFragment(FragmentListAddress(), "List Address")
            }

            8 -> {
                drawer!!.closeDrawers()
                loadFragment(FragmentSupport(), "Support")
            }

            9 -> {
                drawer!!.closeDrawers()
                loadFragment(FragmentNotification(), "Notification")
            }

            10 -> {
                drawer!!.closeDrawers()
                showLogoutDialog()
            }

            else -> {
            }
        }
        //  loadHomeFrgment();
    }

    inner class CustomAdapter(val activity: MainActivity, var items: List<NavigationDataModel>) :
        BaseAdapter() {
        override fun getCount(): Int {
            return items.size
        }

        override fun getItem(i: Int): Any {
            return items[i]
        }

        override fun getItemId(i: Int): Long {
            return 0
        }

        override fun getView(i: Int, view: View?, viewGroup: ViewGroup): View {
            val v = LayoutInflater.from(activity).inflate(R.layout.custom_tv, null)
            val icon = v.findViewById<ImageView>(R.id.navIcon)
            val text = v.findViewById<TextView>(R.id.navTitle)
            icon.setImageResource(items[i].icon)
            text.text = items[i].title
            //event handling code can be done here
            return v
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        when (requestCode) {
            REQUEST_CODE_PERMISSION -> if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // loadHomeFragment()
                if (ContextCompat.checkSelfPermission(
                        this,
                        Manifest.permission.POST_NOTIFICATIONS,
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    loadHomeFragment()
                } else {
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            } else {
                // Permission Denied
                /* Toast.makeText(this, "your message", Toast.LENGTH_SHORT)
                         .show()*/
                try {
                    if (ActivityCompat.checkSelfPermission(this, mPermission)
                        != PackageManager.PERMISSION_GRANTED
                    ) {
                        ActivityCompat.requestPermissions(
                            this, arrayOf(mPermission),
                            REQUEST_CODE_PERMISSION
                        )

                        // If any permission above not allowed by user, this condition will
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            else -> super.onRequestPermissionsResult(requestCode, permissions!!, grantResults)
        }
    }
}