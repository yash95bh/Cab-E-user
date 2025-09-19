package com.eviort.cabeuser.NTFragment

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.pm.PackageManager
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
import android.view.*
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
import com.eviort.cabeuser.NTCustomView.NTBoldTextView
import com.eviort.cabeuser.NTCustomView.NTButton
import com.eviort.cabeuser.NTCustomView.NTTextView
import com.eviort.cabeuser.NTHelper.KSharedHelper
import com.eviort.cabeuser.NTHelper.LoadingDialog
import com.eviort.cabeuser.NTUtilites.KUtilities
import com.eviort.cabeuser.NTUtilites.Utilities
import com.eviort.cabeuser.R
import com.google.android.gms.location.*
import com.google.android.gms.maps.*
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import org.json.JSONException
import org.json.JSONObject
import java.util.*

class FragmentEditAddress : Fragment(), OnMapReadyCallback, GoogleMap.OnMarkerDragListener, GoogleMap.OnCameraMoveListener {
    var address_tittle: NTBoldTextView? = null
    var address_sub_tittle: NTTextView? = null
    var txt_address: NTTextView? = null

    var txt_delete: TableLayout? = null

    var utils = KUtilities()
    var SharedHelper: KSharedHelper = KSharedHelper()
    var URLHelper: KURLHelper = KURLHelper()
    var loadingDialog: LoadingDialog = LoadingDialog(requireActivity())
    var img_exit: ImageView? = null
    var alertDialog: AlertDialog? = null

    var search_place_recyclerView: RecyclerView? = null
    var ll_errorLayout: LinearLayout? = null
    var placesearchAdapter: PlaceSearchAdapter? = null
    // var lister = SearchListener { position: String?, Value: String?, lat: String?, Long: String? -> this.SearchClick(position, Value, lat, Long) }

    var lat: String? = null
    var lng: String? = null

    var addressID: String? = null
    var save_as: String? = null
    var address: String? = null


    private lateinit var mMap: GoogleMap
    private val LOCATION_PERMISSION_REQUEST_CODE = 1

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
    var status: String? = null
    var mapLayout: FrameLayout? = null
    var add_address: LinearLayout? = null

    override fun onCreateView(
            inflater: LayoutInflater,
            container: ViewGroup?,
            savedInstanceState: Bundle?
    ): View? {

        // Inflate the layout for this fragment
        val view = inflater?.inflate(
                R.layout.fragment_edit_address,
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

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && activity?.let {
                    ActivityCompat.checkSelfPermission(it,
                            Manifest.permission.ACCESS_FINE_LOCATION)
                } !== PackageManager.PERMISSION_GRANTED) {
            // Android M Permission check
            requestPermissions(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1)
        } else {
            initMap()
            MapsInitializer.initialize(requireActivity())
        }

        return view
    }

    fun Initialization(view: View) {

        img_exit = view.findViewById(R.id.img_exit) as? ImageView
        address_tittle = view.findViewById<View>(R.id.address_tittle) as NTBoldTextView
        address_sub_tittle = view.findViewById<View>(R.id.address_sub_tittle) as NTTextView
        txt_address = view.findViewById<View>(R.id.txt_address) as NTTextView
        txt_delete = view.findViewById<View>(R.id.txt_delete) as TableLayout

        btnDone = view.findViewById(R.id.btnDone) as NTButton
        mapLayout = view.findViewById(R.id.mapLayout) as FrameLayout
        add_address = view.findViewById(R.id.add_address) as LinearLayout


        Onclick()


        setValue()

        mFusedLocationClient =
                activity?.let { LocationServices.getFusedLocationProviderClient(it) }!!
        getLastLocation()

    }

    fun Onclick() {
        img_exit?.setOnClickListener(clickListener)
        txt_delete?.setOnClickListener(clickListener)
        txt_address?.setOnClickListener(clickListener)
        btnDone?.setOnClickListener(clickListener)

    }


    val clickListener = View.OnClickListener { view ->

        when (view.getId()) {
            R.id.btnDone -> Done()
            R.id.txt_address -> txt_address()
            R.id.txt_delete -> addressID?.let { deleteAddress(it) }
            R.id.img_exit -> Back_Arrow()


        }
    }

    fun setValue() {
        val b = arguments
        lat = b!!.getString("lat")
        lng = b.getString("lng")
        addressID = b.getString("id")
        save_as = b!!.getString("save_as")
        address = b.getString("address")

     //   Log.d("TAG", addressID)

        address_tittle?.text = "Edit " + save_as
        address_sub_tittle?.text = save_as
        txt_address?.text = address
    }


    fun txt_address() {
        SearchAlert(address_sub_tittle?.text.toString())
    }


    fun Back_Arrow() {
        requireActivity().onBackPressed()
       // callFrage(FragmentHome(), "HomeFragment")

    }

    fun SearchAlert(desc: String?) {
        val builder = AlertDialog.Builder(requireActivity())
        // Get the layout inflater
        val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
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
        search_place_recyclerView = layout.findViewById<View>(R.id.search_place_recyclerView) as RecyclerView
        ll_errorLayout = layout.findViewById<View>(R.id.ll_errorLayout) as LinearLayout

        val txtPickLocation = layout.findViewById<View>(R.id.txtPickLocation) as NTBoldTextView
        txtPickLocation.setOnClickListener {

            mapLayout?.visibility = View.VISIBLE
            add_address?.visibility = View.GONE
            status = desc
            alertDialog?.dismiss()


        }

        img_exit.setOnClickListener { alertDialog?.dismiss() }
        try {
            alertDialog?.setOnCancelListener(DialogInterface.OnCancelListener { alertDialog?.dismiss() })
            search_places.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                    if (search_places.text.toString().isEmpty()) {
                        getPlaces(search_places.text.toString(), desc)
                        ll_errorLayout?.setVisibility(View.GONE)
                    } else {
                        if (search_places.text.toString().length > 4) {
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

    fun getPlaces(searchPlaces: String, descplaces: String?) {
       // val URl = "https://maps.googleapis.com/maps/api/place/autocomplete/json?input=" + searchPlaces + "&sensor=true&key=" + SharedHelper.getKey(requireContext(), "map_key")
        val URl = "https://maps.googleapis.com/maps/api/place/autocomplete/json?input=" + searchPlaces + "&sensor=true&key=" + getResources().getString(R.string.google_map_api)
        Utilities.printAPI_Response("$URl GET")
        val `object` = JSONObject()
        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URl, `object`, Response.Listener { response ->
            Utilities.printAPI_Response(response.toString())
            try {
                val place_array = response.getJSONArray("predictions")
                Utilities.printAPI_Response("place_array = " + place_array.toString() + "" + "place_array = " + place_array.length())
                if (place_array.length() > 1) {
                    Utilities.printAPI_Response("place_array = " + place_array.toString() + "" + "place_array = " + place_array.length())
                    search_place_recyclerView!!.visibility = View.VISIBLE
                    ll_errorLayout!!.visibility = View.GONE
                    val mLayoutManager: RecyclerView.LayoutManager = LinearLayoutManager(activity)
                    search_place_recyclerView!!.layoutManager = mLayoutManager
                   /* placesearchAdapter = PlaceSearchAdapter(place_array, descplaces, alertDialog, activity, "Edit", addressID)
                    search_place_recyclerView!!.adapter = placesearchAdapter*/
                } else {
                    search_place_recyclerView!!.visibility = View.GONE
                    ll_errorLayout!!.visibility = View.VISIBLE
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
                    println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
                    if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
                        try {
                            displayMessage(errorObj.optString("message"))
                        } catch (e: java.lang.Exception) {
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

    fun deleteAddress(addressID: String) {
        utils.PrintAPI_URL(URLHelper.DELETE_ADDRESS, "GET")
        val jsonObjectRequest: JsonObjectRequest = object :
                JsonObjectRequest(
                        URLHelper.DELETE_ADDRESS + addressID,
                        null,
                        object : Response.Listener<JSONObject?> {
                            override fun onResponse(response: JSONObject?) {
                                utils.printAPI_Response(response.toString())
                                activity?.let {
                                    utils.showCustomAlert(
                                            it,
                                            utils.ALERT_SUCCESS,
                                            resources.getString(R.string.app_name),
                                            response?.optString("message")
                                    )
                                }
                                //                        navItemIndex = 7;
                                // loadHomeFragment();
                                activity?.let { SharedHelper.putKey(it, "FragmentListAddress", "menu") }
                                callFrage(FragmentListAddress(), "Address List")
                            }
                        },
                        Response.ErrorListener { }) {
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
            //mMap.isMyLocationEnabled = false
            mMap.setOnMarkerDragListener(this)
            mMap.setOnCameraMoveListener(this)
            mMap.uiSettings.isRotateGesturesEnabled = false
            mMap.uiSettings.isTiltGesturesEnabled = false
        }
    }

    override fun onMapReady(googleMap: GoogleMap) {
        if (googleMap != null) {
            mMap = googleMap
        }

        setupMap()


    }

    override fun onMarkerDragEnd(p0: Marker) {
        val markerLocation: LatLng = sourceMarker!!.getPosition()
        val geocoder: Geocoder
        var addresses: List<Address>? = null
        geocoder = Geocoder(requireActivity(), Locale.getDefault())

        source_lat = markerLocation.latitude.toString() + ""
        source_lng = markerLocation.longitude.toString() + ""

        try {
            addresses = geocoder.getFromLocation(markerLocation.latitude, markerLocation.longitude, 1) as List<Address>// Here 1 represent max location result to returned, by documents it recommended 1 to 5
            if (addresses.size > 0) {
                val address = addresses.get(0).getAddressLine(0) // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
                val city = addresses.get(0).locality
                val state = addresses.get(0).adminArea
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

    override fun onMarkerDrag(p0: Marker) {
        TODO("Not yet implemented")
    }

    override fun onCameraMove() {
        cmPosition = mMap.cameraPosition
    }

    fun Done() {
        System.out.println("current_lat = " + current_lat +" "+current_lng)
        val ss: Double = cmPosition!!.target.latitude

        if (ss == 0.0) {
            EditAddress(current_address!!, current_lat!!, current_lng!!, status)
        } else {
            System.out.println("current_lat = " + cmPosition!!.target.latitude)
            var geocoder: Geocoder? = null
            val addresses: List<Address>
            geocoder = Geocoder(requireActivity(), Locale.getDefault())

            var city: String? = ""
            var state: String? = ""
            var address: String? = ""

            try {
                addresses = geocoder.getFromLocation(cmPosition!!.target.latitude, cmPosition!!.target.longitude, 1) as List<Address> // Here 1 represent max location result to returned, by documents it recommended 1 to 5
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
            Utilities.printAPI_Response("source_address =" + source_address + " source_lat = " + source_lat + " source_lng = " + source_lng)
            val center = CameraUpdateFactory.newLatLng(LatLng(cmPosition!!.target.latitude,
                    cmPosition!!.target.longitude))
            val zoom = CameraUpdateFactory.zoomTo(zoomValue)
            mMap.moveCamera(center)
            mMap.moveCamera(zoom)
            EditAddress(source_address!!, source_lat!!, source_lng!!, status)
        }
    }


    fun EditAddress(address: String, lat: String, lng: String, descplaces: String?) {
        loadingDialog = LoadingDialog(requireActivity())
        if (loadingDialog != null) loadingDialog!!.showDialog()


        val `object` = JSONObject()
        try {
            `object`.put("id", addressID)
            `object`.put("address", address)
            `object`.put("lng", lng)
            `object`.put("lat", lat)
            `object`.put("house_no", "")
            `object`.put("land_mark", "")
            if (descplaces.equals("Work")) {
                `object`.put("save_as", "Office")
            } else {
                `object`.put("save_as", descplaces)
            }
        } catch (e: JSONException) {
            e.printStackTrace()
        }


        utils.PrintAPI_URL(URLHelper.EDIT_ADDRESS, "GET" + `object`.toString())

        val jsonObjectRequest: JsonObjectRequest = object :
                JsonObjectRequest(URLHelper.EDIT_ADDRESS, `object`, object : Response.Listener<JSONObject?> {

                    @SuppressLint("WrongConstant")
                    override fun onResponse(response: JSONObject?) {

                        if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
                        utils.printAPI_Response(response.toString())
                        if (response?.getString("success").equals("0")) {

                            activity?.let {
                                utils.showCustomAlert(it, utils.ALERT_ERROR, "Pikap User", response?.getString("message"))
                            }

                        } else {
                            activity?.let { SharedHelper.putKey(it, "FragmentListAddress", "menu") }
                            callFrage(FragmentListAddress(), "Address List")
                        }
                    }
                }, Response.ErrorListener {
                    if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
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


    private fun getLastLocation() {
        if (checkPermissions()) {
            if (isLocationEnabled()) {

                activity?.let {
                    if (ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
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
        geocoder = Geocoder(requireActivity(), Locale.getDefault())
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


}
