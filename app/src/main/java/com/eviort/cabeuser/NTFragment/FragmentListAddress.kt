package com.eviort.cabeuser.NTFragment


import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Rect
import android.location.Address
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Build
import android.os.Bundle
import android.os.Looper
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.*
import android.view.inputmethod.InputMethodManager
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.*
import com.android.volley.toolbox.JsonObjectRequest
import com.eviort.cabeuser.Helper.KURLHelper
import com.eviort.cabeuser.NTActivity.MainActivity
import com.eviort.cabeuser.NTAdapter.PlaceSearchAdapter
import com.eviort.cabeuser.NTApplication
import com.eviort.cabeuser.NTApplication.trimMessage
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.KSharedHelper
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTRetrofit.AddAddressApi
import com.eviort.cabeuser.NTUtilites.*
import com.eviort.cabeuser.R
import com.google.android.gms.location.*
import com.google.android.gms.maps.*
import com.google.android.gms.maps.GoogleMap.OnCameraMoveListener
import com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
import com.google.android.gms.maps.model.*
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.widget.Autocomplete
import com.google.android.libraries.places.widget.AutocompleteActivity
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode
import com.google.gson.Gson
import com.google.gson.JsonObject
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.*


class FragmentListAddress : Fragment(), OnMapReadyCallback, OnMarkerDragListener,
    OnCameraMoveListener {
    var home_txt_address: NTTextView? = null
    var work_txt_address: NTTextView? = null
    var work_little: NTBoldTextView? = null
    var home_little: NTBoldTextView? = null
    var add_work: NTBoldTextView? = null
    var add_home: NTBoldTextView? = null
    var work_delete: NTTextView? = null
    var home_delete: NTTextView? = null

    companion object {

        var instance: FragmentListAddress? = null
        fun newInstance(): FragmentListAddress {
            return FragmentListAddress()
        }
    }

    var txtPickLocation: NTBoldTextView? = null
    var ll_home: TableLayout? = null
    var ll_work: TableLayout? = null

    var ll_add_work: TableLayout? = null
    var ll_add_home: TableLayout? = null


    var mapLayout: FrameLayout? = null
    var add_address: LinearLayout? = null

    var utils = KUtilities()
    var SharedHelper: KSharedHelper = KSharedHelper()
    var URLHelper: KURLHelper = KURLHelper()
    var loadingDialog: LoadingDialog? = null

    var img_exit: ImageView? = null
    var alertDialog: AlertDialog? = null
    var replace_alert: android.app.AlertDialog? = null

    var search_place_recyclerView: RecyclerView? = null
    var ll_errorLayout: LinearLayout? = null
    var placesearchAdapter: PlaceSearchAdapter? = null

    // var lister = SearchListener { position: String?, Value: String?, lat: String?, Long: String? -> this.SearchClick(position, Value, lat, Long) }
    var home_address: String? = null
    var home_latitude: String? = null
    var home_longitiude: String? = null
    var home_address_id: String? = null

    var work_address_id: String? = null
    var work_address: String? = null
    var work_latitude: String? = null
    var work_longitiude: String? = null
    var status: String? = null

    private lateinit var mMap: GoogleMap
    private val LOCATION_PERMISSION_REQUEST_CODE = 1
    var AUTOCOMPLETE_REQUEST_CODE_HOME = 1
    var AUTOCOMPLETE_REQUEST_CODE_WORK = 2

    var placeFields: List<Place.Field>? = null

    lateinit var mFusedLocationClient: FusedLocationProviderClient

    var mapFragment: SupportMapFragment? = null
    private val sourceMarker: Marker? = null
    var source_address: kotlin.String? = ""
    var source_lat: kotlin.String? = ""
    var source_lng: kotlin.String? = ""

    var current_address: kotlin.String? = ""
    var current_lat: kotlin.String? = ""
    var current_lng: kotlin.String? = ""


    var btnDone: NTButton? = null
    var cmPosition: CameraPosition? = null
    var zoomValue = 16.0f


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        // Inflate the layout for this fragment
        val view = inflater?.inflate(
            R.layout.fragment_list_address,
            container, false
        )
        view!!.isFocusableInTouchMode = true
        view!!.requestFocus()
        view!!.setOnKeyListener(View.OnKeyListener { v, keyCode, event ->
            if (event.action == KeyEvent.ACTION_DOWN) {
                if (keyCode == KeyEvent.KEYCODE_BACK) {
                    return@OnKeyListener true
                }
            }
            false
        })
        Initialization(view)

        //permission to access location
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && activity?.let {
                ActivityCompat.checkSelfPermission(
                    it,
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            } !== PackageManager.PERMISSION_GRANTED) {
            // Android M Permission check
            requestPermissions(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1)
        } else {
            initMap()
            MapsInitializer.initialize(requireActivity())
        }

        return view
    }


    fun initMap() {
        val fm = childFragmentManager
        mapFragment = fm.findFragmentById(R.id.provider_map) as SupportMapFragment?
        mapFragment!!.getMapAsync(this)
    }

    fun setupMap() {
        if (mMap != null) {
//            mMap.setMyLocationEnabled(true);
//            mMap.getUiSettings().setMyLocationButtonEnabled(true);
            mMap.uiSettings.isCompassEnabled = false
            mMap.isBuildingsEnabled = true
            mMap.setOnMarkerDragListener(this)
            mMap.setOnCameraMoveListener(this)
            mMap.uiSettings.isRotateGesturesEnabled = false
            mMap.uiSettings.isTiltGesturesEnabled = false
        }
    }


    fun Initialization(view: View) {

        img_exit = view.findViewById(R.id.img_exit) as? ImageView
        home_txt_address = view.findViewById<View>(R.id.home_txt_address) as NTTextView
        work_txt_address = view.findViewById<View>(R.id.work_txt_address) as NTTextView
        work_little = view.findViewById<View>(R.id.work_little) as NTBoldTextView
        home_little = view.findViewById<View>(R.id.home_little) as NTBoldTextView

        add_home = view.findViewById<View>(R.id.add_home) as NTBoldTextView
        add_work = view.findViewById<View>(R.id.add_work) as NTBoldTextView

        home_delete = view.findViewById<View>(R.id.home_delete) as NTTextView
        work_delete = view.findViewById<View>(R.id.work_delete) as NTTextView
        txtPickLocation = view.findViewById<View>(R.id.txtPickLocation) as NTBoldTextView

        ll_home = view.findViewById<View>(R.id.ll_home) as TableLayout
        ll_work = view.findViewById<View>(R.id.ll_work) as TableLayout
        ll_add_home = view.findViewById<View>(R.id.ll_add_home) as TableLayout
        ll_add_work = view.findViewById<View>(R.id.ll_add_work) as TableLayout

        btnDone = view.findViewById(R.id.btnDone) as NTButton
        mapLayout = view.findViewById(R.id.mapLayout) as FrameLayout
        add_address = view.findViewById(R.id.add_address) as LinearLayout

        loadingDialog = LoadingDialog(requireActivity())
        Onclick()
        getAddressList()
        mFusedLocationClient =
            activity?.let { LocationServices.getFusedLocationProviderClient(it) }!!
        getLastLocation()
    }

    fun Onclick() {
        img_exit?.setOnClickListener(clickListener)
        home_delete?.setOnClickListener(clickListener)
        work_delete?.setOnClickListener(clickListener)
        ll_work?.setOnClickListener(clickListener)
        ll_home?.setOnClickListener(clickListener)
        txtPickLocation?.setOnClickListener(clickListener)
        btnDone?.setOnClickListener(clickListener)

    }


    val clickListener = View.OnClickListener { view ->

        when (view.getId()) {
            R.id.btnDone -> Done()
            R.id.ll_work -> {
                ll_work()
                ll_work!!.isEnabled = false
            }

            R.id.ll_home -> {
                ll_home()
                ll_home!!.isEnabled = false

            }

            R.id.home_delete -> home_address_id?.let { Delete(it) }
            R.id.work_delete -> work_address_id?.let { Delete(it) }
            R.id.img_exit -> Back_Arrow()


        }
    }

    fun ll_home() {
        SearchAlert("Home")
    }


    fun ll_work() {
        SearchAlert("Work")
    }


    private fun openAutoCompleteLocation(loc: String) {
        status = loc
        if (!Places.isInitialized()) {
            // Places.initialize(requireActivity(), SharedHelper.getKey(requireContext(), "map_key")!!)
        }
        placeFields = Arrays.asList(Place.Field.ADDRESS, Place.Field.LAT_LNG)
        val intent = Autocomplete.IntentBuilder(
            AutocompleteActivityMode.FULLSCREEN, placeFields as MutableList<Place.Field>
        ) //                .setTypeFilter(TypeFilter.ADDRESS)
            //                .setCountry("in")
            //                .setCountry("br")
            .build(requireActivity())
        if (loc.equals("home", ignoreCase = true)) {
            startActivityForResult(intent, AUTOCOMPLETE_REQUEST_CODE_HOME)
        } else if (loc.equals("work", ignoreCase = true)) {
            startActivityForResult(intent, AUTOCOMPLETE_REQUEST_CODE_WORK)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == AUTOCOMPLETE_REQUEST_CODE_HOME) {
            if (resultCode == Activity.RESULT_OK) {
                val place = Autocomplete.getPlaceFromIntent(data!!)
                //                getAddressFromPlaceId(place.getId(), "source");
//                srcLocChanged = true;
                //    home_txt_address?.setText(place.address.toString())
                home_address = place.address.toString()

                home_latitude = place.latLng!!.latitude.toString() + ""
                home_longitiude = place.latLng!!.longitude.toString() + ""

                AddAddress(home_address!!, home_latitude!!, home_longitiude!!, status)

                /*      SharedHelper.putKey(requireActivity(), "s_address", home_address)
                    SharedHelper.putKey(requireActivity(), "s_latitude", home_latitude)
                    SharedHelper.putKey(requireActivity(), "s_longitude", home_longitiude)*/
                //                Log.i("TAG", "Place: " + place.getName() + ", " + place.getId());
            } else if (resultCode == AutocompleteActivity.RESULT_ERROR) {
                // TODO: Handle the error.
                val status = Autocomplete.getStatusFromIntent(data!!)
                //                srcLocChanged = false;
                Log.i("TAG", status.statusMessage!!)
            } else if (resultCode == Activity.RESULT_CANCELED) {
                // The user canceled the operation.
            }
        } else if (requestCode == AUTOCOMPLETE_REQUEST_CODE_WORK) {
            if (resultCode == Activity.RESULT_OK) {
                val place = Autocomplete.getPlaceFromIntent(data!!)
                //                getAddressFromPlaceId(place.getId(), "source");
//                srcLocChanged = true;
                work_txt_address?.setText(place.address.toString())
                work_txt_address?.setText(place.address.toString())
                work_address = place.address.toString()
                //sourceLatLng = place.latLng
                work_latitude = place.latLng!!.latitude.toString() + ""
                work_longitiude = place.latLng!!.longitude.toString() + ""
                AddAddress(work_address!!, work_latitude!!, work_longitiude!!, status)

            } else if (resultCode == AutocompleteActivity.RESULT_ERROR) {
                // TODO: Handle the error.
                val status = Autocomplete.getStatusFromIntent(data!!)
                //                srcLocChanged = false;
                Log.i("TAG", status.statusMessage!!)
            } else if (resultCode == Activity.RESULT_CANCELED) {
                // The user canceled the operation.
            }

        }
    }


    fun Back_Arrow() {
        /* loadingDialog = LoadingDialog(activity)
         if (loadingDialog != null) loadingDialog.showDialog()*/
        // callFrage(FragmentHome(), "Home")
        requireActivity().onBackPressed()
    }

    fun SearchAlert(desc: String) {
        val builder =
            androidx.appcompat.app.AlertDialog.Builder(requireActivity(), R.style.DialogTheme)
        // Get the layout inflater
        val inflater =
            requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val layout = inflater.inflate(R.layout.fragment_search, null)
        builder.setCancelable(false)
        builder.setView(layout)
        builder.create()
        alertDialog = builder.create()
        alertDialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        val wmlp: WindowManager.LayoutParams = alertDialog!!.getWindow()!!.getAttributes()
        wmlp.gravity = Gravity.TOP
        val search_places = layout.findViewById<View>(R.id.search_places) as EditText
        val img_exit = layout.findViewById<View>(R.id.img_exit) as ImageView

        search_place_recyclerView =
            layout.findViewById<View>(R.id.search_place_recyclerView) as RecyclerView
        ll_errorLayout = layout.findViewById<View>(R.id.ll_errorLayout) as LinearLayout


        img_exit.setOnClickListener {
            alertDialog?.dismiss()
            ll_home!!.isEnabled = true
            ll_work!!.isEnabled = true
        }
        try {
            alertDialog?.setOnCancelListener(DialogInterface.OnCancelListener { alertDialog?.dismiss() })
            search_places.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                    if (search_places.text.toString().isEmpty()) {
                        search_place_recyclerView!!.visibility = View.GONE
                        //  getPlaces(search_places.text.toString(), desc)
                        // ll_errorLayout?.setVisibility(View.GONE)
                    } else {
                        if (search_places.text.toString().length > 3) {
                            search_place_recyclerView!!.visibility = View.VISIBLE
                            getPlaces(search_places.text.toString(), desc)
                        }
                    }
                }

                override fun afterTextChanged(s: Editable) {}
            })
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
        alertDialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
        alertDialog!!.getWindow()!!.getAttributes().windowAnimations = R.style.dialog_animation
        alertDialog!!.getWindow()!!.setBackgroundDrawableResource(android.R.color.transparent)
        alertDialog!!.show()
    }

    fun getPlaces(searchPlaces: String, desc: String) {
        // val URl = "https://maps.googleapis.com/maps/api/place/autocomplete/json?input=" + searchPlaces + "&sensor=true&key=" + SharedHelper.getKey(requireContext(), "map_key")
        val URl =
            "https://maps.googleapis.com/maps/api/place/autocomplete/json?input=" + searchPlaces + "&sensor=true&key=" + resources.getString(
                R.string.google_map_api
            )
        Utilities.printAPI_Response("$URl GET")
        val `object` = JSONObject()
        val jsonObjectRequest: JsonObjectRequest =
            object : JsonObjectRequest(Method.GET, URl, `object`, Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                try {
                    val place_array = response.getJSONArray("predictions")
                    Utilities.printAPI_Response("place_array = " + place_array.toString() + "" + "place_array = " + place_array.length())
                    if (place_array.length() > 1) {
                        Utilities.printAPI_Response("place_array = " + place_array.toString() + "" + "place_array = " + place_array.length())
                        search_place_recyclerView!!.visibility = View.VISIBLE
                        ll_errorLayout!!.visibility = View.GONE
                        val mLayoutManager: RecyclerView.LayoutManager =
                            LinearLayoutManager(activity)
                        search_place_recyclerView!!.layoutManager = mLayoutManager
                        placesearchAdapter = PlaceSearchAdapter(
                            place_array,
                            desc,
                            alertDialog,
                            activity,
                            search_place_recyclerView,
                            "List",
                            "addressID",
                            object : PlaceSearchAdapter.PlacesClickListener {
                                override fun onBtnClick(
                                    PLACE_ID: String,
                                    desc: String?,
                                    address: String
                                ) {
                                    hidekeyboard()
                                    getPlacesFetched(PLACE_ID, desc, address)
                                }
                            })
                        search_place_recyclerView!!.adapter = placesearchAdapter
                    } else {
                        search_place_recyclerView!!.visibility = View.VISIBLE
                        //ll_errorLayout!!.visibility = View.GONE
                    }
                } catch (e: java.lang.Exception) {
                    e.printStackTrace()
                }
            }, Response.ErrorListener { error -> //hideLoadingDialog();
                var json: String? = null
                var Message: String
                val response = error.networkResponse
                if (response != null && response.data != null) {
                    try {
                        search_place_recyclerView!!.visibility = View.GONE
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
                        } else if (response.statusCode == 422) {
                            json = trimMessage(String(response.data))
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
                    if (error is NoConnectionError) {
                        displayMessage(getString(R.string.oops_connect_your_internet))
                    } else if (error is NetworkError) {
                        displayMessage(getString(R.string.oops_connect_your_internet))
                    } else if (error is TimeoutError) {
                    }
                }
            }) {
                @Throws(AuthFailureError::class)
                override fun getHeaders(): Map<String, String> {
                    val headers = HashMap<String, String>()
                    //                headers.put("X-localization", SharedHelper.getKey(context, "lang"));
//                headers.put("X-Requested-With", "XMLHttpRequest");
//                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " "
//                        + SharedHelper.getKey(context, "access_token"));
//                utils.print("authoization", "" + SharedHelper.getKey(context, "token_type") + " "
//                        + SharedHelper.getKey(context, "access_token"));
                    Utilities.print("authoization", headers.toString())
                    return headers
                }
            }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    fun displayMessage(toastString: String?) {
        utils.dispalyDialog(activity, resources.getString(R.string.app_name), toastString)
    }

    private fun callFrage(fragment: Fragment?, aBackStackName: String?) {
        try {
            (context as MainActivity).loadFragment(fragment, aBackStackName)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


    /** Replace ALert Dialog */

    private fun replace_alertDialog(status: String) {
        val builder4 = android.app.AlertDialog.Builder(context)
        val inflater4 =
            context?.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val layout4: View = inflater4.inflate(
            R.layout.fragment_replace_saved_address, null
        )
        builder4.setCancelable(false)
        builder4.setView(layout4)
        builder4.create()
        replace_alert = builder4.create()


        var text_desc = layout4?.findViewById(R.id.text_desc) as? NTTextView
        var txt_cancel = layout4?.findViewById(R.id.txt_cancel) as? NTTextView
        var txt_replace = layout4?.findViewById(R.id.txt_replace) as? NTTextView
        if (status.equals("Work")) {
            text_desc?.text = "The Current Address " + status + " is " + work_address
        } else {
            text_desc?.text = "The Current Address " + status + " is " + home_address
        }

        txt_cancel?.setOnClickListener({ replace_alert?.dismiss() })
        txt_replace?.setOnClickListener({
            replace_alert?.dismiss()
            val fragment: Fragment = FragmentEditAddress()
            val b = Bundle()
            if (status.equals("Work")) {
                b.putString("lat", work_latitude)
                b.putString("lng", work_longitiude)
                b.putString("save_as", "Work")
                b.putString("address", work_address)
                b.putString("id", work_address_id)
            } else if (status.equals("Home")) {
                b.putString("lat", home_latitude)
                b.putString("lng", home_longitiude)
                b.putString("save_as", "Home")
                b.putString("address", home_address)
                b.putString("id", home_address_id)
            }

            fragment.arguments = b
            callFrage(fragment, "Edit Address")
        })


        replace_alert?.requestWindowFeature(Window.FEATURE_NO_TITLE)
        //  replace_alert?.window!!.attributes.windowAnimations = R.style.dialog_animation
        replace_alert?.window!!.setBackgroundDrawableResource(android.R.color.transparent)
        replace_alert?.show()



        replace_alert?.window?.decorView?.addOnLayoutChangeListener { v, _, _, _, _, _, _, _, _ ->
            val displayRectangle = Rect()
            val window = replace_alert?.window
            v.getWindowVisibleDisplayFrame(displayRectangle)
            val maxHeight = displayRectangle.height() * 0.6f // 60%
            val wlp = window!!.attributes

            wlp.gravity = Gravity.BOTTOM
            if (v.height > maxHeight) {
                window?.setLayout(window.attributes.width, maxHeight.toInt())
            }
            window.setAttributes(wlp)
        }

    }

    /** Get Address */
    fun getAddressList() {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null) loadingDialog!!.showDialog()

        utils.PrintAPI_URL(URLHelper.LIST_ADDRESS, "GET")
        val jsonObjectRequest: JsonObjectRequest = object :
            JsonObjectRequest(
                URLHelper.LIST_ADDRESS,
                null,
                object : Response.Listener<JSONObject?> {

                    @SuppressLint("WrongConstant")
                    override fun onResponse(response: JSONObject?) {

                        if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                        utils.printAPI_Response("Address Response = " + response.toString())
                        try {
                            val jsonArray: JSONArray? = response?.getJSONArray("data")

                            if (jsonArray?.length()!! > 0) {
                                utils.printAPI_Response("Address Response = " + jsonArray?.length()!!)
                                for (i in 0 until jsonArray?.length()!!) {
                                    utils.printAPI_Response("Address Response = " + i)
                                    var json = jsonArray.getJSONObject(i)
                                    if (json.getString("save_as").equals("Home")) {
                                        home_address = json.getString("address")
                                        home_latitude = json.getString("lat")
                                        home_longitiude = json.getString("lng")
                                        FragmentHome.home_address = json.getString("address")
                                        FragmentHome.home_latitude = json.getString("lat")
                                        FragmentHome.home_longitiude = json.getString("lng")
                                        FragmentHome.home_address_id = json.getString("id")
                                        ll_add_home?.visibility = View.VISIBLE
                                        add_home?.visibility = View.GONE
//                                                home_little?.text = resources.getString(R.string.home_name)
                                        home_txt_address?.text = json.getString("address")
                                        home_address_id = json.getString("id")
                                    } else if (json.getString("save_as").equals("Office")) {
                                        work_address_id = json.getString("id")
                                        work_address = json.getString("address")
                                        work_latitude = json.getString("lat")
                                        work_longitiude = json.getString("lng")

                                        FragmentHome.work_address = json.getString("address")
                                        FragmentHome.work_latitude = json.getString("lat")
                                        FragmentHome.work_longitiude = json.getString("lng")
                                        FragmentHome.work_address_id = json.getString("id")
                                        ll_add_work?.visibility = View.VISIBLE
                                        add_work?.visibility = View.GONE
//                                                work_little?.text = resources.getString(R.string.office_name)
                                        work_txt_address?.text = json.getString("address")
                                    }

                                }
                            } else {
                                ll_add_home?.visibility = View.GONE
                                add_home?.visibility = View.VISIBLE
                                ll_add_work?.visibility = View.GONE
                                add_work?.visibility = View.VISIBLE
                                work_txt_address?.text = ""
                                home_txt_address?.text = ""

                            }
                        } catch (e: JSONException) {
                            e.printStackTrace()
                        }
                    }
                },
                Response.ErrorListener {
                    if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                }) {
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                headers["X-localization"] = SharedHelper.getKey(activity!!, "lang")!!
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


    override fun onCameraMove() {
        cmPosition = mMap.cameraPosition
    }

    fun Done() {

        val ss: Double = cmPosition!!.target.latitude
        if (ss == 0.0) {
            AddAddress(current_address!!, current_lat!!, current_lng!!, status)
        } else {
            var geocoder: Geocoder? = null
            val addresses: List<Address>
            geocoder = Geocoder(requireActivity(), Locale.getDefault())

            var city: String? = ""
            var state: String? = ""
            var address: String? = ""

            try {
                addresses = geocoder.getFromLocation(
                    cmPosition!!.target.latitude,
                    cmPosition!!.target.longitude,
                    1
                ) as List<Address> as List<Address> // Here 1 represent max location result to returned, by documents it recommended 1 to 5
                address = addresses[0].getAddressLine(0)
                city = addresses[0].locality
                state = addresses[0].adminArea
                // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
            } catch (e: java.lang.Exception) {
                e.printStackTrace()
            }
            source_address = "$address,$city,$state"
            source_lat = "" + cmPosition!!.target.latitude
            source_lng = "" + cmPosition!!.target.longitude
            mMap.clear()

            val center = CameraUpdateFactory.newLatLng(
                LatLng(
                    cmPosition!!.target.latitude,
                    cmPosition!!.target.longitude
                )
            )
            val zoom = CameraUpdateFactory.zoomTo(zoomValue)
            mMap.moveCamera(center)
            mMap.moveCamera(zoom)
            AddAddress(source_address!!, source_lat!!, source_lng!!, status)
        }


    }


    public fun AddAddress(address: String, lat: String, lng: String, descplaces: String?) {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null)
            loadingDialog!!.showDialog()


        val headerAuthorizationInterceptor = Interceptor { chain ->

            val request = chain.request()
                .newBuilder()
                .header("Authorization", "" + activity?.let {
                    SharedHelper.getKey(
                        it,
                        "token_type"
                    )
                } + " " + activity?.let { SharedHelper.getKey(it, "access_token") })
                .header("X-Requested-With", "XMLHttpRequest")
                .header("Content-Type", "application/json")
                .header("X-localization", "" + activity?.let {
                    SharedHelper?.getKey(it, "lang")
                })
                .build()
            chain.proceed(request)

            /* var request = chain.request()
             val headers: Headers =
                 request.headers().newBuilder().add("Authorization", "" + activity?.let {
                     SharedHelper.getKey(
                         it,
                         "token_type"
                     )
                 } + " " + activity?.let { SharedHelper.getKey(it, "access_token") })
                     .add("X-Requested-With", "XMLHttpRequest")
                     .add("X-localization", "" + activity?.let {
                         SharedHelper?.getKey(it, "lang")
                     }).add("Content-Type", "application/json").build()
             request = request.newBuilder().headers(headers).build()
             chain.proceed(request)*/
        }
        val logging = HttpLoggingInterceptor()
        logging.setLevel(okhttp3.logging.HttpLoggingInterceptor.Level.BODY)

        val client = OkHttpClient.Builder()
            .addInterceptor(headerAuthorizationInterceptor)
            .build()

        val retrofit: Retrofit = Retrofit.Builder()
            .baseUrl(URLHelper?.base)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client).client(
                OkHttpClient.Builder()
                    .addInterceptor(logging)
                    .build()
            )
            .build()


        val jsonObject = JsonObject()
        jsonObject.addProperty("address", address)
        jsonObject.addProperty("lng", lng)
        jsonObject.addProperty("lat", lat)

        jsonObject.addProperty("house_no", "")
        jsonObject.addProperty("land_mark", "")
        if (descplaces.equals("Work")) {
            jsonObject.addProperty("save_as", "Office")
        } else {
            jsonObject.addProperty("save_as", descplaces)
        }

        utils.printAPI_Response(jsonObject.toString())

        val service: AddAddressApi = retrofit.create<AddAddressApi>(AddAddressApi::class.java)
        val call: Call<JsonObject?>? = service.postData(jsonObject)
        //calling the api
        //calling the api
        call?.enqueue(object : Callback<JsonObject?> {


            override fun onFailure(call: Call<JsonObject?>, t: Throwable) {
                if ((loadingDialog != null) && (loadingDialog!!.isShowing()))
                    loadingDialog!!.hideDialog();
                //  Toast.makeText(activity, t.message, Toast.LENGTH_LONG).show()
                try {
                    activity?.let {
                        utils.showCustomAlert(
                            it,
                            utils.ALERT_ERROR,
                            "taxihits",
                            "Something went wrong"
                        )
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            override fun onResponse(
                call: Call<JsonObject?>,
                response: retrofit2.Response<JsonObject?>
            ) {
                if ((loadingDialog != null) && (loadingDialog!!.isShowing()))
                    loadingDialog!!.hideDialog();

                utils.printAPI_Response(response.body().toString())
                val jsonObject = JSONObject(Gson().toJson(response.body()))


                if (jsonObject.getString("success").equals("0")) {

                    activity?.let {
                        utils.showCustomAlert(
                            it,
                            utils.ALERT_ERROR,
                            "taxihits",
                            jsonObject.getString("message")
                        )
                    }

                } else {
                    /* activity?.let {
                         utils.showCustomAlert(
                                 it,
                                 utils.ALERT_SUCCESS,
                                 "UnicoTaxi",
                                 jsonObject.getString("message")
                         )
                     }*/
                    //                        navItemIndex = 7;
                    // loadHomeFragment();
                    activity?.let { SharedHelper.putKey(it, "FragmentListAddress", "menu") }
                    getAddressList()

                    requireActivity().onBackPressed()
                    // callFrage(FragmentListAddress(), "Address List")


                }
            }

        })
    }


    private fun getLastLocation() {
        if (checkPermissions()) {
            if (isLocationEnabled()) {

                activity?.let {
                    if (ActivityCompat.checkSelfPermission(
                            requireActivity(),
                            Manifest.permission.ACCESS_FINE_LOCATION
                        ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                            requireActivity(),
                            Manifest.permission.ACCESS_COARSE_LOCATION
                        ) != PackageManager.PERMISSION_GRANTED
                    ) {
                        // TODO: Consider calling
                        //    ActivityCompat#requestPermissions
                        // here to request the missing permissions, and then overriding
                        //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                        //                                          int[] grantResults)
                        // to handle the case where the user grants the permission. See the documentation
                        // for ActivityCompat#requestPermissions for more details.
                        return
                    }
                    mFusedLocationClient.lastLocation.addOnCompleteListener(it) { task ->
                        var location: Location? = task.result
                        if (location == null) {
                            requestNewLocationData()
                        } else {
                            current_lat = location.latitude.toString()
                            current_lng = location.longitude.toString()

                            var Current_address: String? =
                                getAddress(current_lat!!, current_lng!!)
                            current_address = Current_address

                            cmPosition = mMap.cameraPosition
                            var cl: Double? = current_lat!!.toDouble()
                            var clong: Double? = current_lng!!.toDouble()

                            val myLocation = LatLng(cl!!, clong!!)
                            val cameraPosition =
                                CameraPosition.Builder().target(myLocation).zoom(18f)
                                    .build()
                            mMap.moveCamera(CameraUpdateFactory.newCameraPosition(cameraPosition))

                        }
                    }
                }
            } else {
                Toast.makeText(activity, "Turn on location", Toast.LENGTH_LONG).show()

                val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                startActivity(intent)
            }
        } else {
            requestPermissions()
        }
    }

    @SuppressLint("MissingPermission")
    private fun requestNewLocationData() {
        var mLocationRequest = LocationRequest()
        mLocationRequest.priority = LocationRequest.PRIORITY_HIGH_ACCURACY
        mLocationRequest.interval = 0
        mLocationRequest.fastestInterval = 0
        mLocationRequest.numUpdates = 1

        mFusedLocationClient =
            activity?.let { LocationServices.getFusedLocationProviderClient(it) }!!
        mFusedLocationClient!!.requestLocationUpdates(
            mLocationRequest, mLocationCallback,
            Looper.myLooper()!!
        )
    }

    private val mLocationCallback = object : LocationCallback() {
        override fun onLocationResult(locationResult: LocationResult) {
            var mLastLocation: Location = locationResult.lastLocation!!


        }
    }

    private fun isLocationEnabled(): Boolean {
        var locationManager: LocationManager =
            activity?.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) || locationManager.isProviderEnabled(
            LocationManager.NETWORK_PROVIDER
        )
    }

    private fun checkPermissions(): Boolean {
        if (activity?.let {
                ActivityCompat.checkSelfPermission(
                    it,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            } == PackageManager.PERMISSION_GRANTED &&
            activity?.let {
                ActivityCompat.checkSelfPermission(
                    it,
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            } == PackageManager.PERMISSION_GRANTED
        ) {
            return true
        }
        return false
    }

    private fun requestPermissions() {
        activity?.let {
            ActivityCompat.requestPermissions(
                it,
                arrayOf(
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ),
                LOCATION_PERMISSION_REQUEST_CODE
            )
        }
    }


    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if ((grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED)) {
                getLastLocation()
            }
        }
    }


    fun getAddress(strLatitude: String, strLongitude: String): String {
        val geocoder: Geocoder
        val addresses: List<Address>
        geocoder = Geocoder(activity!!, Locale.getDefault())
        val latitude = strLatitude.toDouble()
        val longitude = strLongitude.toDouble()
        var address = ""
        var city = ""
        var state: String? = ""

        try {
            addresses = geocoder.getFromLocation(
                latitude,
                longitude,
                1
            ) as List<Address> // Here 1 represent max location result to returned, by documents it recommended 1 to 5
            address = addresses[0]
                .getAddressLine(0) // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
            city = addresses[0].locality

            val country = addresses[0].countryName
            val postalCode = addresses[0].postalCode
            val knownName = addresses[0].featureName
            val locality = addresses[0].locality
            val subLocality = addresses[0].subLocality


            utils.printAPI_Response("locality = " + locality + " subLocality =" + subLocality + " knownName = " + knownName)


        } catch (e: Exception) {
            e.printStackTrace()
        }
        return if (address.length > 0 || city.length > 0) "$address" else

            "Address Not Found"

    }

    fun Delete(id: String) {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null) loadingDialog!!.showDialog()
        Utilities.PrintAPI_URL(URLHelper.DELETE_ADDRESS + id, "GET")
        val jsonObjectRequest: JsonObjectRequest = object :
            JsonObjectRequest(URLHelper.DELETE_ADDRESS + id, null, Response.Listener { response ->
                Utilities.printAPI_Response(response.toString())
                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                if (response != null) {

                    if (response.getString("success").equals("1")) {
                        activity?.let { SharedHelper.putKey(it, "FragmentListAddress", "menu") }
                        if (home_address_id == id) {
                            ll_add_home?.visibility = View.GONE
                            add_home?.visibility = View.VISIBLE
                            home_txt_address?.text = ""
                            FragmentHome.home_address = null

                        } else {
                            ll_add_work?.visibility = View.GONE
                            add_work?.visibility = View.VISIBLE
                            work_txt_address?.text = ""
                            FragmentHome.work_address = null
                        }
                        getAddressList()
                    }
                }
            }, Response.ErrorListener { error ->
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
                            } else if (response.statusCode == 422) {
                                json = trimMessage(String(response.data))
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
                        if (error is NoConnectionError) {
                            displayMessage(getString(R.string.oops_connect_your_internet))
                        } else if (error is NetworkError) {
                            displayMessage(getString(R.string.oops_connect_your_internet))
                        } else if (error is TimeoutError) {
                            //  getCardList();
                        }
                    }
                } catch (e: java.lang.Exception) {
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
                headers["X-Requested-With"] = "XMLHttpRequest"
                headers["Authorization"] =
                    "" + SharedHelper.getKey(context!!, "token_type") + " " + SharedHelper.getKey(
                        context!!,
                        "access_token"
                    )
                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    fun getPlacesFetched(PLACE_ID: String, desc: String?, address: String) {
        // val encode_url = "https://maps.googleapis.com/maps/api/place/details/json?placeid=" + PLACE_ID +"&key="+com.unicotaxi.passenger.NTHelper.SharedHelper.getKey(requireActivity(), "map_key")
        val encode_url =
            "https://maps.googleapis.com/maps/api/place/details/json?placeid=" + PLACE_ID + "&key=" + resources.getString(
                R.string.google_map_api
            )

        val `object` = JSONObject()
        val jsonObjectRequest: JsonObjectRequest = object :
            JsonObjectRequest(Method.GET, encode_url, `object`, Response.Listener { response ->
                ll_home!!.isEnabled = true
                ll_work!!.isEnabled = true
                try {

                    val result = response.getJSONObject("result")

                    val place_array = result.getJSONArray("address_components")

                    val geometry = result.getJSONObject("geometry").getJSONObject("location")
                    val lat = geometry.getString("lat")
                    val lng = geometry.getString("lng")
                    val latlng = LatLng(lat.toDouble(), lng.toDouble())
                    if (desc.equals("Home", ignoreCase = true)) {
                        home_txt_address?.setText(address)
                        home_address = address

                        home_latitude = lat
                        home_longitiude = lng

                        AddAddress(home_address!!, home_latitude!!, home_longitiude!!, desc)
                    } else if (desc.equals("Work", ignoreCase = true)) {
                        work_txt_address?.setText(address)
                        work_address = address
                        //sourceLatLng = place.latLng
                        work_latitude = lat
                        work_longitiude = lng
                        AddAddress(work_address!!, work_latitude!!, work_longitiude!!, desc)
                    }
                } catch (e: java.lang.Exception) {
                    e.printStackTrace()
                }
            }, Response.ErrorListener { error -> //hideLoadingDialog();
                var json: String? = null
                var Message: String
            }) {
            @Throws(AuthFailureError::class)
            override fun getHeaders(): Map<String, String> {
                val headers = HashMap<String, String>()
                //                headers.put("X-localization", SharedHelper.getKey(context, "lang"));
//                headers.put("X-Requested-With", "XMLHttpRequest");
//                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " "
//                        + SharedHelper.getKey(context, "access_token"));
//                utils.print("authoization", "" + SharedHelper.getKey(context, "token_type") + " "
//                        + SharedHelper.getKey(context, "access_token"));

                return headers
            }
        }
        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
    }

    fun hidekeyboard() {
        // Check if no view has focus:
        val view = requireActivity().currentFocus
        if (view != null) {
            val inputManager =
                requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            inputManager.hideSoftInputFromWindow(
                view.windowToken,
                InputMethodManager.HIDE_NOT_ALWAYS
            )
        }
        /*  InputMethodManager in = (InputMethodManager)activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        in.hideSoftInputFromWindow(activity.getCurrentFocus().getApplicationWindowToken(), 0);*/
    }

    override fun onMapReady(p0: GoogleMap) {
        try {
            //TODO("Not yet implemented")
            if (p0 != null) {
                mMap = p0
            }

            setupMap()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onMarkerDrag(p0: Marker) {
        TODO("Not yet implemented")
    }

    override fun onMarkerDragEnd(p0: Marker) {
        TODO("Not yet implemented")
        val markerLocation: LatLng = sourceMarker!!.getPosition()
        val geocoder: Geocoder
        var addresses: List<Address>? = null
        geocoder = Geocoder(activity!!, Locale.getDefault())

        source_lat = markerLocation.latitude.toString() + ""
        source_lng = markerLocation.longitude.toString() + ""

        try {
            addresses = geocoder.getFromLocation(
                markerLocation.latitude,
                markerLocation.longitude,
                1
            ) as List<Address> // Here 1 represent max location result to returned, by documents it recommended 1 to 5
            if (addresses.size > 0) {
                val address =
                    addresses[0].getAddressLine(0) // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
                val city = addresses[0].locality
                val state = addresses[0].adminArea
                // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
                SharedHelper.putKey(requireContext(), "source", "$address,$city,$state")
                source_address = "$address,$city,$state"
            }
        } catch (e: java.lang.Exception) {
            e.printStackTrace()
        }
    }

    override fun onMarkerDragStart(p0: Marker) {
        TODO("Not yet implemented")
    }
}

