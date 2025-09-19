//package com.unicodel.user.NTFragment
//
//import android.Manifest
//import android.accounts.NetworkErrorException
//import android.animation.*
//import android.annotation.TargetApi
//import android.app.Activity
//import android.app.AlertDialog
//import android.content.Context
//import android.content.DialogInterface
//import android.content.Intent
//import android.content.pm.PackageManager
//import android.content.res.Resources.NotFoundException
//import android.database.Cursor
//import android.graphics.*
//import android.graphics.drawable.BitmapDrawable
//import android.graphics.drawable.Drawable
//import android.location.Address
//import android.location.Geocoder
//import android.location.Location
//import android.net.Uri
//import android.os.*
//import android.provider.ContactsContract
//import android.provider.MediaStore
//import android.provider.Settings
//import android.text.Editable
//import android.text.TextWatcher
//import android.text.method.ScrollingMovementMethod
//import android.util.Log
//import android.util.TypedValue
//import android.view.*
//import android.view.inputmethod.InputMethodManager
//import android.webkit.WebView
//import android.widget.*
//import android.widget.RatingBar.OnRatingBarChangeListener
//import androidx.annotation.AttrRes
//import androidx.appcompat.widget.SwitchCompat
//import androidx.cardview.widget.CardView
//import androidx.coordinatorlayout.widget.CoordinatorLayout
//import androidx.core.app.ActivityCompat
//import androidx.core.content.ContextCompat
//import androidx.core.graphics.drawable.DrawableCompat
//import androidx.drawerlayout.widget.DrawerLayout
//import androidx.fragment.app.Fragment
//import androidx.fragment.app.FragmentManager
//import androidx.recyclerview.widget.DividerItemDecoration
//import androidx.recyclerview.widget.GridLayoutManager
//import androidx.recyclerview.widget.LinearLayoutManager
//import androidx.recyclerview.widget.RecyclerView
//import androidx.viewpager2.widget.ViewPager2
//import com.android.volley.*
//import com.android.volley.toolbox.JsonArrayRequest
//import com.android.volley.toolbox.JsonObjectRequest
//import com.google.android.gms.common.ConnectionResult
//import com.google.android.gms.common.api.GoogleApiClient
//import com.google.android.gms.location.*
//import com.google.android.gms.maps.*
//import com.google.android.gms.maps.GoogleMap.*
//import com.google.android.gms.maps.model.*
//import com.google.android.libraries.places.api.Places
//import com.google.android.libraries.places.api.model.Place
//import com.google.android.libraries.places.widget.Autocomplete
//import com.google.android.libraries.places.widget.AutocompleteActivity
//import com.google.android.libraries.places.widget.model.AutocompleteActivityMode
//import com.google.android.material.bottomsheet.BottomSheetBehavior
//import com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
//import com.google.android.material.chip.Chip
//import com.google.android.material.chip.ChipGroup
//import com.google.android.material.textfield.TextInputLayout
//import com.google.firebase.database.DatabaseReference
//import com.google.firebase.database.FirebaseDatabase
//import com.google.gson.JsonObject
//import com.koushikdutta.async.future.FutureCallback
//import com.koushikdutta.ion.Ion
//import com.squareup.picasso.Picasso
//import com.unicodel.user.NTAdapter.*
//import com.unicodel.user.NTAdapter.DetailViewPagerAdapter.*
//import com.unicodel.user.NTAdapter.ServiceListAdapter.ItemClickListener
//import com.unicodel.user.NTApplication
//import com.unicodel.user.NTCustomView.*
//import com.unicodel.user.NTHelper.*
//import com.unicodel.user.NTHelper.SharedHelper.getKey
//import com.unicodel.user.NTHelper.SharedHelper.putKey
//import com.unicodel.user.NTInterface.FirebaseDriverListener
//import com.unicodel.user.NTInterface.LatLngInterpolator
//import com.unicodel.user.NTInterface.LatLngInterpolator.Spherical
//import com.unicodel.user.NTModel.Datum
//import com.unicodel.user.NTModel.DriverModel
//import com.unicodel.user.NTModel.EmergencyContactData
//import com.unicodel.user.NTUtilites.*
//import com.unicodel.user.NTUtilites.MarkerCollection.clearMarkers
//import com.unicodel.user.NTUtilites.MarkerCollection.getMarker
//import com.unicodel.user.NTUtilites.MarkerCollection.insertMarker
//import com.unicodel.user.NTUtilites.MarkerCollection.removeMarker
//import com.unicodel.user.OnBackPressed
//import com.unicodel.user.R
//import kotlinx.android.synthetic.main.fragment_package_task.*
//import org.json.JSONArray
//import org.json.JSONException
//import org.json.JSONObject
//import java.io.*
//import java.math.RoundingMode
//import java.net.HttpURLConnection
//import java.net.URL
//import java.text.DateFormat
//import java.text.DecimalFormat
//import java.text.ParseException
//import java.text.SimpleDateFormat
//import java.util.*
//import java.util.concurrent.TimeUnit
//import java.util.concurrent.TimeoutException
//import kotlin.collections.ArrayList
//import android.widget.ViewFlipper
//import com.bumptech.glide.Glide
//import com.bumptech.glide.request.RequestOptions
//import com.unicodel.user.NTHelper.AppHelper.getFileDataFromDrawable
//import kotlinx.android.synthetic.main.bottom_sheet_home.*
//import kotlinx.android.synthetic.main.layout_ontrip.*
//import java.lang.NumberFormatException
//import android.widget.Toast
//import com.unicodel.user.NTActivity.MainActivity
//import android.view.MotionEvent
//import android.view.View.OnTouchListener
//import android.view.animation.*
//import android.view.animation.Interpolator
//import com.cooltechworks.views.shimmer.ShimmerRecyclerView
//import com.google.android.material.snackbar.Snackbar
//import kotlinx.android.synthetic.main.fragment_home.*
//import kotlinx.android.synthetic.main.fragment_task.*
//
//
////import com.unicotaxi.passenger.NTActivity.MainActivity
//
//
//
//
//
//
//
//
//class FragmentHome : Fragment(), View.OnClickListener, OnMapReadyCallback, OnMarkerDragListener, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, OnCameraMoveListener, OnBackPressed, FirebaseDriverListener {
//    private var Taged = "FragmentHome"
//    var CURRENT_TAG = Taged
//    private var mFusedLocationClient: FusedLocationProviderClient? = null
//    var ll_Schedule_trip: LinearLayout? = null
//    var staticaddressLayer: LinearLayout? = null
//    var drawer: DrawerLayout? = null
//    var initialX = 0f
//    var initialY = 0f
//    var RESULT_PICK_CONTACT = 2017
//    var viewtime: View? = null
//    var ampm: String? = null
//    var timetaken: String? = null
//
//    var bottom_sheet: RelativeLayout? = null
//
//    var source_lat: String? = ""
//    var source_lng: String? = ""
//    var source_address: String? = ""
//    var dest_lat = ""
//    var dest_lng = ""
//    var dest_address: String? = ""
//    var stop1_lat = ""
//    var stop1_lng = ""
//    var stop1_address = ""
//    var stop2_lat = ""
//    var stop2_lng = ""
//    var stop2_address = ""
//
//    /* Marker Frame*/
//    var sourceLatLng: LatLng? = null
//    var destLatLng: LatLng? = null
//    var stop1LatLng: LatLng? = null
//    var stop2LatLng: LatLng? = null
//    var frmSource: NTTextView? = null
//    var stop1address: NTTextView? = null
//    var stop2address: NTTextView? = null
//    var frmDest: NTTextView? =null
//    var llbottomsheet: LinearLayout? = null
//    var viewPagerAdapter: DetailViewPagerAdapter? = null
//    val contactList: MutableList<EmergencyContactData> = ArrayList()
//    var homeBottomsheet: FrameLayout? = null
//    var ll_confirm_pickup: LinearLayout? = null
//    companion object {
//        var inputManager :InputMethodManager? =null
//
//
//        var instance: FragmentHome? = null
//            private set
//        var y = 0
//
//        var txt_paymode_mode: NTTextView? = null
//
//        var servicelist: ArrayList<Datum>? = null
//        var tasklist: ArrayList<Datum>? = null
//        var home_servicelist: ArrayList<Datum>? = null
//        var home_servicelist_viewFliper: ArrayList<String>? = null
//        var home_servicelist_id: ArrayList<Datum>? = null
//        public var points: ArrayList<LatLng?>? = null
//        public var lineOptions: PolylineOptions? = null
//
//        var results :List<List<HashMap<String, String>>>? = null
//        var path: List<HashMap<String, String>>? = null
//        // OnTrip Layout
//        var isTouched = false
//        var  isTouchedpayment=false
//        @JvmField
//
//        var home_address: String? = null
//        var home_latitude: String? = null
//        var work_text: NTTextView? = null
//        var home_text: NTTextView? = null
//        var home_longitiude: String? = null
//        var home_address_id: String? = null
//        var work_address_id: String? = null
//        var work_address: String? = null
//        var work_latitude: String? = null
//        var work_longitiude: String? = null
//
//
//
//        fun newInstance(): FragmentHome {
//            return FragmentHome()
//        }
//
//    }
//    // Skiped Sign Up
//    var isRunning = true
//    //LIVE
//    var countpicked = 0
//    var countpickedupdate = 0
//    var countstarted = 0
//    var countstartedupdate = 0
//    var droppedcount = 0
//    private var locationFlag = true
//    var valueEventListener: FirebaseEventListenerHelper? = null
//    var markerAnimationHelper = MarkerAnimationHelper()
//    private val googleMapHelper = GoogleMapHelper()
//    var databaseReference: DatabaseReference? = null
//    var ridedatabaseReference: DatabaseReference? = null
//    var zoomValue = 14.0f
//    var booklater = false
//    var ll_tip: LinearLayout? = null
//    var ll_contact: LinearLayout? = null
//    var ll_service_detail: LinearLayout? = null
//    var llMapView: LinearLayout? = null
//    var ll_rcv: LinearLayout? = null
//    var txt_minutes: NTTextView? = null
//    var scheduleTime: NTTextView? = null
//    var txt_personal_corporate: NTTextView? = null
//    var time: String? = null
//    var selected_date: String? = null
//    var selected_time: String? = null
//    var imgMenu: ImageView? = null
//    var mapfocus: ImageView? = null
//    var img_personal: ImageView? = null
//    var img_corporate: ImageView? = null
//    var ic_arrow: ImageView? = null
//    var NAV_DRAWER = 0
//    var activity: Activity? = null
//    var utils = Utilities()
//    var fm: FragmentManager? = null
//    var cmPosition: CameraPosition? = null
//    var rootview: View? = null
//
//
//
//
//    // finding driver
//    var lnrWaitingForProviders: LinearLayout? = null
//    var btnCancelRide: NTButton? = null
//    var lblNoMatch: NTBoldTextView? = null
//
//    /*Map Frame*/
//    var params: ViewGroup.LayoutParams? = null
//    var mapLayout: LinearLayout? = null
//    var rtlStaticMarker: RelativeLayout? = null
//    var rtlConfirmStaticMarker: RelativeLayout? = null
//    var imgDestination: ImageView? = null
//    var btnDone: NTButton? = null
//    var mapFragment: SupportMapFragment? = null
//    var mMap: GoogleMap? = null
//    var display: Display? = null
//
//    //    int value;
//    var myMarker: Marker? = null
//    var currentMarkerOptions = MarkerOptions()
//    var latitude: Double? = null
//    var longitude: Double? = null
//    var currentAddress: String? = null
//    var loadingDialog: LoadingDialog? = null
//    private var googleApiClient: GoogleApiClient? = null
//    var latLng: LatLng? = null
//    var mLocationRequest: LocationRequest? = null
//    private val UPDATE_INTERVAL = (5 * 1000).toLong()
//    private val FASTEST_INTERVAL: Long = 2000
//
//    var simpleTimePicker: TimePicker? = null
//    var mChipView: Chip? = null
//    var mChipViewComment: Chip? = null
//    var chip_group: ChipGroup? = null
//    var chip_group_comment: ChipGroup? = null
//
//    var imgSos: ImageView? = null
//    var AUTOCOMPLETE_REQUEST_CODE = 1
//    var AUTOCOMPLETE_DEST_REQUEST_CODE = 2
//    var AUTOCOMPLETE_STOP1_REQUEST_CODE = 3
//    var AUTOCOMPLETE_STOP2_REQUEST_CODE = 4
//    var AUTOCOMPLETE_REQUEST_SOURCE_PICK_CODE = 5
//
//    var placeFields: List<Place.Field>? = null
//    var current_address: String? = ""
//
//    private var sourceMarker: Marker? = null
//    private var destinationMarker: Marker? = null
//    private var stop1Marker: Marker? = null
//    private var stop2Marker: Marker? = null
//    var corporate_personal_switch: SwitchCompat? = null
//    var current_provider_id: String? = null
//    var activeStatus: String? = null
//
//    /*Layout Ratecart*/
//    var rv_rateCard: RecyclerView? = null
//    var appr_btn_close: ImageView? = null
//    var approximateRateAdapter: ApproximateRateAdapter? = null
//    var knowMore: NTTextView? = null
//    var webView: WebView? = null
//    var coparams: CoordinatorLayout.LayoutParams? = null
//    var fl_service: FrameLayout? = null
//    var llExtras: LinearLayout? = null
//    var btn_close: ImageView? = null
//    var chk_select_promoCode: CheckBox? = null
//    var chk_pet: CheckBox? = null
//
//    private var commenttags: ArrayList<String>? = null
//    private var vanDetail: ArrayList<Datum>? = null
//    private var tags: ArrayList<String>? = null
//    var tipAmt: String? = null
//    var ratingComments: String? = null
//    var chk_handicap: CheckBox? = null
//    var chk_station_wagon: CheckBox? = null
//    var chk_child_seat: CheckBox? = null
//    var chk_ladies_only: CheckBox? = null
//    var chk_fixedRate: CheckBox? = null
//    var chk_booster_seat: CheckBox? = null
//    var llRateCard: LinearLayout? = null
//    var llLocationSelection: LinearLayout? = null
//    var llInvoice: LinearLayout? = null
//    var llRating: LinearLayout? = null
//    var service_buttons: LinearLayout? = null
//    var txt_message: NTEditText? = null
//    var btn_extra_save: NTButton? = null
//    var ll_home: TableLayout? = null
//    var ll_work: TableLayout? = null
//    var llOnTrip: LinearLayout? = null
//    var llOnTripInfo: LinearLayout? = null
//    var llOnTrip_bottomView: LinearLayout? = null
//    var llOnTrip_invoice: LinearLayout? = null
//    var ll_close_id: LinearLayout? = null
//    var ll_source_Dest_details: LinearLayout? = null
//    var ll_layout_stop_one: RelativeLayout? = null
//    var ll_layout_stop_two: RelativeLayout? = null
//    var btn_support: NTTextView? = null
//    var providerCall: NTTextView? = null
//    var onTrip_Pickup: NTTextView? = null
//    var onTrip_drop: NTTextView? = null
//    var onTripinfo_Pickup: NTTextView? = null
//    var onTripinfo_drop: NTTextView? = null
//    var onTrip_Stopone: NTTextView? = null
//    var onTrip_Stoptwo: NTTextView? = null
//    var providerPicture: NTCircularImageView? = null
//    var providerServicePicture: ImageView? = null
//    var providerName: NTTextView? = null
//    var providerRating: NTTextView? = null
//    var providerfinalRating: RatingBar? = null
//    var ProviderStatus: NTTextView? = null
//    var ll_cancel_trip: LinearLayout? = null
//    var ll_share_trip: LinearLayout? = null
//    var ll_support_trip: LinearLayout? = null
//    var providerServiceType: NTTextView? = null
//    var ProviderNumberPlate: NTBoldTextView? = null
//    var add_work: NTTextView? = null
//    var add_home: NTTextView? = null
//    var frmSourceDetail: NTEditText? = null
//    var frmDestDetail: NTEditText? = null
//    var btn_cancelTrip: NTTextView? = null
//    var btn_rate: NTButton? = null
//    var et_rateComment: NTEditText? = null
//    var add_to_fav: NTTextView? = null
//    var iv_rateOne: ImageView? = null
//    var iv_rateTwo: ImageView? = null
//    var iv_rateThree: ImageView? = null
//    var iv_rateFour: ImageView? = null
//    var iv_rateFive: ImageView? = null
//    var notip: NTTextView? = null
//    var tip1: NTTextView? = null
//    var tip2: NTTextView? = null
//    var tip3: NTTextView? = null
//    var tip4: NTTextView? = null
//    var tip5: NTTextView? = null
//    var str_notip: String? = null
//    var str_tip1: String? = null
//    var str_tip2: String? = null
//    var str_tip3: String? = null
//    var str_tip4: String? = null
//    var selectedRating = 5
//    var tv_totalFare: NTTextView? = null
//    var tv_discountFare: NTTextView? = null
//    var tv_baseFare: NTTextView? = null
//    var payment_mode_label: NTTextView? = null
//    var tv_flat_fee: NTTextView? = null
//    var tv_distanceFare: NTTextView? = null
//    var tv_bookingId: NTTextView? = null
//    var tv_toll: NTTextView? = null
//    var tv_extra_fare: NTTextView? = null
//    var tv_vat: NTTextView? = null
//    var tv_waitingFare: NTTextView? = null
//    var tv_waitingStopFare: NTTextView? = null
//    var tv_minFare: NTTextView? = null
//
//    //layout Service type
//    var rv_ServiceTypes: RecyclerView? = null
//    var rv_ServiceTypes_shimmer:ShimmerRecyclerView? = null
//    var serviceListAdapter: ServiceListAdapter? = null
//    var homeserviceList: HomeServiceList? = null
//    var llService: LinearLayout? = null
//    var ll_SourceDestLayout: LinearLayout? = null
//    var btn_apprxFare: NTButton? = null
//    var btn_extras: NTButton? = null
//    var btn_Payment: NTTextView? = null
//    var txt_apply_coupon: NTTextView? = null
//    var account_type: Switch? = null
//    var btn_service_detail_confirm: NTButton? = null
//    var txt_source_view: NTTextView? = null
//    var txt_dest_view: NTTextView? = null
//    var driver_name: NTBoldTextView? = null
//    var driver_name_blow: NTTextView? = null
//
//    //    Skip loogin
//    var mobile_number: NTEditText? = null
//    var sign_in_mobile_number: LinearLayout? = null
//    var get_otp_layout: LinearLayout? = null
//    var android_id: String? = null
//    var alertDialogg: AlertDialog? = null
//    var serviceVal: String? = null
//    var sharetrip: NTTextView? = null
//    var mGoogleApiClient: GoogleApiClient? = null
//
//    //Layout Constants
//    val SHOW_LOCATION_LAYOUT = 0
//    val SHOW_SERVICE_LAYOUT = 1
//    val SHOW_EXTRA_LAYOUT = 2
//    val SHOW_RATECARD_LAYOUT = 3
//    val SHOW_PAYMENT_LAYOUT = 4
//    val SHOW_ONTRIP_LAYOUT = 5
//    val SHOW_INVOICE_LAYOUT = 6
//    val SHOW_RATING_LAYOUT = 7
//    val SHOW_FINDING_DRIVER_LAYOUT = 8
//    val SHOW_CONFIRM_PICKUP_LAYOUT = 9
//    val SHOW_LOCATION_LAYOUT_EXPANDED = 10
//    var home_txt_address: NTTextView? = null
//    var work_txt_address: NTTextView? = null
//    var work_little: NTBoldTextView? = null
//    var home_little: NTBoldTextView? = null
//    var logVal: String? = null
//    var phoneNoname: String? = null
//    var current_latitude = 0.0
//    var current_longitude = 0.0
//    var handleCheckStatus: Handler? = null
//    var handleCheckStatusRoute: Handler? = null
//
//    var resendOTP: NTTextView? = null
//    var resent_tv: NTTextView? = null
//    var alertDialog: androidx.appcompat.app.AlertDialog? = null
//    var replace_alert: android.app.AlertDialog? = null
//
//    var search_place_recyclerView: RecyclerView? = null
//    var ll_errorLayout: LinearLayout? = null
//    var placesearchAdapter: PlaceSearchAdapter? = null
//    // var dates: Array<String> = TODO()
//    private var dates: Array<String>? = null
//    var datePicker: NumberPicker? = null
//    var hourPicker: NumberPicker? = null
//    var minutePicker: NumberPicker? = null
//    var ampmpicker: NumberPicker? = null
//    var doneButton: Button? = null
//    var currentTimeButton: Button? = null
//    var rightNow = Calendar.getInstance()
//    var btn_otp: NTButton? = null
//    var btn_save: NTButton? = null
//    var currentMarker: Marker? = null
//    var currentdriverMarker:Marker?=null
//    var sourcepick: NTTextView? = null
//    var start_rotation = 0f
//    private var srcLatitude = 0.0
//    private var srcLongitude = 0.0
//    private var destLatitude = 0.0
//    private var destLongitude = 0.0
//    private var stop1Latitude = 0.0
//    private var stop1Longitude = 0.0
//    private var stop2Latitude = 0.0
//    private var stop2Longitude = 0.0
//    private var currentLatLng: LatLng? = null
//    var CurrentStatus = " "
//    var strPickType = ""
//    var lnrSearch: RelativeLayout? = null
//    var ll_stop_one: RelativeLayout? = null
//    var ll_stop_two: RelativeLayout? = null
//    var ll_srcdest: LinearLayout? = null
//    var ll_Stopsdesc: LinearLayout? = null
//    var ll_price_details: LinearLayout? = null
//    var ll_add_to_driver: LinearLayout? = null
//    var ll_swipe: LinearLayout? = null
//    var ll_schedule_details: LinearLayout? = null
//    var ll_pickup: TableLayout? = null
//    var btn_schedule_close: ImageView? = null
//    var ic_add_stop_plus: ImageView? = null
//    var image_delete_stop_one: ImageView? = null
//    var image_delete_stop_two: ImageView? = null
//    var ic_swap: ImageView? = null
//    var txt_stop_desc: NTTextView? = null
//    var frmDesthome: NTTextView? = null
//    var staticDest: NTTextView? = null
//    var txt_welcome: NTTextView? = null
//    var txt_stop_title: NTBoldTextView? = null
//    var add_note_to_driver: NTBoldTextView? = null
//    var notes_layout: LinearLayout? = null
//    var btn_Next: NTButton? = null
//    var note_one: NTTextView? = null
//    var note_two: NTTextView? = null
//    var note_three: NTTextView? = null
//    var note_four: NTTextView? = null
//    var note_five: NTTextView? = null
//    var note_six: NTTextView? = null
//    var note_seven: NTTextView? = null
//    var btn_done: NTBoldTextView? = null
//    var btn_service_close: ImageView? = null
//
//    var btn_add_to_driver_close: ImageView? = null
//    var img_confirm_pickup_back: ImageView? = null
//    var img_exit: ImageView? = null
//    var txt_payment_label: NTBoldTextView? = null
//
//    var btnRequestNext: NTButton? = null
//    var confirm_and_request: NTButton? = null
//    var btn_add_note_for_driver: NTButton? = null
//    var driver_note_added_text: NTTextView? = null
//    var tv_pickup_note: NTEditText? = null
//    var driver_note_added: RelativeLayout? = null
//    var driver_note_close: ImageView? = null
//    var edt_pickup_note: NTEditText? = null
//    var tl_pickup_note_edit: TextInputLayout? = null
//    var ll_add_note_for_driver: LinearLayout? = null
//    var tv_name_profile: NTTextView? = null
//    var txt_rating_amount: NTBoldTextView? = null
//    var temp_height:Boolean? = true
//    var viewPager2: ViewPager2? = null
//    var img_back_service: ImageView? = null
//    var mapfocus_service: ImageView? = null
//    var img_profile: NTCircularImageView?=null
//    var img_profile_task: ImageView?=null
//    var img_profile_close1: ImageView?=null
//    var img_profile_close2: ImageView?=null
//    var img_profile_close3: ImageView?=null
//    var img_profile_task_plus: ImageView?=null
//    var img_profile_task_detail: LinearLayout?=null
//    var img_task1: LinearLayout?=null
//    var img_task2: LinearLayout?=null
//    var img_task3: LinearLayout?=null
//
//    //main
//
//    var main: LinearLayout? = null
//    var ride: ImageView? = null
//    var img_package_delivery: ImageView? = null
//    var rv_home_service_list: RecyclerView? = null
//
//    // Package
//    var packagemain: LinearLayout? = null
//    var packagee: LinearLayout? = null
//    var img_backArrow: ImageView? = null
//    var pickupdropdetails: NTButton? = null
//    var img_pack: NTBoldTextView? = null
//    //packagetask
//    var packagetask: LinearLayout? = null
//    var packagetasklist: LinearLayout? = null
//    var layout_package: LinearLayout? = null
//    var ll_task_plus: LinearLayout? = null
//    var ll_package_item_task: LinearLayout? = null
//    var ll_package_amont_detail: LinearLayout? = null
//    var ll_package_trip: LinearLayout? = null
//    var img_backarrowtask: ImageView? = null
//
//
//    var ll_home_text: LinearLayout? = null
//    var ll_work_text: LinearLayout? = null
//    var applycoupon: NTTextView? = null
//    var nt_work_phone: NTTextView? = null
//    var nt_home_phone: NTTextView? = null
//    var bd_work_search: NTBoldTextView? = null
//    var bd_home_search: NTBoldTextView? = null
//    var bd_package_item: NTBoldTextView? = null
//    var task_temp: NTBoldTextView? = null
//    var work_add_txt: ImageView? = null
//    var home_add_txt: ImageView? = null
//    var task_plus: ImageView? = null
//    var recylerview_list: RecyclerView? = null
//    var task_back: ImageView? = null
//
//    var ll_totalFair: LinearLayout? = null
//    //task
//    var task_dis_min: NTTextView? = null
//    var s:Snackbar? = null
//    var delivery_charge: NTBoldTextView? = null
//    var txt_totalFair: NTBoldTextView? = null
//    var viewFlipper: ViewFlipper? = null
//    var banner_bg:ImageView?= null
//    var cd_recyclerview_task: CardView? = null
//    var ll_task_details: LinearLayout? = null
//    var bt_save_task_details: NTButton? = null
//    var sc_task_payment: ToggleButton? = null
//    var img_detail_photo: ImageView? = null
//    var bd_item_name: NTBoldTextView? = null
//    var img_item_image: ImageView? = null
//    var img_totalFair: ImageView? = null
//    var ed_item_dec: NTEditText? = null
//    var insuranceBitmap: Bitmap? = null
//    var btn_reqst_trip_task: NTButton? = null
//    var task_optional: NTTextView? = null
//    var  hide_inovice: ImageView? = null
//    // OnSwipeListener onSwipeTouchListener;
//    var onSwipeTouchListener: OnSwipeTouchListener? = null
//    var cl_servicetype: CoordinatorLayout? = null
//    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
//        rootview = inflater.inflate(R.layout.fragment_home, container, false)
//        instance = this
//        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
//        loadingDialog = LoadingDialog(requireActivity())
//        this.display = requireActivity().getWindowManager().getDefaultDisplay()
//        logVal = getKey(requireContext(), "loggedIn")
//        println("logval=$logVal")
//        inputManager = requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
//        dates = datesFromCalender
//        //  loadingDialog = new LoadingDialog(activity);
//
//        //  loadingDialog.showDialog();
//
//        init(rootview)
//        setListener()
//        initMap()
//        loadServiceList()
//        GetEmergencyContactList()
//
//
//        databaseReference = FirebaseDatabase.getInstance("https://unico-del-default-rtdb.firebaseio.com/").reference.child("online_drivers")
//        ridedatabaseReference = FirebaseDatabase.getInstance("https://unico-del-default-rtdb.firebaseio.com/").reference.child("current_ride")
//        valueEventListener = FirebaseEventListenerHelper(this)
//        databaseReference!!.addChildEventListener(valueEventListener!!)
//        hideLayout()
//        params = llMapView!!.layoutParams
//        params!!.height = ViewGroup.LayoutParams.MATCH_PARENT
//        llMapView!!.layoutParams = params
//        txt_source_view!!.text = ""
//        txt_dest_view!!.text = ""
//        imgMenu!!.visibility = View.VISIBLE
//        mapfocus!!.visibility = View.GONE
//        lnrSearch!!.visibility = View.VISIBLE
//        val gps = GPSTracker(requireActivity())
//
//        val cal = Calendar.getInstance(Locale.getDefault())
//
//        val sunHeight: Double = SolarCalulations.CalculateSunHeight(gps.latitude, gps.longitude, cal)
//        if (sunHeight > 0) { //daylight mode
//            txt_welcome!!.text = requireActivity().resources.getString(R.string.good_morning) + getKey(requireActivity(), "user_name")
//        } else if (sunHeight < 0 && sunHeight >= -6) { //civil dusk
//            txt_welcome!!.text = requireActivity().resources.getString(R.string.good_noon) + getKey(requireActivity(), "user_name")
//        } else if (sunHeight < -6) { //night mode
//            txt_welcome!!.text =  requireActivity().resources.getString(R.string.good_eve) + getKey(requireActivity(), "user_name")
//        }
//        //   llbottomsheet!!.visibility = View.VISIBLE
//        //   imgMenu.setVisibility(View.VISIBLE);
//        //initMap();
//        //  llbottomsheet!!.gravity = Gravity.BOTTOM
//        BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
//
//        // onSwipeTouchListener = new OnSwipeTouchListener(activity, llService.findViewById(R.id.rv_ServiceTypes));
//        // onSwipeTouchListener = new OnSwipeTouchListener(activity, rv_ServiceTypes);
//        handleCheckStatus = Handler()
//        handleCheckStatusRoute = Handler()
//        main!!.visibility=View.VISIBLE
//        bottom_sheet!!.visibility=View.GONE
//        llMapView!!.visibility=View.GONE
//        mapfocus?.visibility=View.GONE
//        checkStaus()
//        listAddress
//        getstopsdesc()
//        android_id = Settings.Secure.getString(requireActivity().contentResolver,
//            Settings.Secure.ANDROID_ID)
//        putKey(requireActivity(), "corporate", "0")
//        return rootview
//    }
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//      //  Toast.makeText(context!!,"yes",Toast.LENGTH_SHORT).show()
//        databaseReference = FirebaseDatabase.getInstance("https://unico-del-default-rtdb.firebaseio.com/").reference.child("online_drivers")
//        ridedatabaseReference = FirebaseDatabase.getInstance("https://unico-del-default-rtdb.firebaseio.com/").reference.child("current_ride")
//    }
//
//
//    val listAddress: Unit
//        get() {
//            Utilities.PrintAPI_URL(URLHelper.LIST_ADDRESS, "GET")
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.LIST_ADDRESS, null, Response.Listener { response ->
//                Utilities.printAPI_Response(response.toString())
//                if (response != null) {
//                    try {
//                        val jsonArray = response.getJSONArray("data")
//                        if (jsonArray.length() > 0) {
//                            Utilities.printAPI_Response("Address Response = " + jsonArray.length())
//                            for (i in 0 until jsonArray.length()) {
//                                Utilities.printAPI_Response("Address Response = $i")
//                                val json = jsonArray.getJSONObject(i)
//                                if (json.getString("save_as") == "Home") {
//                                    home_address = json.getString("address")
//                                    home_latitude = json.getString("lat")
//                                    home_longitiude = json.getString("lng")
//                                    home_address_id = json.getString("id")
//                                } else if (json.getString("save_as") == "Office") {
//                                    work_address_id = json.getString("id")
//                                    work_address = json.getString("address")
//                                    work_latitude = json.getString("lat")
//                                    work_longitiude = json.getString("lng")
//                                }
//                            }
//                        } else {
//                            home_address = null
//                            home_latitude = null
//                            home_longitiude = null
//                            home_address_id = null
//                            work_address_id = null
//                            work_address = null
//                            work_latitude = null
//                            work_longitiude = null
//                        }
//                    } catch (e: Exception) {
//                        e.printStackTrace()
//                    }
//                }
//            }, Response.ErrorListener { error ->
//                var json: String? = null
//                var Message: String
//                val response = error.networkResponse
//                if (response != null && response.data != null) {
//                    try {
//                        val errorObj = JSONObject(String(response.data))
//                        println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                        if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                            try {
//                                utils.showAlert(getActivity(), errorObj.optString("message"))
//                            } catch (e: Exception) {
//                                utils.showAlert(getActivity(), getString(R.string.something_went_wrong))
//                            }
//                        } else if (response.statusCode == 401) {
//                        } else if (response.statusCode == 422) {
//                            json = NTApplication.trimMessage(String(response.data))
//                            if (json !== "" && json != null) {
//                                utils.showAlert(getActivity(), json)
//                            } else {
//                                utils.showAlert(getActivity(), getString(R.string.please_try_again))
//                            }
//                        } else if (response.statusCode == 503) {
//                            utils.showAlert(getActivity(), getString(R.string.server_down))
//                        } else {
//                            utils.showAlert(getActivity(), getString(R.string.please_try_again))
//                        }
//                    } catch (e: Exception) {
//                        utils.showAlert(getActivity(), getString(R.string.something_went_wrong))
//                    }
//                } else {
//                    if (error is NoConnectionError) {
//                        utils.showAlert(getActivity(), getString(R.string.oops_connect_your_internet))
//                    } else if (error is NetworkError) {
//                        utils.showAlert(getActivity(), getString(R.string.oops_connect_your_internet))
//                    } else if (error is TimeoutError) {
//                    }
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = getKey(requireActivity(), "lang")!!
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Content-Type"] = "application/json"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }
//
//    private fun setStatusBarDim(dim: Boolean) {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//            requireActivity().window.statusBarColor = if (dim) Color.TRANSPARENT else ContextCompat.getColor(requireActivity(), getThemedResId(R.attr.colorPrimaryDark))
//        }
//    }
//
//    private fun getThemedResId(@AttrRes attr: Int): Int {
//        val a = requireActivity().theme.obtainStyledAttributes(intArrayOf(attr))
//        val resId = a.getResourceId(0, 0)
//        a.recycle()
//        return resId
//    }
//
//    private fun init(rootview: View?) {
//        rtlStaticMarker = rootview!!.findViewById<View>(R.id.rtlStaticMarker) as RelativeLayout
//        rtlConfirmStaticMarker = rootview?.findViewById<View>(R.id.rtlConfirmStaticMarker) as RelativeLayout
//        imgDestination = rootview?.findViewById<View>(R.id.imgDestination) as ImageView
//        btnDone = rootview?.findViewById<View>(R.id.btnDone) as NTButton
//        ll_tip = rootview?.findViewById<View>(R.id.ll_tip) as LinearLayout
//        notip = rootview?.findViewById<View>(R.id.notip) as NTTextView
//        tip1 = rootview?.findViewById<View>(R.id.tip1) as NTTextView
//        tip2 = rootview?.findViewById<View>(R.id.tip2) as NTTextView
//        tip3 = rootview?.findViewById<View>(R.id.tip3) as NTTextView
//        tip4 = rootview?.findViewById<View>(R.id.tip4) as NTTextView
//        homeBottomsheet = rootview?.findViewById<View>(R.id.bottom_sheet) as FrameLayout
//        llMapView = rootview?.findViewById<View>(R.id.llMapView) as LinearLayout
//        corporate_personal_switch = rootview?.findViewById<View>(R.id.corporate_personal_switch) as SwitchCompat
//        ll_home = rootview?.findViewById<View>(R.id.ll_home) as TableLayout
//        ll_work = rootview?.findViewById<View>(R.id.ll_work) as TableLayout
//
//        //main
//        ride = rootview?.findViewById<View>(R.id.ride) as ImageView
//        img_package_delivery = rootview?.findViewById<View>(R.id.img_package_delivery) as ImageView
//        main = rootview?.findViewById<View>(R.id.main) as LinearLayout
//        rv_home_service_list=rootview?.findViewById<View>(R.id.rv_home_service_list) as RecyclerView
//
//        //package
//        packagemain= rootview?.findViewById<View>(R.id.ll_packagemain) as LinearLayout
//        packagee= rootview?.findViewById<View>(R.id.packagee) as LinearLayout
//        img_backArrow = rootview?.findViewById<View>(R.id.img_backArrow) as ImageView
//        img_backarrowtask = rootview?.findViewById<View>(R.id.img_backarrowtask) as ImageView
//        pickupdropdetails= rootview?.findViewById<View>(R.id.pickupdropdetails) as NTButton
//        img_pack= rootview?.findViewById<View>(R.id.img_pack) as NTBoldTextView
//        applycoupon = rootview?.findViewById<View>(R.id.apply_coupon_paclage) as NTTextView
//        //task
//        cd_recyclerview_task= rootview?.findViewById<View>(R.id.cd_recyler_task) as CardView
//        ll_task_details= rootview?.findViewById<View>(R.id.ll_task_details) as LinearLayout
//        bt_save_task_details= rootview?.findViewById<View>(R.id.bt_save_task_details) as NTButton
//        sc_task_payment = rootview?.findViewById<View>(R.id.sc_task_payment) as ToggleButton
//        img_detail_photo = rootview?.findViewById<View>(R.id.img_detail_photo) as ImageView
//        bd_item_name = rootview?.findViewById<View>(R.id.bd_item_name) as NTBoldTextView
//        txt_totalFair = rootview?.findViewById<View>(R.id.txt_totalFair) as NTBoldTextView
//        img_item_image = rootview?.findViewById<View>(R.id.img_item_image) as ImageView
//        img_totalFair = rootview?.findViewById<View>(R.id.img_totalFair) as ImageView
//        ed_item_dec = rootview?.findViewById<View>(R.id.ed_item_dec) as NTEditText
//        btn_reqst_trip_task= rootview?.findViewById<View>(R.id.bt_rqst_trip_task) as NTButton
//        viewFlipper= rootview?.findViewById<View>(R.id.View_fliper_id) as ViewFlipper
//        banner_bg= rootview?.findViewById<View>(R.id.banner_bg) as ImageView
//        task_dis_min= rootview?.findViewById<View>(R.id.task_time_mins) as NTTextView
//        task_optional= rootview?.findViewById<View>(R.id.task_optional) as NTTextView
//        delivery_charge= rootview?.findViewById<View>(R.id.delivery_fare) as NTBoldTextView
//        ll_totalFair = rootview?.findViewById<View>(R.id.ll_totalFair) as LinearLayout
//        hide_inovice = rootview?.findViewById<View>(R.id.hide_inovice) as ImageView
//    //    llOnTrip_invoice = rootview?.findViewById<View>(R.id.llOnTrip_invoice) as LinearLayout
//        //packagetask
//        packagetask= rootview?.findViewById<View>(R.id.packagetask) as LinearLayout
//        layout_package= rootview?.findViewById<View>(R.id.layout_package) as LinearLayout
//        packagetasklist= rootview?.findViewById<View>(R.id.packagetasklist) as LinearLayout
//        ll_task_plus= rootview?.findViewById<View>(R.id.ll_task_plus) as LinearLayout
//        ll_package_amont_detail= rootview?.findViewById<View>(R.id.ll_package_amount_detail) as LinearLayout
//        ll_package_trip= rootview?.findViewById<View>(R.id.ll_package_trip) as LinearLayout
//        ll_package_item_task= rootview?.findViewById<View>(R.id.ll_package_item_task) as LinearLayout
//        work_text= rootview?.findViewById<View>(R.id.work_textt) as NTTextView
//        home_text= rootview?.findViewById<View>(R.id.home_textt) as NTTextView
//        ll_home_text= rootview?.findViewById<View>(R.id.ll_home_search) as LinearLayout
//        ll_work_text= rootview?.findViewById<View>(R.id.ll_work_search) as LinearLayout
//        nt_work_phone= rootview?.findViewById<View>(R.id.nt_work_phone) as NTTextView
//        nt_home_phone= rootview?.findViewById<View>(R.id.nt_home_phone) as NTTextView
//        bd_work_search=rootview?.findViewById<View>(R.id.bd_work_search) as NTBoldTextView
//        bd_home_search=rootview?.findViewById<View>(R.id.bd_home_search) as NTBoldTextView
//        bd_package_item=rootview?.findViewById<View>(R.id.bd_package_item) as NTBoldTextView
//        task_temp=rootview?.findViewById<View>(R.id.task_temp) as NTBoldTextView
//        work_add_txt = rootview?.findViewById<View>(R.id.work_add_txt) as ImageView
//        home_add_txt = rootview?.findViewById<View>(R.id.home_add_txt) as ImageView
//        task_plus = rootview?.findViewById<View>(R.id.task_plus) as ImageView
//        recylerview_list = rootview?.findViewById<View>(R.id.recyclerview_list) as RecyclerView
//        task_back = rootview?.findViewById<View>(R.id.task_back) as ImageView
//        txt_paymode_mode = rootview?.findViewById<View>(R.id.txt_paymode_mod) as NTTextView
//        // home_txt_address = rootview?.findViewById<View>(R.id.home_txt_address) as NTTextView
//        //  work_txt_address = rootview?.findViewById<View>(R.id.work_txt_address) as NTTextView
//        //  work_little = rootview?.findViewById<View>(R.id.work_little) as NTBoldTextView
//
//        //   home_little = rootview?.findViewById<View>(R.id.home_little) as NTBoldTextView
//        recylerview_list?.layoutManager = LinearLayoutManager(activity!!)
//        recylerview_list?.addItemDecoration(DividerItemDecoration(context!!,DividerItemDecoration.VERTICAL))
//
//
//        sourcepick = rootview?.findViewById<View>(R.id.sourcepick) as NTTextView
//        imgMenu = rootview?.findViewById<View>(R.id.imgMenu) as ImageView
//        scheduleTime = rootview?.findViewById<View>(R.id.time) as NTTextView
//        mapfocus = rootview?.findViewById<View>(R.id.mapfocus) as ImageView
//        imgSos = rootview?.findViewById<View>(R.id.imgSos) as ImageView
//        tv_pickup_note = rootview?.findViewById<View>(R.id.tv_pickup_note) as NTEditText
//        driver_note_added_text = rootview?.findViewById<View>(R.id.driver_note_added_text) as NTTextView
//        driver_note_added = rootview?.findViewById<View>(R.id.driver_note_added) as RelativeLayout
//        driver_note_close = rootview?.findViewById<View>(R.id.img_driver_noteclose) as ImageView
//        edt_pickup_note = rootview?.findViewById<View>(R.id.edt_pickup_note) as NTEditText
//        tl_pickup_note_edit = rootview?.findViewById<View>(R.id.tl_pickup_note_edit) as TextInputLayout
//        ll_add_note_for_driver = rootview?.findViewById<View>(R.id.ll_add_note_for_driver) as LinearLayout
//        btn_add_note_for_driver = rootview?.findViewById<View>(R.id.btn_add_note_for_driver) as NTButton
//        //  mChipView = (Chip)rootview?.findViewById(R.id.action_chip);
//        chip_group = rootview?.findViewById<View>(R.id.chip_group) as ChipGroup
//        chip_group_comment = rootview?.findViewById<View>(R.id.chip_group_comment) as ChipGroup
//        cl_servicetype = rootview?.findViewById<View>(R.id.ll_service_type) as CoordinatorLayout
//        ll_contact = rootview?.findViewById<View>(R.id.ll_contact) as LinearLayout
//        ll_Schedule_trip = rootview?.findViewById<View>(R.id.ll_Schedule_trip) as LinearLayout
//        staticaddressLayer = rootview?.findViewById<View>(R.id.staticaddressLayer) as LinearLayout
//        bottom_sheet = rootview?.findViewById<View>(R.id.fragment_soruce_and_destination) as RelativeLayout
//        // drawer = rootview?.findViewById<View>(R.id.drawer_layout) as DrawerLayout
//        drawer = requireActivity().findViewById<View>(R.id.drawer_layout) as DrawerLayout
//        frmSource =rootview?.findViewById<View>(R.id.frmSource) as NTTextView
//        frmDest = bottom_sheet!!.findViewById<View>(R.id.frmDest) as NTTextView
//        // search_place_recyclerView = bottom_sheet!!.findViewById<View>(R.id.search_place_recyclerView) as RecyclerView
//        staticDest = rootview?.findViewById<View>(R.id.staticDest) as NTTextView
//        add_home = bottom_sheet!!.findViewById<View>(R.id.add_home) as NTTextView
//        add_work = bottom_sheet!!.findViewById<View>(R.id.add_work) as NTTextView
//        stop1address = bottom_sheet!!.findViewById<View>(R.id.txt_stop_one) as NTTextView
//        stop2address = bottom_sheet!!.findViewById<View>(R.id.txt_stop_two) as NTTextView
//
//        llService = rootview?.findViewById<View>(R.id.llService) as LinearLayout
//        service_buttons = rootview?.findViewById<View>(R.id.service_button) as LinearLayout
//        ll_SourceDestLayout = rootview?.findViewById<View>(R.id.ll_SourceDestLayout) as LinearLayout
//        //  llbottomsheet = rootview?.findViewById<View>(R.id.llbottomsheet) as LinearLayout
//        rv_rateCard = rootview?.findViewById<View>(R.id.rv_rateCard) as RecyclerView
//        btn_close = rootview?.findViewById<View>(R.id.btn_close) as ImageView
//        knowMore = rootview?.findViewById<View>(R.id.rateCard_know_more) as NTTextView
//        //webView = (WebView) rootview?.findViewById(R.id.rateCard_webView);
//        rv_ServiceTypes = rootview?.findViewById<View>(R.id.rv_ServiceTypes) as RecyclerView
//        rv_ServiceTypes_shimmer = rootview?.findViewById<View>(R.id.rv_ServiceTypes_shimmer) as ShimmerRecyclerView
//
//        // account_type = (Switch) rootview?.findViewById(R.id.account_type);
//        // btn_apprxFare = (NTButton) rootview?.findViewById(R.id.btn_apprxFare);
//        // btn_extras = (NTButton) rootview?.findViewById(R.id.btn_extras);
//        //old serivce detail
//        // btn_Payment = (NTTextView) ll_service_detail.findViewById(R.id.btn_Payment);
//        //   txt_apply_coupon = (NTTextView) ll_service_detail.findViewById(R.id.txt_apply_coupon);
//        // btn_service_close = (ImageView) ll_service_detail.findViewById(R.id.btn_service_close);
//        //  btn_service_detail_confirm = (NTButton) ll_service_detail.findViewById(R.id.btnRequestRideConfirmService);
//        txt_source_view = rootview?.findViewById<View>(R.id.txt_source_view) as NTTextView
//        txt_dest_view = rootview?.findViewById<View>(R.id.txt_dest_view) as NTTextView
//        lnrSearch = bottom_sheet!!.findViewById<View>(R.id.lnrSearch) as RelativeLayout
//        ll_stop_one = bottom_sheet!!.findViewById<View>(R.id.ll_stop_one) as RelativeLayout
//        ll_stop_two = bottom_sheet!!.findViewById<View>(R.id.ll_stop_two) as RelativeLayout
//        ll_srcdest = bottom_sheet!!.findViewById<View>(R.id.ll_srcdest) as LinearLayout
//        ll_Stopsdesc = bottom_sheet!!.findViewById<View>(R.id.ll_Stopsdesc) as LinearLayout
//        ll_pickup = bottom_sheet!!.findViewById<View>(R.id.ll_pickup) as TableLayout
//        ic_add_stop_plus = bottom_sheet!!.findViewById<View>(R.id.ic_add_stop_plus) as ImageView
//        ic_swap = bottom_sheet!!.findViewById<View>(R.id.ic_swap) as ImageView
//        image_delete_stop_one = bottom_sheet!!.findViewById<View>(R.id.image_delete_stop_one) as ImageView
//        image_delete_stop_two = bottom_sheet!!.findViewById<View>(R.id.image_delete_stop_two) as ImageView
//        txt_stop_desc = bottom_sheet!!.findViewById<View>(R.id.txt_stop_desc) as NTTextView
//        frmDesthome = bottom_sheet!!.findViewById<View>(R.id.frmDesthome) as NTTextView
//        ll_service_detail = rootview?.findViewById<View>(R.id.ll_service_detail) as LinearLayout
//        img_personal = rootview?.findViewById<View>(R.id.img_personal) as ImageView
//        img_corporate = rootview?.findViewById<View>(R.id.img_corporate) as ImageView
//
//        txt_personal_corporate = rootview?.findViewById<View>(R.id.btn_corp_personal) as NTTextView
//        ic_arrow = rootview?.findViewById<View>(R.id.ic_arrow) as ImageButton
//        btn_add_to_driver_close = rootview?.findViewById<View>(R.id.btn_add_to_driver_close) as ImageView
//        btn_done = bottom_sheet!!.findViewById<View>(R.id.SDDone) as NTBoldTextView
//        ll_confirm_pickup = rootview?.findViewById<View>(R.id.ll_confirm_pickup) as LinearLayout
//        ll_add_to_driver = rootview?.findViewById<View>(R.id.ll_add_to_driver) as LinearLayout
//        ll_swipe = rootview?.findViewById<View>(R.id.ll_swipe) as LinearLayout
//        img_back_service = rootview?.findViewById<View>(R.id.img_back_service) as ImageView
//        mapfocus_service = rootview?.findViewById<View>(R.id.mapfocus_service) as ImageView
//        btnRequestNext = rootview?.findViewById<View>(R.id.btnRequestNext) as NTButton
//        //  notes_layout = (LinearLayout)rootview?. findViewById(R.id.notes_layout);
//        add_note_to_driver = rootview?.findViewById<View>(R.id.add_note_to_driver) as NTBoldTextView
//        txt_welcome = rootview?.findViewById<View>(R.id.txt_welcome) as NTTextView
//        //txt_payment_label = (NTBoldTextView) rootview?.findViewById(R.id.txt_payment_label);
//
//        ll_schedule_details = rootview?.findViewById<View>(R.id.ll_schedule_details) as LinearLayout
//
//        btn_schedule_close = rootview?.findViewById<View>(R.id.btn_schedule_close) as ImageView
//        img_confirm_pickup_back = rootview?.findViewById<View>(R.id.img_confirm_pickup_back) as ImageView
//        confirm_and_request = rootview?.findViewById<View>(R.id.confirm_and_request) as NTButton
//        img_exit = rootview?.findViewById<View>(R.id.img_exit) as ImageView
//        txt_stop_title = bottom_sheet!!.findViewById<View>(R.id.txt_stop_title) as NTBoldTextView
//        btn_Next = bottom_sheet!!.findViewById<View>(R.id.btn_Next) as NTButton
//        llExtras = rootview?.findViewById<View>(R.id.llExtras) as LinearLayout
//        fl_service = rootview?.findViewById<View>(R.id.bottom_sheet_rv) as FrameLayout
//        appr_btn_close = rootview?.findViewById<View>(R.id.appr_btn_close) as ImageView
//        chk_select_promoCode = rootview?.findViewById<View>(R.id.chk_select_promoCode) as CheckBox
//        chk_pet = rootview?.findViewById<View>(R.id.chk_pet) as CheckBox
//        chk_child_seat = rootview?.findViewById<View>(R.id.chk_child_seat) as CheckBox
//        chk_station_wagon = rootview?.findViewById<View>(R.id.chk_station_wagon) as CheckBox
//        chk_handicap = rootview?.findViewById<View>(R.id.chk_handicap) as CheckBox
//        chk_ladies_only = rootview?.findViewById<View>(R.id.chk_ladies_only) as CheckBox
//        chk_fixedRate = rootview?.findViewById<View>(R.id.chk_fixedRate) as CheckBox
//        chk_booster_seat = rootview?.findViewById<View>(R.id.chk_booster_seat) as CheckBox
//        txt_message = rootview?.findViewById<View>(R.id.txt_message) as NTEditText
//        btn_extra_save = rootview?.findViewById<View>(R.id.btn_extra_save) as NTButton
//        btn_extra_save!!.setOnClickListener(this)
//        img_corporate!!.setOnClickListener(this)
//
//     //   fl_service!!.call
//        //  txt_personal_corporate.setOnClickListener(this);
//        ic_arrow!!.setOnClickListener(this)
//        img_personal!!.setOnClickListener(this)
//        llRateCard = rootview?.findViewById<View>(R.id.llRateCard) as LinearLayout
//        llLocationSelection = rootview?.findViewById<View>(R.id.llLocationSelection) as LinearLayout
//        llOnTrip_invoice = rootview?.findViewById<View>(R.id.llOnTrip_invoice) as LinearLayout
//        ll_close_id = rootview?.findViewById<View>(R.id.ll_close_id) as LinearLayout
//        ll_source_Dest_details= rootview?.findViewById<View>(R.id.ll_close_id) as LinearLayout
//        llOnTrip_bottomView = rootview?.findViewById<View>(R.id.llOnTrip_bottomView) as LinearLayout
//        llOnTrip = rootview?.findViewById<View>(R.id.llOnTrip) as LinearLayout
//        llOnTripInfo = rootview?.findViewById<View>(R.id.llOnTripInfo) as LinearLayout
//        btn_support = rootview?.findViewById<View>(R.id.btn_support) as NTTextView
//        btn_cancelTrip = rootview?.findViewById<View>(R.id.btn_cancelTrip) as NTTextView
//        btn_rate = rootview?.findViewById<View>(R.id.btn_rate) as NTButton
//        et_rateComment = rootview?.findViewById<View>(R.id.et_rateComment) as NTEditText
//        add_to_fav = rootview?.findViewById<View>(R.id.add_to_fav) as NTTextView
//        llOnTrip_invoice!!.setOnClickListener(this)
//        ll_close_id!!.setOnClickListener(this)
//        ll_source_Dest_details!!.setOnClickListener(this)
//        /*      iv_rateOne = (ImageView) rootview?.findViewById(R.id.iv_rateOne);
//        iv_rateTwo = (ImageView) rootview?.findViewById(R.id.iv_rateTwo);
//        iv_rateThree = (ImageView) rootview?.findViewById(R.id.iv_rateThree);
//        iv_rateFour = (ImageView) rootview?.findViewById(R.id.iv_rateFour);*/iv_rateFive = rootview?.findViewById<View>(R.id.iv_rateFive) as ImageView
//        // iv_selectedRating = (ImageView) rootview?.findViewById(R.id.iv_selectedRating);
//        providerCall = rootview?.findViewById<View>(R.id.providerCall) as NTTextView
//        providerPicture = rootview?.findViewById<View>(R.id.driver_image) as NTCircularImageView
//        providerServicePicture = rootview?.findViewById<View>(R.id.service_image) as ImageView
//        providerName = rootview?.findViewById<View>(R.id.providerName) as NTTextView
//        providerRating = rootview?.findViewById<View>(R.id.providerRating) as NTTextView
//        providerfinalRating = rootview?.findViewById<View>(R.id.providerfinalRating) as RatingBar
//        providerServiceType = rootview?.findViewById<View>(R.id.providerServiceType) as NTTextView
//        ProviderStatus = rootview?.findViewById<View>(R.id.ProviderStatus) as NTTextView
//        ll_cancel_trip = rootview?.findViewById<View>(R.id.ll_cancel_trip) as LinearLayout
//        ll_share_trip = rootview?.findViewById<View>(R.id.ll_share_trip) as LinearLayout
//        ll_support_trip = rootview?.findViewById<View>(R.id.ll_support) as LinearLayout
//        ll_layout_stop_two = rootview?.findViewById<View>(R.id.ll_layout_stop_two) as RelativeLayout
//        ll_layout_stop_one = rootview?.findViewById<View>(R.id.ll_layout_stop_one) as RelativeLayout
//        onTrip_Pickup = rootview?.findViewById<View>(R.id.onTrip_Pickup) as NTTextView
//        onTrip_drop = rootview?.findViewById<View>(R.id.onTrip_drop) as NTTextView
//        onTrip_Stopone = rootview?.findViewById<View>(R.id.ontrip_stop_one) as NTTextView
//        onTrip_Stoptwo = rootview?.findViewById<View>(R.id.ontrip_stop_two) as NTTextView
//        onTripinfo_Pickup = rootview?.findViewById<View>(R.id.onTrip_Pickup1) as NTTextView
//        onTripinfo_drop = rootview?.findViewById<View>(R.id.onTrip_drop1) as NTTextView
//        ProviderNumberPlate = rootview?.findViewById<View>(R.id.ProviderNumberPlate) as NTBoldTextView
//        tv_toll = rootview?.findViewById<View>(R.id.tv_toll) as NTTextView
//        tv_extra_fare = rootview?.findViewById<View>(R.id.tv_extra_fare) as NTTextView
//        tv_vat = rootview?.findViewById<View>(R.id.tv_vat) as NTTextView
//        tv_bookingId = rootview?.findViewById<View>(R.id.tv_bookingId) as NTTextView
//        tv_flat_fee = rootview?.findViewById<View>(R.id.tv_flat_fee) as NTTextView
//        payment_mode_label=rootview?.findViewById<View>(R.id.payment_mode_label) as NTTextView
//        tv_baseFare = rootview?.findViewById<View>(R.id.tv_baseFare) as NTTextView
//        tv_discountFare = rootview?.findViewById<View>(R.id.tv_discountFare) as NTTextView
//        tv_totalFare = rootview?.findViewById<View>(R.id.tv_totalFare) as NTTextView
//        tv_distanceFare = rootview?.findViewById<View>(R.id.tv_distanceFare) as NTTextView
//        tv_waitingFare = rootview?.findViewById<View>(R.id.tv_waitingFare) as NTTextView
//        tv_waitingStopFare = rootview?.findViewById<View>(R.id.tv_waitingStopFare) as NTTextView
//        tv_minFare = rootview?.findViewById<View>(R.id.tv_minFare) as NTTextView
//        llRating = rootview?.findViewById<View>(R.id.llRating) as LinearLayout
//        llInvoice = rootview?.findViewById<View>(R.id.llInvoice) as LinearLayout
//        txt_rating_amount = rootview?.findViewById<View>(R.id.txt_rating_amount) as NTBoldTextView
//        img_profile= rootview?.findViewById<View>(R.id.img_profile) as NTCircularImageView
//        img_profile_task= rootview?.findViewById<View>(R.id.img_profile_task) as ImageView
//        img_profile_close1= rootview?.findViewById<View>(R.id.img_profile_close1) as ImageView
//        img_profile_close2= rootview?.findViewById<View>(R.id.img_profile_close2) as ImageView
//        img_profile_close3= rootview?.findViewById<View>(R.id.img_profile_close3) as ImageView
//        img_profile_task_plus= rootview?.findViewById<View>(R.id.img_profile_task_plus) as ImageView
//        img_profile_task_detail= rootview?.findViewById<View>(R.id.img_detail) as LinearLayout
//        img_task1= rootview?.findViewById<View>(R.id.img_task1) as LinearLayout
//        img_task2= rootview?.findViewById<View>(R.id.img_task2) as LinearLayout
//        img_task3= rootview?.findViewById<View>(R.id.img_task3) as LinearLayout
//        tv_name_profile = rootview?.findViewById<View>(R.id.tv_name_profile) as NTTextView
//        driver_name = rootview?.findViewById<View>(R.id.driver_name) as NTBoldTextView
//        driver_name_blow = rootview?.findViewById<View>(R.id.driver_name_below) as NTTextView
//        sharetrip = rootview?.findViewById<View>(R.id.sharetrip) as NTTextView
//        lnrWaitingForProviders = rootview?.findViewById<View>(R.id.lnrWaitingForProviders) as LinearLayout
//        lblNoMatch = rootview?.findViewById<View>(R.id.lblNoMatch) as NTBoldTextView
//        btnCancelRide = rootview?.findViewById<View>(R.id.btnCancelRide) as NTButton
//        datePicker = rootview?.findViewById<View>(R.id.custom_picker_date) as NumberPicker
//        ampmpicker = rootview?.findViewById<View>(R.id.custom_picker_ampm) as NumberPicker
//        hourPicker = rootview.findViewById<View>(R.id.custom_picker_hour) as NumberPicker
//        minutePicker = rootview.findViewById<View>(R.id.custom_picker_minute) as NumberPicker
//        doneButton = rootview.findViewById<View>(R.id.custom_picker_set) as Button
//        // currentTimeButton = (Button) view.findViewById(R.id.);
//        datePicker!!.displayedValues = dates
//        datePicker!!.isFocusable = true
//        datePicker!!.isFocusableInTouchMode = true
//        datePicker!!.minValue = 0
//        datePicker!!.maxValue = dates!!.size - 1
//        datePicker!!.setFormatter { value -> dates!![value] }
//        datePicker!!.setOnValueChangedListener { picker, oldVal, newVal ->
//            selected_date = newVal.toString()
//            // Toast.makeText(activity, String.valueOf(dates[Integer.parseInt(selected_date)]), Toast.LENGTH_SHORT).show();
//            //  scheduleTime.setText(String.valueOf(dates[Integer.parseInt(selected_date)]));
//        }
//        selected_date = dates!![datePicker!!.value]
//        simpleTimePicker = rootview.findViewById<View>(R.id.simpleTimePicker) as TimePicker
//        simpleTimePicker!!.setIs24HourView(false) // used to display AM/PM mode
//        ampmpicker!!.value = rightNow[Calendar.AM_PM]
//        ampmpicker!!.maxValue = Calendar.AM
//        ampmpicker!!.minValue = Calendar.PM
//        ampmpicker!!.setOnValueChangedListener { picker, oldVal, newVal ->
//            ampm = newVal.toString()
//            //  scheduleTime.setText(String.valueOf(dates[Integer.parseInt(selected_date)]));
//        }
//
//        // perform set on time changed listener event
//        simpleTimePicker!!.setOnTimeChangedListener { view, hourOfDay, minute ->
//            // display a toast with changed values of time picker
//            //Toast.makeText(activity, hourOfDay + "  " + minute, Toast.LENGTH_SHORT).show();
//            time = "$hourOfDay:$minute"
//            /*                SimpleDateFormat sdf = new SimpleDateFormat("hh:mm");
//                SimpleDateFormat sdfs = new SimpleDateFormat("hh:mm a");
//                Date dt;
//                try {
//
//
//                    if (utils.checktimings(time)) {
//                        dt = sdf.parse(time);
//                        System.out.println("Time Display:" + sdfs.format(dt)); // <-- I got result here
//                        selected_time = "" + sdfs.format(dt);
////                                scheduleTime.setText(choosedTime);
//                    } else {
//                        Toast toast = new Toast(activity);
//                        toast.makeText(activity, "choose different time", Toast.LENGTH_SHORT).show();
//                    }
//                } catch (ParseException e) {
//                    e.printStackTrace();
//                }*/
//            //   scheduleTime.setText(String.valueOf(dates[Integer.parseInt(selected_date)]) +" " +selected_time);
//            //   scheduleTime.setText(selected_time); // set the current time in text view
//        }
//
//
//        /*   datePicker.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
//            @Override
//            public void onValueChange(final NumberPicker datePicker, final int i, final int i1) {
//                selected_date = (datePicker.getDisplayedValues()[datePicker.getValue()]);
//
//            }
//        });*/hourPicker!!.minValue = 0
//        hourPicker!!.maxValue = 12
//        hourPicker!!.value = rightNow[Calendar.HOUR_OF_DAY]
//        minutePicker!!.minValue = 0
//        minutePicker!!.maxValue = 59
//        minutePicker!!.value = rightNow[Calendar.MINUTE]
//        doneButton!!.setOnClickListener(this)
//        //  currentTimeButton.setOnClickListener(this);
//        rootview.isFocusableInTouchMode = true
//        rootview.requestFocus()
//        rootview.setOnKeyListener(View.OnKeyListener { v, keyCode, event ->
//            if (event.action != KeyEvent.ACTION_DOWN) {
//                return@OnKeyListener false
//            }
//            if (keyCode == KeyEvent.KEYCODE_HOME) {
//                Log.d("Test", "Home button pressed!")
//            } else if (keyCode == KeyEvent.KEYCODE_BACK) {
//                // Toast.makeText(getActivity(), " Main OnBackpress Click", Toast.LENGTH_SHORT).show();
//              //  Toast.makeText(getActivity(), " Main"+Utilities.LAYOUT_VALUE.toString(), Toast.LENGTH_SHORT).show()
//                when (Utilities.LAYOUT_VALUE) {
//
//                    SHOW_LOCATION_LAYOUT -> if (main!!.visibility == View.VISIBLE) {
//                        return@OnKeyListener false
//                    } else if (ll_srcdest!!.visibility == View.VISIBLE) {
//                        if (rtlStaticMarker!!.visibility == View.VISIBLE) {
//                            bottom_sheet!!.visibility = View.VISIBLE
//                            Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT_EXPANDED
//                            rtlStaticMarker!!.visibility = View.GONE
//
//                            // break
//                        } else {
//
//                            stop1address!!.setText("")
//                            ll_stop_one!!.visibility = View.GONE
//                            stop2address!!.setText("")
//                            ll_stop_two!!.visibility = View.GONE
//                            putKey(requireActivity(), "stop1_latitude", "")
//                            putKey(requireActivity(), "stop1_longitude", "")
//                            putKey(requireActivity(), "stop1_address", "")
//                            putKey(requireActivity(), "stop2_latitude", "")
//                            putKey(requireActivity(), "stop2_longitude", "")
//                            putKey(requireActivity(), "stop2_address", "")
//                            llMapView!!.visibility=View.GONE
//                            main!!.visibility=View.VISIBLE
//                         //   Toast.makeText(context!!,"yes1",Toast.LENGTH_SHORT).show()
//                            Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//                        }
//                    } else {
//                        return@OnKeyListener false
//                    }
//                    SHOW_LOCATION_LAYOUT_EXPANDED -> if (rtlStaticMarker!!.visibility == View.VISIBLE) {
//                        bottom_sheet!!.visibility = View.VISIBLE
//                        Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT_EXPANDED
//                        rtlStaticMarker!!.visibility = View.GONE
//
//                        //  break
//                    } else if (lnrSearch!!.visibility == View.VISIBLE) {
//
//                        return@OnKeyListener false
//                    } else {
//                        stop1address!!.setText("")
//                        ll_stop_one!!.visibility = View.GONE
//                        stop2address!!.setText("")
//                        ll_stop_two!!.visibility = View.GONE
//                        putKey(requireActivity(), "stop1_latitude", "")
//                        putKey(requireActivity(), "stop1_longitude", "")
//                        putKey(requireActivity(), "stop1_address", "")
//                        putKey(requireActivity(), "stop2_latitude", "")
//                        putKey(requireActivity(), "stop2_longitude", "")
//                        putKey(requireActivity(), "stop2_address", "")
//
//
//                    }
//                    SHOW_SERVICE_LAYOUT -> if (ll_service_detail!!.visibility == View.VISIBLE) {
//                        ll_service_detail!!.visibility = View.GONE
//                    } else {
//                        img_back_service!!.performClick()
//                    }
//                    SHOW_ONTRIP_LAYOUT ->{
//                        if(llOnTrip_invoice!!.visibility == View.VISIBLE)
//                        {
//                            llOnTrip_invoice!!.visibility = View.GONE
//                            //  ll_dropped_img!!.visibility=View.GONE
//                            ll_totalFair!!.visibility=View.VISIBLE
//
//                            SharedHelper.putKey(activity!!,"invoice","")
//                        }
//
//
//                    }
//                    SHOW_FINDING_DRIVER_LAYOUT ->                             //Toast.makeText(getActivity(), "SHOW_PAYMENT_LAYOUT", Toast.LENGTH_SHORT).show();
//                        Utilities.LAYOUT_VALUE = SHOW_FINDING_DRIVER_LAYOUT
//                    SHOW_EXTRA_LAYOUT ->                             //Toast.makeText(getActivity(), "SHOW_EXTRA_LAYOUT", Toast.LENGTH_SHORT).show();
//                        Utilities.LAYOUT_VALUE = SHOW_SERVICE_LAYOUT
//                    SHOW_RATECARD_LAYOUT ->                             // Toast.makeText(getActivity(), "SHOW_RATECARD_LAYOUT", Toast.LENGTH_SHORT).show();
//                        if (webView!!.visibility == View.VISIBLE) {
//                            webView!!.visibility = View.GONE
//                        } else {
//                            Utilities.LAYOUT_VALUE = SHOW_SERVICE_LAYOUT
//                        }
//                    SHOW_PAYMENT_LAYOUT ->                             //Toast.makeText(getActivity(), "SHOW_PAYMENT_LAYOUT", Toast.LENGTH_SHORT).show();
//                        Utilities.LAYOUT_VALUE = SHOW_SERVICE_LAYOUT
//                    else -> {
//                        stop1address!!.setText("")
//                        ll_stop_one!!.visibility = View.GONE
//                        stop2address!!.setText("")
//                        ll_stop_two!!.visibility = View.GONE
//                        putKey(requireActivity(), "stop1_latitude", "")
//                        putKey(requireActivity(), "stop1_longitude", "")
//                        putKey(requireActivity(), "stop1_address", "")
//                        putKey(requireActivity(), "stop2_latitude", "")
//                        putKey(requireActivity(), "stop2_longitude", "")
//                        putKey(requireActivity(), "stop2_address", "")
//
//                    }
//                }
//                layoutChange()
//            }
//            false
//        })
//        ll_work!!.setOnClickListener {
//            //    ll_work(strPickType)
//        }
//        ll_home!!.setOnClickListener {
//            //   ll_home(strPickType)
//        }
//    }
//
//    inner class CustomInfoWindowAdapter(private val context: Activity?, var eta_time: String?) : InfoWindowAdapter {
//        override fun getInfoWindow(marker: Marker): View {
//            context!!.layoutInflater.inflate(R.layout.timing_map, null).also { this@FragmentHome.viewtime = it }
//            txt_minutes = viewtime!!.findViewById<View>(R.id.txt_minutes) as NTTextView
//            // TextView txt_location = (TextView) view.findViewById(R.id.txt_location);
//
//            //   txt_minutes.setText(SharedHelper.getKey(context, "eta_time"));
//            txt_minutes!!.text = eta_time
//
////            txt_location.setText(marker.getSnippet());
//            return viewtime as View
//        }
//
//        override fun getInfoContents(p0: Marker?): View {
//            TODO("Not yet implemented")
//        }
//
//
//    }
//
//    fun ll_home(desc: String) {
//        if (home_txt_address!!.text.toString() == "") {
//            putKey(requireActivity(), "FragmentListAddress", "Fragment")
//            callFrage(FragmentListAddress(), "List Address")
//            // alertDialog.dismiss();
//        } else {
//            if (desc == "pick") {
//                frmSource!!.setText("")
//
//                // alertDialog.dismiss();
//                frmSource!!.setText(home_address)
//                source_address = home_address
//                val l = java.lang.Double.valueOf(home_latitude)
//                val lo = java.lang.Double.valueOf(home_longitiude)
//                val sourceLatLngg = LatLng(l, lo)
//                sourceLatLng = sourceLatLngg
//                source_lat = home_latitude
//                source_lng = home_longitiude
//                frmSource!!.setText(home_address)
//                source_address = home_address
//                val markerOptions = MarkerOptions()
//                    .anchor(0.5f, 0.75f)
//                    .position(sourceLatLngg)
//                    .icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_source))
//                myMarker = mMap!!.addMarker(markerOptions)
//                sourceMarker = mMap!!.addMarker(markerOptions)
//                putKey(requireActivity(), "s_address", source_address)
//                putKey(requireActivity(), "s_latitude", source_lat)
//                putKey(requireActivity(), "s_longitude", source_lng)
//
////            flowValue = 1;
////            getServiceList();
////            if (cardInfoArrayList.size() > 0) {
////                getCardDetailsForPayment(cardInfoArrayList.get(0));
////            }
////            layoutChanges();
//            } else {
//                frmDest!!.setText("")
//                frmDest!!.setText(home_address)
//                dest_address = home_address
//
//                // alertDialog.dismiss();
//                val wl = java.lang.Double.valueOf(home_latitude)
//                val wlong = java.lang.Double.valueOf(home_longitiude)
//                destLatLng = LatLng(wl, wlong)
//                dest_lat = home_latitude + ""
//                dest_lng = home_longitiude + ""
//                if (destinationMarker != null) destinationMarker!!.remove()
//                val destMarker = MarkerOptions()
//                    .position(destLatLng!!).title(dest_address)
//                    .icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_destination))
//                destinationMarker = mMap!!.addMarker(destMarker)
//                val builder = LatLngBounds.Builder()
//                if (sourceMarker != null) builder.include(sourceMarker!!.position)
//                if (destinationMarker != null) builder.include(destinationMarker!!.position)
//                val bounds = builder.build()
//                val width = resources.displayMetrics.widthPixels
//                val height = resources.displayMetrics.heightPixels
//                val padding = (width * 0.20).toInt()
//                val cu = CameraUpdateFactory.newLatLngBounds(bounds, padding)
//                mMap!!.animateCamera(cu)
//                putKey(requireActivity(), "d_address", dest_address)
//                putKey(requireActivity(), "d_latitude", dest_lat)
//                putKey(requireActivity(), "d_longitude", dest_lng)
//
////                    String url = getUrl(Double.parseDouble(source_lat), Double.parseDouble(source_lng)
////                            , Double.parseDouble(dest_lat), Double.parseDouble(dest_lng));
//                Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//                layoutChange()
//            }
//        }
//    }
//
//    fun ll_work(desc: String) {
//        if (work_txt_address!!.text.toString() == "") {
//            putKey(requireActivity(), "FragmentListAddress", "Fragment")
//            callFrage(FragmentListAddress(), "List Address")
//            // alertDialog.dismiss();
//        } else {
//            if (desc == "pick") {
//                frmSource!!.setText("")
//                frmSource!!.setText(work_address)
//                source_address = work_address
//                val l = java.lang.Double.valueOf(work_latitude)
//                val lo = java.lang.Double.valueOf(work_longitiude)
//                val sourceLatLngg = LatLng(l, lo)
//                sourceLatLng = sourceLatLngg
//                source_lat = work_latitude
//                source_lng = work_longitiude
//                frmSource!!.setText(work_address)
//                source_address = work_address
//                val markerOptions = MarkerOptions()
//                    .anchor(0.5f, 0.75f)
//                    .position(sourceLatLngg)
//                    .icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_source))
//                myMarker = mMap!!.addMarker(markerOptions)
//                sourceMarker = mMap!!.addMarker(markerOptions)
//                putKey(requireActivity(), "s_address", source_address)
//                putKey(requireActivity(), "s_latitude", source_lat)
//                putKey(requireActivity(), "s_longitude", source_lng)
//                //alertDialog.dismiss();
////            flowValue = 1;
////            getServiceList();
////            if (cardInfoArrayList.size() > 0) {
////                getCardDetailsForPayment(cardInfoArrayList.get(0));
////            }
////            layoutChanges();
//            } else {
//                frmDest!!.setText(work_address)
//                dest_address = work_address
//
//                //alertDialog.dismiss();
//                val wl = java.lang.Double.valueOf(work_latitude)
//                val wlong = java.lang.Double.valueOf(work_longitiude)
//                destLatLng = LatLng(wl, wlong)
//                dest_lat = work_latitude + ""
//                dest_lng = work_longitiude + ""
//                if (destinationMarker != null) destinationMarker!!.remove()
//                val destMarker = MarkerOptions()
//                    .position(destLatLng!!).title(dest_address)
//                    .icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_destination))
//                destinationMarker = mMap!!.addMarker(destMarker)
//                val builder = LatLngBounds.Builder()
//                if (sourceMarker != null) builder.include(sourceMarker!!.position)
//                if (destinationMarker != null) builder.include(destinationMarker!!.position)
//                val bounds = builder.build()
//                val width = resources.displayMetrics.widthPixels
//                val height = resources.displayMetrics.heightPixels
//                val padding = (width * 0.20).toInt()
//                val cu = CameraUpdateFactory.newLatLngBounds(bounds, padding)
//                mMap!!.animateCamera(cu)
//                putKey(requireActivity(), "d_address", dest_address)
//                putKey(requireActivity(), "d_latitude", dest_lat)
//                putKey(requireActivity(), "d_longitude", dest_lng)
//
////                    String url = getUrl(Double.parseDouble(source_lat), Double.parseDouble(source_lng)
////                            , Double.parseDouble(dest_lat), Double.parseDouble(dest_lng));
//                Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//                layoutChange()
//            }
//        }
//    }
//
//    /**
//     * Extras Class
//     */
//    private fun setListener() {
//        imgMenu!!.setOnClickListener(this)
//        imgSos!!.setOnClickListener(this)
//        mapfocus!!.setOnClickListener(this)
//        frmSource!!.setOnClickListener(this)
//        frmDest!!.setOnClickListener(this)
//
//        stop1address!!.setOnClickListener(this)
//        stop2address!!.setOnClickListener(this)
//        sourcepick!!.setOnClickListener(this)
//        add_home!!.setOnClickListener(this)
//        add_work!!.setOnClickListener(this)
//        edt_pickup_note!!.setOnClickListener(this)
//        driver_note_close!!.setOnClickListener(this)
//        btn_add_note_for_driver!!.setOnClickListener(this)
//        notip!!.setOnClickListener(this)
//        tip1!!.setOnClickListener(this)
//        tip2!!.setOnClickListener(this)
//        tip3!!.setOnClickListener(this)
//        tip4!!.setOnClickListener(this)
//        // rv_ServiceTypes.setOnTouchListener(this);
//        // frmDest.requestFocus();
//        // frmDest.setEnabled(true);
//
//        ll_Schedule_trip!!.setOnClickListener(this)
//        //  btn_apprxFare.setOnClickListener(this);
//        //  btn_extras.setOnClickListener(this);
//        //  btn_Payment.setOnClickListener(this);
//        //   txt_apply_coupon.setOnClickListener(this);
//        btnCancelRide!!.setOnClickListener(this)
//        btn_close!!.setOnClickListener(this)
//        appr_btn_close!!.setOnClickListener(this)
//        llOnTrip!!.setOnClickListener(this)
//        llInvoice!!.setOnClickListener(this)
//        llRating!!.setOnClickListener(this)
//        add_to_fav!!.setOnClickListener(this)
//        btn_support!!.setOnClickListener(this)
//        providerCall!!.setOnClickListener(this)
//        btn_cancelTrip!!.setOnClickListener(this)
//        sharetrip!!.setOnClickListener(this)
//        btn_rate!!.setOnClickListener(this)
//        /*       iv_rateOne.setOnClickListener(this);
//        iv_rateTwo.setOnClickListener(this);
//        iv_rateThree.setOnClickListener(this);
//        iv_rateFour.setOnClickListener(this);*/iv_rateFive!!.setOnClickListener(this)
//        // touchOutside.setOnClickListener(this);
//        ll_pickup!!.setOnClickListener(this)
//        btnDone!!.setOnClickListener(this)
//        sc_task_payment!!.setOnTouchListener { view, motionEvent ->
//            isTouchedpayment = true
//            false
//        }
//        sc_task_payment!!.setOnCheckedChangeListener { buttonView, isChecked ->
//            if (isTouched) {
//                isTouchedpayment = false
//                if (isChecked) {
//                    putKey(requireActivity(), "Payment_task", "1")
//                    img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                    img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//                    txt_personal_corporate!!.visibility = View.VISIBLE
//                    ic_arrow!!.visibility = View.GONE
//                    txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.corporate)
//                    txt_personal_corporate!!.isEnabled = false
//
//                } else {
//                    putKey(requireActivity(), "Payment_task", "0")
//                    img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                    img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//                    txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.personal)
//                    ic_arrow!!.visibility = View.VISIBLE
//                    txt_personal_corporate!!.isEnabled = true
//
//                }
//            }
//        }
//        corporate_personal_switch!!.setOnTouchListener { view, motionEvent ->
//            isTouched = true
//            false
//        }
//        corporate_personal_switch!!.setOnCheckedChangeListener { buttonView, isChecked ->
//            if (isTouched) {
//                isTouched = false
//                if (isChecked) {
//                    putKey(requireActivity(), "corporate", "1")
//                    img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                    img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//                    txt_personal_corporate!!.visibility = View.VISIBLE
//                    ic_arrow!!.visibility = View.GONE
//                    txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.corporate)
//                    txt_personal_corporate!!.isEnabled = false
//                    // txt_personal_corporate.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
//                    txt_paymode_mode!!.visibility = View.INVISIBLE
//                    if (getKey(requireActivity(), "corporate") == "1") {
//                        if (getKey(requireActivity(), "corporate_status")!!.isEmpty() || getKey(requireActivity(), "corporate_status").equals("0", ignoreCase = true)) {
//                            showAlert(getActivity(), "You are not a corporate account user. Kindly login to your corporate account to take Corporate Ride")
//                        } else {
//                        }
//                    }
//
//
//                    // txt_apply_coupon.setEnabled(false);
//                } else {
//                    putKey(requireActivity(), "corporate", "0")
//                    img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                    img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//                    txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.personal)
//                    ic_arrow!!.visibility = View.VISIBLE
//                    // txt_personal_corporate.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_arrow_forward_ios_24, 0);
//                    txt_personal_corporate!!.isEnabled = true
//                    txt_paymode_mode!!.visibility = View.VISIBLE
//                    // txt_apply_coupon.setEnabled(true);
//                }
//            }
//        }
//        ic_add_stop_plus!!.setOnClickListener(this)
//        ic_swap!!.setOnClickListener(this)
//        image_delete_stop_one!!.setOnClickListener(this)
//        image_delete_stop_two!!.setOnClickListener(this)
//        btn_done!!.setOnClickListener(this)
//        btn_Next!!.setOnClickListener(this)
//        //  btn_service_detail_confirm.setOnClickListener(this);
//        btnRequestNext!!.setOnClickListener(this)
//        img_back_service!!.setOnClickListener(this)
//         ll_swipe!!.setOnClickListener(this);
//        //  ll_swipe.setOnTouchListener(new RelativeLayoutTouchListener(this));
//        // ll_swipe.performClick();
//        mapfocus_service!!.setOnClickListener(this)
//        add_note_to_driver!!.setOnClickListener(this)
//        //  txt_payment_label.setOnClickListener(this);
//        frmDesthome!!.setOnClickListener(this)
//        //main
//     //   ride!!.setOnClickListener(this)
//        img_package_delivery!!.setOnClickListener(this)
//
//        //package
//        packagee!!.setOnClickListener(this)
//        img_backArrow!!.setOnClickListener(this)
//        img_backarrowtask!!.setOnClickListener(this)
//        pickupdropdetails!!.setOnClickListener(this)
//        work_add_txt!!.setOnClickListener(this)
//        home_add_txt!!.setOnClickListener(this)
//        task_plus!!.setOnClickListener(this)
//        task_back!!.setOnClickListener(this)
//        work_text!!.setOnClickListener(this)
//        home_text!!.setOnClickListener(this)
//        task_temp!!.setOnClickListener(this)
//        nt_home_phone!!.setOnClickListener(this)
//        nt_work_phone!!.setOnClickListener(this)
//        img_totalFair!!.setOnClickListener(this)
//        hide_inovice!!.setOnClickListener(this)
//        //task
//        bt_save_task_details!!.setOnClickListener(this)
//        img_detail_photo!!.setOnClickListener(this)
//        img_profile_task_plus!!.setOnClickListener(this)
//        ll_task_plus!!.setOnClickListener(this)
//        img_profile_close1!!.setOnClickListener(this)
//        img_profile_close2!!.setOnClickListener(this)
//        img_profile_close3!!.setOnClickListener(this)
//        btn_reqst_trip_task!!.setOnClickListener(this)
//        ll_home_text!!.setOnClickListener(this)
//        ll_package_item_task!!.setOnClickListener(this)
//        ll_work_text!!.setOnClickListener(this)
//        applycoupon!!.setOnClickListener(this)
//        task_optional!!.setOnClickListener(this)
///*
//        frmSource!!.setOnFocusChangeListener({ view, b ->
//            if (view.isFocused()) {
//                // Do whatever you want when the EditText is focused
//                // Example:
//                ll_Stopsdesc!!.visibility=View.INVISIBLE
//            }
//        })
//        frmSource!!.addTextChangedListener(object : TextWatcher {
//            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
//                ll_Stopsdesc!!.visibility=View.INVISIBLE
//            }
//            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
//                if (frmSource!!.text.toString().isEmpty()) {
//
//                    search_place_recyclerView!!.visibility=View.GONE
//                    ll_Stopsdesc!!.visibility=View.VISIBLE
//                    // getPlaces(search_places.text.toString(), desc)
//                    // ll_errorLayout?.setVisibility(View.GONE)
//                } else {
//                    if (frmSource!!.text.toString().length > 3 && frmSource!!.text.toString().length < 6) {
//                        search_place_recyclerView!!.visibility = View.VISIBLE
//                        ll_Stopsdesc!!.visibility=View.INVISIBLE
//                        getPlaces(frmSource!!.text.toString(), "source")
//                    } else if (frmSource!!.text.toString().length <=3) {
//                        ll_Stopsdesc!!.visibility=View.INVISIBLE
//                    }else{
//                        ll_Stopsdesc!!.visibility=View.VISIBLE
//                    }
//                }
//            }
//
//            override fun afterTextChanged(s: Editable) {
//                // search_place_recyclerView!!.visibility=View.GONE
//                // ll_Stopsdesc!!.visibility = View.INVISIBLE
//            }
//        })
//
//
//        frmDest!!.setOnFocusChangeListener({ view, b ->
//            if (view.isFocused()) {
//                // Do whatever you want when the EditText is focused
//                // Example:
//                ll_Stopsdesc!!.visibility=View.INVISIBLE
//            }
//        })
//        frmDest!!.addTextChangedListener(object : TextWatcher {
//            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
//                ll_Stopsdesc!!.visibility=View.INVISIBLE
//            }
//            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
//                if (frmDest!!.text.toString().isEmpty()) {
//
//                    search_place_recyclerView!!.visibility=View.GONE
//                    ll_Stopsdesc!!.visibility=View.VISIBLE
//                    // getPlaces(search_places.text.toString(), desc)
//                    // ll_errorLayout?.setVisibility(View.GONE)
//                } else {
//                    if (frmDest!!.text.toString().length > 3 && frmDest!!.text.toString().length < 6) {
//                        search_place_recyclerView!!.visibility = View.VISIBLE
//                        ll_Stopsdesc!!.visibility=View.INVISIBLE
//                        getPlaces(frmDest!!.text.toString(), "destination")
//                    } else if (frmDest!!.text.toString().length <=3) {
//                        ll_Stopsdesc!!.visibility=View.INVISIBLE
//                        }else{
//                        ll_Stopsdesc!!.visibility=View.VISIBLE
//                    }
//                }
//            }
//
//            override fun afterTextChanged(s: Editable) {
//               // search_place_recyclerView!!.visibility=View.GONE
//               // ll_Stopsdesc!!.visibility = View.INVISIBLE
//            }
//        })
//
//
//        stop1address!!.setOnFocusChangeListener({ view, b ->
//            if (view.isFocused()) {
//                // Do whatever you want when the EditText is focused
//                // Example:
//                ll_Stopsdesc!!.visibility=View.INVISIBLE
//            }
//        })
//        stop1address!!.addTextChangedListener(object : TextWatcher {
//            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
//                ll_Stopsdesc!!.visibility=View.INVISIBLE
//            }
//            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
//                if (stop1address!!.text.toString().isEmpty()) {
//
//                    search_place_recyclerView!!.visibility=View.GONE
//                    ll_Stopsdesc!!.visibility=View.VISIBLE
//                    // getPlaces(search_places.text.toString(), desc)
//                    // ll_errorLayout?.setVisibility(View.GONE)
//                } else {
//                    if (stop1address!!.text.toString().length > 3 && stop1address!!.text.toString().length < 6) {
//                        search_place_recyclerView!!.visibility = View.VISIBLE
//                        ll_Stopsdesc!!.visibility=View.INVISIBLE
//                        getPlaces(stop1address!!.text.toString(), "stop1")
//                    } else if (stop1address!!.text.toString().length <=3) {
//                        ll_Stopsdesc!!.visibility=View.INVISIBLE
//                    }else{
//                        ll_Stopsdesc!!.visibility=View.VISIBLE
//                    }
//                }
//            }
//
//            override fun afterTextChanged(s: Editable) {
//                // search_place_recyclerView!!.visibility=View.GONE
//                // ll_Stopsdesc!!.visibility = View.INVISIBLE
//            }
//        })
//
//
//        stop2address!!.setOnFocusChangeListener({ view, b ->
//            if (view.isFocused()) {
//                // Do whatever you want when the EditText is focused
//                // Example:
//                ll_Stopsdesc!!.visibility=View.INVISIBLE
//            }
//        })
//        stop2address!!.addTextChangedListener(object : TextWatcher {
//            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
//                ll_Stopsdesc!!.visibility=View.INVISIBLE
//            }
//            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
//                if (stop2address!!.text.toString().isEmpty()) {
//
//                    search_place_recyclerView!!.visibility=View.GONE
//                    ll_Stopsdesc!!.visibility=View.VISIBLE
//                    // getPlaces(search_places.text.toString(), desc)
//                    // ll_errorLayout?.setVisibility(View.GONE)
//                } else {
//                    if (stop2address!!.text.toString().length > 3 && stop2address!!.text.toString().length < 6) {
//                        search_place_recyclerView!!.visibility = View.VISIBLE
//                        ll_Stopsdesc!!.visibility=View.INVISIBLE
//                        getPlaces(stop2address!!.text.toString(), "stop2")
//                    } else if (stop2address!!.text.toString().length <=3) {
//                        ll_Stopsdesc!!.visibility=View.INVISIBLE
//                    }else{
//                        ll_Stopsdesc!!.visibility=View.VISIBLE
//                    }
//                }
//            }
//
//            override fun afterTextChanged(s: Editable) {
//                // search_place_recyclerView!!.visibility=View.GONE
//                // ll_Stopsdesc!!.visibility = View.INVISIBLE
//            }
//        })*/
//        //  btn_service_close.setOnClickListener(this);
//        btn_add_to_driver_close!!.setOnClickListener(this)
//        btn_schedule_close!!.setOnClickListener(this)
//        img_confirm_pickup_back!!.setOnClickListener(this)
//        confirm_and_request!!.setOnClickListener(this)
//        img_exit!!.setOnClickListener(this)
//        chk_select_promoCode!!.setOnCheckedChangeListener { buttonView, isChecked ->
//            if (isChecked) {
//                val fragmentOffers = FragmentOffers()
//                val transaction = requireActivity().supportFragmentManager.beginTransaction()
//                transaction.replace(R.id.frame, fragmentOffers)
//                transaction.addToBackStack("Offers")
//                transaction.commit()
//                chk_select_promoCode!!.isChecked = false
//                // chk_select_promoCode
//                //  chk_select_promoCode.setText("TEST");
//            } else {
//                // chk_select_promoCode.setText("");
//            }
//        }
//        BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet))
//            .setBottomSheetCallback(object : BottomSheetCallback() {
//                override fun onStateChanged(bottomSheet: View, newState: Int) {
//                    when (newState) {
//                        BottomSheetBehavior.STATE_HIDDEN ->                                 // lnrSearch.setVisibility(View.VISIBLE);
//                            //finish();
//                            // activity.finish();
//                            Toast.makeText(activity, "STATE_HIDDEN", Toast.LENGTH_LONG).show()
//                        BottomSheetBehavior.STATE_COLLAPSED -> {
//                            //  setStatusBarDim(false);
//                            //  rootview.findViewById(R.id.bottom_sheet).setMinimumHeight(500);
//                            mapfocus!!.visibility = View.GONE
//                            lnrSearch!!.visibility = View.VISIBLE
//                            ll_srcdest!!.visibility = View.GONE
//                            ll_pickup!!.visibility = View.INVISIBLE
//                            ll_home!!.visibility = View.VISIBLE
//                            ll_work!!.visibility = View.VISIBLE
//                            ll_Stopsdesc!!.visibility = View.GONE
//                        }
//                        BottomSheetBehavior.STATE_EXPANDED -> {
//                            //   setStatusBarDim(false);
//                            // Toast.makeText(activity,"STATE_EXPANDED",Toast.LENGTH_LONG).show();
//                            ll_srcdest!!.visibility = View.VISIBLE
//                            ll_pickup!!.visibility = View.VISIBLE
//                            ll_home!!.visibility = View.GONE
//                            ll_work!!.visibility = View.GONE
//                            lnrSearch!!.visibility = View.GONE
//                            mapfocus!!.visibility = View.GONE
//                            ll_Stopsdesc!!.visibility = View.VISIBLE
//                        }
//                        else -> if (BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state == BottomSheetBehavior.STATE_EXPANDED) {
//                            // Toast.makeText(activity,"ALready",Toast.LENGTH_SHORT).show();
//                            stop1address!!.setText("")
//                            ll_stop_one!!.visibility = View.GONE
//                            stop2address!!.setText("")
//                            ll_stop_two!!.visibility = View.GONE
//                            ic_swap!!.visibility = View.GONE
//                            ic_add_stop_plus!!.visibility = View.GONE
//                            putKey(requireActivity(), "stop1_latitude", "")
//                            putKey(requireActivity(), "stop1_longitude", "")
//                            putKey(requireActivity(), "stop1_address", "")
//                            putKey(requireActivity(), "stop2_latitude", "")
//                            putKey(requireActivity(), "stop2_longitude", "")
//                            putKey(requireActivity(), "stop2_address", "")
//                            BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
//                            BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
//                            // llbottomsheet!!.gravity = Gravity.BOTTOM
//                            // BottomSheetBehavior.from(rootview?.findViewById(R.id.bottom_sheet)).setPeekHeight(250);
//                            // BottomSheetBehavior.from(rootview?.findViewById(R.id.bottom_sheet)).setState(BottomSheetBehavior.STATE_HALF_EXPANDED);
//                            // BottomSheetBehavior.from(rootview?.findViewById(R.id.bottom_sheet)).setState(BottomSheetBehavior.STATE_EXPANDED);
//                        } else {
//                            //  llbottomsheet.setGravity(Gravity.BOTTOM);
//                            if (getKey(requireActivity(), "fromexit") == "fromexit") {
//                                hidekeyboard()
//
//                                putKey(requireActivity(), "fromexit", "")
//                                ll_pickup!!.visibility = View.INVISIBLE
//                                // llbottomsheet!!.gravity = Gravity.BOTTOM
//                                stop1address!!.setText("")
//                                ll_stop_one!!.visibility = View.GONE
//                                stop2address!!.setText("")
//                                ll_stop_two!!.visibility = View.GONE
//                                ic_swap!!.visibility = View.GONE
//                                ic_add_stop_plus!!.visibility = View.GONE
//                                putKey(requireActivity(), "stop1_latitude", "")
//                                putKey(requireActivity(), "stop1_longitude", "")
//                                putKey(requireActivity(), "stop1_address", "")
//                                putKey(requireActivity(), "stop2_latitude", "")
//                                putKey(requireActivity(), "stop2_longitude", "")
//                                putKey(requireActivity(), "stop2_address", "")
//                                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
//                                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
//                            } else {
//
//                                // BottomSheetBehavior.from(rootview?.findViewById(R.id.bottom_sheet)).setPeekHeight(activity.getResources().getDimensionPixelSize(R.dimen._230sdp));
//                                ll_srcdest!!.visibility = View.VISIBLE
//                                ll_pickup!!.visibility = View.VISIBLE
//                                ll_home!!.visibility = View.GONE
//                                ll_work!!.visibility = View.GONE
//                                lnrSearch!!.visibility = View.GONE
//                                mapfocus!!.visibility = View.GONE
//                                ll_Stopsdesc!!.visibility = View.VISIBLE
//                                // llbottomsheet!!.gravity = Gravity.TOP
//                                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._220sdp)
//                                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).setState(BottomSheetBehavior.STATE_EXPANDED)
//                            }
//                        }
//                    }
//                }
//
//                override fun onSlide(bottomSheet: View, slideOffset: Float) {
//                    var oldOffSet = 0.0
//                    val inRangeExpanding = oldOffSet < slideOffset
//                    val inRangeCollapsing = oldOffSet > slideOffset
//                    oldOffSet = slideOffset.toDouble()
//                }
//            })
//        /*      account_type.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
//            @Override
//            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
//
//                if (!isChecked) {
//                    if (SharedHelper.getKey(getActivity(), "corporate_status").isEmpty() || SharedHelper.getKey(getActivity(), "corporate_status").equalsIgnoreCase("0")) {
//                        utils.showCustomAlert(getActivity(), ALERT_WARNING, "Corporate Account", "You are not corporate account user. Kindly login to your corporate account to take Corporate Ride");
//                        account_type.setChecked(true);
//                        SharedHelper.putKey(getActivity(), "corporate", "0");
//                    } else {
//                        showCorporateDialog();
//
//                    }
//
//                }
//
//
//            }
//        });*/
//        fl_service
//        BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet_rv))
//                .setBottomSheetCallback(object : BottomSheetCallback() {
//                    override fun onStateChanged(bottomSheet: View, newState: Int) {
//
//                        when (newState) {
//                            BottomSheetBehavior.STATE_EXPANDED->{
//                                img_back_service!!.visibility = View.GONE
//                                mapfocus_service!!.visibility = View.GONE
//                                ll_swipe!!.visibility = View.GONE
//                                bottom_payment!!.visibility = View.GONE
//                            }
//                            BottomSheetBehavior.STATE_COLLAPSED->{
//                                img_back_service!!.visibility = View.VISIBLE
//                                mapfocus_service!!.visibility = View.VISIBLE
//                                ll_swipe!!.visibility = View.VISIBLE
//                                val animation1: Animation = AnimationUtils.loadAnimation(activity!!.applicationContext, R.anim.slide_up)
//                                bottom_payment!!.animation=animation1
//                                bottom_payment!!.visibility = View.VISIBLE
//
//                            }
//
//                        }
//                    }
//
//                    override fun onSlide(bottomSheet: View, slideOffset: Float) {
//                        var oldOffSet = 0.0
//                        val inRangeExpanding = oldOffSet < slideOffset
//                        val inRangeCollapsing = oldOffSet > slideOffset
//                        oldOffSet = slideOffset.toDouble()
//                    }
//                })
//        rv_ServiceTypes!!.setOnTouchListener(OnTouchListener { v, event ->
//            val action = event.action
//            when (action) {
//                MotionEvent.ACTION_DOWN ->
//                    // Disallow NestedScrollView to intercept touch events.
//                   // Toast.makeText(context!!,"yes",Toast.LENGTH_SHORT).show()
//                    v.parent.requestDisallowInterceptTouchEvent(true)
//                MotionEvent.ACTION_UP ->                         // Allow NestedScrollView to intercept touch events.
//                    v.parent.requestDisallowInterceptTouchEvent(true)
//            }
//
//            // Handle RecyclerView touch events.
//            v.onTouchEvent(event)
//            true
//        })
//        rv_ServiceTypes_shimmer!!.setOnTouchListener(OnTouchListener { v, event ->
//            val action = event.action
//            when (action) {
//                MotionEvent.ACTION_DOWN ->
//                    // Disallow NestedScrollView to intercept touch events.
//                    // Toast.makeText(context!!,"yes",Toast.LENGTH_SHORT).show()
//                    v.parent.requestDisallowInterceptTouchEvent(true)
//                MotionEvent.ACTION_UP ->                         // Allow NestedScrollView to intercept touch events.
//                    v.parent.requestDisallowInterceptTouchEvent(true)
//            }
//
//            // Handle RecyclerView touch events.
//            v.onTouchEvent(event)
//            true
//        })
//
//    }
//
//    fun showCorporateDialog() {
//        val builder3 = AlertDialog.Builder(getActivity())
//        val inflater3 = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
//        val layout3 = inflater3.inflate(R.layout.layout_alert, null)
//        builder3.setCancelable(false)
//        builder3.setView(layout3)
//        builder3.create()
//        val alertDialog3 = builder3.create()
//        val tv_alert_title = layout3.findViewById<View>(R.id.tv_alert_title) as NTTextView
//        val tv_alert_desc = layout3.findViewById<View>(R.id.tv_alert_desc) as NTTextView
//        val tv_alert_okBtn = layout3.findViewById<View>(R.id.tv_alert_okBtn) as NTTextView
//        val tv_alert_noBtn = layout3.findViewById<View>(R.id.tv_alert_noBtn) as NTTextView
//        tv_alert_title.text = resources.getString(R.string.alert_corporate_title)
//        tv_alert_desc.text = resources.getString(R.string.alert_corporate_msg)
//        tv_alert_okBtn.text = resources.getString(R.string.ok)
//        tv_alert_noBtn.text = resources.getString(R.string.cancel)
//        tv_alert_okBtn.setOnClickListener {
//            account_type!!.isChecked = false
//            putKey(requireActivity(), "corporate", "1")
//            alertDialog3.dismiss()
//        }
//        tv_alert_noBtn.setOnClickListener {
//            account_type!!.isChecked = true
//            putKey(requireActivity(), "corporate", "0")
//            alertDialog3.dismiss()
//        }
//        alertDialog3.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        alertDialog3.window!!.attributes.windowAnimations = R.style.dialog_animation
//        alertDialog3.window!!.setBackgroundDrawableResource(android.R.color.transparent)
//        alertDialog3.show()
//    }
//
//    private fun initMap() {
//        if (mMap == null) {
//            if (isAdded) {
//                fm = childFragmentManager
//                mapFragment = fm!!.findFragmentById(R.id.provider_map) as SupportMapFragment?
//                if (mapFragment != null) {
//                    mapFragment!!.getMapAsync(this)
//                }
//            }
//        }
//        googleApiClient = GoogleApiClient.Builder(requireActivity())
//            .addConnectionCallbacks(this)
//            .addOnConnectionFailedListener(this)
//            .addApi(LocationServices.API)
//            .build()
//
//        if(getKey(requireActivity(), "loggedIn").equals("true")) {
//            createLocationRequest()
//        }
//
//    }
//    private fun loadServiceList(){
//
//
//        loadingDialog!!.showDialog()
//        Utilities.PrintAPI_URL(URLHelper.HOME_SERVICE, "GET")
//        val url = URLHelper.HOME_SERVICE
//        Utilities.PrintAPI_URL("Header =", url)
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(url, null, Response.Listener { response ->
//            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//            Utilities.printAPI_Response(response.toString())
//            if (response.optString("success") == "1") {
//                try {
//
//                    home_servicelist = ArrayList()
//                    home_servicelist_viewFliper = ArrayList()
//                    var serviceItem_home: Datum
//                    val jsonArray = response.getJSONArray("data")
//                    val jsonArray_banners = response.getJSONArray("banners")
//                    val jsonArray_banners_img = response.getJSONArray("banner_img")
//                    for (i in 0 until response.optJSONArray("data").length()) {
//                        serviceItem_home = Datum()
//                        serviceItem_home.serviceId = Integer.valueOf(jsonArray.optJSONObject(i).optString("id"))
//                        serviceItem_home.serviceName = jsonArray.optJSONObject(i).optString("name")
//                        serviceItem_home.serviceImage = jsonArray.optJSONObject(i).optString("image")
//                        home_servicelist!!.add(serviceItem_home)
//                      //  home_servicelist_viewFliper!!.add(jsonArray.optJSONObject(i).optString("image"))
//                    }
//                     for (i in 0 until response.optJSONArray("banners").length()) {
//
//                        home_servicelist_viewFliper!!.add(jsonArray_banners.optJSONObject(i).optString("image"))
//                    }
//                    for (i in 0 until response.optJSONArray("banner_img").length()) {
//
//                        Picasso.with(requireContext()).load(jsonArray_banners_img.optJSONObject(i).optString("image")).into(banner_bg!!)
//                    }
//
//
//                    homeserviceList = HomeServiceList(requireActivity(),home_servicelist!!, ll_service_detail!!, rv_home_service_list!!, imgMenu!!,object : ItemClickListenerrr {
//                        override fun onItemClick(position: Int,value:String) {
//
//                            if(value.equals("2")){
//                                imgMenu!!.visibility=View.GONE
//                                package_layout()
//                                img_pack!!.text="Package" +
//                                        " delivery"
//                                SharedHelper.putKey(context!!,"home_id",value)
//                            }
//                           else if(value.equals("8"))
//                            {
//                               imgMenu!!.visibility=View.VISIBLE
//                               Toast.makeText(context!!,"Coming Soon",Toast.LENGTH_SHORT).show()
//                            }
//                            else if(value.equals("6"))
//                            {
//                                imgMenu!!.visibility=View.GONE
//                                package_layout()
//                                img_pack!!.text="Medi boy"
//                                SharedHelper.putKey(context!!,"home_id",value)
//                            }
//                           else  {
//                                imgMenu!!.visibility=View.GONE
//                                ride_layout()
//                                SharedHelper.putKey(context!!,"home_id",value)
//                            }
//
//                         //   value_service_sent(value)
//
//                        }
//                    },object:ItemClickListenerrrr {
//                        override fun onItemClick(position: Int, v: String) {
//                            imgMenu!!.visibility=View.GONE
//                            SharedHelper.putKey(context!!,"home_id",v)
//                            if(v.equals("2")){
//                                package_layout()
//                                img_pack!!.text="Package delivery"
//                                SharedHelper.putKey(context!!,"home_id",v)
//                            }
//                            else if(v.equals("8"))
//                            {
//                                imgMenu!!.visibility=View.VISIBLE
//                                Toast.makeText(context!!,"Coming Soon",Toast.LENGTH_SHORT).show()
//                            }
//                            else if(v.equals("6"))
//                            {
//                                imgMenu!!.visibility=View.GONE
//                                img_pack!!.text="Medi boy"
//                                package_layout()
//                                SharedHelper.putKey(context!!,"home_id",v)
//                            }
//                            else  {
//                                ride_layout()
//                                SharedHelper.putKey(context!!,"home_id",v)
//                            }
//                        }
//
//                    })
//                    rv_home_service_list!!.layoutManager = GridLayoutManager(getActivity(),4)
//                    rv_home_service_list!!.adapter = homeserviceList
//                    for (j in 0 until home_servicelist_viewFliper!!.size)
//                    {
//                     //   Toast.makeText(context!!,home_servicelist_viewFliper!!.size.toString(),Toast.LENGTH_SHORT).show()
//                        image_viewFliper(home_servicelist_viewFliper!![j])
//                    }
//                }catch (e:JSONException)
//                {
//                    e.printStackTrace()
//                }
//
//            }
//
//
//        }, Response.ErrorListener { error ->
//            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//            try {
//                try {
//                    var json: String? = null
//                    var Message: String
//                    val response = error.networkResponse
//                    if (response != null && response.data != null) {
//                        try {
//                            val errorObj = JSONObject(String(response.data))
//                            println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                                try {
//                                    utils.showAlert(getActivity(), errorObj.optString("message"))
//                                } catch (e: Exception) {
//                                    utils.showAlert(getActivity(), getString(R.string.something_went_wrong))
//                                    e.printStackTrace()
//                                }
//                            } else if (response.statusCode == 401) {
////                            refreshAccessToken();
//                            } else if (response.statusCode == 422) {
//                                json = NTApplication.trimMessage(String(response.data))
//                                if (json !== "" && json != null) {
//                                    utils.showAlert(getActivity(), json)
//                                } else {
//                                    utils.showAlert(getActivity(), getString(R.string.please_try_again))
//                                }
//                            } else if (response.statusCode == 503) {
//                                utils.showAlert(getActivity(), getString(R.string.server_down))
//                            } else {
//                                utils.showAlert(getActivity(), getString(R.string.please_try_again))
//                            }
//                        } catch (e: Exception) {
//                            utils.showAlert(getActivity(), getString(R.string.something_went_wrong))
//                            e.printStackTrace()
//                        }
//                    } else {
//                        if (error is NoConnectionError) {
//                            utils.showAlert(getActivity(), getString(R.string.oops_connect_your_internet))
//                        } else if (error is NetworkError) {
//                            utils.showAlert(getActivity(), getString(R.string.oops_connect_your_internet))
//                        } else if (error is TimeoutError) {
//                        }
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//                Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = "en"
//                headers["Content-Type"] = "application/json"
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//
//
//    }
//    fun image_viewFliper(a: String?) {
//        val imageView = ImageView(requireContext())
//        Glide.with(context!!).load(a).into(imageView)
//        viewFlipper!!.addView(imageView)
//        viewFlipper!!.flipInterval = 1000
//        viewFlipper!!.setInAnimation(requireContext(), android.R.anim.slide_in_left)
//        viewFlipper!!.isAutoStart = true
//        viewFlipper!!.setOutAnimation(requireContext(), android.R.anim.slide_out_right)
//    }
//    private fun value_service_sent(value:String?)
//    {
//        val `object` = JSONObject()
//        try {
//             `object`.put("home_type", value)
//
//        } catch (e: JSONException) {
//            e.printStackTrace()
//        }
//      //  loadingDialog!!.showDialog()
//        Utilities.PrintAPI_URL(URLHelper.HOME_SERVICE_SENT, "POST")
//        val url = URLHelper.HOME_SERVICE_SENT
//        Utilities.PrintAPI_URL("Header =", url)
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Request.Method.POST,url,`object`, Response.Listener { response ->
//           // if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//            Utilities.printAPI_Response(response.toString())
//            if (response.optString("success") == "1") {
//                try {
//
//                }catch (e:JSONException)
//                {
//                    e.printStackTrace()
//                }
//
//            }
//
//
//        }, Response.ErrorListener { error ->
//            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//            try {
//                try {
//                    var json: String? = null
//                    var Message: String
//                    val response = error.networkResponse
//                    if (response != null && response.data != null) {
//                        try {
//                            val errorObj = JSONObject(String(response.data))
//                            println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                                try {
//                                    utils.showAlert(getActivity(), errorObj.optString("message"))
//                                } catch (e: Exception) {
//                                    utils.showAlert(getActivity(), getString(R.string.something_went_wrong))
//                                    e.printStackTrace()
//                                }
//                            } else if (response.statusCode == 401) {
////                            refreshAccessToken();
//                            } else if (response.statusCode == 422) {
//                                json = NTApplication.trimMessage(String(response.data))
//                                if (json !== "" && json != null) {
//                                    utils.showAlert(getActivity(), json)
//                                } else {
//                                    utils.showAlert(getActivity(), getString(R.string.please_try_again))
//                                }
//                            } else if (response.statusCode == 503) {
//                                utils.showAlert(getActivity(), getString(R.string.server_down))
//                            } else {
//                                utils.showAlert(getActivity(), getString(R.string.please_try_again))
//                            }
//                        } catch (e: Exception) {
//                            utils.showAlert(getActivity(), getString(R.string.something_went_wrong))
//                            e.printStackTrace()
//                        }
//                    } else {
//                        if (error is NoConnectionError) {
//                            utils.showAlert(getActivity(), getString(R.string.oops_connect_your_internet))
//                        } else if (error is NetworkError) {
//                            utils.showAlert(getActivity(), getString(R.string.oops_connect_your_internet))
//                        } else if (error is TimeoutError) {
//                        }
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//                Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = "en"
//                headers["Content-Type"] = "application/json"
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//    }
//   private fun ride_layout()
//   {
//       main!!.visibility=View.GONE
//       llMapView!!.visibility=View.VISIBLE
//       bottom_sheet!!.visibility=View.VISIBLE
//       homeBottomsheet!!.visibility=View.VISIBLE
//       stop1address!!.setText("")
//       stop2address!!.setText("")
//       frmDest!!.setText("")
//       ic_add_stop_plus!!.visibility = View.GONE
//       ic_swap!!.visibility = View.GONE
//       ll_stop_one!!.visibility = View.GONE
//       ll_stop_two!!.visibility = View.GONE
//       putKey(requireActivity(), "stop1_latitude", "")
//       putKey(requireActivity(), "stop1_longitude", "")
//       putKey(requireActivity(), "stop1_address", "")
//       putKey(requireActivity(), "stop2_latitude", "")
//       putKey(requireActivity(), "stop2_longitude", "")
//       putKey(requireActivity(), "stop2_address", "")
//       frmSource!!.setText(current_address)
//       source_lat = current_latitude.toString()
//       source_lng = current_longitude.toString()
//       putKey(requireActivity(), "s_address", current_address)
//       putKey(requireActivity(), "s_latitude", current_latitude.toString())
//       putKey(requireActivity(), "s_longitude", current_longitude.toString())
//       BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_EXPANDED
//
//   }
//    private fun package_layout(){
//
////
//    /*    val animation1: Animation = AnimationUtils.loadAnimation(activity!!.applicationContext, R.anim.activity_back_in)
//        packagemain!!.animation=animation1   */
////        main!!.animate()
////                .translationY(main!!.height.toFloat())
////                .alpha(0.0f)
////                .setDuration(300)
////                .setListener(object : AnimatorListenerAdapter() {
////                    override fun onAnimationStart(animation: Animator?) {
////                        super.onAnimationStart(animation)
//                        packagemain?.visibility=View.VISIBLE
//                        llRating!!.visibility = View.GONE
//        llMapView!!.visibility=View.GONE
//                      //  main!!.clearAnimation()
//                        main!!.visibility=View.GONE
//
//                        //   view!!.visibility=View.GONE
//                        imgMenu?.visibility=View.GONE
//                        mapfocus?.visibility=View.GONE
////                    }
////                })
//
//
//    }
//    private fun layoutChange() {
//        hideLayout()
//        when (Utilities.LAYOUT_VALUE) {
//            SHOW_SERVICE_LAYOUT -> {
//
//                val size = Point()
//                this.display!!.getSize(size)
//                val height: Int = size.y
//                homeBottomsheet!!.visibility=View.GONE
//                params = llMapView!!.layoutParams
//            //    rv_ServiceTypes!!.height= resources.getDimensionPixelSize(R.dimen._500sdp)
////                val params = rv_ServiceTypes!!.layoutParams
////                                    params.height = resources.getDimensionPixelSize(R.dimen._500sdp)
////                                    rv_ServiceTypes!!.layoutParams = param
////                              s
//                // String dimen =activity.getResources().getString(R.dimen._500sdp);
//                // params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//                if (temp_height == true){
//                params!!.height = (height/0.5).toInt()
//                }else{
//                    params!!.height = (height/1.50).toInt()
//                }
//
//                llMapView!!.layoutParams = params
//                llService!!.visibility = View.VISIBLE
//                service_buttons!!.visibility = View.VISIBLE
//                imgMenu!!.visibility = View.GONE
//                ll_SourceDestLayout!!.visibility = View.GONE
//                // txt_source_view.setText(SharedHelper.getKey(activity,"s_address"));
//                //  txt_dest_view.setText(SharedHelper.getKey(activity,"d_address"));
//                img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.personal)
//                txt_personal_corporate!!.isEnabled = true
//                //  txt_apply_coupon.setEnabled(true);
//                ic_arrow!!.visibility = View.VISIBLE
//                // txt_personal_corporate.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_arrow_forward_ios_24, 0);
//                txt_paymode_mode!!.visibility = View.VISIBLE
//
//            }
//            SHOW_FINDING_DRIVER_LAYOUT -> {
//
//                val size = Point()
//                this.display!!.getSize(size)
//                val height: Int = size.y
//
//                params = llMapView!!.layoutParams
//                // String dimen =activity.getResources().getString(R.dimen._500sdp);
//                // params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//                params!!.height = (height/0.4).toInt()
//                llMapView!!.layoutParams = params
//                lnrWaitingForProviders!!.visibility = View.VISIBLE
//                llLocationSelection!!.visibility = View.GONE
//                imgMenu!!.visibility = View.GONE
//                mapfocus!!.visibility = View.GONE
//                if (sourceMarker != null) {
//                    sourceMarker!!.isDraggable = false
//                }
//            }
//            SHOW_EXTRA_LAYOUT -> llExtras!!.visibility = View.VISIBLE
//            SHOW_RATECARD_LAYOUT -> llRateCard!!.visibility = View.VISIBLE
//            SHOW_ONTRIP_LAYOUT -> {llOnTrip!!.visibility = View.VISIBLE
//
//                val size = Point()
//                this.display!!.getSize(size)
//                val height: Int = size.y
//                homeBottomsheet!!.visibility=View.GONE
//                params = llMapView!!.layoutParams
//                //    rv_ServiceTypes!!.height= resources.getDimensionPixelSize(R.dimen._500sdp)
////                val params = rv_ServiceTypes!!.layoutParams
////                                    params.height = resources.getDimensionPixelSize(R.dimen._500sdp)
////                                    rv_ServiceTypes!!.layoutParams = param
////                              s
//                // String dimen =activity.getResources().getString(R.dimen._500sdp);
//                // params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//
//                    params!!.height = (height/1.50).toInt()
//
//
//                llMapView!!.layoutParams = params
//
//            }
//            SHOW_INVOICE_LAYOUT -> {
//                llOnTrip_invoice!!.visibility = View.VISIBLE
//            //    ll_dropped_img!!.visibility=View.GONE
//                ll_totalFair!!.visibility=View.GONE
//
//            }
//            SHOW_RATING_LAYOUT -> {
//                llRating!!.visibility = View.VISIBLE
//                providerfinalRating!!.onRatingBarChangeListener = OnRatingBarChangeListener { ratingBar, rating, b ->
//                    if (rating < 1.0f) {
//                        providerfinalRating!!.rating = 5.0f
//                        selectedRating = "5".toInt()
//                    }
//                    selectedRating = rating.toInt()
//
//                }
//            }
//            SHOW_LOCATION_LAYOUT -> {
//
//                homeBottomsheet!!.visibility=View.GONE
//                params = llMapView!!.layoutParams
//                params!!.height = ViewGroup.LayoutParams.MATCH_PARENT
//                llMapView!!.layoutParams = params
//                txt_source_view!!.text = ""
//                txt_dest_view!!.text = ""
//                if (packagemain?.visibility==View.VISIBLE){
//                    imgMenu!!.visibility = View.GONE
//                }else{
//                    imgMenu!!.visibility = View.VISIBLE
//                }
//                if (packagetasklist?.visibility==View.VISIBLE){
//                    imgMenu!!.visibility = View.GONE
//                 //   Toast.makeText(context!!,getKey(requireContext(),"Task_Item_Name")+"",Toast.LENGTH_SHORT).show()
//
//                }else{
//                    imgMenu!!.visibility = View.VISIBLE
//                }
//
//                mapfocus!!.visibility = View.GONE
//                lnrSearch!!.visibility = View.GONE
//
//                //val location: Location = Location("39.9522222", "-75.1641667")
//
//
//                val gps = GPSTracker(requireActivity())
//
//                val cal = Calendar.getInstance(Locale.getDefault())
//
//                val sunHeight: Double = SolarCalulations.CalculateSunHeight(gps.latitude, gps.longitude, cal)
//                if (sunHeight > 0) { //daylight mode
//                    txt_welcome!!.text = requireActivity().resources.getString(R.string.good_morning) + getKey(requireActivity(), "user_name")
//                } else if (sunHeight < 0 && sunHeight >= -6) { //civil dusk
//                    txt_welcome!!.text = requireActivity().resources.getString(R.string.good_noon) + getKey(requireActivity(), "user_name")
//                } else if (sunHeight < -6) { //night mode
//                    txt_welcome!!.text =  requireActivity().resources.getString(R.string.good_eve) + getKey(requireActivity(), "user_name")
//                }
//                //   llbottomsheet!!.visibility = View.VISIBLE
//                // putKey(requireActivity(), "fromexit", "fromexit")
//                //initMap();
//                mapfocus()
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).setState(BottomSheetBehavior.STATE_COLLAPSED)
//            }
//            SHOW_LOCATION_LAYOUT_EXPANDED -> {
//                params = llMapView!!.layoutParams
//                params!!.height = ViewGroup.LayoutParams.MATCH_PARENT
//                llMapView!!.layoutParams = params
//                txt_source_view!!.text = ""
//                txt_dest_view!!.text = ""
//                lnrSearch!!.visibility = View.GONE
//                homeBottomsheet!!.visibility=View.VISIBLE
//                // llbottomsheet!!.visibility = View.VISIBLE
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).setState(BottomSheetBehavior.STATE_EXPANDED)
//            }
//            SHOW_CONFIRM_PICKUP_LAYOUT -> {
//                /*    params = llMapView!!.layoutParams
//                    // String dimen =activity.getResources().getString(R.dimen._500sdp);
//                    params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._330sdp)*/
//
//
//                val size = Point()
//                this.display!!.getSize(size)
//                val height: Int = size.y
//
//                params = llMapView!!.layoutParams
//                // String dimen =activity.getResources().getString(R.dimen._500sdp);
//                // params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//                params!!.height = (height/1.5).toInt()
//                llMapView!!.layoutParams = params
//                llService!!.visibility = View.VISIBLE
//                llService!!.visibility = View.GONE
//                ll_service_detail!!.visibility = View.GONE
//                service_buttons!!.visibility = View.GONE
//                ll_SourceDestLayout!!.visibility = View.GONE
//                txt_source_view!!.text = ""
//                txt_dest_view!!.text = ""
//                mMap!!.clear()
//                sourcepick!!.text = currentAddress
//                mMap!!.clear()
//                mMap!!.animateCamera(CameraUpdateFactory.newLatLngZoom(LatLng(current_latitude, current_longitude), 18.0f))
//                ll_confirm_pickup!!.visibility = View.VISIBLE
//                rtlConfirmStaticMarker!!.visibility = View.VISIBLE
//            }
//            else -> {
//                /*     //  llbottomsheet.setVisibility(View.VISIBLE);
//                llLocationSelection.setVisibility(View.VISIBLE);
//                //  imgMenu.setVisibility(View.VISIBLE);
//                mapfocus.setVisibility(View.VISIBLE);
//                lnrSearch.setVisibility(View.VISIBLE);
//                ll_srcdest.setVisibility(View.GONE);
//                ll_pickup.setVisibility(View.GONE);
//                ll_Stopsdesc.setVisibility(View.GONE);
//                */params = llMapView!!.layoutParams
//                params!!.height = ViewGroup.LayoutParams.MATCH_PARENT
//                llMapView!!.layoutParams = params
//                txt_source_view!!.text = ""
//                txt_dest_view!!.text = ""
//                mapfocus!!.visibility = View.GONE
//                lnrSearch!!.visibility = View.VISIBLE
//                val gps = GPSTracker(requireActivity())
//
//                val cal = Calendar.getInstance(Locale.getDefault())
//
//                val sunHeight: Double = SolarCalulations.CalculateSunHeight(gps.latitude, gps.longitude, cal)
//                if (sunHeight > 0) { //daylight mode
//                    txt_welcome!!.text = requireActivity().resources.getString(R.string.good_morning) + getKey(requireActivity(), "user_name")
//                } else if (sunHeight < 0 && sunHeight >= -6) { //civil dusk
//                    txt_welcome!!.text = requireActivity().resources.getString(R.string.good_noon) + getKey(requireActivity(), "user_name")
//                } else if (sunHeight < -6) { //night mode
//                    txt_welcome!!.text =  requireActivity().resources.getString(R.string.good_eve) + getKey(requireActivity(), "user_name")
//                }
//
//                //  llbottomsheet!!.visibility = View.VISIBLE
//                imgMenu!!.visibility = View.VISIBLE
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
//
//            }
//        }
//    }
//
//    private fun hidetriplayout() {
//        llService!!.visibility = View.GONE
//        service_buttons!!.visibility = View.GONE
//        //  ll_SourceDestLayout.setVisibility(View.GONE);
//        txt_source_view!!.text = ""
//        // rtlStaticMarker.setVisibility(View.GONE);
//        txt_dest_view!!.text = ""
//        llExtras!!.visibility = View.GONE
//        llLocationSelection!!.visibility = View.GONE
//        lnrWaitingForProviders!!.visibility = View.GONE
//    }//                            refreshAccessToken();// Do something
//
//
////                        rv_ServiceTypes.addOnScrollListener(new RecyclerView.OnScrollListener()
////                        {
////
////                            @Override
////                            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
////                                super.onScrolled(recyclerView, dx, dy);
////                                y=dy;
////                                if (dy > 0) {
////Toast.makeText(activity,"CHANGED",Toast.LENGTH_SHORT).show();
////
////                                }
////                                else {
////                                    Toast.makeText(activity,"CHANGEDAG",Toast.LENGTH_SHORT).show();
////                                }
////                            }
////
////                            @Override
////                            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
////                                super.onScrollStateChanged(recyclerView, newState);
////
////                                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_FLING) {
////                                    // Do something
////                                    // utils.displayMessage(getView(),"SCROLL_STATE_FLING" + y);
////                                    Toast.makeText(activity,"CHANGEDAGDDD",Toast.LENGTH_SHORT).show();
////                                    ViewGroup.LayoutParams params=rv_ServiceTypes.getLayoutParams();
////                                    params.height= 900;
////                                    llService.setGravity(Gravity.BOTTOM);
////                                    rv_ServiceTypes.setLayoutParams(params);
////                                    img_back_service.setVisibility(View.VISIBLE);
////                                    mapfocus_service.setVisibility(View.VISIBLE);
////                                    ll_swipe.setVisibility(View.VISIBLE);
////                                    // collapse(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());
////                                } else if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
////                                    Toast.makeText(activity,"do",Toast.LENGTH_SHORT).show();
////                                } else {
////                                    Toast.makeText(activity,"some",Toast.LENGTH_SHORT).show();
////                                    // Do something
////                                }
////                            }
////                        });
/////
//    /* */ /*  if ((loadingDialog != null) && (loadingDialog.isShowing()))
//                    loadingDialog.hideDialog();*/
//    /*
//                      utils.printAPI_Response(response.toString());
//                      try {
//                          if (response.getString("success").equals("1")) {
//                              JSONArray jsonArray = response.getJSONArray("data");
//
//                              approximateRateAdapter = new ApproximateRateAdapter(getActivity(), jsonArray);
//                              rv_rateCard.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
//                              */
//    /* rv_rateCard.addItemDecoration(new MyDividerItemDecoration(getActivity(), LinearLayoutManager.HORIZONTAL, 20));*/ /*
//                        rv_rateCard.setAdapter(approximateRateAdapter);
//                    } else {
//                        llRateCard.setVisibility(View.GONE);
//                        Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, getResources().getString(R.string.app_name), response.getString("message"));
//                    }
//
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }*/
////  utils.displayMessage(getView(),"SCROLL_STATE_TOUCH_SCROLL" + y);
//    // Gets linearlayout
//    // slideView(rv_ServiceTypes,getResources().getDimensionPixelSize(R.dimen._250sdp),getResources().getDimensionPixelSize(R.dimen._500sdp));
//    //  Toast.makeText(activity,"updown",Toast.LENGTH_SHORT).show();
//    // expand(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());
//// Do something
//    //slideView(rv_ServiceTypes,getResources().getDimensionPixelSize(R.dimen._500sdp),getResources().getDimensionPixelSize(R.dimen._250sdp));
//    //  Toast.makeText(activity,"down",Toast.LENGTH_SHORT).show();
//    // collapse(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());
//// collapse(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());//  expand(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());
//    // slideView(rv_ServiceTypes,getResources().getDimensionPixelSize(R.dimen._250sdp),getResources().getDimensionPixelSize(R.dimen._500sdp));
//
//    // Toast.makeText(activity,"up",Toast.LENGTH_SHORT).show();
//    /*   Toast.makeText(getContext(),"Click on item: " + data.getServiceName(),Toast.LENGTH_SHORT).show();
//                                    Intent intent = new Intent(activity, DetailActivity.class);
//                                    intent.putExtra("servicelist",servicelist);
//                                   intent.putExtra("servicedescription",data);
//                                   startActivity(intent);*/
//    // gestureDetector = new OnSwipeTouchListener(activity, rv_ServiceTypes);
///* private fun fetchdistanceandTimeStarted() {
//
//        val location1 = Location("")
//        location1.latitude = getKey(requireActivity(), "s_latitude")
//        location1.longitude = getKey(requireActivity(), "s_longitude")
//        val location2 = Location("")
//        location2.latitude = getKey(requireActivity(), "d_latitude")
//        location2.longitude = getKey(requireActivity(), "d_longitude")
//        val distance = (location2.distanceTo(location1) / 1000).toDouble()
//        val estimate = distance / 0.5
//        val total = estimate.toInt()
//        timetaken = if (total < 60) {
//            Log.e("time", total.toString())
//            "$total Mins "
//            //  time.setText(total + " Mins ");
//        } else {
//            val min = Integer.toString(total % 60)
//            (total / 60).toString() + " Hr" + min + " Mins"
//            //  time.setText((total / 60) + " Hr" + min + " Mins");
//        }
//
//    }*/
//    private val serviceList: Unit
//        private get() {
//          //  rv_ServiceTypes!!.layoutManager = LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false)
//
//            putKey(requireActivity(), "driverOnlineFlag", "true")
//            loadingDialog!!.showDialog()
//            Utilities.PrintAPI_URL(URLHelper.GET_ESTIMATED_FARE, "GET")
//            val url = URLHelper.GET_ESTIMATED_FARE + "s_latitude=" + getKey(requireActivity(), "s_latitude") + "&s_longitude=" + getKey(requireActivity(), "s_longitude") + "&d_latitude=" + getKey(requireActivity(), "d_latitude") + "&d_longitude=" + getKey(requireActivity(), "d_longitude") +"&distance=" +getKey(requireActivity(), "distancevalue")+"&minutes="+getKey(requireActivity(), "timevalue")+"&home_type="+getKey(requireActivity(), "home_id")
//            Utilities.PrintAPI_URL("Header =", url)
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(url, null, Response.Listener { response ->
//                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                Utilities.printAPI_Response(response.toString())
//                if (response.optString("success") == "1") {
//                    temp_height=false
//                    rv_ServiceTypes_shimmer!!.visibility=View.GONE
//                    rv_ServiceTypes!!.visibility=View.VISIBLE
//                 //   rv_ServiceTypes!!.hideShimmerAdapter()
//                  //  rv_ServiceTypes!!.adapter = serviceListAdapter
//                 //   rv_ServiceTypes!!.height=ViewGroup.LayoutParams.WRAP_CONTENT
//                    try {
//                        servicelist = ArrayList()
//                        vanDetail= ArrayList()
//                        var serviceItem: Datum
//                        var vanItem: Datum
//                        val jsonArray = response.getJSONArray("data")
//                        for (i in 0 until response.optJSONArray("data").length()) {
//                            serviceItem = Datum()
//                            if ((!jsonArray.optJSONObject(i).optString("service_name").equals("Package Service"))&&(!jsonArray.optJSONObject(i).optString("service_name").equals("Medi boy"))) {
//                                serviceItem.serviceId = Integer.valueOf(jsonArray.optJSONObject(i).optString("service_id"))
//                                serviceItem.estimatedFare = java.lang.Double.valueOf(jsonArray.optJSONObject(i).optString("estimated_fare"))
//                                serviceItem.distance = java.lang.Double.valueOf(jsonArray.optJSONObject(i).optString("distance"))
//                                serviceItem.distanceUnit = jsonArray.optJSONObject(i).optString("distance_unit")
//                                serviceItem.fareType = Integer.valueOf(jsonArray.optJSONObject(i).optString("fare_type"))
//                                serviceItem.fareBase = Integer.valueOf(jsonArray.optJSONObject(i).optString("fare_base"))
//                                serviceItem.baseDist = Integer.valueOf(jsonArray.optJSONObject(i).optString("base_dist"))
//                                serviceItem.distanceFare = java.lang.Double.valueOf(jsonArray.optJSONObject(i).optString("distance_fare"))
//                                serviceItem.minFare = java.lang.Double.valueOf(jsonArray.optJSONObject(i).optString("min_fare"))
//                                serviceItem.fareWaiting = Integer.valueOf(jsonArray.optJSONObject(i).optString("fare_waiting"))
//                                serviceItem.estimatedTime = jsonArray.optJSONObject(i).optString("estimated_time")
//                                serviceItem.time = jsonArray.optJSONObject(i).optString("time")
//                                serviceItem.serviceName = jsonArray.optJSONObject(i).optString("service_name")
//                                serviceItem.serviceImage = jsonArray.optJSONObject(i).optString("service_image")
//                                serviceItem.descriptionImage = jsonArray.optJSONObject(i).optString("description_image")
//                                serviceItem.currency = jsonArray.optJSONObject(i).optString("currency")
//                                serviceItem.fareDescription = jsonArray.optJSONObject(i).optString("payment_description")
//                                serviceItem.description = jsonArray.optJSONObject(i).optString("description")
//                                serviceItem.seatsAvailable = Integer.valueOf(jsonArray.optJSONObject(i).optString("seats_available"))
//
//                                for (j in 0 until response.optJSONArray("data").getJSONObject(i).getJSONArray("service_category").length()) {
//                                    vanItem = Datum()
//                                    vanItem.logisticVanId = jsonArray.optJSONObject(i).getJSONArray("service_category").optJSONObject(j).optString("id")
//                                    vanItem.logisticVanName = jsonArray.optJSONObject(i).getJSONArray("service_category").optJSONObject(j).optString("name")
//                                    //serviceItem.logisticVanName = jsonArray.optJSONObject(i).optString("service_name")
//                                    vanItem.logisticVanDec = jsonArray.optJSONObject(i).getJSONArray("service_category").optJSONObject(j).optString("name")
//                                    vanDetail!!.add(vanItem)
//                                }
//                                servicelist!!.add(serviceItem)
//                            }
//
//
//
//                        }
//                        serviceListAdapter = ServiceListAdapter(requireActivity(), servicelist!!, ll_service_detail!!, rv_ServiceTypes!!, imgMenu!!)
//                        rv_ServiceTypes!!.layoutManager = LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false)
//                        rv_ServiceTypes!!.adapter = serviceListAdapter
//                        rv_ServiceTypes_shimmer!!.showShimmerAdapter()
//                        serviceListAdapter!!.addItemClickListener(object : ItemClickListener {
//                            override fun onItemClick(data: Datum?) {
//                                /*   Toast.makeText(getContext(),"Click on item: " + data.getServiceName(),Toast.LENGTH_SHORT).show();
//                                                  Intent intent = new Intent(activity, DetailActivity.class);
//                                                  intent.putExtra("servicelist",servicelist);
//                                                 intent.putExtra("servicedescription",data);
//                                                 startActivity(intent);*/
//                                ll_service_detail!!.visibility = View.VISIBLE
//                                viewPager2 = rootview!!.findViewById<View>(R.id.detail_view_pager) as ViewPager2
//                                viewPager2!!.setPageTransformer(ZoomOutPageTransformer())
//                                viewPagerAdapter = DetailViewPagerAdapter(servicelist!!, requireActivity(), viewPager2!!, vanDetail!!,ll_service_detail!!, object : BtnClickListener {
//                                    override fun onBtnClick(position: Int) {
//                                        Utilities.LAYOUT_VALUE = SHOW_CONFIRM_PICKUP_LAYOUT
//                                        layoutChange()
//                                        sourcepick!!.text = getKey(requireActivity(), "s_address")
//                                    }
//                                }, object : BtnCouponClickListener {
//                                    override fun onBtnClick(position: Int) {
//                                        showApplyCoupon()
//                                    }
//                                }, object : BtnAddPaymentClickListener {
//                                    override fun onBtnClick(position: Int) {
//                                        val fragment1: Fragment = FragmentPayment()
//                                        callFrage(fragment1, "Payment")
//                                    }
//                                })
//                                viewPager2!!.adapter = viewPagerAdapter
//                                viewPager2!!.setCurrentItem(Integer.parseInt(getKey(context!!,"serviceonclick")),
//                                    false)
//                            }
//                        })
//                        putKey(requireActivity(), "eta_time", "" + jsonArray.optJSONObject(0).optString("time"))
//
//                        // gestureDetector = new OnSwipeTouchListener(activity, rv_ServiceTypes);
////                        rv_ServiceTypes!!.addOnScrollListener(object : RecyclerView.OnScrollListener() {
////                            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
////                                super.onScrolled(recyclerView, dx, dy)
////                                y = dy
////                                if (dy > 0) {
////                                    //  expand(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());
//////                                    val params = rv_ServiceTypes!!.layoutParams
//////                                    params.height = resources.getDimensionPixelSize(R.dimen._500sdp)
//////                                    rv_ServiceTypes!!.layoutParams = params
////                                    // slideView(rv_ServiceTypes,getResources().getDimensionPixelSize(R.dimen._250sdp),getResources().getDimensionPixelSize(R.dimen._500sdp));
////                                    img_back_service!!.visibility = View.GONE
////                                    mapfocus_service!!.visibility = View.GONE
////                                    ll_swipe!!.visibility = View.GONE
////
////                                    // Toast.makeText(activity,"up",Toast.LENGTH_SHORT).show();
////                                } else {
////
////                                    // collapse(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());
////                                }
////                            }
////
////                            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
////                                super.onScrollStateChanged(recyclerView, newState)
////                                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_FLING) {
////                                    // Do something
//////                                    val params = rv_ServiceTypes!!.layoutParams
//////                                    params.height = resources.getDimensionPixelSize(R.dimen._250sdp)
//////                                    rv_ServiceTypes!!.layoutParams = params
////                                    //slideView(rv_ServiceTypes,getResources().getDimensionPixelSize(R.dimen._500sdp),getResources().getDimensionPixelSize(R.dimen._250sdp));
////                                    img_back_service!!.visibility = View.VISIBLE
////                                    mapfocus_service!!.visibility = View.VISIBLE
////                                    //  Toast.makeText(activity,"down",Toast.LENGTH_SHORT).show();
////                                    ll_swipe!!.visibility = View.VISIBLE
////                                    // collapse(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());
////                                } else if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
////                                    //  utils.displayMessage(getView(),"SCROLL_STATE_TOUCH_SCROLL" + y);
////                                    // Gets linearlayout
//////                                    val params = rv_ServiceTypes!!.layoutParams
//////                                    params.height = resources.getDimensionPixelSize(R.dimen._500sdp)
//////                                    rv_ServiceTypes!!.layoutParams = params
////                                    // slideView(rv_ServiceTypes,getResources().getDimensionPixelSize(R.dimen._250sdp),getResources().getDimensionPixelSize(R.dimen._500sdp));
////                                    img_back_service!!.visibility = View.GONE
////                                    mapfocus_service!!.visibility = View.GONE
////                                    //  Toast.makeText(activity,"updown",Toast.LENGTH_SHORT).show();
////                                    ll_swipe!!.visibility = View.GONE
////                                    // expand(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());
////                                } else {
////                                    // Do something
////                                }
////                            }
////                        })
//
///*
//                        rv_ServiceTypes.addOnScrollListener(new RecyclerView.OnScrollListener()
//                        {
//
//                            @Override
//                            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
//                                super.onScrolled(recyclerView, dx, dy);
//                                y=dy;
//                                if (dy > 0) {
//Toast.makeText(activity,"CHANGED",Toast.LENGTH_SHORT).show();
//
//                                }
//                                else {
//                                    Toast.makeText(activity,"CHANGEDAG",Toast.LENGTH_SHORT).show();
//                                }
//                            }
//
//                            @Override
//                            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
//                                super.onScrollStateChanged(recyclerView, newState);
//
//                                if (newState == AbsListView.OnScrollListener.SCROLL_STATE_FLING) {
//                                    // Do something
//                                    // utils.displayMessage(getView(),"SCROLL_STATE_FLING" + y);
//                                    Toast.makeText(activity,"CHANGEDAGDDD",Toast.LENGTH_SHORT).show();
//                                    ViewGroup.LayoutParams params=rv_ServiceTypes.getLayoutParams();
//                                    params.height= 900;
//                                    llService.setGravity(Gravity.BOTTOM);
//                                    rv_ServiceTypes.setLayoutParams(params);
//                                    img_back_service.setVisibility(View.VISIBLE);
//                                    mapfocus_service.setVisibility(View.VISIBLE);
//                                    ll_swipe.setVisibility(View.VISIBLE);
//                                    // collapse(rcvServiceTypes, 2000, lnrRequestProviders.getHeight());
//                                } else if (newState == AbsListView.OnScrollListener.SCROLL_STATE_TOUCH_SCROLL) {
//                                    Toast.makeText(activity,"do",Toast.LENGTH_SHORT).show();
//                                } else {
//                                    Toast.makeText(activity,"some",Toast.LENGTH_SHORT).show();
//                                    // Do something
//                                }
//                            }
//                        });*/
/////
//                    } catch (e: JSONException) {
//                        e.printStackTrace()
//                    }
//                }
//                else {
//                  //  Toast.makeText(context!!,""+CurrentStatus,Toast.LENGTH_SHORT).show()
//                    if (CurrentStatus == "") {
//                        mMap!!.clear()
//                        stop1_lat = ""
//                        stop1_lng = ""
//                        stop2_lat = ""
//                        stop2_lng = ""
//                        stop2LatLng = null
//                        stop1LatLng = null
//                        if (mMap != null) {
//                            MapAnimator.getInstance().stopAnim()
//                        }
//                        mMap!!.clear()
//                        hidetriplayout()
//                        frmSource!!.setText(getKey(requireActivity(), "s_address"))
//                        source_lat = getKey(requireActivity(), "s_latitude")
//                        source_lng = getKey(requireActivity(), "s_longitude")
//                        imgMenu!!.visibility = View.VISIBLE
////                    Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT_EXPANDED
////                    layoutChange()
//                        stop1address!!.setText("")
//                        ll_stop_one!!.visibility = View.GONE
//                        stop2address!!.setText("")
//                        ll_stop_two!!.visibility = View.GONE
//                        ll_pickup!!.visibility = View.INVISIBLE
//                        putKey(requireActivity(), "stop1_latitude", "")
//                        putKey(requireActivity(), "stop1_longitude", "")
//                        putKey(requireActivity(), "stop1_address", "")
//                        putKey(requireActivity(), "stop2_latitude", "")
//                        putKey(requireActivity(), "stop2_longitude", "")
//                        putKey(requireActivity(), "stop2_address", "")
//                        // mapfocus()
//                        frmDest!!.isEnabled = true
//                        main!!.visibility = View.VISIBLE
//                        bottom_sheet!!.visibility = View.GONE
//                        llMapView!!.visibility = View.GONE
//                        mapfocus?.visibility = View.GONE
//                        showCustomAlert(activity!!, Utilities.ALERT_WARNING, "Unicodel", getString(R.string.no_avaliable_service))
//                    }
//                    //  putKey(requireActivity(), "fromexit", "fromexit")
////                    BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
////                    BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
////
////                    showCustomAlert(activity!!, Utilities.ALERT_WARNING, "Unico Taxi", getString(R.string.no_avaliable_service))
//                }
//                /* */ /*  if ((loadingDialog != null) && (loadingDialog.isShowing()))
//                    loadingDialog.hideDialog();*/
//                /*
//                                             utils.printAPI_Response(response.toString());
//                                             try {
//                                                 if (response.getString("success").equals("1")) {
//                                                     JSONArray jsonArray = response.getJSONArray("data");
//
//                                                     approximateRateAdapter = new ApproximateRateAdapter(getActivity(), jsonArray);
//                                                     rv_rateCard.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
//                                                     */
//                /* rv_rateCard.addItemDecoration(new MyDividerItemDecoration(getActivity(), LinearLayoutManager.HORIZONTAL, 20));*/ /*
//                        rv_rateCard.setAdapter(approximateRateAdapter);
//                    } else {
//                        llRateCard.setVisibility(View.GONE);
//                        Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, getResources().getString(R.string.app_name), response.getString("message"));
//                    }
//
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }*/
//            }, Response.ErrorListener { error ->
//                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                try {
//                    try {
//                        var json: String? = null
//                        var Message: String
//                        val response = error.networkResponse
//                        if (response != null && response.data != null) {
//                            try {
//                                val errorObj = JSONObject(String(response.data))
//                                println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                                if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                                    try {
//                                        utils.showAlert(getActivity(), errorObj.optString("message"))
//                                    } catch (e: Exception) {
//                                        utils.showAlert(getActivity(), getString(R.string.something_went_wrong))
//                                        e.printStackTrace()
//                                    }
//                                } else if (response.statusCode == 401) {
////                            refreshAccessToken();
//                                } else if (response.statusCode == 422) {
//                                    json = NTApplication.trimMessage(String(response.data))
//                                    if (json !== "" && json != null) {
//                                        utils.showAlert(getActivity(), json)
//                                    } else {
//                                        utils.showAlert(getActivity(), getString(R.string.please_try_again))
//                                    }
//                                } else if (response.statusCode == 503) {
//                                    utils.showAlert(getActivity(), getString(R.string.server_down))
//                                } else {
//                                    utils.showAlert(getActivity(), getString(R.string.please_try_again))
//                                }
//                            } catch (e: Exception) {
//                                utils.showAlert(getActivity(), getString(R.string.something_went_wrong))
//                                e.printStackTrace()
//                            }
//                        } else {
//                            if (error is NoConnectionError) {
//                                utils.showAlert(getActivity(), getString(R.string.oops_connect_your_internet))
//                            } else if (error is NetworkError) {
//                                utils.showAlert(getActivity(), getString(R.string.oops_connect_your_internet))
//                            } else if (error is TimeoutError) {
//                            }
//                        }
//                    } catch (e: Exception) {
//                        e.printStackTrace()
//                        Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }
//    /*     serviceListAdapter = new ServiceListAdapter(getActivity(), jsonArray, ll_service_detail, rv_ServiceTypes, imgMenu);
//                    rv_ServiceTypes.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
//                    rv_ServiceTypes.setAdapter(serviceListAdapter);*/
//
//    ///
//
//
//
//    private val rateCardList: Unit
//        private get() {
//            Utilities.LAYOUT_VALUE = SHOW_SERVICE_LAYOUT
//            layoutChange()
//            loadingDialog = LoadingDialog(requireActivity())
//            if (loadingDialog != null) loadingDialog!!.showDialog()
//            Utilities.PrintAPI_URL(URLHelper.SERVICE_LIST, "GET")
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.SERVICE_LIST, null, Response.Listener { response ->
//                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                Utilities.printAPI_Response(response.toString())
//                try {
//                    val jsonArray = response.getJSONArray("success")
//                    /*     serviceListAdapter = new ServiceListAdapter(getActivity(), jsonArray, ll_service_detail, rv_ServiceTypes, imgMenu);
//                       rv_ServiceTypes.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
//                       rv_ServiceTypes.setAdapter(serviceListAdapter);*/
//
/////
//                } catch (e: JSONException) {
//                    e.printStackTrace()
//                }
//            }, Response.ErrorListener { error ->
//                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                try {
//                    if (error is TimeoutError) {
//                        //   Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                    } else if (error is NoConnectionError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                    } else if (error is AuthFailureError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                    } else if (error is ServerError) {
//                        //  Toast.makeText(getActivity(), requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                    } else if (error is NetworkError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                    } else if (error is ParseError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                    } else {
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    println("Header$headers")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }
//
//    private fun checkStaus() {
//        if (logVal == "false") {
//            println("Logged val$logVal")
//
//            // btn_Payment.setVisibility(View.VISIBLE);
//        } else {
//            val `object` = JSONObject()
//            try {
//                val sgps = GPSTracker(requireActivity())
//                current_latitude = sgps.latitude
//                current_longitude = sgps.longitude
//                if (current_latitude == 0.0 && current_longitude == 0.0) {
//                    `object`.put("latitude", 11.222)
//                    `object`.put("longitude", 77.3255)
//                } else {
//                    `object`.put("latitude", current_latitude)
//                    `object`.put("longitude", current_longitude)
//                }
//            } catch (e: JSONException) {
//                e.printStackTrace()
//            }
//            Utilities.PrintAPI_URL(URLHelper.UPDATE_LOCATION_GET_STATUS, `object`.toString())
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.UPDATE_LOCATION_GET_STATUS, `object`, Response.Listener { response ->
//                if (response != null) {
//                    Utilities.printAPI_Response(response.toString())
//                    if (!response.optString("data").isEmpty())
//                    {
//                        putKey(requireActivity(), "request_id", response.optString("trip_id"))
//                        current_provider_id = response.optString("provider_id")
//                        putKey(requireActivity(), "driver_name", response.optString("provider_name"))
//                        putKey(requireActivity(), "driver_image",response.optString("avatar"))
//                        putKey(requireActivity(), "pro_id", current_provider_id)
//                        activeStatus = response.optString("status")
//                        imgSos!!.visibility = View.GONE
//                        mapfocus!!.visibility = View.GONE
//                        main!!.visibility=View.GONE
//                        llMapView!!.visibility=View.VISIBLE
//                        imgMenu?.visibility=View.GONE
//
//                      //  homeBottomsheet!!.visibility=View.GONE
//                        when (response.optString("data")) {
//                            "STARTED" -> {
//                                CurrentStatus = "STARTED"
//                                databaseReference!!.removeEventListener(valueEventListener!!)
//
//                                //  databaseReference.removeEventListener(valueEventListener);
//                                //  MarkerCollection.INSTANCE.clearMarkers();
//                                ridedatabaseReference!!.addChildEventListener(valueEventListener!!)
//                                hidetriplayout()
//                                startedTripDetail
//                            }
//                            "ARRIVED" -> {
//                                CurrentStatus = "ARRIVED"
//                                if (getKey(requireActivity(), "pro_id") != null && getKey(requireActivity(), "pro_id") == getKey(requireActivity(), "DriverId")) {
//                                    // MarkerCollection.INSTANCE.clearMarkers();
//                                    databaseReference!!.addChildEventListener(valueEventListener!!)
//                                    ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                                }
//                                hidetriplayout()
//                                arrivedTripDetail
//                            }
//                            "PICKEDUP" -> {
//                                CurrentStatus = "PICKEDUP"
//                                databaseReference!!.removeEventListener(valueEventListener!!)
//                                // MarkerCollection.INSTANCE.clearMarkers();
//                                ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                                ridedatabaseReference!!.addChildEventListener(valueEventListener!!)
//                                hidetriplayout()
//                                pickedupTripDetail
//                            }
//                            "DROPPED" -> {
//                                CurrentStatus = "DROPPED"
//                                databaseReference!!.removeEventListener(valueEventListener!!)
//                                //  MarkerCollection.INSTANCE.clearMarkers();
//                                ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                                // ridedatabaseReference.addChildEventListener(valueEventListener);
//                                hidetriplayout()
//                                //if(droppedcount<=1) {
//                                //  droppedcount++;
//                                droppedTripDetail
//                            }
//                            "COMPLETED" -> {
//                                CurrentStatus = "COMPLETED"
//                                databaseReference!!.addChildEventListener(valueEventListener!!)
//                                //  MarkerCollection.INSTANCE.clearMarkers();
//                                ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                                // ridedatabaseReference.addChildEventListener(valueEventListener);
//                                hidetriplayout()
//                                Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//
//                                //  driver_name.setText("Help " + SharedHelper.getKey(getActivity(), "driver_name") + " Improve");
//                                driver_name_blow!!.text = "How would you rate communication between you and " + getKey(requireActivity(), "driver_name")
//                                rateDriver()
//                                if (mMap != null) {
//                                    MapAnimator.getInstance().stopAnim()
//                                }
//                                putKey(requireActivity(), "pro_id", null)
//                            }
//                            "CANCELLED" -> {
//                                CurrentStatus = "CANCELLED"
//                                if(response.optString("cancelled_by")!="USER") {
//                                    clearTripStatus(
//                                        response.optString("cancelled_by"),
//                                        response.optString("trip_id"),
//                                        response.optString("cancel_reason")
//                                    )
//                                    main!!.visibility=View.VISIBLE
//                                    bottom_sheet!!.visibility=View.GONE
//                                    llMapView!!.visibility=View.GONE
//                                    mapfocus?.visibility=View.GONE
//                                    homeBottomsheet!!.visibility=View.GONE
//                                    /*  lnrWaitingForProviders?.visibility = View.GONE
//                                      llOnTrip?.visibility=View.GONE*/
//                                    if(llOnTrip?.visibility==View.VISIBLE) {
//                                        llOnTrip?.visibility = View.GONE
//                                    }
//                                    if(lnrWaitingForProviders?.visibility==View.VISIBLE) {
//                                        lnrWaitingForProviders?.visibility = View.GONE
//                                    }
////                                    BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
////                                    BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
////                                    //  llbottomsheet!!.visibility = View.VISIBLE
//                                    imgMenu!!.visibility = View.VISIBLE
//                                   // Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//                                    /*   LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;
//                                          layoutChange();*/
//                                    putKey(requireActivity(), "driver_name", "")
//                                    putKey(requireActivity(), "driver_image","")
//                                    countstarted = 0
//                                    countpicked = 0
//                                    droppedcount = 0
//                                    SharedHelper.putKey(requireContext(),"service_category","")
//                                    SharedHelper.putKey(requireContext(),"Package_deliver_id","")
//                                    SharedHelper.putKey(requireContext(),"Task_Item_Name","")
//                                    SharedHelper.putKey(requireContext(),"Task_Item_Dec","")
//                                    SharedHelper.putKey(requireContext(),"package_image","")
//                                    params = llMapView!!.layoutParams
//                                    params!!.height = ViewGroup.LayoutParams.MATCH_PARENT
//                                    llMapView!!.layoutParams = params
//                                    txt_source_view!!.text = ""
//                                    txt_dest_view!!.text = ""
//
//                                    mapfocus!!.visibility = View.GONE
//                                    lnrSearch!!.visibility = View.GONE
//                                    if (mMap != null) {
//                                        MapAnimator.getInstance().stopAnim()
//                                    }
//                                    putKey(requireActivity(), "corporate", "0")
//                                    img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                                    img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//                                    txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.personal)
//                                    // txt_personal_corporate!!.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_arrow_forward_ios_24, 0)
//                                    txt_personal_corporate!!.isEnabled = true
//                                    txt_paymode_mode!!.visibility = View.VISIBLE
//                                    // mMap.clear();
//                                    mapfocus()
//                                    val gps = GPSTracker(requireActivity())
//
//                                    val cal = Calendar.getInstance(Locale.getDefault())
//
//                                    val sunHeight: Double = SolarCalulations.CalculateSunHeight(gps.latitude, gps.longitude, cal)
//                                    if (sunHeight > 0) { //daylight mode
//                                        txt_welcome!!.text = requireActivity().resources.getString(R.string.good_morning) + getKey(requireActivity(), "user_name")
//                                    } else if (sunHeight < 0 && sunHeight >= -6) { //civil dusk
//                                        txt_welcome!!.text = requireActivity().resources.getString(R.string.good_noon) + getKey(requireActivity(), "user_name")
//                                    } else if (sunHeight < -6) { //night mode
//                                        txt_welcome!!.text =  requireActivity().resources.getString(R.string.good_eve) + getKey(requireActivity(), "user_name")
//                                    }
//
//
//                                }
//
//
//                            }
//                            "SEARCHING" -> {
//                                // CurrentStatus="SEARCHING";
//                                Utilities.LAYOUT_VALUE = SHOW_FINDING_DRIVER_LAYOUT
//                                layoutChange()
//                                llOnTrip!!.visibility = View.GONE
//                            }
//                            "" ->                                 /*    LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;
//
//                                    layoutChange();*/ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                        }
//                    } else {
//                        /*    LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;
//                                  layoutChange();*/
//
//                        // mapfocus();
//                     //   lnrWaitingForProviders?.visibility = View.GONE
//                        if(sourceMarker!=null){
//                            sourceMarker!!.hideInfoWindow()
//                        }
//                        ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                        llOnTrip!!.visibility = View.GONE
//                    }
//                }
//            }, Response.ErrorListener { error ->
//                try {
//                    var json: String? = null
//                    var Message: String
//                    val response = error.networkResponse
//                    if (response != null && response.data != null) {
//                        try {
//                            val errorObj = JSONObject(String(response.data))
//                            println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                                try {
//                                    // Toast.makeText(getActivity(), errorObj.optString("message"), Toast.LENGTH_LONG).show();
//                                } catch (e: Exception) {
//                                    //  Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();
//                                }
//                            } else if (response.statusCode == 401) {
////                            refreshAccessToken("PAYMENT_LIST");
//                            } else if (response.statusCode == 422) {
//                                json = NTApplication.trimMessage(String(response.data))
//                                if (json !== "" && json != null) {
//                                    //  Toast.makeText(getActivity(), json, Toast.LENGTH_LONG).show();
//                                } else {
//                                    //  Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                                }
//                            } else if (response.statusCode == 503) {
//                                // Toast.makeText(getActivity(), getString(R.string.server_down), Toast.LENGTH_LONG).show()
//                            } else {
//                                //  Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                            }
//                        } catch (e: Exception) {
//                            //  Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();
//                        }
//                    } else {
//                        if (error is NoConnectionError) {
//                            //     Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show();
//                        } else if (error is NetworkError) {
//                            //  Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show();
//                        } else if (error is TimeoutError) {
//                        }
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    //  Toast.makeText(getActivity(), getResources().getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    Log.d("Error:", headers.toString())
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }
//    }
//
//    private fun rateDriver() {
//        tips
//        Utilities.LAYOUT_VALUE = SHOW_RATING_LAYOUT
//        layoutChange()
//        userRatingText
//        tv_name_profile!!.text = getKey(requireActivity(), "driver_name")
//        txt_rating_amount!!.text = getKey(requireActivity(), "totalAmt")
//
//        if(!getKey(requireActivity(), "driver_image").equals("")) {
//            Picasso.with(getActivity())
//                .load(getKey(requireActivity(), "driver_image"))
//                .placeholder(R.drawable.ic_driver) // optional
//                .error(R.drawable.ic_driver) // optional
//                .into(img_profile)
//        }else{
//
//        }
//    }
//
//    fun updateRatingStatus() {
//
//        val `object` = JSONObject()
//        try {
//            `object`.put("request_id", getKey(requireActivity(), "request_id"))
//            `object`.put("rating", selectedRating.toString() + "")
//            `object`.put("tip_fare", tipAmt)
//            `object`.put("user_rates", ratingComments)
//            `object`.put("comment", et_rateComment!!.text.toString())
//        } catch (e: JSONException) {
//            e.printStackTrace()
//        }
//        Utilities.PrintAPI_URL(URLHelper.RATING, `object`.toString())
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.RATING, `object`, Response.Listener { response ->
//            Utilities.printAPI_Response(response.toString())
//            SharedHelper.putKey(requireContext(),"service_category","")
//            SharedHelper.putKey(requireContext(),"Package_deliver_id","")
//            SharedHelper.putKey(requireContext(),"Task_Item_Name","")
//            SharedHelper.putKey(requireContext(),"Task_Item_Dec","")
//            SharedHelper.putKey(requireContext(),"package_image","")
//            SharedHelper.putKey(requireContext(),"home_contact_phoneNo","")
//            SharedHelper.putKey(requireContext(),"invoice","")
//          //  (activity!!,)
//            llRating!!.visibility = View.GONE
//            llMapView!!.visibility=View.GONE
//            main!!.visibility=View.VISIBLE
//            homeBottomsheet!!.visibility=View.GONE
//            img_profile_task!!.setImageDrawable(null)
//            img_profile_task1!!.setImageDrawable(null)
//            img_profile_task2!!.setImageDrawable(null)
//        //    img_profile_task!!.setImageResource(R.drawable.placeholder)
//            /*  SharedHelper.putKey(requireActivity(),"fromexit","fromexit");
//              BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED*/
////            BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
////            BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
////            //  setUserVisibleHint(true)
//            //  llbottomsheet!!.visibility = View.VISIBLE
//
//            imgMenu!!.visibility = View.VISIBLE
//            Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//            /*   LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;
//                  layoutChange();*/
//            putKey(requireActivity(), "driver_name", "")
//            putKey(requireActivity(), "driver_image","")
//            countstarted = 0
//            countpicked = 0
//            droppedcount = 0
//            providerfinalRating!!.rating = 5.0f
//            selectedRating = "5".toInt()
//            llOnTrip_invoice!!.visibility = View.GONE
//            llRating!!.visibility = View.GONE
//            params = llMapView!!.layoutParams
//            params!!.height = ViewGroup.LayoutParams.MATCH_PARENT
//            llMapView!!.layoutParams = params
//            txt_source_view!!.text = ""
//            txt_dest_view!!.text = ""
//            et_rateComment!!.setText("")
//            notip!!.background = resources.getDrawable(R.drawable.left_rounded_corner_rect)
//            notip!!.setTextColor(resources.getColor(R.color.white))
//            tip4!!.setBackground(getResources().getDrawable(R.drawable.right_rounded_corner_rec_whitet));
//            tip4!!.setTextColor(getResources().getColor(R.color.black));
//            tip3!!.setBackgroundColor(resources.getColor(R.color.white))
//            tip3!!.setTextColor(resources.getColor(R.color.black))
//            tip2!!.setBackgroundColor(resources.getColor(R.color.white))
//            tip2!!.setTextColor(resources.getColor(R.color.black))
//            tip1!!.setBackgroundColor(resources.getColor(R.color.white))
//            tip1!!.setTextColor(resources.getColor(R.color.black))
//            ll_tip!!.background = resources.getDrawable(R.drawable.border_stroke_black)
//            tipAmt = "0"
//            mapfocus!!.visibility = View.GONE
//            lnrSearch!!.visibility = View.GONE
//            if (mMap != null) {
//                MapAnimator.getInstance().stopAnim()
//            }
//            putKey(requireActivity(), "corporate", "0")
//            img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//            img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//            txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.personal)
//            // txt_personal_corporate!!.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_arrow_forward_ios_24, 0)
//            txt_personal_corporate!!.isEnabled = true
//            txt_paymode_mode!!.visibility = View.VISIBLE
//            // mMap.clear();
//            mapfocus()
//            val gps = GPSTracker(requireActivity())
//
//            val cal = Calendar.getInstance(Locale.getDefault())
//
//            val sunHeight: Double = SolarCalulations.CalculateSunHeight(gps.latitude, gps.longitude, cal)
//            if (sunHeight > 0) { //daylight mode
//                txt_welcome!!.text = requireActivity().resources.getString(R.string.good_morning) + getKey(requireActivity(), "user_name")
//            } else if (sunHeight < 0 && sunHeight >= -6) { //civil dusk
//                txt_welcome!!.text = requireActivity().resources.getString(R.string.good_noon) + getKey(requireActivity(), "user_name")
//            } else if (sunHeight < -6) { //night mode
//                txt_welcome!!.text =  requireActivity().resources.getString(R.string.good_eve) + getKey(requireActivity(), "user_name")
//            }
//
//            //
//
//            // BottomSheetBehavior.from(rootview.findViewById(R.id.bottom_sheet)).setPeekHeight(activity.getResources().getDimensionPixelSize(R.dimen._220sdp));
//
//            // mapfocus();
//        }, Response.ErrorListener { error ->
//            try {
//                if (error is TimeoutError) {
//                    // Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                } else if (error is NoConnectionError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                } else if (error is AuthFailureError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                } else if (error is ServerError) {
//                    //Toast.makeText(getActivity(), requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                } else if (error is NetworkError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                } else if (error is ParseError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                } else {
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//                Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = "en"
//                headers["Content-Type"] = "application/json"
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "" + getKey(context!!, "token_type") + " " + getKey(context!!, "access_token")
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//    }
//
//    fun addTofav() {
//        val `object` = JSONObject()
//        try {
//            `object`.put("fav_provider", current_provider_id)
//            `object`.put("fav_service_type", getKey(requireActivity(), "fav_service_id"))
//        } catch (e: JSONException) {
//            e.printStackTrace()
//        }
//        Utilities.PrintAPI_URL(URLHelper.POST_FAV_DRIVER, `object`.toString())
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.POST_FAV_DRIVER, `object`, Response.Listener { response ->
//            Utilities.printAPI_Response(response.toString())
//            add_to_fav!!.setText("Favorited")
//            add_to_fav!!.setBackground(requireActivity().getDrawable(R.drawable.rounded_button_primary_pink))
//            add_to_fav!!.setOnClickListener(null)
//            Utilities.commonAlert(activity, response.optString("message"))
//            putKey(requireActivity(), "fav_service_id", "")
//            if (mMap != null) {
//                MapAnimator.getInstance().stopAnim()
//            }
//            mMap!!.clear()
//        }, Response.ErrorListener { error ->
//            try {
//                if (error is TimeoutError) {
//                    //  Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                } else if (error is NoConnectionError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                } else if (error is AuthFailureError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                } else if (error is ServerError) {
//                    //   Toast.makeText(getActivity(), requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                } else if (error is NetworkError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                } else if (error is ParseError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                } else {
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//                Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = "en"
//                headers["Content-Type"] = "application/json"
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "" + getKey(context!!, "token_type") + " " + getKey(context!!, "access_token")
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//    }//                            refreshAccessToken("PAYMENT_LIST");
//
//    // optional
//    // optional
//    private val startedTripDetail: Unit
//        private get() {
//            Utilities.LAYOUT_VALUE = SHOW_ONTRIP_LAYOUT
//            layoutChange()
//            llLocationSelection!!.visibility = View.GONE
//            Utilities.PrintAPI_URL(URLHelper.STARTED_TRIP_DETAIL, "GET")
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.STARTED_TRIP_DETAIL, null, Response.Listener { response ->
//                Utilities.printAPI_Response(response.toString())
//                try {
//                    if (response != null) {
//                        llOnTrip!!.visibility = View.VISIBLE
//
//                        llOnTrip_bottomView!!.visibility = View.VISIBLE
//                        ll_cancel_trip!!.visibility = View.VISIBLE
//                        llOnTrip_invoice!!.visibility = View.GONE
//                        ll_support_trip!!.visibility = View.VISIBLE
//                        ll_share_trip!!.visibility = View.GONE
//                        ll_totalFair!!.visibility= View.GONE
//                        srcLatitude = response.optDouble("s_latitude")
//                        srcLongitude = response.optDouble("s_longitude")
//                        destLatitude = response.optDouble("d_latitude")
//                        destLongitude = response.optDouble("d_longitude")
//                        // sharetrip!!.visibility = View.INVISIBLE
//
//                        imgSos!!.visibility = View.GONE
//                        mapfocus!!.visibility = View.VISIBLE
//                        putKey(requireActivity(), "src_latitude", response.optString("s_latitude"))
//                        putKey(requireActivity(), "src_longitude", response.optString("s_longitude"))
//                        putKey(requireActivity(), "src_address", response.optString("s_address"))
//                        putKey(requireActivity(), "dest_latitude", response.optString("d_latitude"))
//                        putKey(requireActivity(), "dest_longitude", response.optString("d_longitude"))
//                        putKey(requireActivity(), "dest_address", response.optString("d_address"))
//                        putKey(requireActivity(), "providerCall", response.optString("mobile"))
//                        ProviderStatus!!.text = "Driver is on the way"
//                        if (!response.optString("provider_id").isEmpty() && response.optString("provider_id") != null) {
//                            current_provider_id = response.optString("provider_id")
//                            putKey(requireActivity(), "pro_id", current_provider_id)
//                        }
//                        providerName!!.text = response.optString("driver_name")
//
//
//                        providerServiceType!!.text = response.optString("service_name")
//                        ProviderNumberPlate!!.text = response.optString("vehicle_no")
//                        onTrip_Pickup!!.text = response.optString("s_address")
//                        onTrip_drop!!.text = response.optString("d_address")
//                        onTripinfo_Pickup!!.text = response.optString("s_address")
//                        onTripinfo_drop!!.text = response.optString("d_address")
//                        if (!response.optString("stop1_latitude").isEmpty()) {
//                            ll_layout_stop_one!!.visibility = View.VISIBLE
//                            onTrip_Stopone!!.text = response.optString("stop1_address")
//                        } else {
//                            ll_layout_stop_one!!.visibility = View.GONE
//                            onTrip_Stopone!!.text = ""
//                        }
//                        if (!response.optString("stop2_latitude").isEmpty()) {
//                            ll_layout_stop_two!!.visibility = View.VISIBLE
//                            onTrip_Stoptwo!!.text = response.optString("stop2_address")
//                        } else {
//                            ll_layout_stop_two!!.visibility = View.GONE
//                            onTrip_Stoptwo!!.text = ""
//                        }
//                        providerRating!!.text = response.optString("rating")
//                        if(!response.optString("service_image").equals("")) {
//                            Picasso.with(getActivity())
//                                .load(response.optString("service_image"))
//                                .placeholder(R.drawable.sedan) // optional
//                                .error(R.drawable.sedan) // optional
//                                .into(providerServicePicture)
//                        }else{
//
//                        }
//                        if(!response.optString("avatar").equals("")) {
//                            Picasso.with(getActivity())
//                                .load(response.optString("avatar"))
//                                // .placeholder(R.drawable.ic_driver_image) // optional
//                                // .error(R.drawable.ic_driver_image) // optional
//                                .into(providerPicture)
//                        }else{
//
//                        }
//
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                }
//            }, Response.ErrorListener { error ->
//                try {
//                    var json: String? = null
//                    var Message: String
//                    val response = error.networkResponse
//                    if (response != null && response.data != null) {
//                        try {
//                            val errorObj = JSONObject(String(response.data))
//                            println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                                try {
//                                    Toast.makeText(getActivity(), errorObj.optString("message"), Toast.LENGTH_LONG).show()
//                                } catch (e: Exception) {
//                                    Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                                }
//                            } else if (response.statusCode == 401) {
////                            refreshAccessToken("PAYMENT_LIST");
//                            } else if (response.statusCode == 422) {
//                                json = NTApplication.trimMessage(String(response.data))
//                                if (json !== "" && json != null) {
//                                    Toast.makeText(getActivity(), json, Toast.LENGTH_LONG).show()
//                                } else {
//                                    Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                                }
//                            } else if (response.statusCode == 503) {
//                                Toast.makeText(getActivity(), getString(R.string.server_down), Toast.LENGTH_LONG).show()
//                            } else {
//                                Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                            }
//                        } catch (e: Exception) {
//                            Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                        }
//                    } else {
//                        if (error is NoConnectionError) {
//                            Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show()
//                        } else if (error is NetworkError) {
//                            Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show()
//                        } else if (error is TimeoutError) {
//                        }
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }//                            refreshAccessToken("PAYMENT_LIST");// optional
//
//    // optional
//    // currentMarker = mMap.addMarker(currentMarkerOptionss);
//    private val arrivedTripDetail: Unit
//        private get() {
//            Utilities.LAYOUT_VALUE = SHOW_ONTRIP_LAYOUT
//            layoutChange()
//            Utilities.PrintAPI_URL(URLHelper.ARRIVED_TRIP_DETAIL, "GET")
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.ARRIVED_TRIP_DETAIL, null, Response.Listener { response ->
//                Utilities.printAPI_Response(response.toString())
//                try {
//                    if (response != null) {
//                        llOnTrip!!.visibility = View.VISIBLE
//                        mapfocus!!.visibility = View.VISIBLE
//                        llOnTrip_bottomView!!.visibility = View.VISIBLE
//                        ll_cancel_trip!!.visibility = View.VISIBLE
//                        ll_share_trip!!.visibility= View.GONE
//                        ll_support_trip!!.visibility = View.VISIBLE
//                        llOnTrip_invoice!!.visibility = View.GONE
//                        ll_totalFair!!.visibility= View.GONE
//                        srcLatitude = java.lang.Double.valueOf(response.optString("s_latitude"))
//                        srcLongitude = java.lang.Double.valueOf(response.optString("s_longitude"))
//                        destLatitude = java.lang.Double.valueOf(response.optString("d_latitude"))
//                        destLongitude = java.lang.Double.valueOf(response.optString("d_longitude"))
//                        if (!response.optString("stop1_latitude").isEmpty()) {
//                            stop1Latitude = java.lang.Double.valueOf(response.optString("stop1_latitude"))
//                            stop1Longitude = java.lang.Double.valueOf(response.optString("stop1_longitude"))
//                        }
//                        if (!response.optString("stop2_latitude").isEmpty()) {
//                            stop2Latitude = java.lang.Double.valueOf(response.optString("stop2_latitude"))
//                            stop2Longitude = java.lang.Double.valueOf(response.optString("stop2_longitude"))
//                        }
//                        imgSos!!.visibility = View.GONE
//
//                        putKey(requireActivity(), "src_latitude", response.optString("s_latitude"))
//                        putKey(requireActivity(), "src_longitude", response.optString("s_longitude"))
//                        putKey(requireActivity(), "src_address", response.optString("s_address"))
//                        putKey(requireActivity(), "dest_latitude", response.optString("d_latitude"))
//                        putKey(requireActivity(), "dest_longitude", response.optString("d_longitude"))
//                        putKey(requireActivity(), "dest_address", response.optString("d_address"))
//                        putKey(requireActivity(), "providerCall", response.optString("mobile"))
//                        ProviderStatus!!.text = "Driver arrived to your location"
//                        if (sourceMarker != null) {
//                            sourceMarker!!.remove()
//                            val currentMarkerOptionss = MarkerOptions().anchor(0.5f, 0.5f)
//                                .position(sourceLatLng!!).draggable(true)
//                                .icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.provider_location_icon)))
//                            // currentMarker = mMap.addMarker(currentMarkerOptionss);
//                            sourceMarker = mMap!!.addMarker(currentMarkerOptionss)
//                        }
//
//                        providerName!!.text = response.optString("driver_name")
//                        providerServiceType!!.text = response.optString("service_name")
//                        ProviderNumberPlate!!.text = response.optString("vehicle_no")
//                        onTrip_Pickup!!.text = response.optString("s_address")
//                        onTrip_drop!!.text = response.optString("d_address")
//                        onTripinfo_Pickup!!.text = response.optString("s_address")
//                        onTripinfo_drop!!.text = response.optString("d_address")
//                        if (!response.optString("stop1_latitude").isEmpty()) {
//                            ll_layout_stop_one!!.visibility = View.VISIBLE
//                            onTrip_Stopone!!.text = response.optString("stop1_address")
//                        } else {
//                            ll_layout_stop_one!!.visibility = View.GONE
//                            onTrip_Stopone!!.text = ""
//                        }
//                        if (!response.optString("stop2_latitude").isEmpty()) {
//                            ll_layout_stop_two!!.visibility = View.VISIBLE
//                            onTrip_Stoptwo!!.text = response.optString("stop2_address")
//                        } else {
//                            ll_layout_stop_two!!.visibility = View.GONE
//                            onTrip_Stoptwo!!.text = ""
//                        }
//                        providerRating!!.text = response.optString("rating")
//                        if(!response.optString("service_image").equals("")) {
//                            Picasso.with(getActivity())
//                                .load(response.optString("service_image"))
//                                .placeholder(R.drawable.sedan) // optional
//                                .error(R.drawable.sedan) // optional
//                                .into(providerServicePicture)
//                        }else{
//
//                        }
//                        if(!response.optString("avatar").equals("")) {
//                            Picasso.with(getActivity())
//                                .load(response.optString("avatar"))
//                                .placeholder(R.drawable.ic_driver) // optional
//                                .error(R.drawable.ic_driver) // optional
//                                .into(providerPicture)
//                        }else{}
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                }
//            }, Response.ErrorListener { error ->
//                try {
//                    var json: String? = null
//                    var Message: String
//                    val response = error.networkResponse
//                    if (response != null && response.data != null) {
//                        try {
//                            val errorObj = JSONObject(String(response.data))
//                            println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                                try {
//                                    Toast.makeText(getActivity(), errorObj.optString("message"), Toast.LENGTH_LONG).show()
//                                } catch (e: Exception) {
//                                    Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                                }
//                            } else if (response.statusCode == 401) {
////                            refreshAccessToken("PAYMENT_LIST");
//                            } else if (response.statusCode == 422) {
//                                json = NTApplication.trimMessage(String(response.data))
//                                if (json !== "" && json != null) {
//                                    Toast.makeText(getActivity(), json, Toast.LENGTH_LONG).show()
//                                } else {
//                                    Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                                }
//                            } else if (response.statusCode == 503) {
//                                Toast.makeText(getActivity(), getString(R.string.server_down), Toast.LENGTH_LONG).show()
//                            } else {
//                                Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                            }
//                        } catch (e: Exception) {
//                            Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                        }
//                    } else {
//                        if (error is NoConnectionError) {
//                            Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show()
//                        } else if (error is NetworkError) {
//                            Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show()
//                        } else if (error is TimeoutError) {
//                        }
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }//                            refreshAccessToken("PAYMENT_LIST");// optional
//
//    // optional
//    //  btn_cancelTrip.setVisibility(View.INVISIBLE);
//    private val pickedupTripDetail: Unit
//        private get() {
//            //  btn_cancelTrip.setVisibility(View.INVISIBLE);
//            Utilities.LAYOUT_VALUE = SHOW_ONTRIP_LAYOUT
//            layoutChange()
//            Utilities.PrintAPI_URL(URLHelper.PICKEDUP_TRIP_DETAIL, "GET")
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.PICKEDUP_TRIP_DETAIL, null, Response.Listener { response ->
//                Utilities.printAPI_Response(response.toString())
//                try {
//                    if (response != null) {
//                        llOnTrip_bottomView!!.visibility=View.VISIBLE
//
//                        //  sharetrip!!.visibility = View.VISIBLE
//                        ll_cancel_trip!!.visibility = View.GONE
//                        ll_share_trip!!.visibility = View.VISIBLE
//                        ll_support_trip!!.visibility = View.VISIBLE
//                        srcLatitude = java.lang.Double.valueOf(response.optString("s_latitude"))
//                        srcLongitude = java.lang.Double.valueOf(response.optString("s_longitude"))
//                        destLatitude = java.lang.Double.valueOf(response.optString("d_latitude"))
//                        destLongitude = java.lang.Double.valueOf(response.optString("d_longitude"))
//                        if (!response.optString("stop1_latitude").isEmpty()) {
//                            stop1Latitude = java.lang.Double.valueOf(response.optString("stop1_latitude"))
//                            stop1Longitude = java.lang.Double.valueOf(response.optString("stop1_longitude"))
//                        }
//                        if (!response.optString("stop2_latitude").isEmpty()) {
//                            stop2Latitude = java.lang.Double.valueOf(response.optString("stop2_latitude"))
//                            stop2Longitude = java.lang.Double.valueOf(response.optString("stop2_longitude"))
//                        }
//
//                        putKey(requireActivity(), "src_latitude", response.optString("s_latitude"))
//                        putKey(requireActivity(), "src_longitude", response.optString("s_longitude"))
//                        putKey(requireActivity(), "src_address", response.optString("s_address"))
//                        putKey(requireActivity(), "dest_latitude", response.optString("d_latitude"))
//                        putKey(requireActivity(), "dest_longitude", response.optString("d_longitude"))
//                        putKey(requireActivity(), "dest_address", response.optString("d_address"))
//                        putKey(requireActivity(), "providerCall", response.optString("mobile"))
//                        ProviderStatus!!.text = "You are on Ride"
//                        val size = Point()
//                        this.display!!.getSize(size)
//                        val height: Int = size.y
//
//                        params = llMapView!!.layoutParams
//                        // String dimen =activity.getResources().getString(R.dimen._500sdp);
//                        // params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//                        params!!.height = (height/1.8).toInt()
//                        llMapView!!.layoutParams = params
//                        if(imgSos!!.visibility== View.GONE) {
//                            imgSos!!.visibility = View.VISIBLE
//                        }
//                        mapfocus!!.visibility = View.GONE
//
//                        if (!response.optString("provider_id").isEmpty() && response.optString("provider_id") != null) {
//                            current_provider_id = response.optString("provider_id")
//                            putKey(requireActivity(), "pro_id", current_provider_id)
//                        }
//                        providerName!!.text = response.optString("driver_name")
//                        providerServiceType!!.text = response.optString("service_name")
//                        ProviderNumberPlate!!.text = response.optString("vehicle_no")
//                        onTrip_Pickup!!.text = response.optString("s_address")
//                        onTrip_drop!!.text = response.optString("d_address")
//                        onTripinfo_Pickup!!.text = response.optString("s_address")
//                        onTripinfo_drop!!.text = response.optString("d_address")
//                        if (!response.optString("stop1_latitude").isEmpty()) {
//                            ll_layout_stop_one!!.visibility = View.VISIBLE
//                            onTrip_Stopone!!.text = response.optString("stop1_address")
//                        } else {
//                            ll_layout_stop_one!!.visibility = View.GONE
//                            onTrip_Stopone!!.text = ""
//                        }
//                        if (!response.optString("stop2_latitude").isEmpty()) {
//                            ll_layout_stop_two!!.visibility = View.VISIBLE
//                            onTrip_Stoptwo!!.text = response.optString("stop2_address")
//                        } else {
//                            ll_layout_stop_two!!.visibility = View.GONE
//                            onTrip_Stoptwo!!.text = ""
//                        }
//                        providerRating!!.text = response.optString("rating")
//                        // btn_cancelTrip!!.visibility = View.GONE
//                        if(!response.optString("avatar").equals("")) {
//                            Picasso.with(getActivity())
//                                .load(response.optString("avatar"))
//                                .placeholder(R.drawable.ic_driver) // optional
//                                .error(R.drawable.ic_driver) // optional
//                                .into(providerPicture)
//                        }else{}
//                        if(!response.optString("service_image").equals("")) {
//                            Picasso.with(getActivity())
//                                .load(response.optString("service_image"))
//                                .placeholder(R.drawable.sedan) // optional
//                                .error(R.drawable.sedan) // optional
//                                .into(providerServicePicture)
//                        }else{
//
//                        }
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                }
//            }, Response.ErrorListener { error ->
//                try {
//                    var json: String? = null
//                    var Message: String
//                    val response = error.networkResponse
//                    if (response != null && response.data != null) {
//                        try {
//                            val errorObj = JSONObject(String(response.data))
//                            println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                            if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                                try {
//                                    Toast.makeText(getActivity(), errorObj.optString("message"), Toast.LENGTH_LONG).show()
//                                } catch (e: Exception) {
//                                    Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                                }
//                            } else if (response.statusCode == 401) {
////                            refreshAccessToken("PAYMENT_LIST");
//                            } else if (response.statusCode == 422) {
//                                json = NTApplication.trimMessage(String(response.data))
//                                if (json !== "" && json != null) {
//                                    Toast.makeText(getActivity(), json, Toast.LENGTH_LONG).show()
//                                } else {
//                                    Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                                }
//                            } else if (response.statusCode == 503) {
//                                Toast.makeText(getActivity(), getString(R.string.server_down), Toast.LENGTH_LONG).show()
//                            } else {
//                                Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                            }
//                        } catch (e: Exception) {
//                            Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                        }
//                    } else {
//                        if (error is NoConnectionError) {
//                            Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show()
//                        } else if (error is NetworkError) {
//                            Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show()
//                        } else if (error is TimeoutError) {
//                        }
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }//                            refreshAccessToken("PAYMENT_LIST");// optional
//
//    // optional
////  btn_cancelTrip.setVisibility(View.INVISIBLE);
//    // tv_distanceFare.setText(response.optString("distance_fare"));
//    // txt_rating_amount.setText(response.optString("currency") + " " + response.optString("total"));
//// optional
//    // optional
//    //SharedHelper.putKey(activity,"totalAmt",response.optString("currency") + " " + response.optString("total"));
//    //  btn_cancelTrip.setVisibility(View.INVISIBLE);
//    private val droppedTripDetail: Unit
//        private get() {
//            Utilities.PrintAPI_URL(URLHelper.DROPPED_TRIP_DETAIL, "GET")
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.DROPPED_TRIP_DETAIL, null, Response.Listener { response ->
//                Utilities.printAPI_Response(response.toString())
//                try {
//                    if (response != null) {
//                        llOnTrip_bottomView!!.visibility = View.GONE
//
//
//                        srcLatitude = java.lang.Double.valueOf(response.optString("s_latitude"))
//                        srcLongitude = java.lang.Double.valueOf(response.optString("s_longitude"))
//                        destLatitude = java.lang.Double.valueOf(response.optString("d_latitude"))
//                        destLongitude = java.lang.Double.valueOf(response.optString("d_longitude"))
//                        putKey(requireActivity(), "src_latitude", response.optString("s_latitude"))
//                        putKey(requireActivity(), "src_longitude", response.optString("s_longitude"))
//                        putKey(requireActivity(), "src_address", response.optString("s_address"))
//                        putKey(requireActivity(), "dest_latitude", response.optString("d_latitude"))
//                        putKey(requireActivity(), "dest_longitude", response.optString("d_longitude"))
//                        putKey(requireActivity(), "dest_address", response.optString("d_address"))
//                        putKey(requireActivity(), "providerCall", response.optString("mobile"))
//                        imgSos!!.visibility = View.GONE
//                        mapfocus!!.visibility = View.VISIBLE
//
//                        if (response.optString("payment_update") == "0") {
//                            //  btn_cancelTrip.setVisibility(View.INVISIBLE);
//                            Utilities.LAYOUT_VALUE = SHOW_ONTRIP_LAYOUT
//                            layoutChange()
//                            //  sharetrip!!.visibility = View.VISIBLE
//                            val size = Point()
//                            this.display!!.getSize(size)
//                            val height: Int = size.y
//
//                            params = llMapView!!.layoutParams
//                            // String dimen =activity.getResources().getString(R.dimen._500sdp);
//                            // params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//                            params!!.height = (height/1.6).toInt()
//                            llMapView!!.layoutParams = params
//                            ProviderStatus!!.text = "You reached your destination"
//
//                            providerName!!.text = response.optString("driver_name")
//                            providerServiceType!!.text = response.optString("service_name")
//                            ProviderNumberPlate!!.text = response.optString("vehicle_no")
//                            onTrip_Pickup!!.text = response.optString("s_address")
//                            onTrip_drop!!.text = response.optString("d_address")
//                            onTripinfo_Pickup!!.text = response.optString("s_address")
//                            onTripinfo_drop!!.text = response.optString("d_address")
//                            if (!response.optString("stop1_latitude").isEmpty()) {
//                                ll_layout_stop_one!!.visibility = View.VISIBLE
//                                onTrip_Stopone!!.text = response.optString("stop1_address")
//                            } else {
//                                ll_layout_stop_one!!.visibility = View.GONE
//                                onTrip_Stopone!!.text = ""
//                            }
//                            if (!response.optString("stop2_latitude").isEmpty()) {
//                                ll_layout_stop_two!!.visibility = View.VISIBLE
//                                onTrip_Stoptwo!!.text = response.optString("stop2_address")
//                            } else {
//                                ll_layout_stop_two!!.visibility = View.GONE
//                                onTrip_Stoptwo!!.text = ""
//                            }
//                            providerRating!!.text = response.optString("rating")
//                            if(!response.optString("avatar").equals("")) {
//                                Picasso.with(getActivity())
//                                    .load(response.optString("avatar"))
//                                    .placeholder(R.drawable.ic_driver) // optional
//                                    .error(R.drawable.ic_driver) // optional
//                                    .into(providerPicture)
//                            }
//                            if(!response.optString("service_image").equals("")) {
//                                Picasso.with(getActivity())
//                                    .load(response.optString("service_image"))
//                                    .placeholder(R.drawable.sedan) // optional
//                                    .error(R.drawable.sedan) // optional
//                                    .into(providerServicePicture)
//                            }else{
//
//                            }
//                            //SharedHelper.putKey(activity,"totalAmt",response.optString("currency") + " " + response.optString("total"));
//                        } else {
//                            //  btn_cancelTrip.setVisibility(View.INVISIBLE);
//                            Utilities.LAYOUT_VALUE = SHOW_ONTRIP_LAYOUT
//                            layoutChange()
//                            if(getKey(activity!!,"invoice").equals("")){
//                                ll_totalFair!!.visibility = View.VISIBLE
//                            }else{
//                            }
//                            txt_totalFair!!.text=response.optString("currency") + " " + response.optString("total")
//                            putKey(requireActivity(), "pro_id", null)
//
//                            // llOnTrip_bottomView!!.visibility = View.GONE
//                            // sharetrip!!.visibility = View.GONE
//                            // ll_share_trip!!.visibility = View.GONE
//                            ProviderStatus!!.text = "You reached your destination"
//                            tv_bookingId!!.text = response.optString("booking_id")
//                            tv_vat!!.text = response.optString("currency") + " " + response.optString("vat")
//                            // tv_distanceFare.setText(response.optString("distance_fare"));
//                            payment_mode_label!!.text =  response.optString("payment_mode")
//
//                            tv_baseFare!!.text = response.optString("currency") + " " + response.optString("base_fare")
//                            tv_flat_fee!!.text = response.optString("currency") + " " + response.optString("flat_fare")
//                            tv_distanceFare!!.text = response.optString("currency") + " " + response.optString("distance_fare")
//                            tv_waitingFare!!.text = response.optString("currency") + " " + response.optString("waiting_fare")
//                            tv_waitingStopFare!!.text = response.optString("currency") + " " + response.optString("stop_waiting_fare")
//                            tv_minFare!!.text = response.optString("currency") + " " + response.optString("min_fare")
//                            tv_discountFare!!.text = response.optString("currency") + " " + response.optString("discount")
//                            putKey(requireActivity(), "totalAmt", response.optString("currency") + " " + response.optString("total"))
//                            // txt_rating_amount.setText(response.optString("currency") + " " + response.optString("total"));
//                            tv_totalFare!!.text = response.optString("currency") + " " + response.optString("total")
//                            tv_toll!!.text = response.optString("currency") + "  " + response.optString("toll")
//                            tv_extra_fare!!.text = response.optString("currency") + " " + response.optString("extra_fare")
//                            putKey(requireActivity(), "driver_name", response.optString("driver_name"))
//                            providerName!!.text = response.optString("driver_name")
//                            providerServiceType!!.text = response.optString("service_name")
//                            ProviderNumberPlate!!.text = response.optString("vehicle_no")
//                            onTrip_Pickup!!.text = response.optString("s_address")
//                            onTrip_drop!!.text = response.optString("d_address")
//                            onTripinfo_Pickup!!.text = response.optString("s_address")
//                            onTripinfo_drop!!.text = response.optString("d_address")
//                            if (!response.optString("stop1_latitude").isEmpty()) {
//                                ll_layout_stop_one!!.visibility = View.VISIBLE
//                                onTrip_Stopone!!.text = response.optString("stop1_address")
//                            } else {
//                                ll_layout_stop_one!!.visibility = View.GONE
//                                onTrip_Stopone!!.text = ""
//                            }
//                            if (!response.optString("stop2_latitude").isEmpty()) {
//                                ll_layout_stop_two!!.visibility = View.VISIBLE
//                                onTrip_Stoptwo!!.text = response.optString("stop2_address")
//                            } else {
//                                ll_layout_stop_two!!.visibility = View.GONE
//                                onTrip_Stoptwo!!.text = ""
//                            }
//                            providerRating!!.text = response.optString("rating")
//                            if(!response.optString("avatar").equals("")) {
//                                Picasso.with(getActivity())
//                                    .load(response.optString("avatar"))
//                                    .placeholder(R.drawable.ic_driver) // optional
//                                    .error(R.drawable.ic_driver) // optional
//                                    .into(providerPicture)
//                            }else{}
//                            if(!response.optString("service_image").equals("")) {
//                                Picasso.with(getActivity())
//                                    .load(response.optString("service_image"))
//                                    .placeholder(R.drawable.sedan) // optional
//                                    .error(R.drawable.sedan) // optional
//                                    .into(providerServicePicture)
//                            }else{
//
//                            }
//                        }
//
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                }
//            }, Response.ErrorListener { error ->
//                try {
//                    try {
//                        var json: String? = null
//                        var Message: String
//                        val response = error.networkResponse
//                        if (response != null && response.data != null) {
//                            try {
//                                val errorObj = JSONObject(String(response.data))
//                                println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                                if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                                    try {
//                                        Toast.makeText(getActivity(), errorObj.optString("message"), Toast.LENGTH_LONG).show()
//                                    } catch (e: Exception) {
//                                        Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                                    }
//                                } else if (response.statusCode == 401) {
////                            refreshAccessToken("PAYMENT_LIST");
//                                } else if (response.statusCode == 422) {
//                                    json = NTApplication.trimMessage(String(response.data))
//                                    if (json !== "" && json != null) {
//                                        Toast.makeText(getActivity(), json, Toast.LENGTH_LONG).show()
//                                    } else {
//                                        Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                                    }
//                                } else if (response.statusCode == 503) {
//                                    Toast.makeText(getActivity(), getString(R.string.server_down), Toast.LENGTH_LONG).show()
//                                } else {
//                                    Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                                }
//                            } catch (e: Exception) {
//                                Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                            }
//                        } else {
//                            if (error is NoConnectionError) {
//                                Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show()
//                            } else if (error is NetworkError) {
//                                Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show()
//                            } else if (error is TimeoutError) {
//                            }
//                        }
//                    } catch (e: Exception) {
//                        e.printStackTrace()
//                        Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }
//
//    private fun showApplyCoupon() {
//        val builder4 = AlertDialog.Builder(getActivity())
//        val inflater4 = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
//        val layout4 = inflater4.inflate(R.layout.layout_apply_coupon_code, null)
//        builder4.setCancelable(false)
//        builder4.setView(layout4)
//        builder4.create()
//        val alertDialog4 = builder4.create()
//        val tv_alert_desc2 = layout4.findViewById<View>(R.id.tv_alert_desc) as NTEditText
//        val tv_alert_positive = layout4.findViewById<View>(R.id.tv_alert_positive) as NTTextView
//        val tv_alert_negative = layout4.findViewById<View>(R.id.tv_alert_negative) as NTTextView
//        tv_alert_positive.text = resources.getString(R.string.apply)
//        tv_alert_negative.text = resources.getString(R.string.cancel)
//        tv_alert_positive.setOnClickListener { // showreasonDialog();
//            if (!tv_alert_desc2.text.toString().isEmpty()) {
//                applyCoupon(tv_alert_desc2.text.toString())
//            } else {
//                Utilities.commonAlert(activity, "Please enter valid code")
//            }
//            alertDialog4.dismiss()
//        }
//        tv_alert_negative.setOnClickListener { alertDialog4.dismiss() }
//        alertDialog4.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        alertDialog4.window!!.attributes.windowAnimations = R.style.dialog_animation
//        alertDialog4.window!!.setBackgroundDrawableResource(android.R.color.transparent)
//        alertDialog4.show()
//    }
//
//    private fun applyCoupon(promocode: String) {
//        loadingDialog = LoadingDialog(requireActivity())
//        if (loadingDialog != null) loadingDialog!!.showDialog()
//        val json = JsonObject()
//        json.addProperty("promocode", "" + promocode)
//        Utilities.PrintAPI_URL(URLHelper.APPLY_PROMOCODE, json.toString())
//        Ion.with(this)
//            .load(URLHelper.APPLY_PROMOCODE)
//            .addHeader("X-localization", getKey(requireContext(), "lang"))
//            .addHeader("X-Requested-With", "XMLHttpRequest")
//            .addHeader("Authorization", getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token"))
//            .setJsonObjectBody(json)
//            .asString()
//            .withResponse()
//            .setCallback(FutureCallback { e, response ->
//                try {
//                    if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                    putKey(requireActivity(), "promocode", promocode)
//                    // response contains both the headers and the string result
//                    if (e != null) {
//                        if (e is NetworkErrorException) {
//                            Utilities.commonAlert(activity, getString(R.string.oops_connect_your_internet))
//                        }
//                        if (e is TimeoutException) {
//                            //sendToServer();
//                        }
//                        return@FutureCallback
//                    }
//                    if (response.headers.code() == 200) {
//                        Utilities.print("AddCouponRes", "" + response.result)
//                        try {
//                            val jsonObject = JSONObject(response.result)
//                            if (jsonObject.optString("code") == "promocode_applied") {
//                                utils.showAlert(getActivity(), getString(R.string.coupon_added))
//
//                                // getPromoCode();
//                            } else if (jsonObject.optString("code") == "promocode_expired") {
//                                utils.showAlert(getActivity(), getString(R.string.expired_coupon))
//                            } else if (jsonObject.optString("code") == "promocode_already_in_use") {
//                                utils.showAlert(getActivity(), getString(R.string.already_in_use_coupon))
//                            } else {
//                                utils.showAlert(getActivity(), getString(R.string.not_vaild_coupon))
//                            }
//                        } catch (e1: JSONException) {
//                            e1.printStackTrace()
//                        }
//                    } else {
//                        if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                        Utilities.print("AddCouponErr", "" + response.result)
//                        if (response.headers.code() == 401) {
////                                    refreshAccessToken("SEND_TO_SERVER");
//                        } else Toast.makeText(getActivity(), getString(R.string.not_vaild_coupon), Toast.LENGTH_SHORT).show()
//                    }
//                } catch (e1: Exception) {
//                    e1.printStackTrace()
//                }
//            })
//    }
//
//    private fun showCancelAlert() {
//        val builder4 = AlertDialog.Builder(getActivity())
//        val inflater4 = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
//        val layout4 = inflater4.inflate(R.layout.layout_alert_dialog, null)
//        builder4.setCancelable(false)
//        builder4.setView(layout4)
//        builder4.create()
//        val alertDialog4 = builder4.create()
//        val tv_alert_title2 = layout4.findViewById<View>(R.id.tv_alert_title) as NTTextView
//        val tv_alert_desc2 = layout4.findViewById<View>(R.id.tv_alert_desc) as NTTextView
//        val tv_alert_positive = layout4.findViewById<View>(R.id.tv_alert_positive) as NTTextView
//        val tv_alert_negative = layout4.findViewById<View>(R.id.tv_alert_negative) as NTTextView
//        tv_alert_title2.text = resources.getString(R.string.cancel_ride)
//        tv_alert_desc2.text = resources.getString(R.string.cancel_ride_desc)
//        tv_alert_positive.text = resources.getString(R.string.ok)
//        tv_alert_negative.text = resources.getString(R.string.cancel)
//        tv_alert_positive.setOnClickListener {
//            showreasonDialog()
//            alertDialog4.dismiss()
//        }
//        tv_alert_negative.setOnClickListener { alertDialog4.dismiss() }
//        alertDialog4.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        alertDialog4.window!!.attributes.windowAnimations = R.style.dialog_animation
//        alertDialog4.window!!.setBackgroundDrawableResource(android.R.color.transparent)
//        alertDialog4.show()
//    }
//
//    private fun showreasonDialog() {
//        val builder = AlertDialog.Builder(getActivity(), R.style.NTDialogTheme)
//        val view = LayoutInflater.from(getActivity()).inflate(R.layout.cancel_dialog, null)
//        val reasonEtxt = view.findViewById<View>(R.id.reason_etxt) as NTEditText
//        val submitBtn = view.findViewById<View>(R.id.submit_btn) as NTButton
//        builder.setIcon(R.mipmap.ic_launcher)
//            .setTitle(R.string.app_name)
//            .setView(view)
//            .setCancelable(true)
//        val alert = builder.create()
//        submitBtn.setOnClickListener {
//            alert.dismiss()
//            cancelRequest(reasonEtxt.text.toString())
//        }
//        alert.show()
//    }
//
//    fun cancelRequest(reason: String?) {
//        if (loadingDialog != null) loadingDialog!!.showDialog()
//        val `object` = JSONObject()
//        try {
//            `object`.put("request_id", getKey(requireActivity(), "request_id"))
//            `object`.put("cancel_reason", reason)
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
//        Utilities.PrintAPI_URL(URLHelper.CANCEL_TRIP, `object`.toString())
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.CANCEL_TRIP, `object`, Response.Listener { response ->
//            Utilities.printAPI_Response(response.toString())
//            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//            /*    Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//                layoutChange()*/
//            llMapView!!.visibility=View.GONE
//            main!!.visibility=View.VISIBLE
//            homeBottomsheet!!.visibility=View.GONE
//            CurrentStatus = "CANCELLED"
//            utils.showAlert(getActivity(), response.optString("message"))
//            SharedHelper.putKey(requireContext(),"service_category","")
//            SharedHelper.putKey(requireContext(),"Package_deliver_id","")
//            SharedHelper.putKey(requireContext(),"Task_Item_Name","")
//            SharedHelper.putKey(requireContext(),"Task_Item_Dec","")
//            SharedHelper.putKey(requireContext(),"package_image","")
//            SharedHelper.putKey(requireContext(),"home_contact_phoneNo","")
//            SharedHelper.putKey(requireContext(),"invoice","")
//            if(llOnTrip?.visibility==View.VISIBLE) {
//                llOnTrip?.visibility = View.GONE
//            }
//            if(lnrWaitingForProviders?.visibility==View.VISIBLE) {
//                lnrWaitingForProviders?.visibility = View.GONE
//            }
//            Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
////            BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
////            BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
////            /*   SharedHelper.putKey(requireActivity(),"fromexit","fromexit");
//           //    BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED*/
//            // llbottomsheet!!.visibility = View.VISIBLE
//            imgMenu!!.visibility = View.VISIBLE
//            /*   LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;
//                  layoutChange();*/
//            putKey(requireActivity(), "driver_name", "")
//            putKey(requireActivity(), "driver_image","")
//            countstarted = 0
//            countpicked = 0
//            droppedcount = 0
//
//
//            params = llMapView!!.layoutParams
//            params!!.height = ViewGroup.LayoutParams.MATCH_PARENT
//            llMapView!!.layoutParams = params
//            txt_source_view!!.text = ""
//            txt_dest_view!!.text = ""
//
//            mapfocus!!.visibility = View.GONE
//            lnrSearch!!.visibility = View.GONE
//            if (mMap != null) {
//                MapAnimator.getInstance().stopAnim()
//            }
//            putKey(requireActivity(), "corporate", "0")
//            img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//            img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//            txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.personal)
//            // txt_personal_corporate!!.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_arrow_forward_ios_24, 0)
//            txt_personal_corporate!!.isEnabled = true
//            txt_paymode_mode!!.visibility = View.VISIBLE
//            // mMap.clear();
//            mapfocus()
//            val gps = GPSTracker(requireActivity())
//
//            val cal = Calendar.getInstance(Locale.getDefault())
//
//            val sunHeight: Double = SolarCalulations.CalculateSunHeight(gps.latitude, gps.longitude, cal)
//            if (sunHeight > 0) { //daylight mode
//                txt_welcome!!.text = requireActivity().resources.getString(R.string.good_morning) + getKey(requireActivity(), "user_name")
//            } else if (sunHeight < 0 && sunHeight >= -6) { //civil dusk
//                txt_welcome!!.text = requireActivity().resources.getString(R.string.good_noon) + getKey(requireActivity(), "user_name")
//            } else if (sunHeight < -6) { //night mode
//                txt_welcome!!.text =  requireActivity().resources.getString(R.string.good_eve) + getKey(requireActivity(), "user_name")
//            }
//
//
//        }, Response.ErrorListener { error ->
//            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//            try {
//                if (error is TimeoutError) {
//                    // Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                } else if (error is NoConnectionError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                } else if (error is AuthFailureError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                } else if (error is ServerError) {
//                    //  Toast.makeText(getActivity(), requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                } else if (error is NetworkError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                } else if (error is ParseError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                } else {
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//                Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = getKey(requireActivity(), "lang")!!
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                Utilities.printAPI_Response(headers.toString())
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//    }
//
//    private fun hideLayout() {
//        // llbottomsheet.setVisibility(View.GONE);
//        //  llService.setVisibility(View.GONE);
//        //ll_SourceDestLayout.setVisibility(View.GONE);
//        //llExtras.setVisibility(View.GONE);
//        // llRateCard.setVisibility(View.GONE);
//        //llLocationSelection.setVisibility(View.GONE);
//        // llOnTrip.setVisibility(View.GONE);
//        //llInvoice.setVisibility(View.GONE);
//        //llRating.setVisibility(View.GONE);
//        /*  if (llbottomsheet!!.visibility == View.VISIBLE) {
//              llbottomsheet!!.visibility = View.GONE
//          }*/
//        if (ll_confirm_pickup!!.visibility == View.VISIBLE) {
//            ll_confirm_pickup!!.visibility = View.GONE
//            //rtlStaticMarker.setVisibility(View.VISIBLE);
//        }
//        if (rtlStaticMarker!!.visibility == View.VISIBLE) {
//            rtlStaticMarker!!.visibility = View.GONE
//        }
//        if (rtlConfirmStaticMarker!!.visibility == View.VISIBLE) {
//            rtlConfirmStaticMarker!!.visibility = View.GONE
//        }
//
//        /* if(ll_SourceDestLayout.getVisibility()==View.VISIBLE) {
//            ll_SourceDestLayout.setVisibility(View.GONE);
//        }*/if (llService!!.visibility == View.VISIBLE) {
//            llService!!.visibility = View.GONE
//        }
//        if (service_buttons!!.visibility == View.VISIBLE) {
//            service_buttons!!.visibility = View.GONE
//        }
//        if (llExtras!!.visibility == View.VISIBLE) {
//            llExtras!!.visibility = View.GONE
//        }
//        if (llRateCard!!.visibility == View.VISIBLE) {
//            llRateCard!!.visibility = View.GONE
//        }
//        if (llOnTrip!!.visibility == View.VISIBLE) {
//            llOnTrip!!.visibility = View.GONE
//        }
//        if (llInvoice!!.visibility == View.VISIBLE) {
//            llInvoice!!.visibility = View.GONE
//        }
//        if (llRating!!.visibility == View.VISIBLE) {
//            llRating!!.visibility = View.GONE
//        }
//        if (lnrWaitingForProviders!!.visibility == View.VISIBLE) {
//            lnrWaitingForProviders!!.visibility = View.GONE
//        }
//    }
//
//    private fun createLocationRequest() {
//        /*       try {
//            final Handler handler = new Handler();
//            handler.postDelayed(new Runnable() {
//                @Override
//                public void run() {*/
//        try {
//            //Do something after
//            mLocationRequest = LocationRequest()
//            mLocationRequest!!.priority = LocationRequest.PRIORITY_HIGH_ACCURACY
//            mLocationRequest!!.interval = UPDATE_INTERVAL
//            mLocationRequest!!.fastestInterval = FASTEST_INTERVAL
//            val builder = LocationSettingsRequest.Builder()
//            builder.addLocationRequest(mLocationRequest!!)
//            val locationSettingsRequest = builder.build()
//
//            //  SettingsClient settingsClient = LocationServices.getSettingsClient(getActivity());
//            //  settingsClient.checkLocationSettings(locationSettingsRequest);
//            if (ActivityCompat.checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
//                && ActivityCompat.checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//                // TODO: Consider calling
//                //    ActivityCompat#requestPermissions
//                // here to request the missing permissions, and then overriding
//                //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
//                //                                          int[] grantResults)
//                // to handle the case where the user grants the permission. See the documentation
//                // for ActivityCompat#requestPermissions for more details.
//                return
//            }
//            if(getKey(requireActivity(), "loggedIn").equals("true")) {
//                if(activity!=null) {
//                    LocationServices.getFusedLocationProviderClient(requireActivity())
//                        .requestLocationUpdates(mLocationRequest, object : LocationCallback() {
//                            override fun onLocationResult(locationResult: LocationResult) {
//                                val gps = GPSTracker(activity!!)
//                                try {
//                                    current_latitude = gps.latitude
//                                    current_longitude = gps.longitude
//
//                                    current_address = getAddress(
//                                            current_latitude.toString(),
//                                            current_longitude.toString()
//                                    )
//                                    // do work here
//                                    onLocationChanged(current_latitude, current_longitude)
//                                }catch (e:IllegalStateException)
//                                {
//                                    e.printStackTrace()
//                                }
//                            }
//                        }, Looper.myLooper())
//                }
//            }
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
//        /*       }
//            }, 5 * 1000);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }*/
//    }
//
//    @TargetApi(Build.VERSION_CODES.M)
//    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
//        when (requestCode) {
//            1 -> if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                // Permission Granted
//                //   Toast.makeText(getActivity(), "PERMISSION_GRANTED", Toast.LENGTH_LONG).show();
//                initMap()
//                MapsInitializer.initialize(getActivity())
//                try {
////                        GPSTracker gps = new GPSTracker(getActivity());
////                        Location location = new Location("");
////                        location.setLatitude(gps.getLatitude());
////                        location.setLongitude(gps.getLongitude());
////                        locationchangedemo(location);
//                    if (ContextCompat.checkSelfPermission(requireActivity(),
//                            Manifest.permission.ACCESS_FINE_LOCATION)
//                        == PackageManager.PERMISSION_GRANTED) {
//                        if (mGoogleApiClient == null) {
//                            buildGoogleApiClient()
//                        }
//                        initMap()
//                        MapsInitializer.initialize(activity)
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                }
//            } /*else {
//                    showPermissionReqDialog();
//                }*/
//            2->   if (grantResults.size > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//            Toast.makeText(context!!, "Permission Granted", Toast.LENGTH_SHORT).show()
//
//            // main logic
//        } else {
//            Toast.makeText(context!!, "Permission Denied", Toast.LENGTH_SHORT).show()
//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//                if (ContextCompat.checkSelfPermission(context!!, Manifest.permission.CAMERA)
//                        != PackageManager.PERMISSION_GRANTED) {
//                    showMessageOKCancel("You need to allow access permissions",
//                            DialogInterface.OnClickListener { dialog, which ->
//                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//                                    requestPermission()
//                                }
//                            })
//                }
//            }
//        }
//            else -> super.onRequestPermissionsResult(requestCode, permissions, grantResults)
//        }
//    }
//    private fun showMessageOKCancel(message: String, okListener: DialogInterface.OnClickListener) {
//        AlertDialog.Builder(context!!)
//                .setMessage(message)
//                .setPositiveButton("OK", okListener)
//                .setNegativeButton("Cancel", null)
//                .create()
//                .show()
//    }
//    override fun onClick(v: View) {
//        val id = v.id
//        var i: Intent
//        when (id) {
//            R.id.ride ->
//            {
//                main!!.visibility=View.GONE
//                llMapView!!.visibility=View.VISIBLE
//                bottom_sheet!!.visibility=View.VISIBLE
//                stop1address!!.setText("")
//                stop2address!!.setText("")
//                frmDest!!.setText("")
//                ic_add_stop_plus!!.visibility = View.GONE
//                ic_swap!!.visibility = View.GONE
//                ll_stop_one!!.visibility = View.GONE
//                ll_stop_two!!.visibility = View.GONE
//                putKey(requireActivity(), "stop1_latitude", "")
//                putKey(requireActivity(), "stop1_longitude", "")
//                putKey(requireActivity(), "stop1_address", "")
//                putKey(requireActivity(), "stop2_latitude", "")
//                putKey(requireActivity(), "stop2_longitude", "")
//                putKey(requireActivity(), "stop2_address", "")
//                frmSource!!.setText(current_address)
//                source_lat = current_latitude.toString()
//                source_lng = current_longitude.toString()
//                putKey(requireActivity(), "s_address", current_address)
//                putKey(requireActivity(), "s_latitude", current_latitude.toString())
//                putKey(requireActivity(), "s_longitude", current_longitude.toString())
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_EXPANDED
//
//            }
//            R.id.img_package_delivery ->
//            {
//
//                packagemain?.visibility=View.VISIBLE
//                imgMenu?.visibility=View.GONE
//              //  homeBottomsheet?.visibility=View.GONE
//                mapfocus?.visibility=View.GONE
//            }
//            R.id.pickupdropdetails->
//            {
////                val animation1: Animation = AnimationUtils.loadAnimation(activity!!.applicationContext, R.anim.activity_back_in)
////                packagetask!!.animation=animation1
//                packagetask!!.visibility=View.VISIBLE
//
//                main!!.visibility=View.GONE
//                packagemain!!.visibility=View.GONE
//               // layout_package?.visibility=View.VISIBLE
//
//                ll_package_amont_detail?.visibility=View.VISIBLE
//                ll_task_plus!!.visibility=View.VISIBLE
//
//                work_text!!.text=currentAddress
//                home_text!!.setText("")
//                ll_package_item_task!!.visibility=View.GONE
//                ed_item_dec!!.setText("")
//                nt_home_phone!!.text="Add Phone No."
//                nt_work_phone!!.text="Add Phone No."
//                img_profile_task_detail!!.visibility=View.GONE
//                img_detail_photo!!.visibility=View.VISIBLE
////                img_profile_task!!.setImageResource(R.drawable.placeholder)
////                img_profile_task1!!.setImageResource(R.drawable.placeholder)
////                img_profile_task2!!.setImageResource(R.drawable.placeholder)
//                img_task3!!.visibility=View.GONE
//                img_task1!!.visibility=View.GONE
//                img_task2!!.visibility=View.GONE
//                llRating!!.visibility = View.GONE
//                img_profile_task!!.setImageDrawable(null)
//                img_profile_task1!!.setImageDrawable(null)
//                img_profile_task2!!.setImageDrawable(null)
////                ll_package_amont_detail!!.animation=animation1
////                ll_task_plus!!.animation=animation1
//            //    SharedHelper.putKey(requireContext(),"Task_Item_Dec",)
////                work_text!!.text=work_address
////                home_text!!.text= home_address
//            }
//            R.id.work_textt ->{
//                SearchAlert("source")
//                work_text!!.isEnabled=false
//            }
//            R.id.ll_home_search->{
//                SearchAlert("destination")
//                ll_home_text!!.isEnabled=false
//            }
//            R.id.ll_work_search->{
//                SearchAlert("destination")
//                ll_work_text!!.isEnabled=false
//            }
//             R.id.home_textt->{
//                SearchAlert("destination")
//                home_text!!.isEnabled=false
//            }
//            R.id.img_backArrow ->{
//                packagemain?.visibility=View.GONE
//                imgMenu?.visibility=View.VISIBLE
//             //   homeBottomsheet?.visibility=View.GONE
//                mapfocus?.visibility=View.GONE
//                main!!.visibility=View.VISIBLE
//                SharedHelper.putKey(requireContext(),"Package_deliver_id","")
//                SharedHelper.putKey(requireContext(),"Task_Item_Name","")
//                SharedHelper.putKey(requireContext(),"Task_Item_Dec","")
//                SharedHelper.putKey(requireContext(),"package_image","")
//            }
//            R.id.ll_package_item_task ->
//            {
//                packagetask?.visibility = View.GONE
//                packagetasklist?.visibility = View.VISIBLE
//                cd_recyclerview_task?.visibility = View.GONE
//                ll_task_details?.visibility = View.GONE
//                packagemain!!.visibility=View.GONE
//                main!!.visibility=View.GONE
//                ll_task_details!!.visibility=View.VISIBLE
//            }
//           R.id.img_backarrowtask ->{
//               if (ll_package_item_task!!.visibility == View.VISIBLE){
//                   packagetask?.visibility = View.GONE
//                   packagetasklist?.visibility = View.VISIBLE
//                   cd_recyclerview_task?.visibility = View.GONE
//                   ll_task_details?.visibility = View.GONE
//                   packagemain!!.visibility=View.GONE
//                   main!!.visibility=View.GONE
//                   ll_task_details!!.visibility=View.VISIBLE
//               }else{
////                   val animation1: Animation = AnimationUtils.loadAnimation(activity!!.applicationContext, R.anim.activity_back_out)
////                   packagemain!!.animation=animation1
//                   packagemain?.visibility=View.VISIBLE
//                   packagetask?.visibility=View.GONE
//                   img_profile_task_detail!!.visibility=View.GONE
//                   img_detail_photo!!.visibility=View.VISIBLE
////               img_profile_task!!.setImageResource(R.drawable.placeholder)
////               img_profile_task1!!.setImageResource(R.drawable.placeholder)
////               img_profile_task2!!.setImageResource(R.drawable.placeholder)
//                   img_task3!!.visibility=View.GONE
//                   img_task1!!.visibility=View.GONE
//                   img_task2!!.visibility=View.GONE
//                   img_profile_task!!.setImageDrawable(null)
//                   img_profile_task1!!.setImageDrawable(null)
//                   img_profile_task2!!.setImageDrawable(null)
//               }
//
//
//           }
//            R.id.task_plus->{
//                if (!home_text!!.text.toString().isEmpty() && !work_text!!.text.toString().isEmpty() ) {
//                val location1 = Location("")
//                location1.latitude = source_lat!!.toDouble()
//                location1.longitude = source_lng!!.toDouble()
//                val location2 = Location("")
//                location2.latitude = dest_lat!!.toDouble()
//                location2.longitude = dest_lng!!.toDouble()
//
//                val distance = (location2.distanceTo(location1) / 1000).toDouble()
//                val estimate = distance / 0.5
//                val total = estimate.toInt()
//                if (total < 60) {
//                    Log.e("time", total.toString())
//                    timetaken = "$total"
//                    // time_to_destination!!.text = timetaken
//                    //  time.setText(total + " Mins ");
//                } else {
//                    val min = Integer.toString(total % 60)
//                    timetaken = min+""
//                    // time_to_destination!!.text = timetaken
//                    //  time.setText((total / 60) + " Hr" + min + " Mins");
//                }
//
//                SharedHelper.putKey(requireContext(),"distancevalue",distance.toString())
//                SharedHelper.putKey(requireContext(),"timevalue",timetaken)
//                    packagetask?.visibility = View.GONE
//                    packagetasklist?.visibility = View.VISIBLE
//                    cd_recyclerview_task?.visibility = View.VISIBLE
//                    ll_task_details?.visibility = View.GONE
//                    packagemain!!.visibility=View.GONE
//                    main!!.visibility=View.GONE
//                    img_detail_photo!!.visibility = View.VISIBLE
//
//                    getvalues()
//                }else
//                {
//                    val snack = Snackbar.make(view!!,"Please select address to proceed",Snackbar.LENGTH_SHORT)
//                    snack.show()
//                 //   Utilities.commonAlert(activity, )
//                }
//            }
//            R.id.ll_task_plus -> {
//               // setValuesForSourceAndDestination()
//                if (!home_text!!.text.toString().isEmpty() && !work_text!!.text.toString().isEmpty() ) {
//                val location1 = Location("")
//                location1.latitude = source_lat!!.toDouble()
//                location1.longitude = source_lng!!.toDouble()
//                val location2 = Location("")
//                location2.latitude = dest_lat!!.toDouble()
//                location2.longitude = dest_lng!!.toDouble()
//
//                val distance = (location2.distanceTo(location1) / 1000).toDouble()
//                val estimate = distance / 0.5
//                val total = estimate.toInt()
//                if (total < 60) {
//                    Log.e("time", total.toString())
//                    timetaken = "$total"
//                    // time_to_destination!!.text = timetaken
//                    //  time.setText(total + " Mins ");
//                } else {
//                    val min = Integer.toString(total % 60)
//                    timetaken = min+""
//                    // time_to_destination!!.text = timetaken
//                    //  time.setText((total / 60) + " Hr" + min + " Mins");
//                }
//
//                SharedHelper.putKey(requireContext(),"distancevalue",distance.toString())
//                SharedHelper.putKey(requireContext(),"timevalue",timetaken)
//
//                    packagetask?.visibility = View.GONE
//                    packagetasklist?.visibility = View.VISIBLE
//                    cd_recyclerview_task?.visibility = View.VISIBLE
//                    ll_task_details?.visibility = View.GONE
//                    packagemain!!.visibility=View.GONE
//                    main!!.visibility=View.GONE
//                    getvalues()
//                }else
//                {
//                    val snack = Snackbar.make(view!!,"Please select address to proceed",Snackbar.LENGTH_SHORT)
//                    snack.show()
//                 //   Utilities.commonAlert(activity, )
//                }
//            }
//
//            R.id.task_back -> {
////                val animation1: Animation = AnimationUtils.loadAnimation(activity!!.applicationContext, R.anim.activity_back_out)
////                packagetask!!.animation=animation1
//                img_profile_task_detail!!.visibility=View.GONE
//                img_detail_photo!!.visibility=View.VISIBLE
////                img_profile_task!!.setImageResource(R.drawable.placeholder)
////                img_profile_task1!!.setImageResource(R.drawable.placeholder)
////                img_profile_task2!!.setImageResource(R.drawable.placeholder)
//                img_task3!!.visibility=View.GONE
//                img_task1!!.visibility=View.GONE
//                img_task2!!.visibility=View.GONE
//                img_profile_task!!.setImageDrawable(null)
//                img_profile_task1!!.setImageDrawable(null)
//                img_profile_task2!!.setImageDrawable(null)
//                packagetask?.visibility=View.VISIBLE
//                packagetasklist?.visibility=View.GONE
//                ll_task_plus!!.visibility=View.VISIBLE
//                ll_package_item_task!!.visibility=View.GONE
//                ll_package_amount_detail!!.visibility=View.VISIBLE
//                ll_package_trip!!.visibility=View.GONE
//                SharedHelper.putKey(requireContext(),"Package_deliver_id","")
//                SharedHelper.putKey(requireContext(),"Task_Item_Name","")
//                SharedHelper.putKey(requireContext(),"Task_Item_Dec","")
//                SharedHelper.putKey(requireContext(),"package_image","")
//            }
//             R.id.task_temp ->{
//                   cd_recyclerview_task!!.visibility=View.GONE
//                   ll_task_details!!.visibility=View.VISIBLE
//             }
//             R.id.task_optional ->{
//                   ed_item_dec!!.requestFocus()
//                   inputManager!!.showSoftInput(ed_item_dec,InputMethodManager.SHOW_IMPLICIT)
//
//             }
//            R.id.img_totalFair -> {
//                llOnTrip_invoice!!.visibility = View.VISIBLE
//               // ll_dropped_img!!.visibility=View.GONE
//                ll_totalFair!!.visibility=View.GONE
//                SharedHelper.putKey(activity!!,"invoice","1")
//
//            }
//            R.id.llOnTrip_invoice ->{
//                llOnTrip_invoice!!.visibility = View.GONE
//                ll_totalFair!!.visibility=View.VISIBLE
//                SharedHelper.putKey(activity!!,"invoice","")
//            }
//            R.id.ll_close_id->{
//               if (llOnTrip_invoice!!.visibility == View.VISIBLE) {
//                    llOnTrip_invoice!!.visibility = View.GONE
//                    ll_totalFair!!.visibility = View.VISIBLE
//                    SharedHelper.putKey(activity!!, "invoice", "")
//                }
//            }
//              R.id.ll_source_Dest_details->{
//               if (llOnTrip_invoice!!.visibility == View.VISIBLE) {
//                    llOnTrip_invoice!!.visibility = View.GONE
//                    ll_totalFair!!.visibility = View.VISIBLE
//                    SharedHelper.putKey(activity!!, "invoice", "")
//                }
//            }
//            R.id.hide_inovice -> {
//                llOnTrip_invoice!!.visibility = View.GONE
//              //  ll_dropped_img!!.visibility=View.GONE
//                ll_totalFair!!.visibility=View.VISIBLE
//
//                SharedHelper.putKey(activity!!,"invoice","")
//
//            }
//            R.id.bt_rqst_trip_task ->{
//                packagetasklist?.visibility = View.GONE
//                cd_recyclerview_task?.visibility = View.GONE
//                packagetask?.visibility=View.GONE
//                ll_task_plus?.visibility=View.GONE
//                ll_package_item_task?.visibility=View.GONE
//                ll_package_amont_detail?.visibility=View.GONE
//                ll_package_trip?.visibility=View.GONE
//                llMapView!!.visibility=View.VISIBLE
//                sendTripRequest()
//            }
//            R.id.apply_coupon_paclage ->{
//                showApplyCoupon()
//            }
//            R.id.img_detail_photo ->{
//                selectImage(100)
//            }
//             R.id.img_profile_task_plus ->{
//                selectImage(100)
//            }
//             R.id.img_profile_close1 ->{
//                 img_task1!!.visibility=View.GONE
//                 img_profile_task!!.setImageDrawable(null)
////                 img_profile_task!!.setImageResource(R.drawable.placeholder)
////                 img_profile_task!!.setImageResource(R.drawable.placeholder)
//                 if (img_task1!!.visibility==View.GONE)
//                 { if (img_task2!!.visibility==View.GONE) {
//                     if (img_task3!!.visibility==View.GONE) {
//                     img_detail_photo!!.visibility=View.VISIBLE
//                     img_profile_task_detail!!.visibility=View.GONE
//                 }else{ img_profile_task_plus!!.visibility=View.VISIBLE
//                 } }else{ img_profile_task_plus!!.visibility=View.VISIBLE }
//                 }else{ img_profile_task_plus!!.visibility=View.VISIBLE }
//
//
//            } R.id.img_profile_close2 ->{
//            img_task2!!.visibility=View.GONE
//            img_profile_task1!!.setImageDrawable(null)
//         //   img_profile_task1!!.setImageResource(R.drawable.placeholder)
//           if (img_task1!!.visibility==View.GONE)
//                 { if (img_task2!!.visibility==View.GONE) {
//                     if (img_task3!!.visibility==View.GONE) {
//                     img_detail_photo!!.visibility=View.VISIBLE
//                     img_profile_task_detail!!.visibility=View.GONE
//                     }else{ img_profile_task_plus!!.visibility=View.VISIBLE
//                 } }else{ img_profile_task_plus!!.visibility=View.VISIBLE
//                 } }else{ img_profile_task_plus!!.visibility=View.VISIBLE }
//
//            } R.id.img_profile_close3 ->{
//            img_task3!!.visibility=View.GONE
//            img_profile_task2!!.setImageDrawable(null)
//            if (img_task1!!.visibility==View.GONE)
//                 { if (img_task2!!.visibility==View.GONE) {
//                     if (img_task3!!.visibility==View.GONE) {
//                     img_detail_photo!!.visibility=View.VISIBLE
//                     img_profile_task_detail!!.visibility=View.GONE }else{
//                     img_profile_task_plus!!.visibility=View.VISIBLE } }else{
//                     img_profile_task_plus!!.visibility=View.VISIBLE } }else{
//                     img_profile_task_plus!!.visibility=View.VISIBLE }
//
//            }
//            R.id.bt_save_task_details ->{
//
//                packagemain!!.visibility=View.GONE
//                main!!.visibility=View.GONE
////                val animation1: Animation = AnimationUtils.loadAnimation(activity!!.applicationContext, R.anim.activity_back_in)
////                packagetask!!.animation=animation1
//                SharedHelper.putKey(requireContext(),"Payment_task","")
//                SharedHelper.putKey(requireContext(),"Task_Item_Dec",ed_item_dec!!.text.toString())
//              //  SharedHelper.putKey(requireContext(),"package_image",ed_item_dec!!.text.toString())
//
//            //    putKey(context!!,"package_image",VolleyMultipartRequest.DataPart("userImage.jpg", AppHelper.getFileDataFromDrawable(img_profile_task!!.drawable), "image/jpeg").toString())
//
//                packagetasklist?.visibility=View.GONE
//                packagetask?.visibility=View.VISIBLE
//                ll_task_plus?.visibility=View.GONE
//                ll_package_item_task?.visibility=View.VISIBLE
//                ll_package_amont_detail?.visibility=View.GONE
//                ll_package_trip?.visibility=View.VISIBLE
//             //   btn_reqst_trip_task!!.text="PAY NOW | $"+SharedHelper.getKey(requireContext(),"estimated_fare_package")
//                task_dis_min!!.text="Your task is for "+ getKey(requireContext(),"distance_package")+"Kms"
//              //  delivery_charge!!.text= getKey(requireContext(),"distance_package")
//                btn_reqst_trip_task!!.text="REQUEST NOW | $"+SharedHelper.getKey(requireContext(),"estimated_fare_package")
//                delivery_charge!!.text="Delivery charges: $"+SharedHelper.getKey(requireContext(),"Delivery charges")
//                bd_item_name!!.text= getKey(requireContext(),"Task_Item_Name")
//                bd_package_item!!.text= getKey(requireContext(),"Task_Item_Name")
//               // Toast.makeText(context!!,getKey(requireContext(),"Task_Item_Name")+"",Toast.LENGTH_SHORT).show()
//            }
//            R.id.nt_work_phone ->
//            {
//                phoneNoname="work"
//                pickContact("work")
//            }
//            R.id.nt_home_phone ->
//            {
//                phoneNoname="home"
//                pickContact("home")
//
//            }
//            R.id.btn_extra_save -> {
//                putKey(requireActivity(), "extra_message", txt_message!!.text.toString())
//                if (chk_handicap!!.isChecked) {
//                    putKey(requireActivity(), "handicap_access", "1")
//                    // Toast.makeText(getActivity(), "Selected Handicap access", Toast.LENGTH_SHORT).show();
//                } else {
//                    putKey(requireActivity(), "handicap_access", "0")
//                    // Toast.makeText(getActivity(), "DeSelected Handicap access", Toast.LENGTH_SHORT).show();
//                }
//                if (chk_pet!!.isChecked) {
//                    putKey(requireActivity(), "travel_pet", "1")
//                    // Toast.makeText(getActivity(), "Selected Pet seat", Toast.LENGTH_SHORT).show();
//                } else {
//                    putKey(requireActivity(), "travel_pet", "0")
//                    // Toast.makeText(getActivity(), "DeSelected Pet Seat", Toast.LENGTH_SHORT).show();
//                }
//                if (chk_station_wagon!!.isChecked) {
//                    putKey(requireActivity(), "station_wagon", "1")
//                    // Toast.makeText(getActivity(), "Selected Station wagon", Toast.LENGTH_SHORT).show();
//                } else {
//                    putKey(requireActivity(), "station_wagon", "0")
//                    //Toast.makeText(getActivity(), "Deselected Station wagon", Toast.LENGTH_SHORT).show();
//                }
//                if (chk_child_seat!!.isChecked) {
//                    putKey(requireActivity(), "child_seat", "1")
//                    // Toast.makeText(getActivity(), "Selected Child seat", Toast.LENGTH_SHORT).show();
//                } else {
//                    putKey(requireActivity(), "child_seat", "0")
//                    //Toast.makeText(getActivity(), "Deselected Child seat", Toast.LENGTH_SHORT).show();
//                }
//                if (chk_ladies_only!!.isChecked) {
//                    putKey(requireActivity(), "ladies_only", "1")
//                    // Toast.makeText(getActivity(), "Selected Ladies Only", Toast.LENGTH_SHORT).show();
//                } else {
//                    putKey(requireActivity(), "ladies_only", "0")
//                    //Toast.makeText(getActivity(), "Deselected Ladies Only", Toast.LENGTH_SHORT).show();
//                }
//                if (chk_fixedRate!!.isChecked) {
//                    putKey(requireActivity(), "fixedRate", "1")
//                    // Toast.makeText(getActivity(), "Selected Fixed rate", Toast.LENGTH_SHORT).show();
//                } else {
//                    putKey(requireActivity(), "fixedRate", "0")
//                    // Toast.makeText(getActivity(), "Deselected Fixed rate", Toast.LENGTH_SHORT).show();
//                }
//                if (chk_booster_seat!!.isChecked) {
//                    putKey(requireActivity(), "booster_seat", "1")
//                    // Toast.makeText(getActivity(), "Selected Booster seat", Toast.LENGTH_SHORT).show();
//                } else {
//                    putKey(requireActivity(), "booster_seat", "0")
//                    // Toast.makeText(getActivity(), "Deselected Booster seat", Toast.LENGTH_SHORT).show();
//                }
//                Utilities.LAYOUT_VALUE = SHOW_SERVICE_LAYOUT
//                layoutChange()
//            }
//            R.id.imgMenu -> {
//                if (NAV_DRAWER == 0) {
//                    llMapView!!.visibility=View.GONE
//                    bottom_sheet!!.visibility=View.GONE
//                    main!!.visibility=View.VISIBLE
//                    if (drawer != null) drawer!!.openDrawer(Gravity.LEFT)
//                } else {
//                    NAV_DRAWER = 0
//                    if (drawer != null) drawer!!.closeDrawers()
//                }
//              //  mapfocus()
////                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
////                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
//                /*  putKey(requireActivity(), "fromexit", "")
//                  BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED*/
//            }
//            R.id.imgSos -> {
//                val builder = AlertDialog.Builder(getActivity())
//                val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
//                val layout = inflater.inflate(R.layout.fragment_sos, null)
//                builder.setCancelable(false)
//                builder.setView(layout)
//                builder.create()
//                val alertDialog = builder.create()
//                val img_exit = layout.findViewById<View>(R.id.img_exit) as ImageView
//                val tv_header = layout.findViewById<View>(R.id.tv_header) as NTBoldTextView
//                tv_header.setText(R.string.f_pop_sos)
//                val btn_txtMessage = layout.findViewById<View>(R.id.btn_txtMessage) as NTButton
//                val btn_whatsAppMessage = layout.findViewById<View>(R.id.btn_whatsAppMessage) as NTButton
//                img_exit.setOnClickListener { alertDialog.dismiss() }
//                btn_txtMessage.setOnClickListener {
//
//                    if(contactList.size>0) {
//                        for (i in 0 until contactList.size) {
//                            // val item = contactList.get(i) as View
//                            try {
//
//                                val message = "Emergency SOS"
//                                val phno = contactList.get(i).number
//
//                                val intent = Intent(Intent.ACTION_SENDTO).apply {
//                                    data = Uri.parse("smsto:"+phno)  // This ensures only SMS apps respond
//                                    putExtra("sms_body", message)
//
//                                }
//                                if (intent.resolveActivity(requireActivity().packageManager) != null) {
//                                    startActivity(intent)
//                                }
//
//
//                            } catch (ex: java.lang.Exception) {
//
//                            }
//
//                        }
//                    }else{
//                        utils.showAlert(activity, "Please add emergency contact")
//                    }
//
//
//                }
//                btn_whatsAppMessage.setOnClickListener {
//                    val isAppInstalled = appInstalledOrNot("com.whatsapp")
//                    if (isAppInstalled) {
//                        val LaunchIntent = requireActivity().packageManager
//                            .getLaunchIntentForPackage("com.whatsapp")
//                        startActivity(LaunchIntent)
//                        Log.d("Application :", "Application is already installed.")
//                        val smsNumber = "9659090965" // E164 format without '+' sign
//                        val sendIntent = Intent(Intent.ACTION_SEND)
//                        sendIntent.type = "text/plain"
//                        sendIntent.putExtra(Intent.EXTRA_TEXT, "Emergency SOS")
//                        //sendIntent.putExtra("jid", smsNumber + "@s.whatsapp.net"); //phone number without "+" prefix
//                        sendIntent.setPackage("com.whatsapp")
//                        startActivity(sendIntent)
//                    } else {
//                        Log.d("Application", "Application is not currently installed.")
//                        val builderr = AlertDialog.Builder(getActivity())
//                        val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
//                        val layout = inflater.inflate(R.layout.fragment_open_playstore, null)
//                        builderr.setCancelable(false)
//                        builderr.setView(layout)
//                        builderr.create()
//                        val alertDialog = builderr.create()
//                        val img_exit = layout.findViewById<View>(R.id.img_exit) as ImageView
//                        val tv_header = layout.findViewById<View>(R.id.tv_header) as NTBoldTextView
//                        tv_header.setText(R.string.f_pop_sos)
//                        val btn_no = layout.findViewById<View>(R.id.btn_no) as NTButton
//                        val btn_install = layout.findViewById<View>(R.id.btn_install) as NTButton
//                        img_exit.setOnClickListener { alertDialog.dismiss() }
//                        btn_no.setOnClickListener { alertDialog.dismiss() }
//                        btn_install.setOnClickListener {
//                            val intent = Intent(Intent.ACTION_VIEW)
//                            intent.data = Uri.parse("market://details?id=com.whatsapp")
//                            startActivity(intent)
//                        }
//                        alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
//                        alertDialog.window!!.attributes.windowAnimations = R.style.dialog_animation
//                        alertDialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
//                        alertDialog.show()
//                    }
//                }
//                alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
//                alertDialog.window!!.attributes.windowAnimations = R.style.dialog_animation
//                alertDialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
//                alertDialog.show()
//            }
//            R.id.img_corporate -> {
//                putKey(requireActivity(), "corporate", "1")
//                img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//                txt_personal_corporate!!.visibility = View.VISIBLE
//                txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.corporate)
//                txt_personal_corporate!!.isEnabled = false
//                txt_personal_corporate!!.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0)
//                txt_paymode_mode!!.visibility = View.INVISIBLE
//            }
//            R.id.ic_arrow -> {
//                val fragment: Fragment = FragmentPayment()
//                callFrage(fragment, "Payment")
//            }
//            R.id.img_personal -> {
//                putKey(requireActivity(), "corporate", "0")
//                img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//                txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.personal)
//                txt_personal_corporate!!.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_arrow_forward_ios_24, 0)
//                txt_personal_corporate!!.isEnabled = true
//                txt_paymode_mode!!.visibility = View.VISIBLE
//            }
//            R.id.mapfocus -> if (NetworkUtil.getConnectivityStatus(activity) > 0) {
//                mapfocus()
//                mapfocus!!.visibility = View.VISIBLE
//            } else {
//                showErrorLayout("INTERNET")
//            }
//            R.id.frmSource -> {
//                SearchAlert("source")
//                frmSource!!.isEnabled=false
//                //openAutoCompleteLocation("source")
//                //  Log.d(Tag, "source")
//            }
//            R.id.sourcepick -> {
//                // SearchAlert("sourcepick")
//                // openAutoCompleteLocation("sourcepick")
//                //  Log.d(Tag, "sourcepick")
//            }
//            R.id.btn_add_note_for_driver -> {
//                hidekeyboard()
//                putKey(requireActivity(), "drivernote", "")
//                add_note_to_driver!!.visibility = View.GONE
//                driver_note_added!!.visibility = View.VISIBLE
//                if (tv_pickup_note!!.visibility == View.VISIBLE) {
//                    if (tv_pickup_note!!.text.toString() != "") {
//                        driver_note_added_text!!.text = tv_pickup_note!!.text.toString()
//                        putKey(requireActivity(), "drivernote", driver_note_added_text!!.text.toString())
//                    }
//                } else {
//                    driver_note_added_text!!.text = edt_pickup_note!!.text.toString()
//                    putKey(requireActivity(), "drivernote", driver_note_added_text!!.text.toString())
//                }
//                ll_add_to_driver!!.visibility = View.GONE
//                Utilities.LAYOUT_VALUE = SHOW_CONFIRM_PICKUP_LAYOUT
//                layoutChange()
//            }
//            R.id.img_driver_noteclose -> {
//                driver_note_added_text!!.text = ""
//                driver_note_added!!.visibility = View.GONE
//                add_note_to_driver!!.visibility = View.VISIBLE
//            }
//            R.id.add_work -> {
//                frmSource!!.setText(current_address)
//                source_lat = current_latitude.toString()
//                source_lng = current_longitude.toString()
//                putKey(requireActivity(), "s_address", current_address)
//                putKey(requireActivity(), "s_latitude", current_latitude.toString())
//                putKey(requireActivity(), "s_longitude", current_longitude.toString())
//                if (work_address != null) {
//                    frmDest!!.setText(work_address)
//                    work_text!!.setText(work_address)
//                    BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_EXPANDED
//                    dest_address = work_address
//                    val wl = java.lang.Double.valueOf(work_latitude)
//                    val wlong = java.lang.Double.valueOf(work_longitiude)
//                    destLatLng = LatLng(wl, wlong)
//                    dest_lat = work_latitude + ""
//                    dest_lng = work_longitiude + ""
//                    if (destinationMarker != null) destinationMarker!!.remove()
//                    putKey(requireActivity(), "d_address", dest_address)
//                    putKey(requireActivity(), "d_latitude", dest_lat)
//                    putKey(requireActivity(), "d_longitude", dest_lng)
//
//                    /*  MarkerOptions destMarker = new MarkerOptions()
//                .position(destLatLng).title(dest_address)
//                .icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity,R.drawable.marker)));*/
//
//                    /*   int h = 50;
//                        int w = 50;
//                        BitmapDrawable b = (BitmapDrawable) getResources().getDrawable(R.drawable.marker);
//                        Bitmap bb = b.getBitmap();
//                        // Bitmap s = Bitmap.createScaledBitmap(bb, w, h, false);
//                        MarkerOptions destMarker = new MarkerOptions();
//                        destMarker.anchor(0.5f, 0.75f)
//
//                                .position(destLatLng).draggable(true)
//                                //.rotation(getBearing(sourceLatLng,destLatLng))
//                                .icon(BitmapDescriptorFactory.fromBitmap(bb));
//
//                        destinationMarker = mMap.addMarker(destMarker);
//                        LatLngBounds.Builder builder2 = new LatLngBounds.Builder();
//                        if (sourceMarker != null)
//                            builder2.include(sourceMarker.getPosition());
//                        if (destinationMarker != null)
//                            builder2.include(destinationMarker.getPosition());
//                        LatLngBounds bounds = builder2.build();
//                        int width = getResources().getDisplayMetrics().widthPixels;
//                        int height = getResources().getDisplayMetrics().heightPixels;
//                        int padding = (int) (width * 0.20);
//                        CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, padding);
//                        mMap.animateCamera(cu);
//*/
//
////                    String url = getUrl(Double.parseDouble(source_lat), Double.parseDouble(source_lng)
////                            , Double.parseDouble(dest_lat), Double.parseDouble(dest_lng));2
//
//                    /*   layoutChange();
//                 LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;*/
//                } else if (work_address == null) {
//                    putKey(requireActivity(), "FragmentListAddress", "menu")
//                    callFrage(FragmentListAddress(), "List Address")
//                }
//            }
//            R.id.add_home -> {
//                // if(ll_srcdest.getVisibility()==View.VISIBLE) {
//                frmSource!!.setText(current_address)
//                source_lat = current_latitude.toString()
//                source_lng = current_longitude.toString()
//                putKey(requireActivity(), "s_address", current_address)
//                putKey(requireActivity(), "s_latitude", current_latitude.toString())
//                putKey(requireActivity(), "s_longitude", current_longitude.toString())
//                if (home_address != null) {
//                    frmDest!!.setText(home_address)
//                    dest_address = home_address
//                    BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_EXPANDED
//                    val wl = java.lang.Double.valueOf(home_latitude)
//                    val wlong = java.lang.Double.valueOf(home_longitiude)
//                    destLatLng = LatLng(wl, wlong)
//                    dest_lat = home_latitude + ""
//                    dest_lng = home_longitiude + ""
//                    if (destinationMarker != null) destinationMarker!!.remove()
//                    putKey(requireActivity(), "d_address", dest_address)
//                    putKey(requireActivity(), "d_latitude", dest_lat)
//                    putKey(requireActivity(), "d_longitude", dest_lng)
//                    /*
//                        MarkerOptions destMarker = new MarkerOptions()
//                                .position(destLatLng).title(dest_address)
//                                .icon(BitmapDescriptorFactory.fromResource(activity,R.drawable.marker));*/
//
///*
//                        int h = 50;
//                        int w = 50;
//                        BitmapDrawable b = (BitmapDrawable) getResources().getDrawable(R.drawable.marker);
//                        Bitmap bb = b.getBitmap();
//                        // Bitmap s = Bitmap.createScaledBitmap(bb, w, h, false);
//                        MarkerOptions destMarker = new MarkerOptions();
//                        destMarker.anchor(0.5f, 0.75f)
//
//                                .position(destLatLng).draggable(true)
//                                //.rotation(getBearing(sourceLatLng,destLatLng))
//                                .icon(BitmapDescriptorFactory.fromBitmap(bb));
//
//
//                        destinationMarker = mMap.addMarker(destMarker);
//                        LatLngBounds.Builder builder1 = new LatLngBounds.Builder();
//                        if (sourceMarker != null)
//                            builder1.include(sourceMarker.getPosition());
//                        if (destinationMarker != null)
//                            builder1.include(destinationMarker.getPosition());
//                        LatLngBounds bounds = builder1.build();
//                        int width = getResources().getDisplayMetrics().widthPixels;
//                        int height = getResources().getDisplayMetrics().heightPixels;
//                        int padding = (int) (width * 0.20);
//                        CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, padding);
//                        mMap.animateCamera(cu);*/
//
////                    String url = getUrl(Double.parseDouble(source_lat), Double.parseDouble(source_lng)
////                            , Double.parseDouble(dest_lat), Double.parseDouble(dest_lng));
//
//                    /*   layoutChange();
//                    LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;*/
//                } else if (home_address == null) {
//                    putKey(requireActivity(), "FragmentListAddress", "menu")
//                    callFrage(FragmentListAddress(), "List Address")
//                }
//            }
//            R.id.frmDest -> {
//                //openAutoCompleteLocation("destination")
//                SearchAlert("destination")
//                frmDest!!.isEnabled=false
//                //   openAuto("destination")
//                // Log.d(Tag, "destination")
//            }
//            R.id.txt_stop_one -> {
//                SearchAlert("stop1")
//                txt_stop_one!!.isEnabled=false
//                // openAutoCompleteLocation("stop1")
//                //  Log.d(Tag, "stop1")
//            }
//            R.id.txt_stop_two -> {
//                SearchAlert("stop2")
//                txt_stop_two!!.isEnabled=false
//                // openAutoCompleteLocation("stop2")
//                //Log.d(Tag, "stop2")
//            }
//            R.id.custom_picker_set -> {
//                booklater = true
//                val sdf = SimpleDateFormat("hh:mm")
//                val sdfs = SimpleDateFormat("hh:mm a")
//                val dt: Date
//                val calendar = Calendar.getInstance(TimeZone.getDefault())
//                val currentYear = calendar[Calendar.YEAR]
//                try {
//                    if (utils.checktimings(dates!![datePicker!!.value] + " " + currentYear + " " + time)) {
//                        dt = sdf.parse(time)
//                        println("Time Display:" + sdfs.format(dt))
//                        selected_time = "" + sdfs.format(dt)
//                        putKey(requireActivity(), "selectedtime", time)
//                        //                                scheduleTime.setText(choosedTime);
//                        service_buttons!!.visibility = View.VISIBLE
//                        ll_schedule_details!!.visibility = View.GONE
//                        llService!!.visibility = View.VISIBLE
//                    } else {
//                        Utilities.showCustomAlert(activity, Utilities.ALERT_WARNING, "Alert", "Please choose approriate time")
//                    }
//                } catch (e: ParseException) {
//                    e.printStackTrace()
//                }
//            }
//            R.id.appr_btn_close -> llRateCard!!.visibility = View.GONE
//            R.id.frmDesthome -> {
//                stop1address!!.setText("")
//                stop2address!!.setText("")
//                frmDest!!.setText("")
//                ic_add_stop_plus!!.visibility = View.GONE
//                ic_swap!!.visibility = View.GONE
//                ll_stop_one!!.visibility = View.GONE
//                ll_stop_two!!.visibility = View.GONE
//                putKey(requireActivity(), "stop1_latitude", "")
//                putKey(requireActivity(), "stop1_longitude", "")
//                putKey(requireActivity(), "stop1_address", "")
//                putKey(requireActivity(), "stop2_latitude", "")
//                putKey(requireActivity(), "stop2_longitude", "")
//                putKey(requireActivity(), "stop2_address", "")
//                frmSource!!.setText(current_address)
//                source_lat = current_latitude.toString()
//                source_lng = current_longitude.toString()
//                putKey(requireActivity(), "s_address", current_address)
//                putKey(requireActivity(), "s_latitude", current_latitude.toString())
//                putKey(requireActivity(), "s_longitude", current_longitude.toString())
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_EXPANDED
//            }
//            R.id.ll_Schedule_trip -> {
//                /*     params = llMapView!!.layoutParams
//                     params!!.height = resources.getDimensionPixelSize(R.dimen._330sdp)*/
//
//
//                val size = Point()
//                this.display!!.getSize(size)
//                val height: Int = size.y
//
//                params = llMapView!!.layoutParams
//                // String dimen =activity.getResources().getString(R.dimen._500sdp);
//                // params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//                params!!.height = (height/2).toInt()
//                llMapView!!.layoutParams = params
//                ll_schedule_details!!.visibility = View.VISIBLE
//                service_buttons!!.visibility = View.GONE
//                llService!!.visibility = View.GONE
//            }
//            R.id.btnRequestNext -> {
//                main!!.visibility=View.GONE
//                llMapView!!.visibility=View.VISIBLE
//                ll_service_detail!!.visibility = View.VISIBLE
//                viewPager2 = rootview!!.findViewById<View>(R.id.detail_view_pager) as ViewPager2
//                viewPager2!!.setPageTransformer(ZoomOutPageTransformer())
//                viewPagerAdapter = DetailViewPagerAdapter(servicelist!!, requireActivity(), viewPager2!!,vanDetail!!, ll_service_detail!!, object : BtnClickListener {
//                    override fun onBtnClick(position: Int) {
//                        Utilities.LAYOUT_VALUE = SHOW_CONFIRM_PICKUP_LAYOUT
//                        layoutChange()
//                        sourcepick!!.text = getKey(requireActivity(), "s_address")
//                    }
//                }, object : BtnCouponClickListener {
//                    override fun onBtnClick(position: Int) {
//                        showApplyCoupon()
//                    }
//                }, object : BtnAddPaymentClickListener {
//                    override fun onBtnClick(position: Int) {
//                        val fragment1: Fragment = FragmentPayment()
//                        callFrage(fragment1, "Payment")
//
//                    }
//                })
//                viewPager2!!.adapter = viewPagerAdapter
//
//                val itemid = getKey(requireActivity(), "service_type_onclick")!!.toInt() - 1
//                try {
//                    viewPager2!!.setCurrentItem(Integer.parseInt(getKey(context!!,"serviceonclick")),
//                            false)
//                }catch (e:NumberFormatException)
//                {
//                    e.printStackTrace()
//                }
//
//            }
//            R.id.img_back_service -> {
//              //  mMap!!.clear()
////                stop1_lat = ""
////                stop1_lng = ""
////                stop2_lat = ""
////                stop2_lng = ""
////                stop2LatLng = null
////                stop1LatLng = null
//                if (mMap != null) {
//                    MapAnimator.getInstance().stopAnim()
//                }
//              //  mMap!!.clear()
//                hidetriplayout()
//                frmSource!!.setText(getKey(requireActivity(), "s_address"))
//                source_lat = getKey(requireActivity(), "s_latitude")
//                source_lng = getKey(requireActivity(), "s_longitude")
//                imgMenu!!.visibility = View.VISIBLE
//                Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT_EXPANDED
//
//                layoutChange()
//            }
//            R.id.ll_swipe -> {
//                img_back_service!!.visibility = View.GONE
//                mapfocus_service!!.visibility = View.GONE
//                ll_swipe!!.visibility = View.GONE
//                bottom_payment!!.visibility = View.GONE
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet_rv))!!.state=BottomSheetBehavior.STATE_EXPANDED
//            }
//            R.id.mapfocus_service -> {
//                mapfocus()
//                mapfocus_service!!.visibility = View.VISIBLE
//            }
//            R.id.add_note_to_driver -> {
//                driverNotes
//                ll_add_to_driver!!.visibility = View.VISIBLE
//                tl_pickup_note_edit!!.visibility = View.GONE
//                // ll_add_note_for_driver.setVisibility(View.GONE);
//                tv_pickup_note!!.visibility = View.VISIBLE
//                tv_pickup_note!!.setText("")
//                chip_group!!.visibility = View.VISIBLE
//                ll_confirm_pickup!!.visibility = View.GONE
//                rtlConfirmStaticMarker!!.visibility = View.GONE
//                btnDone!!.visibility = View.GONE
//            }
//            R.id.ic_add_stop_plus ->                 //  showCustomAlert(getActivity(), ALERT_WARNING, getResources().getString(R.string.app_name), "Login To Access Details.");
//                if (ll_stop_one!!.visibility == View.VISIBLE) {
//                    if (stop1address!!.text!!.length > 0) {
//                        ll_stop_two!!.visibility = View.VISIBLE
//                        txt_stop_desc!!.visibility = View.VISIBLE
//                        txt_stop_title!!.visibility = View.VISIBLE
//                        btn_Next!!.visibility = View.VISIBLE
//                        ic_swap!!.visibility = View.VISIBLE
//                        image_delete_stop_one!!.visibility = View.GONE
//                        btn_done!!.visibility = View.GONE
//                    } else {
//                        Toast.makeText(activity, "Please fill in stop1 address", Toast.LENGTH_SHORT).show()
//                    }
//                } else {
//                    ll_stop_one!!.visibility = View.VISIBLE
//                    txt_stop_desc!!.visibility = View.VISIBLE
//                    txt_stop_title!!.visibility = View.VISIBLE
//                    btn_Next!!.visibility = View.VISIBLE
//                    image_delete_stop_one!!.visibility = View.VISIBLE
//                    ic_add_stop_plus!!.visibility = View.GONE
//                    btn_done!!.visibility = View.GONE
//                }
//            R.id.ic_swap -> {
//                val temp_stop = stop1address!!.text.toString()
//                val temp_lat = stop1_lat
//                val temp_lng = stop1_lng
//                stop1address!!.setText(getKey(requireActivity(), "stop2_address"))
//                putKey(requireActivity(), "stop1_address", stop2_address)
//                putKey(requireActivity(), "stop1_latitude", stop2_lat)
//                putKey(requireActivity(), "stop1_longitude", stop2_lng)
//                stop2address!!.setText(temp_stop)
//                putKey(requireActivity(), "stop2_address", temp_stop)
//                putKey(requireActivity(), "stop2_latitude", temp_lat)
//                putKey(requireActivity(), "stop2_longitude", temp_lng)
//            }
//            R.id.ll_pickup -> {
//                mMap!!.clear()
//                frmDest!!.setText(currentAddress)
//                bottom_sheet!!.visibility = View.GONE
//                rtlStaticMarker!!.visibility = View.VISIBLE
//                imgMenu!!.visibility=View.GONE
//                btnDone!!.visibility = View.VISIBLE
//            }
//            R.id.btnDone ->                 //pick_first = true;
//                if (currentAddress == frmDest!!.text.toString()) {
//                    Utilities.showCustomAlert(activity, Utilities.ALERT_ERROR, "Alert", "Source and destination cant be same")
//                } else {
//                    rtlStaticMarker!!.visibility = View.GONE
//                    bottom_sheet!!.visibility = View.VISIBLE
//                }
//            R.id.image_delete_stop_one -> {
//                //  showCustomAlert(getActivity(), ALERT_WARNING, getResources().getString(R.string.app_name), "Login To Access Details.");
//                ll_stop_one!!.visibility = View.GONE
//                stop1address!!.setText("")
//                stop1_lat=""
//                stop1_lng=""
//                stop1LatLng=null
//                putKey(requireActivity(), "stop1_latitude", "")
//                putKey(requireActivity(), "stop1_longitude", "")
//                putKey(requireActivity(), "stop1_address", "")
//                putKey(requireActivity(), "stop1address", "")
//                txt_stop_desc!!.visibility = View.VISIBLE
//                txt_stop_title!!.visibility = View.VISIBLE
//                btn_Next!!.visibility = View.VISIBLE
//                ic_swap!!.visibility = View.GONE
//                ic_add_stop_plus!!.visibility = View.GONE
//                btn_done!!.visibility = View.VISIBLE
//            }
//            R.id.image_delete_stop_two -> {
//                //  showCustomAlert(getActivity(), ALERT_WARNING, getResources().getString(R.string.app_name), "Login To Access Details.");
//                ll_stop_one!!.visibility = View.VISIBLE
//                ll_stop_two!!.visibility = View.GONE
//                stop2address!!.setText("")
//                stop2_lat=""
//                stop2_lng=""
//                stop2LatLng=null
//                putKey(requireActivity(), "stop2_latitude", "")
//                putKey(requireActivity(), "stop2_longitude", "")
//                putKey(requireActivity(), "stop2_address", "")
//                putKey(requireActivity(), "stop2address", "")
//                txt_stop_desc!!.visibility = View.VISIBLE
//                txt_stop_title!!.visibility = View.VISIBLE
//                btn_Next!!.visibility = View.VISIBLE
//                image_delete_stop_one!!.visibility = View.VISIBLE
//                ic_swap!!.visibility = View.GONE
//                ic_swap!!.visibility = View.GONE
//                ic_add_stop_plus!!.visibility = View.GONE
//                btn_done!!.visibility = View.GONE
//            }
//            R.id.SDDone ->
//
//
//                /*  LAYOUT_VALUE = SHOW_SERVICE_LAYOUT;
//               layoutChange();*/
//                if (frmSource!!.text.toString().isEmpty()) {
//                    Utilities.commonAlert(activity, "Please select source address to proceed")
//                } else if (frmDest!!.text.toString().isEmpty()) {
//                    Utilities.commonAlert(activity, "Please select destination address to proceed")
//                } else {
//                    Utilities.LAYOUT_VALUE = SHOW_SERVICE_LAYOUT
//                    layoutChange()
//                    setValuesForSourceAndDestination()
//                    // serviceList
//
//
//                }
//            R.id.btn_Next ->
//
//                /*     LAYOUT_VALUE = SHOW_SERVICE_LAYOUT;
//                layoutChange();*/if (frmSource!!.text.toString().isEmpty()) {
//                Utilities.commonAlert(activity, "Please select source address to proceed")
//            } else if (frmDest!!.text.toString().isEmpty()) {
//                Utilities.commonAlert(activity, "Please select destination address to proceed")
//            } else {
//                Utilities.LAYOUT_VALUE = SHOW_SERVICE_LAYOUT;
//                layoutChange();
//                setValuesForSourceAndDestination()
//                //  serviceList
//
//
//
//            }
//            R.id.btn_add_to_driver_close -> {
//                //  showCustomAlert(getActivity(), ALERT_WARNING, getResources().getString(R.string.app_name), "Login To Access Details.");
//                // getServiceList();
//                hidekeyboard()
//                ll_add_to_driver!!.visibility = View.GONE
//                Utilities.LAYOUT_VALUE = SHOW_CONFIRM_PICKUP_LAYOUT
//                layoutChange()
//            }
//            R.id.btn_schedule_close -> {
//                hidekeyboard()
//                ll_schedule_details!!.visibility = View.GONE
//                service_buttons!!.visibility = View.VISIBLE
//                llService!!.visibility = View.VISIBLE
//            }
//            R.id.img_confirm_pickup_back -> {
//                /*      params = llMapView!!.layoutParams
//                      params!!.height = resources.getDimensionPixelSize(R.dimen._230sdp)*/
//
//                val size = Point()
//                this.display!!.getSize(size)
//                val height: Int = size.y
//
//                params = llMapView!!.layoutParams
//                // String dimen =activity.getResources().getString(R.dimen._500sdp);
//                // params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//                params!!.height = (height/1.25).toInt()
//                llMapView!!.layoutParams = params
//                ll_service_detail!!.visibility = View.GONE
//                llService!!.visibility = View.VISIBLE
//                ll_confirm_pickup!!.visibility = View.GONE
//                rtlConfirmStaticMarker!!.visibility = View.GONE
//                btnDone!!.visibility = View.VISIBLE
//                rv_ServiceTypes!!.visibility = View.VISIBLE
//                service_buttons!!.visibility = View.VISIBLE
//                setValuesForSourceAndDestination()
//                sourcepick!!.text = current_address
//                //  ll_SourceDestLayout.setVisibility(View.GONE);
//                // txt_source_view.setText(SharedHelper.getKey(activity, "s_address"));
//                // txt_dest_view.setText(SharedHelper.getKey(activity, "d_address"));
//                imgMenu!!.visibility = View.GONE
//            }
//            R.id.confirm_and_request -> {
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
//                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
//                if (getKey(requireActivity(), "loggedIn").equals("true", ignoreCase = true)) {
//                    sendTripRequest()
//                } else {
//                    Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, "GUEST USER", "Kindly Login to your account for Booking service")
//                }
//            }
//            R.id.img_exit -> {
//                stop1address!!.setText("")
//                ll_stop_one!!.visibility = View.GONE
//                stop2address!!.setText("")
//                ll_stop_two!!.visibility = View.GONE
//                //,
//                ll_pickup!!.visibility = View.VISIBLE
//                putKey(requireActivity(), "stop1_latitude", "")
//                putKey(requireActivity(), "stop1_longitude", "")
//                putKey(requireActivity(), "stop1_address", "")
//                putKey(requireActivity(), "stop2_latitude", "")
//                putKey(requireActivity(), "stop2_longitude", "")
//                putKey(requireActivity(), "stop2_address", "")
//                putKey(requireActivity(), "service_category", "")
//                SharedHelper.putKey(requireContext(),"Task_Item_Dec","")
//                SharedHelper.putKey(requireContext(),"package_image","")
//                SharedHelper.putKey(requireContext(),"Package_deliver_id","")
//                SharedHelper.putKey(requireContext(),"Task_Item_Name","")
//                mapfocus()
//
//                main!!.visibility=View.VISIBLE
//                bottom_sheet!!.visibility=View.GONE
//                llMapView!!.visibility=View.GONE
//                mapfocus?.visibility=View.GONE
//                imgMenu!!.visibility=View.VISIBLE
//                //  putKey(requireActivity(), "fromexit", "fromexit")
//              //  BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
//                        // BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
//            }
//            R.id.btn_support -> {
//                val intentSupport = Intent(Intent.ACTION_DIAL)
//                intentSupport.data = Uri.parse("tel:" + getKey(requireActivity(), "contact_number"))
//                startActivity(intentSupport)
//            }
//            R.id.providerCall -> {
//                val intentCall = Intent(Intent.ACTION_DIAL)
//                intentCall.data = Uri.parse("tel:" + getKey(requireActivity(), "providerCall"))
//                startActivity(intentCall)
//            }
//            R.id.btn_cancelTrip -> showCancelAlert()
//            R.id.add_to_fav -> addTofav()
//            R.id.btn_rate -> updateRatingStatus()
//            R.id.btnCancelRide -> showCancelAlert()
//            R.id.notip -> {
//                notip!!.background = resources.getDrawable(R.drawable.left_rounded_corner_rect)
//                notip!!.setTextColor(resources.getColor(R.color.white))
//                tip4!!.setBackground(getResources().getDrawable(R.drawable.right_rounded_corner_rec_whitet));
//                tip4!!.setTextColor(getResources().getColor(R.color.black));
//                tip3!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip3!!.setTextColor(resources.getColor(R.color.black))
//                tip2!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip2!!.setTextColor(resources.getColor(R.color.black))
//                tip1!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip1!!.setTextColor(resources.getColor(R.color.black))
//                ll_tip!!.background = resources.getDrawable(R.drawable.border_stroke_black)
//                tipAmt = "0"
//            }
//            R.id.tip1 -> {
//
//                tip1!!.setBackgroundColor(resources.getColor(R.color.black))
//                tip1!!.setTextColor(resources.getColor(R.color.white))
//                tip4!!.background = resources.getDrawable(R.drawable.right_rounded_corner_rec_whitet)
//                tip4!!.setTextColor(resources.getColor(R.color.black))
//                tip3!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip3!!.setTextColor(resources.getColor(R.color.black))
//                tip2!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip2!!.setTextColor(resources.getColor(R.color.black))
//                notip!!.background = resources.getDrawable(R.drawable.left_rounded_corner_rect_white)
//                notip!!.setTextColor(resources.getColor(R.color.black))
//                ll_tip!!.background = resources.getDrawable(R.drawable.border_stroke_black)
//                tipAmt = str_tip1
//            }
//            R.id.tip2 -> {
//                tip2!!.setBackgroundColor(resources.getColor(R.color.black))
//                tip2!!.setTextColor(resources.getColor(R.color.white))
//                tip4!!.background = resources.getDrawable(R.drawable.right_rounded_corner_rec_whitet)
//                tip4!!.setTextColor(resources.getColor(R.color.black))
//                tip3!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip3!!.setTextColor(resources.getColor(R.color.black))
//                tip1!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip1!!.setTextColor(resources.getColor(R.color.black))
//                notip!!.background = resources.getDrawable(R.drawable.left_rounded_corner_rect_white)
//                notip!!.setTextColor(resources.getColor(R.color.black))
//                tipAmt = str_tip2
//                ll_tip!!.background = resources.getDrawable(R.drawable.border_stroke_black)
//            }
//            R.id.tip3 -> {
//                tip3!!.setBackgroundColor(resources.getColor(R.color.black))
//                tip3!!.setTextColor(resources.getColor(R.color.white))
//                tip4!!.background = resources.getDrawable(R.drawable.right_rounded_corner_rec_whitet)
//                tip4!!.setTextColor(resources.getColor(R.color.black))
//                tip2!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip2!!.setTextColor(resources.getColor(R.color.black))
//                tip1!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip1!!.setTextColor(resources.getColor(R.color.black))
//                notip!!.background = resources.getDrawable(R.drawable.left_rounded_corner_rect_white)
//                notip!!.setTextColor(resources.getColor(R.color.black))
//                tipAmt = str_tip3
//                ll_tip!!.background = resources.getDrawable(R.drawable.border_stroke_black)
//            }
//            R.id.tip4 -> {
//                //  ll_tip.setBackground(getResources().getDrawable(R.drawable.border_stroke_black));
//                tip4!!.background = resources.getDrawable(R.drawable.right_rounded_corner_rect)
//                tip4!!.setTextColor(resources.getColor(R.color.white))
//                tip3!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip3!!.setTextColor(resources.getColor(R.color.black))
//                tip2!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip2!!.setTextColor(resources.getColor(R.color.black))
//                tip1!!.setBackgroundColor(resources.getColor(R.color.white))
//                tip1!!.setTextColor(resources.getColor(R.color.black))
//                notip!!.background = resources.getDrawable(R.drawable.left_rounded_corner_rect_white)
//                notip!!.setTextColor(resources.getColor(R.color.black))
//                tipAmt = str_tip4
//                ll_tip!!.background = resources.getDrawable(R.drawable.border_stroke_black)
//            }
//            R.id.btn_close -> {
//                Utilities.LAYOUT_VALUE = SHOW_SERVICE_LAYOUT
//                layoutChange()
//            }
//            R.id.sharetrip -> {
//                val shareUrl = URLHelper.REDIRECT_SHARE_URL
//                navigateToShareScreen(shareUrl)
//            }
//            R.id.resend_timer1 -> {
//                utils.hideKeypad(getActivity(), v)
//
//                /*RESEND OTP API CALL  */if (loadingDialog != null) loadingDialog!!.showDialog()
//                val `object` = JSONObject()
//                try {
//                    `object`.put("mobile", getKey(requireActivity(), "login_phn_num"))
//                } catch (e: JSONException) {
//                    e.printStackTrace()
//                }
//
//                // utils.PrintAPI_URL(URLHelper.LOGIN_WITH_OTP, "Value = " + object.toString());
//                val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.RESEND_OTP, `object`, Response.Listener { response ->
//                    if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                    Utilities.printAPI_Response(response.toString())
//                    if (response != null) {
//                        try {
//                            if (response.getString("message").equals("1", ignoreCase = true)) {
//                                resendOTP!!.visibility = View.VISIBLE
//                                resent_tv!!.visibility = View.GONE
//                                timer()
//                            } else {
//                                if (response.getString("message").equals("0", ignoreCase = true)) {
//                                    Utilities.dispalyDialog(getActivity(), resources.getString(R.string.app_name), response.getString("success"))
//                                }
//                            }
//                        } catch (e: JSONException) {
//                            e.printStackTrace()
//                        }
//                    }
//                }, Response.ErrorListener { error ->
//                    if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                    try {
//                        if (error is TimeoutError) {
//                            //   Toast.makeText(getActivity(), getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                        } else if (error is NoConnectionError) {
//                            Toast.makeText(getActivity(), getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                        } else if (error is AuthFailureError) {
//                            Toast.makeText(getActivity(), getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                        } else if (error is ServerError) {
//                            //   Toast.makeText(getActivity(), getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                        } else if (error is NetworkError) {
//                            Toast.makeText(getActivity(), getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                        } else if (error is ParseError) {
//                            Toast.makeText(getActivity(), getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                        } else {
//                            try {
//                                val err_response = JSONObject(error.toString())
//                                Utilities.dispalyDialog(getActivity(), resources.getString(R.string.app_name), err_response.optString("message"))
//                            } catch (e: JSONException) {
//                                e.printStackTrace()
//                            }
//                        }
//                    } catch (e: Exception) {
//                        e.printStackTrace()
//                        Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                    }
//                }) {
//                    @Throws(AuthFailureError::class)
//                    override fun getHeaders(): Map<String, String> {
//                        val headers = HashMap<String, String>()
//                        headers["X-localization"] = "en"
//                        headers["Content-Type"] = "application/json"
//                        headers["X-Requested-With"] = "XMLHttpRequest"
//                        return headers
//                    }
//                }
//                NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//            }
//        }
//    }
//      private fun pickContact(s:String) {
//        val contactPickerIntent = Intent(Intent.ACTION_PICK,
//                ContactsContract.CommonDataKinds.Phone.CONTENT_URI)
//        startActivityForResult(contactPickerIntent, RESULT_PICK_CONTACT)
//    }
//    private fun contactPicked(data: Intent?) {
//        var cursor: Cursor? = null
//        try {
//            var phoneNo: String? = null
//            var name: String? = null
//            // getData() method will have the Content Uri of the selected contact
//            val uri = data!!.data
//            //Query the content uri
//            cursor = context!!.contentResolver.query(uri!!, null, null, null, null)
//            cursor!!.moveToFirst()
//            // column index of the phone number
//            val phoneIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)
//            // column index of the contact name
//            val nameIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
//            phoneNo = cursor.getString(phoneIndex)
//            name = cursor.getString(nameIndex)
//            if (phoneNoname=="home")
//            {
//                SharedHelper.putKey(requireContext(),"home_contact_name",name)
//                SharedHelper.putKey(requireContext(),"home_contact_phoneNo",phoneNo)
//                nt_home_phone!!.text=phoneNo+" ("+name+")"
//                Toast.makeText(requireContext(),"Contact added Successfully",Toast.LENGTH_SHORT).show()
//            }else
//            {
//                SharedHelper.putKey(requireContext(),"work_contact_name",name)
//                SharedHelper.putKey(requireContext(),"work_contact_phoneNo",phoneNo)
//                nt_work_phone!!.text=phoneNo+" ("+name+")"
//                Toast.makeText(requireContext(),"Contact added Successfully",Toast.LENGTH_SHORT).show()
//            }
//
//
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
//    }
//    private fun selectImage(REQUEST_CODE: Int) {
//        val options = arrayOf<CharSequence>("Choose from Gallery","Camera", "Cancel")
//        val builder = AlertDialog.Builder(activity)
//        builder.setTitle("Add Photo!")
//        builder.setItems(options) { dialog, item -> /*
//                if (options[item].equals("Take Photo")) {
//
//                    if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                        ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_CODE);
//                    } else {
//                        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                        if (intent.resolveActivity(getActivity().getPackageManager()) != null) {
//                            startActivityForResult(intent, REQUEST_CODE);
//                        }
//                    }
//
//
//                }*/
//            if (options[item] == "Choose from Gallery") {
//                val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
//                startActivityForResult(intent, REQUEST_CODE)
//            }  else if (options[item] == "Camera") {
//                if (ContextCompat.checkSelfPermission(context!!,Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
//                    val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
//                    startActivityForResult(intent,101)
//                }
//                else{
//               //     Toast.makeText(context!!,"no",Toast.LENGTH_SHORT).show()
//                    requestPermission()
//                }
//                }
//
//
//            else if (options[item] == "Cancel") {
//                dialog.dismiss()
//            }
//        }
//        builder.show()
//    }
//    private fun requestPermission() {
//        ActivityCompat.requestPermissions(activity!!, arrayOf(Manifest.permission.CAMERA),
//                2)
//    }
//
//    fun getvalues()
//    {
//
//
//        if (loadingDialog != null) loadingDialog!!.showDialog()
//
//        val `object` = JSONObject()
//        try {
//            `object`.put("", "")
//        } catch (e: JSONException) {
//            e.printStackTrace()
//        }
//        Utilities.PrintAPI_URL(URLHelper.TASKLIST+ "s_latitude=" + getKey(requireActivity(), "s_latitude") + "&s_longitude=" + getKey(requireActivity(), "s_longitude") + "&d_latitude=" + getKey(requireActivity(), "d_latitude") + "&d_longitude=" + getKey(requireActivity(), "d_longitude") +"&distance=" +getKey(requireActivity(), "distancevalue")+"&minutes="+getKey(requireActivity(), "timevalue")+ "home_type="+getKey(requireContext(),"home_id"), `object`.toString())
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URLHelper.TASKLIST+ "s_latitude=" + getKey(requireActivity(), "s_latitude") + "&s_longitude=" + getKey(requireActivity(), "s_longitude") + "&d_latitude=" + getKey(requireActivity(), "d_latitude") + "&d_longitude=" + getKey(requireActivity(), "d_longitude") +"&distance=" +getKey(requireActivity(), "distancevalue")+"&minutes="+getKey(requireActivity(), "timevalue")+ "&home_type="+getKey(requireContext(),"home_id"),`object`, Response.Listener { response ->
//            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//            Utilities.printAPI_Response(response.toString())
//            if (response != null) {
//                try {
//                     // ArrayList of class ItemsViewModel
//                    tasklist= ArrayList()
//                    var serviceItem_task: Datum
//                    // This loop will create 20 Views containing
//                    // the image with the count of view
//
//                   val jsonArray = response.getJSONArray("data")
//                    SharedHelper.putKey(requireContext(),"estimated_fare_package", response.getJSONArray("estimated_fare").getJSONObject(0).optString("estimated_fare"))
//                    SharedHelper.putKey(requireContext(),"service_type", response.getJSONArray("estimated_fare").getJSONObject(0).optString("service_id"))
//                    SharedHelper.putKey(requireContext(),"distance_package", response.getJSONArray("estimated_fare").getJSONObject(0).optString("distance"))
//                    SharedHelper.putKey(requireContext(),"Delivery charges", response.getJSONArray("estimated_fare").getJSONObject(0).optString("delivery_charge"))
//                    val jsonArray_service = response.getJSONArray("estimated_fare")
//                    for (i in 0 until response.optJSONArray("data").length()) {
//                        serviceItem_task = Datum()
//                        serviceItem_task.Name=jsonArray.optJSONObject(i).optString("name")
//                        serviceItem_task.Image=jsonArray.optJSONObject(i).optString("image")
//                        serviceItem_task.ISD=jsonArray.optJSONObject(i).optString("id")
//                        tasklist!!.add(serviceItem_task)
//                    }
//
//                  //  Toast.makeText(requireContext(), getKey(requireContext(),"estimated_fare_package"),Toast.LENGTH_SHORT).show()
//
////                            for (i in 1..20) {
////                                data.add(ItemsViewModel(R.drawable.ic_baseline_folder_24, "Item " + i))
////                            }
//                    //   Toast.makeText(context!!,data[1].toString()+"",Toast.LENGTH_SHORT).show()
//                    // This will pass the ArrayList to our Adapter
//
//                    val adapter = CustomAdapter(requireActivity(),tasklist!!,object : ItemClickListenerr {
//                        override fun onItemClick(position: Int) {
//                            SharedHelper.putKey(context!!,"Task_Item_Name", tasklist!![position].Name)
//                            SharedHelper.putKey(context!!,"Task_Item_Image", tasklist!![position].Image)
//                            SharedHelper.putKey(context!!,"Package_deliver_id", tasklist!![position].ISD)
//                            cd_recyclerview_task!!.visibility=View.GONE
//                            ll_task_details!!.visibility=View.VISIBLE
//                            bd_item_name!!.text=SharedHelper.getKey(context!!,"Task_Item_Name")
//                            img_item_image?.let { Glide.with(context!!).load(SharedHelper.getKey(context!!,"Task_Item_Image")).apply(RequestOptions().dontAnimate().error(R.drawable.fooditems)).into(it) }
//
//                        }
//                    },object : ItemClickListenerrt {
//                        override fun onItemClick(position: Int) {
//                            SharedHelper.putKey(context!!,"Task_Item_Name", tasklist!![position].Name)
//                            SharedHelper.putKey(context!!,"Task_Item_Image", tasklist!![position].Image)
//                            SharedHelper.putKey(context!!,"Package_deliver_id", tasklist!![position].ISD)
//                            cd_recyclerview_task!!.visibility=View.GONE
//                            ll_task_details!!.visibility=View.VISIBLE
//                            bd_item_name!!.text=SharedHelper.getKey(context!!,"Task_Item_Name")
//                            img_item_image?.let { Glide.with(context!!).load(SharedHelper.getKey(context!!,"Task_Item_Image")).apply(RequestOptions().dontAnimate().error(R.drawable.fooditems)).into(it) }
//
//                        }
//                    })
//
//                    // Setting the Adapter with the recyclerview
//                    recylerview_list?.adapter = adapter
//                } catch (e: JSONException) {
//                    e.printStackTrace()
//                }
//
//            }
//        }, Response.ErrorListener { error ->
//            if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//            try {
//                if (error is TimeoutError) {
//                    //   Toast.makeText(getActivity(), getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                } else if (error is NoConnectionError) {
//                    Toast.makeText(getActivity(), getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                } else if (error is AuthFailureError) {
//                    Toast.makeText(getActivity(), getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                } else if (error is ServerError) {
//                    //   Toast.makeText(getActivity(), getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                } else if (error is NetworkError) {
//                    Toast.makeText(getActivity(), getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                } else if (error is ParseError) {
//                    Toast.makeText(getActivity(), getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                } else {
//                    try {
//                        val err_response = JSONObject(error.toString())
//                        Utilities.dispalyDialog(getActivity(), resources.getString(R.string.app_name), err_response.optString("message"))
//                    } catch (e: JSONException) {
//                        e.printStackTrace()
//                    }
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//                Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = "en"
//                headers["Content-Type"] = "application/json"
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//
//    }
//    fun timer() {
//        object : CountDownTimer(30000, 1000) {
//            override fun onTick(millisUntilFinished: Long) {
//                val sec = TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) -
//                        TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished))
//
//                // Log.e(TAG, "onTick: "+sec );
//                resendOTP!!.text = "00 :" + String.format(" %02d", sec)
//                if (sec == 1L) {
//                    Handler().postDelayed({ resendOTP!!.text = "00:00" }, 1000)
//                }
//            }
//
//            override fun onFinish() {
//                resendOTP!!.text = ""
//                resendOTP!!.visibility = View.GONE
//                resent_tv!!.visibility = View.VISIBLE
//            }
//        }.start()
//    }
//
//    fun navigateToShareScreen(shareUrl: String) {
//        try {
//
//// String current_lat1 = String.valueOf(current_lat);
//// String current_lng1 = String.valueOf(current_lng);
//            val sendIntent = Intent()
//            sendIntent.action = Intent.ACTION_SEND
//            val name = getKey(requireContext(), "user_name")
//            sendIntent.putExtra(Intent.EXTRA_TEXT, resources.getString(R.string.app_name) + " -" + "Mr/Mrs." + name + " would like to share a ride with you at " +
//                    shareUrl + current_latitude + "," + current_longitude)
//            sendIntent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.app_name))
//            sendIntent.type = "text/plain"
//            startActivity(sendIntent)
//        } catch (e: Exception) {
//            e.printStackTrace()
//            Toast.makeText(context, "Share applications not found!", Toast.LENGTH_SHORT).show()
//        }
//    }
//
//    private fun appInstalledOrNot(uri: String): Boolean {
//        val pm = requireActivity().packageManager
//        try {
//            pm.getPackageInfo(uri, PackageManager.GET_ACTIVITIES)
//            return true
//        } catch (e: PackageManager.NameNotFoundException) {
//        }
//        return false
//    }
//
//    private fun reCreateMap() {
//        if (mMap != null) {
//            if (!source_lat.equals("", ignoreCase = true) && !source_lng.equals("", ignoreCase = true)) {
//                sourceLatLng = LatLng(source_lat!!.toDouble(), source_lng!!.toDouble())
//            }
//            if (!dest_lat.equals("", ignoreCase = true) && !dest_lng.equals("", ignoreCase = true)) {
//                destLatLng = LatLng(dest_lat.toDouble(), dest_lng.toDouble())
//            }
//            Utilities.print("LatLng", "Source:$sourceLatLng Destination: $destLatLng")
//            //String url = getDirectionsUrl(sourceLatLng, destLatLng);
//            val url = getUrl(sourceLatLng!!.latitude, sourceLatLng!!.longitude, destLatLng!!.latitude, destLatLng!!.longitude, 0.0, 0.0, 0.0, 0.0)
//            val fetchUrl = FetchUrl()
//            fetchUrl.execute(url)
//        }
//    }
//
//    private fun openAutoCompleteLocation(loc: String) {
//        strPickType = loc
//        if (!Places.isInitialized()) {
//            // Places.initialize(requireActivity(), SharedHelper.getKey(requireContext(), "map_key")!!)
//        }
//        placeFields = Arrays.asList(Place.Field.ADDRESS, Place.Field.LAT_LNG)
//        val intent = Autocomplete.IntentBuilder(
//            AutocompleteActivityMode.FULLSCREEN, placeFields as MutableList<Place.Field>) //                .setTypeFilter(TypeFilter.ADDRESS)
//            //                .setCountry("in")
//            //                .setCountry("br")
//            .build(requireActivity())
//        if (loc.equals("source", ignoreCase = true)) {
//            startActivityForResult(intent, AUTOCOMPLETE_REQUEST_CODE)
//        } else if (loc.equals("sourcepick", ignoreCase = true)) {
//            startActivityForResult(intent, AUTOCOMPLETE_REQUEST_SOURCE_PICK_CODE)
//        } else if (loc.equals("stop1", ignoreCase = true)) {
//            startActivityForResult(intent, AUTOCOMPLETE_STOP1_REQUEST_CODE)
//        } else if (loc.equals("stop2", ignoreCase = true)) {
//            startActivityForResult(intent, AUTOCOMPLETE_STOP2_REQUEST_CODE)
//        } else {
//            startActivityForResult(intent, AUTOCOMPLETE_DEST_REQUEST_CODE)
//        }
//    }
//
//    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
//        super.onActivityResult(requestCode, resultCode, data)
//        frmSource!!.isEnabled=true
//        frmDest!!.isEnabled=true
//        txt_stop_one!!.isEnabled=true
//        txt_stop_two!!.isEnabled=true
//       // txt_stop_three!!.isEnabled=true
//        if (requestCode == AUTOCOMPLETE_REQUEST_CODE) {
//            if (resultCode == Activity.RESULT_OK) {
//
//
//                val place = Autocomplete.getPlaceFromIntent(data!!)
//                //                getAddressFromPlaceId(place.getId(), "source");
////                srcLocChanged = true;
//                frmSource!!.setText(place.address)
//                work_text!!.setText(place.address)
//                source_address = place.address.toString()
//                sourceLatLng = place.latLng
//                source_lat = place.latLng!!.latitude.toString() + ""
//                source_lng = place.latLng!!.longitude.toString() + ""
//                putKey(requireActivity(), "s_address", source_address)
//                putKey(requireActivity(), "s_latitude", source_lat)
//                putKey(requireActivity(), "s_longitude", source_lng)
//                //                Log.i("TAG", "Place: " + place.getName() + ", " + place.getId());
//            } else if (resultCode == AutocompleteActivity.RESULT_ERROR) {
//                // TODO: Handle the error.
//                val status = Autocomplete.getStatusFromIntent(data!!)
//                //                srcLocChanged = false;
//                Log.i("TAG", status.statusMessage!!)
//            } else if (resultCode == Activity.RESULT_CANCELED) {
//                // The user canceled the operation.
//            }
//        } else if (requestCode == AUTOCOMPLETE_REQUEST_SOURCE_PICK_CODE) {
//            if (resultCode == Activity.RESULT_OK) {
//                val place = Autocomplete.getPlaceFromIntent(data!!)
//                //                getAddressFromPlaceId(place.getId(), "source");
////                srcLocChanged = true;
//                frmSource!!.setText(place.address.toString())
//                work_text!!.setText(place.address.toString())
//                sourcepick!!.text = place.address.toString()
//                source_address = place.address.toString()
//                sourceLatLng = place.latLng
//                source_lat = place.latLng!!.latitude.toString() + ""
//                source_lng = place.latLng!!.longitude.toString() + ""
//                Log.i("centerLat", source_lat.toString())
//                Log.i("centerLong", source_lng.toString())
//                mMap!!.clear()
//                val newloc = LatLng(place.latLng!!.latitude, place.latLng!!.longitude)
//                val h = resources.getDimensionPixelSize(R.dimen._30sdp)
//                val w = resources.getDimensionPixelSize(R.dimen._30sdp)
//                val b = resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                val bb = b.bitmap
//                val s = Bitmap.createScaledBitmap(bb, w, h, false)
//                val currentMarkerOptionss = MarkerOptions()
//                currentMarkerOptionss.anchor(0.5f, 0.75f)
//                    .position(newloc).draggable(true) //.rotation(getBearing(sourceLatLng,destLatLng))
//                    .icon(BitmapDescriptorFactory.fromBitmap(s))
//                mMap!!.addMarker(currentMarkerOptionss)
//                // if (cameraPosition.target.latitude != null && cameraPosition.target.latitude != null) {
//                val loc = LatLng(place.latLng!!.latitude, place.latLng!!.longitude)
//                val cameraPosition1 = CameraPosition.Builder()
//                    .target(LatLng(place.latLng!!.latitude, place.latLng!!.longitude)) // Sets the center of the map to location user
//                    .zoom(17f) // Sets the zoom
//                    .bearing(90f) // Sets the orientation of the camera to east
//                    // .tilt(40)                   // Sets the tilt of the camera to 30 degrees
//                    .build() // Creates a CameraPosition from the builder
//                mMap!!.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition1))
//                putKey(requireActivity(), "s_address", source_address)
//                putKey(requireActivity(), "s_latitude", source_lat)
//                putKey(requireActivity(), "s_longitude", source_lng)
//                //                Log.i("TAG", "Place: " + place.getName() + ", " + place.getId());
//            } else if (resultCode == AutocompleteActivity.RESULT_ERROR) {
//                // TODO: Handle the error.
//                val status = Autocomplete.getStatusFromIntent(data!!)
//                //                srcLocChanged = false;
//                Log.i("TAG", status.statusMessage!!)
//            } else if (resultCode == Activity.RESULT_CANCELED) {
//                // The user canceled the operation.
//            }
//        } else if (requestCode == AUTOCOMPLETE_DEST_REQUEST_CODE) {
//            if (resultCode == Activity.RESULT_OK) {
//                hidekeyboard()
//                val place = Autocomplete.getPlaceFromIntent(data!!)
//                frmDest!!.setText(place.address)
//                home_text!!.setText(place.address)
//                dest_address = place.address.toString()
//                destLatLng = place.latLng
//                dest_lat = place.latLng!!.latitude.toString() + ""
//                dest_lng = place.latLng!!.longitude.toString() + ""
//                putKey(requireActivity(), "d_address", dest_address)
//                putKey(requireActivity(), "d_latitude", dest_lat)
//                putKey(requireActivity(), "d_longitude", dest_lng)
//
//                // below code to Layout Inflater
//                //  GetServiceList();
////                getAddressFromPlaceId(place.getId(), "destination");
////                Log.i("TAG", "Place: " + place.getName() + ", " + place.getId());
//            } else if (resultCode == AutocompleteActivity.RESULT_ERROR) {
//                hidekeyboard()
//                // TODO: Handle the error.
//                val status = Autocomplete.getStatusFromIntent(data!!)
//                Log.i("TAG", status.statusMessage!!)
//            } else if (resultCode == Activity.RESULT_CANCELED) {
//                hidekeyboard()
//                // The user canceled the operation.
//            }
//        } else if (requestCode == AUTOCOMPLETE_STOP1_REQUEST_CODE) {
//            if (resultCode == Activity.RESULT_OK) {
//                hidekeyboard()
//                val place = Autocomplete.getPlaceFromIntent(data!!)
//                stop1address!!.setText(place.address)
//                stop1_address = place.address.toString()
//                stop1LatLng = place.latLng
//                stop1_lat = place.latLng!!.latitude.toString() + ""
//                stop1_lng = place.latLng!!.longitude.toString() + ""
//                putKey(requireActivity(), "stop1_address", stop1_address)
//                putKey(requireActivity(), "stop1_latitude", stop1_lat)
//                putKey(requireActivity(), "stop1_longitude", stop1_lng)
//
//                // below code to Layout Inflater
//                //  GetServiceList();
////                getAddressFromPlaceId(place.getId(), "destination");
////                Log.i("TAG", "Place: " + place.getName() + ", " + place.getId());
//            } else if (resultCode == AutocompleteActivity.RESULT_ERROR) {
//                hidekeyboard()
//                // TODO: Handle the error.
//                val status = Autocomplete.getStatusFromIntent(data!!)
//                Log.i("TAG", status.statusMessage!!)
//            } else if (resultCode == Activity.RESULT_CANCELED) {
//                hidekeyboard()
//                // The user canceled the operation.
//            }
//        } else {
//            if (resultCode == Activity.RESULT_OK) {
//                if (requestCode == RESULT_PICK_CONTACT) {
//                    contactPicked(data)
//                }
//                else if (requestCode==100) {
//                    var bitmap: Bitmap?
//                    bitmap = if (data!!.data != null) {
//                        //getting the image Uri
//                        val imageUri = data!!.data
//                        //getting bitmap object from uri
//                        MediaStore.Images.Media.getBitmap(requireActivity().contentResolver, imageUri)
//                    } else {
//                        data!!.extras!!["data"] as Bitmap?
//                    }
//
//                    img_detail_photo!!.visibility=View.GONE
//                    img_profile_task_detail!!.visibility=View.VISIBLE
//
//                    if (img_task1!!.visibility==View.VISIBLE)
//                    {
//                          if (img_task2!!.visibility==View.VISIBLE)
//                    {
//                          if (img_task3!!.visibility==View.VISIBLE)
//                    {
//
//
//                    }else
//                    {
//                        img_task3!!.visibility=View.VISIBLE
//                        img_profile_task_plus!!.visibility=View.GONE
//                        img_profile_task2!!.setImageBitmap(bitmap);
//                    }
//
//                    }else
//                    {
//                        img_task2!!.visibility=View.VISIBLE
//                        img_profile_task1!!.setImageBitmap(bitmap);
//                    }
//
//                    }else
//                    {
//                        img_task1!!.visibility=View.VISIBLE
//                        img_profile_task_plus!!.visibility=View.VISIBLE
//                        img_profile_task!!.setImageBitmap(bitmap);
//                    }
//
//                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP_MR1) {
//                        bitmap = Bitmap.createScaledBitmap(bitmap!!, img_profile_task!!.width, img_profile_task!!.height, true)
//                    }
////                    try {
////                        var url = URL("""https://unicodel.unicotaxi.com/storage/user/profile/""")
////                        bitmap = BitmapFactory.decodeStream(url.openConnection().getInputStream())
//                        insuranceBitmap = bitmap
//                     //   Toast.makeText(context!!, "Image Selected Successfully", Toast.LENGTH_SHORT).show()
//
////                    }catch (e:IOException)
////                    {
////                        e.printStackTrace()
////                    }
//                }
//                else if (requestCode==101) {
//                    var bitmap: Bitmap?
//                    bitmap = if (data!!.data != null) {
//                        //getting the image Uri
//                        val imageUri = data!!.data
//                        //getting bitmap object from uri
//                        MediaStore.Images.Media.getBitmap(requireActivity().contentResolver, imageUri)
//                    } else {
//                        data!!.extras!!["data"] as Bitmap?
//                    }
//                    img_detail_photo!!.visibility=View.GONE
//                    img_profile_task_detail!!.visibility=View.VISIBLE
//
//                    if (img_task1!!.visibility==View.VISIBLE)
//                    {
//                        if (img_task2!!.visibility==View.VISIBLE)
//                        {
//                            if (img_task3!!.visibility==View.VISIBLE)
//                            {
//
//
//                            }else
//                            {
//                                img_task3!!.visibility=View.VISIBLE
//                                img_profile_task_plus!!.visibility=View.GONE
//                                img_profile_task2!!.setImageBitmap(bitmap);
//                            }
//
//                        }else
//                        {
//                            img_task2!!.visibility=View.VISIBLE
//                            img_profile_task1!!.setImageBitmap(bitmap);
//                        }
//
//                    }else
//                    {
//                        img_task1!!.visibility=View.VISIBLE
//                        img_profile_task_plus!!.visibility=View.VISIBLE
//                        img_profile_task!!.setImageBitmap(bitmap);
//                    }
//                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP_MR1) {
//                        bitmap = Bitmap.createScaledBitmap(bitmap!!, img_profile_task!!.width, img_profile_task!!.height, true)
//                    }
////                    try {
////                        var url = URL("""https://unicodel.unicotaxi.com/storage/user/profile/""")
////                        bitmap = BitmapFactory.decodeStream(url.openConnection().getInputStream())
//                    insuranceBitmap = bitmap
//                //    Toast.makeText(context!!, "Image Selected Successfully", Toast.LENGTH_SHORT).show()
////                    }catch (e:IOException)
////                    {
////                        e.printStackTrace()
////                    }
//                }
//                else
//                {
//
//                    hidekeyboard()
//                val place = Autocomplete.getPlaceFromIntent(data!!)
//                utils.hideKeypad(activity, stop2address)
//                stop2address!!.setText(place.address)
//                stop2_address = place.address.toString()
//                stop2LatLng = place.latLng
//                stop2_lat = place.latLng!!.latitude.toString() + ""
//                stop2_lng = place.latLng!!.longitude.toString() + ""
//                putKey(requireActivity(), "stop2_address", stop2_address)
//                putKey(requireActivity(), "stop2_latitude", stop2_lat)
//                putKey(requireActivity(), "stop2_longitude", stop2_lng)
//            }
//
//                // below code to Layout Inflater
//                //  GetServiceList();
////                getAddressFromPlaceId(place.getId(), "destination");
////                Log.i("TAG", "Place: " + place.getName() + ", " + place.getId());
//            } else if (resultCode == AutocompleteActivity.RESULT_ERROR) {
//                hidekeyboard()
//                // TODO: Handle the error.
//                val status = Autocomplete.getStatusFromIntent(data!!)
//                Log.i("TAG", status.statusMessage!!)
//            } else if (resultCode == Activity.RESULT_CANCELED) {
//                hidekeyboard()
//                // The user canceled the operation.
//            }
//        }
//    }
//
//    override fun onAttach(activity: Activity) {
//        super.onAttach(activity)
//        this.activity = activity
//    }
//    /*  override fun onAttach(context: Context) {
//          super.onAttach(context)
//          this.context = context
//      }
//  */
//    override fun onConnected(bundle: Bundle?) {}
//    override fun onConnectionSuspended(i: Int) {}
//    override fun onConnectionFailed(connectionResult: ConnectionResult) {}
//    override fun onMarkerDragStart(marker: Marker) {}
//    override fun onMarkerDrag(marker: Marker) {}
//    override fun onMarkerDragEnd(marker: Marker) {
//
//        /*String title = "";
//        if (marker != null && marker.getTitle() != null) {
//            title = marker.getTitle();
//            if (sourceMarker != null && title.equalsIgnoreCase("Source")) {
//                LatLng markerLocation = sourceMarker.getPosition();
//                Geocoder geocoder;
//                List<Address> addresses = null;
//                geocoder = new Geocoder(getActivity(), Locale.getDefault());
//
//                source_lat = markerLocation.latitude + "";
//                source_lng = markerLocation.longitude + "";
//
//                try {
//                    addresses = geocoder.getFromLocation(markerLocation.latitude, markerLocation.longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
//                    if (addresses.size() > 0) {
//                        String address = addresses.get(0).getAddressLine(0); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//                        String city = addresses.get(0).getLocality();
//                        String state = addresses.get(0).getAdminArea();
//                        ; // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//                        SharedHelper.putKey(getActivity(), "source", "" + address + "," + city + "," + state);
//                        source_address = "" + address + "," + city + "," + state;
//                    }
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//
//            } else if (destinationMarker != null && title.equalsIgnoreCase("Destination")) {
//                LatLng markerLocation = destinationMarker.getPosition();
//                Geocoder geocoder;
//                List<Address> addresses;
//                geocoder = new Geocoder(getActivity(), Locale.getDefault());
//
//                dest_lat = "" + markerLocation.latitude;
//                dest_lng = "" + markerLocation.longitude;
//
//                try {
//                    addresses = geocoder.getFromLocation(markerLocation.latitude, markerLocation.longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
//                    if (addresses.size() > 0) {
//                        String address = addresses.get(0).getAddressLine(0); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//                        String city = addresses.get(0).getLocality();
//                        String state = addresses.get(0).getAdminArea();
//                        ; // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//                        SharedHelper.putKey(getActivity(), "destination", "" + address + "," + city + "," + state);
//                        dest_address = "" + address + "," + city + "," + state;
//                    }
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//
//            }*/
////        mMap.clear();
////
////        setValuesForSourceAndDestination();
//        //}
//    }
//
//    override fun onDriverAdded(driver: DriverModel) {
//        if (CurrentStatus == "PICKEDUP" || CurrentStatus == "STARTED") {
//            // MarkerCollection.INSTANCE.removeMarker(driver.getDriverId());
//            databaseReference!!.removeEventListener(valueEventListener!!)
//        }
//        removeMarker(driver.driverId)
//        if (driver.lat != null && mMap != null) {
//            val markerOptions = googleMapHelper.getDriverMarkerOptions(LatLng(driver.lat.toDouble(), driver.lng.toDouble()), driver.true_heading.toFloat())
//            val marker = mMap!!.addMarker(markerOptions)
//            marker.tag = driver.driverId
//            insertMarker(marker)
//            if (CurrentStatus == "STARTED") {
//                putKey(requireActivity(), "DriverId", driver.driverId)
//                putKey(requireActivity(), "Driverlat", driver.lat)
//                putKey(requireActivity(), "Driverlng", driver.lng)
//                // databaseReference.removeEventListener(valueEventListener);
//                if (getKey(requireActivity(), "pro_id") != null && getKey(requireActivity(), "pro_id") == driver.driverId) {
//                    markerAnimationHelper.animateMarkerToGB(marker, LatLng(driver.lat.toDouble(), driver.lng.toDouble()), (Spherical() as LatLngInterpolator), driver.true_heading.toFloat())
//                    //  timelayout.setVisibility(View.VISIBLE);
//                    if (mMap != null) {
//                        if (countstarted <=2) {
//                            countstarted++
//                            showPathFromCurrentToPickup(driver.lat.toDouble(), driver.lng.toDouble())
//                        }else{
//                            val location1 = Location("")
//                            location1.latitude = driver.lat.toDouble()
//                            location1.longitude = driver.lng.toDouble()
//                            if(location1.latitude!=0.0) {
//                                try{
//                                redrawLine(
//                                    marker,
//                                    LatLng(driver.lat.toDouble(), driver.lng.toDouble()),
//                                    driver.true_heading.toFloat()
//                                )}catch (e:KotlinNullPointerException)
//                                {
//                                    e.printStackTrace()
//                                }
//                            }
//                        }
//
//                        //   if(countstarted<=20) {
//                        //   Log.e("STARTEDCOUNTADDED", String.valueOf(countstarted));
//                        //  countstarted++;
//                        //     showPathFromCurrentToPickup(Double.parseDouble(SharedHelper.getKey(activity, "Driverlat")), Double.parseDouble(SharedHelper.getKey(activity, "Driverlng")));
//                        //   showPathFromCurrentToPickup(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng()));
//
//                        //    }
//                    }
//                } else {
//                    removeMarker(driver.driverId)
//                }
//            } else if (CurrentStatus == "DROPPED") {
//                // timelayout.setVisibility(View.GONE);
//                if (mMap != null) {
//                    MapAnimator.getInstance().stopAnim()
//                }
//            } else if (CurrentStatus == "PICKEDUP") {
//                putKey(requireActivity(), "DriverId", driver.driverId)
//                putKey(requireActivity(), "Driverlat", driver.lat)
//                putKey(requireActivity(), "Driverlng", driver.lng)
//
//                // databaseReference.removeEventListener(valueEventListener);
//                if (getKey(requireActivity(), "pro_id") != null && getKey(requireActivity(), "pro_id") == driver.driverId) {
//
//                    //  timelayout.setVisibility(View.GONE);
//                    markerAnimationHelper.animateMarkerToGB(marker,
//                        LatLng(driver.lat.toDouble(), driver.lng.toDouble()),
//                        (Spherical() as LatLngInterpolator), driver.true_heading.toFloat())
//                    source_lat = driver.lat
//                    source_lng = driver.lng
//                    sourceLatLng = LatLng(source_lat!!.toDouble(), source_lng!!.toDouble())
//                    if (countpicked <= 2) {
//                        countpicked++
//                        showPathFromPickupToDrop(driver.lat.toDouble(), driver.lng.toDouble())
//                    }else{
//                        val location1 = Location("")
//                        location1.latitude = driver.lat.toDouble()
//                        location1.longitude = driver.lng.toDouble()
//                        if(location1.latitude!=0.0) {
//                            redrawLine(
//                                marker,
//                                LatLng(driver.lat.toDouble(), driver.lng.toDouble()),
//                                driver.true_heading.toFloat()
//                            )
//                        }
//                    }
//
//                    //  if(countpicked<=20) {
//                    // Log.e("PICKEDCOUNT", String.valueOf(countpicked));
//                    //   countpicked++;
//                    //  showPathFromPickupToDrop(Double.parseDouble(driver.getLat()),Double.parseDouble(driver.getLng()));
//
//                    // }
//
//
////                    sourceMarker.remove();
//                } else {
//                    removeMarker(driver.driverId)
//                }
//            } else if (CurrentStatus == "COMPLETED") {
//                // timelayout.setVisibility(View.GONE);
//                if (mMap != null) {
//                    MapAnimator.getInstance().stopAnim()
//                }
//            } else if (CurrentStatus == "ARRIVED") {
//                // timelayout.setVisibility(View.GONE);
//                if (mMap != null) {
//                    MapAnimator.getInstance().stopAnim()
//                }
//                mMap!!.clear();
//            } else if (CurrentStatus == "") {
//                insertMarker(marker)
//            }
//        }
//    }
//
//    override fun onDriverRemoved(driver: DriverModel) {
//        removeMarker(driver.driverId)
//    }
//
//    override fun onDriverUpdated(driver: DriverModel) {
//        removeMarker(driver.driverId)
//        //   Toast.makeText(context, "updated", Toast.LENGTH_LONG).show();
//        if (CurrentStatus == "PICKEDUP" || CurrentStatus == "STARTED") {
//            databaseReference!!.removeEventListener(valueEventListener!!)
//            // MarkerCollection.INSTANCE.removeMarker(driver.getDriverId());
//        }
//        val marker = getMarker(driver.driverId)
//        if (marker != null) {
//            if (CurrentStatus == "PICKEDUP") {
//                if (getKey(requireActivity(), "pro_id") != null && getKey(requireActivity(), "pro_id") == driver.driverId) {
//                    // timelayout.setVisibility(View.GONE);
//                    markerAnimationHelper.animateMarkerToGB(marker,
//                        LatLng(driver.lat.toDouble(), driver.lng.toDouble()),
//                        (Spherical() as LatLngInterpolator), driver.true_heading.toFloat())
//                    source_lat = driver.lat
//                    source_lng = driver.lng
//                    sourceLatLng = LatLng(source_lat!!.toDouble(), source_lng!!.toDouble())
//
////                    sourceMarker.remove();
//                    Log.e("PICKEDCOUNTUPDATE", countpickedupdate.toString())
//                    // countpickedupdate++
//                    //  showPathFromPickupToDrop();
//                } else {
//                    removeMarker(driver.driverId)
//                }
//            } else if (CurrentStatus == "STARTED") {
//                if (getKey(requireActivity(), "pro_id") != null && getKey(requireActivity(), "pro_id") == driver.driverId) {
//                    // databaseReference.removeEventListener(valueEventListener);
//                    //  timelayout.setVisibility(View.VISIBLE);
//                    markerAnimationHelper.animateMarkerToGB(marker, LatLng(driver.lat.toDouble(), driver.lng.toDouble()), (Spherical() as LatLngInterpolator), driver.true_heading.toFloat())
//                    if (mMap != null) {
//                        Log.e("STARTEDCOUNTUPDATE", countstartedupdate.toString())
//                        countstartedupdate++
//                        //  showPathFromCurrentToPickup(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng()));
//
//
//                        /*     currentLatLng = new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng()));
//                        sourceLatLng = currentLatLng;
//                        destLatLng = new LatLng(Double.parseDouble(source_lat), Double.parseDouble(source_lng));
//                        Location location1=new Location("");
//                        location1.setLatitude(Double.parseDouble(driver.getLat()));
//                        location1.setLongitude( Double.parseDouble(driver.getLng()));
//                        Location location2=new Location("");
//                        location2.setLatitude(Double.parseDouble(source_lat));
//                        location2.setLongitude(Double.parseDouble(source_lng));
//                        double distance=location1.distanceTo(location2)/1000;
//                        double estimate=distance/0.5;
//                        int total=(int)estimate;
//                        if (total < 60) {
//                            Log.e("time",String.valueOf(total));
//                           // time.setText(total + " Mins ");
//                        } else {
//                            String min = Integer.toString(total % 60);
//                          //  time.setText((total / 60) + " Hr" + min + " Mins");
//                        }
//                        if (sourceLatLng != null && destLatLng != null) {
//                            String url = getUrlFromCurrentToPickup(sourceLatLng.latitude, sourceLatLng.longitude, destLatLng.latitude, destLatLng.longitude);
//                            FetchUrl fetchUrl = new FetchUrl();
//                            fetchUrl.execute(url);
//                        }*/
//                    }
//                } else {
//                    removeMarker(driver.driverId)
//                }
//            } else if (CurrentStatus == "DROPPED") {
//                //  timelayout.setVisibility(View.GONE);
//                if (mMap != null) {
//                    MapAnimator.getInstance().stopAnim()
//                }
//                /*  if (mMap != null) {
//                        mMap.clear();
//                    }
//                    mapClear();*/
//            } else if (CurrentStatus == "COMPLETED") {
//                //timelayout.setVisibility(View.GONE);
//                if (mMap != null) {
//                    MapAnimator.getInstance().stopAnim()
//                }
//                //  mapClear();
//                /*  if (mMap != null) {
//                        mMap.clear();
//                    }
//                    mapClear();*/
//            } else if (CurrentStatus == "ARRIVED") {
//                // timelayout.setVisibility(View.GONE);
//                if (mMap != null) {
//                    MapAnimator.getInstance().stopAnim()
//                }
//                //  mMap.clear();
//                /* if (mMap != null) {
//                        mMap.clear();
//                    }
//                    mapClear();*/
//            } else if (CurrentStatus == "") {
//                /* if(current_provider_id!=null && current_provider_id.equals(driver.getDriverId())){
//                        MarkerCollection.INSTANCE.removeMarker(driver.getDriverId());
//                    }*/
//                insertMarker(marker)
//            }
//            //  Toast.makeText(context, "updatedout", Toast.LENGTH_LONG).show();
//        } else {
//            onDriverAdded(driver)
//        }
//    }
//
//    /*    public void onDriverAdded(DriverModel driver) {
//
//        //  if (!SharedHelper.getKey(context, "Slat").equalsIgnoreCase("") && !SharedHelper.getKey(context, "Slng").equalsIgnoreCase("")) {
//        // radius check
//        //   if (SphericalUtil.computeDistanceBetween(new LatLng(Double.parseDouble(SharedHelper.getKey(context, "Slat")), Double.parseDouble(SharedHelper.getKey(context, "Slng"))), new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng()))) < Double.parseDouble(SharedHelper.getKey(activity, "provider_search_radius")) * 1000) {
//
//        if(driver.getLat()!=null && mMap!=null) {
//            MarkerOptions markerOptions = this.googleMapHelper.getDriverMarkerOptions(new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng())), Float.parseFloat(driver.getTrue_heading()));
//            // Toast.makeText(context, markerOptions.isVisible(), Toast.LENGTH_LONG).show();
//
//            //  mMap.clear();
//
//            Marker marker = mMap.addMarker(markerOptions);
//            marker.setTag(driver.getDriverId());
//
//            // Toast.makeText(context, "added", Toast.LENGTH_LONG).show();
//            // if(SharedHelper.getKey(context,"driverID").equals(driver.getDriverId())) {
//            MarkerCollection.INSTANCE.insertMarker(marker);
//            // }
//
//            //  Toast.makeText(context, (MarkerCollection.INSTANCE.allMarkers()), Toast.LENGTH_LONG).show();
//            //  }
//            //   }
//        }
//    }
//
//    public void onDriverRemoved(DriverModel driver) {
//        MarkerCollection.INSTANCE.removeMarker(driver.getDriverId());
//    }
//
//    public void onDriverUpdated(DriverModel driver) {
//        //   Toast.makeText(context, "updated", Toast.LENGTH_LONG).show();
//        if (CurrentStatus.equals("PICKEDUP") || CurrentStatus.equals("STARTED")) {
//            MarkerCollection.INSTANCE.removeMarker(driver.getDriverId());
//        }
//        Marker marker = MarkerCollection.INSTANCE.getMarker(driver.getDriverId());
//
//        if(current_provider_id!=null && current_provider_id.equals(driver.getDriverId())) {
//            if (marker != null) {
//
//                if (CurrentStatus.equals("PICKEDUP")) {
//
//                    markerAnimationHelper.animateMarkerToGB(marker, new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng())), (LatLngInterpolator) (new LatLngInterpolator.Spherical()), Float.parseFloat(driver.getTrue_heading()));
//                    source_lat = driver.getLat();
//                    source_lng = driver.getLng();
//                    sourceLatLng = new LatLng(Double.parseDouble(source_lat), Double.parseDouble(source_lng));
//                    //  mMap.clear();
//                    // MarkerCollection.INSTANCE.removeMarker(driver.getDriverId());
//
//                   */
//    /* CameraPosition cameraPosition = new CameraPosition.Builder().target(new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng()))).zoom(16).build();
//                    mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));*/
//    /*
//
//                } else if (CurrentStatus.equals("STARTED"))
//                {
//                    //Toast.makeText(context, "updatedstarted", Toast.LENGTH_LONG).show();
//                    markerAnimationHelper.animateMarkerToGB(marker, new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng())), (LatLngInterpolator) (new LatLngInterpolator.Spherical()), Float.parseFloat(driver.getTrue_heading()));
//              */
//    /*  source_lat = driver.getLat();
//                source_lng = driver.getLng();
//                sourceLatLng = new LatLng(Double.parseDouble(source_lat), Double.parseDouble(source_lng));*/
//    /*
//                    if (mMap != null) {
//
//                        currentLatLng = new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng()));
//                        sourceLatLng = currentLatLng;
//                        destLatLng = new LatLng(Double.parseDouble(source_lat), Double.parseDouble(source_lng));
//                        // mMap.clear();
//                        //setDestinationLocationOnMap();
//                   */
//    /* CameraPosition cameraPosition = new CameraPosition.Builder().target(destLatLng).zoom(16).build();
//                    MarkerOptions options = new MarkerOptions();
//                    options.anchor(0.5f, 0.5f).position(destLatLng).isDraggable();
//                    mMap.moveCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));*/
//    /*
//                        if (sourceLatLng != null && destLatLng != null) {
//                            String url = getUrlFromCurrentToPickup(sourceLatLng.latitude, sourceLatLng.longitude, destLatLng.latitude, destLatLng.longitude);
//                            FetchUrl fetchUrl = new FetchUrl();
//                            fetchUrl.execute(url);
//                        }
//                  */
//    /*      CameraPosition cameraPosition = new CameraPosition.Builder().target(new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng()))).zoom(16).build();
//                        mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));*/
//    /*
//                    }
//
//                } else if (CurrentStatus.equals("DROPPED"))
//                {
//                    if (mMap != null) {
//                        MapAnimator.getInstance().stopAnim();
//                    }
//                  */
//    /*  if (mMap != null) {
//                        mMap.clear();
//                    }
//                    mapClear();*/
//    /*
//                }
//                else if (CurrentStatus.equals("COMPLETED"))
//                {
//                    if (mMap != null) {
//                        MapAnimator.getInstance().stopAnim();
//                    }
//                    //  mapClear();
//                  */
//    /*  if (mMap != null) {
//                        mMap.clear();
//                    }
//                    mapClear();*/
//    /*
//                }else if (CurrentStatus.equals("ARRIVED"))
//                {
//                    if (mMap != null) {
//                        MapAnimator.getInstance().stopAnim();
//                    }
//                   */
//    /* if (mMap != null) {
//                        mMap.clear();
//                    }
//                    mapClear();*/
//    /*
//                }
//                else {
//
//                    //  Toast.makeText(context, "updatedout", Toast.LENGTH_LONG).show();
//                }
//            } else {
//                onDriverAdded(driver);
//            }
//        }
//
//
//       */
//    /* if (marker == null) {
//            markerOptions = this.googleMapHelper.getDriverMarkerOptions(new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng())),Float.parseFloat(driver.getTrue_heading()));
//            marker = mMap.addMarker(markerOptions);
//            // marker.setTag(driver.getDriverId());
//            MarkerCollection.INSTANCE.insertMarker(marker);
//            markerAnimationHelper.animateMarkerToGB(marker, new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng())), (LatLngInterpolator) (new LatLngInterpolator.Spherical()),Float.parseFloat(driver.getTrue_heading()));
//
//        } else {
//            CameraPosition cameraPosition = new CameraPosition.Builder().target(new LatLng(Double.parseDouble(driver.getLat()), Double.parseDouble(driver.getLng()))).zoom(18).build();
//            mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
//
//
//        }*/
//    /*
//    }*/
//    private fun mapfocus() {
//        val sgps = GPSTracker(requireActivity())
//        current_latitude = sgps.latitude
//        current_longitude = sgps.longitude
//        val crtLat: Double
//        val crtLng: Double
//        val current_lat = current_latitude.toString()
//        val current_lng = current_longitude.toString()
//        databaseReference!!.addChildEventListener(valueEventListener!!)
//        if (!current_lat.equals("", ignoreCase = true) && !current_lng.equals("", ignoreCase = true)) {
//            crtLat = current_lat.toDouble()
//            crtLng = current_lng.toDouble()
//            val h = resources.getDimensionPixelSize(R.dimen._30sdp)
//            val w = resources.getDimensionPixelSize(R.dimen._30sdp)
//            val b = resources.getDrawable(R.drawable.marker) as BitmapDrawable
//            val bb = b.bitmap
//            val s = Bitmap.createScaledBitmap(bb, w, h, false)
//
//            // Bitmap s = Bitmap.createScaledBitmap(bb, w, h, false);
//            val currentMarkerOptionss = MarkerOptions()
//            currentMarkerOptionss.anchor(0.5f, 0.75f)
//                .position(LatLng(current_latitude, current_longitude)).draggable(true) //.rotation(getBearing(sourceLatLng,destLatLng))
//                .icon(BitmapDescriptorFactory.fromBitmap(s))
//            mMap!!.clear()
//            mMap!!.addMarker(currentMarkerOptionss)
//            if (crtLat != null && crtLng != null) {
//                val loc = LatLng(crtLat, crtLng)
//                val cameraPosition = CameraPosition.Builder()
//                    .target(LatLng(crtLat, crtLng)) // Sets the center of the map to location user
//                    .zoom(17f) // Sets the zoom
//                    .bearing(90f) // Sets the orientation of the camera to east
//                    // .tilt(40)                   // Sets the tilt of the camera to 30 degrees
//                    .build() // Creates a CameraPosition from the builder
//                mMap!!.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition))
//                // mapfocus.setVisibility(View.VISIBLE);
//            }
//        }
//    }
//
//    private fun mapfocusSourceLocation() {
//        /*  GPSTracker sgps = new GPSTracker(getActivity());
//        current_latitude = sgps.getLatitude();
//        current_longitude = sgps.getLongitude();*/
//        val crtLat: Double
//        val crtLng: Double
//        val current_lat = source_lat.toString()
//        val current_lng = source_lng.toString()
//        if (!current_lat.equals("", ignoreCase = true) && !current_lng.equals("", ignoreCase = true)) {
//            crtLat = current_lat.toDouble()
//            crtLng = current_lng.toDouble()
//            sourcepick!!.text = getAddress(current_lat, current_lng)
//            val h = resources.getDimensionPixelSize(R.dimen._30sdp)
//            val w = resources.getDimensionPixelSize(R.dimen._30sdp)
//
//            // sourcepick.setText(SharedHelper.getKey(activity,"s_address"));
//            val b = resources.getDrawable(R.drawable.marker) as BitmapDrawable
//            val bb = b.bitmap
//            val s = Bitmap.createScaledBitmap(bb, w, h, false)
//            val currentMarkerOptionss = MarkerOptions()
//            currentMarkerOptionss.anchor(0.5f, 0.75f)
//                .position(LatLng(current_latitude, current_longitude)).draggable(true) //.rotation(getBearing(sourceLatLng,destLatLng))
//                .icon(BitmapDescriptorFactory.fromBitmap(s))
//            mMap!!.clear()
//            mMap!!.addMarker(currentMarkerOptionss)
//            if (crtLat != null && crtLng != null) {
//                val loc = LatLng(crtLat, crtLng)
//                val cameraPosition = CameraPosition.Builder()
//                    .target(LatLng(crtLat, crtLng)) // Sets the center of the map to location user
//                    .zoom(17f) // Sets the zoom
//                    .bearing(90f) // Sets the orientation of the camera to east
//                    // .tilt(40)                   // Sets the tilt of the camera to 30 degrees
//                    .build() // Creates a CameraPosition from the builder
//                mMap!!.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition))
//                // mapfocus.setVisibility(View.VISIBLE);
//            }
//        }
//    }
//
//    private fun  setValuesForSourceAndDestination() {
//
//        /*  params = llMapView!!.layoutParams
//          // String dimen =activity.getResources().getString(R.dimen._500sdp);
//          params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//          llMapView!!.layoutParams = params
//  */
//        putKey(requireActivity(), "s_address", frmSource!!.text.toString())
//        putKey(requireActivity(), "s_latitude", source_lat)
//        putKey(requireActivity(), "s_longitude", source_lng)
//        putKey(requireActivity(), "setValuesForSourceAndDestination", "setValuesForSourceAndDestination")
//        // later u need to add internet checking here :
//        if (!source_lat.equals("", ignoreCase = true)) {
//            if (!source_address.equals("", ignoreCase = true)) {
//                frmSource!!.setText(source_address)
//            } else {
//                frmSource!!.setText(current_address)
//            }
//        } else {
//            frmSource!!.setText(current_address)
//        }
//        if (!getKey(requireActivity(), "d_latitude").equals("", ignoreCase = true)) {
//            frmDest!!.setText(getKey(requireActivity(), "d_address"))
//            //                srcDestLayout.setVisibility(View.VISIBLE);
//        }
//        if (!source_lat.equals("", ignoreCase = true) && !source_lng.equals("", ignoreCase = true)) {
//            sourceLatLng = LatLng(source_lat!!.toDouble(), source_lng!!.toDouble())
//        }
//        if (!getKey(requireActivity(), "d_latitude").equals("", ignoreCase = true) && !getKey(requireActivity(), "d_longitude").equals("", ignoreCase = true)) {
//            destLatLng = LatLng(getKey(requireActivity(), "d_latitude")!!.toDouble(), getKey(requireActivity(), "d_longitude")!!.toDouble())
//        }
//        if (!stop1_lat.equals("", ignoreCase = true) && !stop1_lng.equals("", ignoreCase = true)) {
//            stop1LatLng = LatLng(stop1_lat.toDouble(), stop1_lng.toDouble())
//        }
//        if (!stop2_lat.equals("", ignoreCase = true) && !stop2_lng.equals("", ignoreCase = true)) {
//            stop2LatLng = LatLng(stop2_lat.toDouble(), stop2_lng.toDouble())
//        }
//        if (sourceLatLng != null && destLatLng != null && stop1LatLng != null && stop2LatLng != null) {
//            Utilities.print("LatLng", "Source:$sourceLatLng Destination: $destLatLng")
//            val url = getUrl(sourceLatLng!!.latitude, sourceLatLng!!.longitude, destLatLng!!.latitude, destLatLng!!.longitude, stop1LatLng!!.latitude, stop1LatLng!!.longitude, stop2LatLng!!.latitude, stop2LatLng!!.longitude)
//            val fetchUrl = FetchUrl()
//            fetchUrl.execute(url)
//        } else if (sourceLatLng != null && destLatLng != null && stop1LatLng != null) {
//            val url = getUrl(sourceLatLng!!.latitude, sourceLatLng!!.longitude, destLatLng!!.latitude, destLatLng!!.longitude, stop1LatLng!!.latitude, stop1LatLng!!.longitude, 0.0, 0.0)
//            val fetchUrl = FetchUrl()
//            fetchUrl.execute(url)
//        } else if (sourceLatLng != null && destLatLng != null) {
//            Utilities.print("LatLng", "Source:$sourceLatLng Destination: $destLatLng")
//            val url = getUrl(sourceLatLng!!.latitude, sourceLatLng!!.longitude, destLatLng!!.latitude, destLatLng!!.longitude, 0.0, 0.0, 0.0, 0.0)
//            val fetchUrl = FetchUrl()
//            fetchUrl.execute(url)
//        }
//    }
//
//    private fun startAnim(routeList: ArrayList<LatLng>) {
//        if (mMap != null && routeList.size > 1) {
//            MapAnimator.getInstance().animateRoute(mMap, routeList)
//        } else {
//        }
//    }
//
//    private fun stopAnim() {
//        if (mMap != null) {
//            MapAnimator.getInstance().stopAnim()
//        }
//    }
//
//    override fun onMapReady(googleMap: GoogleMap) {
//        setMapStyle(googleMap)
//        MapsInitializer.initialize(context)
//        mMap = googleMap
//        if (mMap != null) {
//            mMap!!.uiSettings.isCompassEnabled = false
//            mMap!!.isBuildingsEnabled = false
//        }
//
///*
//        mMap.setOnCameraChangeListener(new GoogleMap.OnCameraChangeListener() {
//            @Override
//            public void onCameraChange(CameraPosition cameraPosition) {
//
//                if(rtlStaticMarker.getVisibility()==View.VISIBLE){
//                    Log.i("centerLat", String.valueOf(cameraPosition.target.latitude));
//
//                    Log.i("centerLong", String.valueOf(cameraPosition.target.longitude));
//
//                    mMap.clear();
//                    int h=getResources().getDimensionPixelSize(R.dimen._30sdp);
//                    int w=getResources().getDimensionPixelSize(R.dimen._30sdp);
//                    LatLng newloc = new LatLng(cameraPosition.target.latitude, cameraPosition.target.longitude);
//                    BitmapDrawable b = (BitmapDrawable) getResources().getDrawable(R.drawable.marker);
//                    Bitmap bb = b.getBitmap();
//                    Bitmap s = Bitmap.createScaledBitmap(bb, w, h, false);
//                    MarkerOptions currentMarkerOptionss = new MarkerOptions();
//                    currentMarkerOptionss.anchor(0.5f, 0.75f)
//
//                            .position(newloc).draggable(true)
//                            //.rotation(getBearing(sourceLatLng,destLatLng))
//                            .icon(BitmapDescriptorFactory.fromBitmap(s));
//                    mMap.addMarker(currentMarkerOptionss);
//                    CameraUpdate center = CameraUpdateFactory.newLatLng(new LatLng(cameraPosition.target.latitude,
//                            cmPosition.target.longitude));
//                    CameraUpdate zoom = CameraUpdateFactory.zoomTo(zoomValue);
//                    mMap.moveCamera(center);
//                    mMap.moveCamera(zoom);
//
//                    frmDest.setText(getAddress(String.valueOf(cameraPosition.target.latitude), String.valueOf(cameraPosition.target.longitude)));
//                    SharedHelper.putKey(getActivity(), "d_latitude", String.valueOf(cameraPosition.target.latitude));
//                    SharedHelper.putKey(getActivity(), "d_longitude", String.valueOf(cameraPosition.target.longitude));
//                    SharedHelper.putKey(getActivity(), "d_address",frmDest.getText().toString());
//                }
//
//
//
//
//
//        */
///*        if (ll_confirm_pickup.getVisibility() == View.VISIBLE) {
//
//                    Log.i("centerLat", String.valueOf(cameraPosition.target.latitude));
//
//                    Log.i("centerLong", String.valueOf(cameraPosition.target.longitude));
//
//                    mMap.clear();
//                    LatLng newloc = new LatLng(cameraPosition.target.latitude, cameraPosition.target.longitude);
//                    int h = getResources().getDimensionPixelSize(R.dimen._30sdp);
//                    int w = getResources().getDimensionPixelSize(R.dimen._30sdp);
//
//
//                    BitmapDrawable b = (BitmapDrawable) getResources().getDrawable(R.drawable.marker);
//                    Bitmap bb = b.getBitmap();
//                    Bitmap s = Bitmap.createScaledBitmap(bb, w, h, false);
//                    // Bitmap s = Bitmap.createScaledBitmap(bb, w, h, false);
//                    MarkerOptions currentMarkerOptionss = new MarkerOptions();
//                    currentMarkerOptionss.anchor(0.5f, 0.75f)
//
//                            .position(newloc).draggable(true)
//                            //.rotation(getBearing(sourceLatLng,destLatLng))
//                            .icon(BitmapDescriptorFactory.fromBitmap(s));
//                    //mMap.addMarker(currentMarkerOptionss);
//
//                    // if (cameraPosition.target.latitude != null && cameraPosition.target.latitude != null) {
//                    LatLng loc = new LatLng(cameraPosition.target.latitude, cameraPosition.target.longitude);
//                    CameraPosition cameraPosition1 = new CameraPosition.Builder()
//                            .target(new LatLng(cameraPosition.target.latitude, cameraPosition.target.longitude))      // Sets the center of the map to location user
//                            .zoom(17)                   // Sets the zoom
//                            .bearing(90)                // Sets the orientation of the camera to east
//                            .tilt(40)                   // Sets the tilt of the camera to 30 degrees
//                            .build();                   // Creates a CameraPosition from the builder
//                    mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition1));
//
//                    sourcepick.setText(getAddress(String.valueOf(cameraPosition.target.latitude), String.valueOf(cameraPosition.target.longitude)));
//                     frmSource.setText(getAddress(String.valueOf(cameraPosition.target.latitude), String.valueOf(cameraPosition.target.longitude)));
//                     source_lat=String.valueOf(cameraPosition.target.latitude);
//                     source_lng=String.valueOf(cameraPosition.target.longitude);
//                    SharedHelper.putKey(getActivity(), "s_latitude", String.valueOf(cameraPosition.target.latitude));
//                    SharedHelper.putKey(getActivity(), "s_longitude", String.valueOf(cameraPosition.target.longitude));
//                    SharedHelper.putKey(getActivity(), "s_address",sourcepick.getText().toString());
//                }else if(rtlStaticMarker.getVisibility()==View.VISIBLE){
//                    Log.i("centerLat", String.valueOf(cameraPosition.target.latitude));
//
//                    Log.i("centerLong", String.valueOf(cameraPosition.target.longitude));
//
//                    mMap.clear();
//                   int h=getResources().getDimensionPixelSize(R.dimen._30sdp);
//                    int w=getResources().getDimensionPixelSize(R.dimen._30sdp);
//                    LatLng newloc = new LatLng(cameraPosition.target.latitude, cameraPosition.target.longitude);
//                    BitmapDrawable b = (BitmapDrawable) getResources().getDrawable(R.drawable.marker);
//                    Bitmap bb = b.getBitmap();
//                     Bitmap s = Bitmap.createScaledBitmap(bb, w, h, false);
//                    MarkerOptions currentMarkerOptionss = new MarkerOptions();
//                    currentMarkerOptionss.anchor(0.5f, 0.75f)
//
//                            .position(newloc).draggable(true)
//                            //.rotation(getBearing(sourceLatLng,destLatLng))
//                            .icon(BitmapDescriptorFactory.fromBitmap(s));
//                    mMap.addMarker(currentMarkerOptionss);
//                    // if (cameraPosition.target.latitude != null && cameraPosition.target.latitude != null) {
//                    LatLng loc = new LatLng(cameraPosition.target.latitude, cameraPosition.target.longitude);
//                    CameraPosition cameraPosition1 = new CameraPosition.Builder()
//                            .target(new LatLng(cameraPosition.target.latitude, cameraPosition.target.longitude))      // Sets the center of the map to location user
//                            .zoom(17)                   // Sets the zoom
//                            .bearing(90)                // Sets the orientation of the camera to east
//                            .tilt(40)                   // Sets the tilt of the camera to 30 degrees
//                            .build();                   // Creates a CameraPosition from the builder
//                    mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition1));
//                    CameraUpdate center = CameraUpdateFactory.newLatLng(new LatLng(cameraPosition.target.latitude,
//                            cmPosition.target.longitude));
//                    CameraUpdate zoom = CameraUpdateFactory.zoomTo(zoomValue);
//                    mMap.moveCamera(center);
//                    mMap.moveCamera(zoom);
//
//                    frmDest.setText(getAddress(String.valueOf(cameraPosition.target.latitude), String.valueOf(cameraPosition.target.longitude)));
//                    SharedHelper.putKey(getActivity(), "d_latitude", String.valueOf(cameraPosition.target.latitude));
//                    SharedHelper.putKey(getActivity(), "d_longitude", String.valueOf(cameraPosition.target.longitude));
//                    SharedHelper.putKey(getActivity(), "d_address",frmDest.getText().toString());
//                }*/
//        /*
//
//            }
//
//
//        });
//*/mMap!!.setOnCameraIdleListener {
//            //Toast.makeText(activity,"NP",Toast.LENGTH_SHORT).show();
//            if (rtlStaticMarker!!.visibility == View.VISIBLE) {
//                Log.i("centerLat", mMap!!.cameraPosition.target.latitude.toString())
//                Log.i("centerLong", mMap!!.cameraPosition.target.longitude.toString())
//                mMap!!.clear()
//
//                // if (mMap.getCameraPosition().target.latitude != null && mMap.getCameraPosition().target.latitude != null) {
//                val loc = LatLng(mMap!!.cameraPosition.target.latitude, mMap!!.cameraPosition.target.longitude)
//                val cameraPosition1 = CameraPosition.Builder()
//                    .target(LatLng(mMap!!.cameraPosition.target.latitude, mMap!!.cameraPosition.target.longitude)) // Sets the center of the map to location user
//                    .build() // Creates a CameraPosition from the builder
//                //  mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition1));
//                val center = CameraUpdateFactory.newLatLng(LatLng(mMap!!.cameraPosition.target.latitude,
//                    mMap!!.cameraPosition.target.longitude))
//                val zoom = CameraUpdateFactory.zoomTo(zoomValue)
//                //  mMap.moveCamera(center);
//                // mMap.moveCamera(zoom);
//                staticaddressLayer!!.visibility = View.VISIBLE
//                staticDest!!.text = getAddress(mMap!!.cameraPosition.target.latitude.toString(), mMap!!.cameraPosition.target.longitude.toString())
//                frmDest!!.setText(getAddress(mMap!!.cameraPosition.target.latitude.toString(), mMap!!.cameraPosition.target.longitude.toString()))
//                putKey(requireActivity(), "d_latitude", mMap!!.cameraPosition.target.latitude.toString())
//                putKey(requireActivity(), "d_longitude", mMap!!.cameraPosition.target.longitude.toString())
//                putKey(requireActivity(), "d_address", frmDest!!.text.toString())
//            } else if (rtlConfirmStaticMarker!!.visibility == View.VISIBLE) {
//                Log.i("centerLat", mMap!!.cameraPosition.target.latitude.toString())
//                Log.i("centerLong", mMap!!.cameraPosition.target.longitude.toString())
//                mMap!!.clear()
//
//                // if (mMap.getCameraPosition().target.latitude != null && mMap.getCameraPosition().target.latitude != null) {
//                val loc = LatLng(mMap!!.cameraPosition.target.latitude, mMap!!.cameraPosition.target.longitude)
//                val cameraPosition1 = CameraPosition.Builder()
//                    .target(LatLng(mMap!!.cameraPosition.target.latitude, mMap!!.cameraPosition.target.longitude)) // Sets the center of the map to location user
//                    .build() // Creates a CameraPosition from the builder
//                //  mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition1));
//                /*    CameraUpdate center = CameraUpdateFactory.newLatLng(new LatLng(mMap.getCameraPosition().target.latitude,
//                            mMap.getCameraPosition().target.longitude));
//                    CameraUpdate zoom = CameraUpdateFactory.zoomTo(12.0f);
//                    mMap.moveCamera(center);
//                    mMap.moveCamera(zoom);*/mMap!!.animateCamera(CameraUpdateFactory.newLatLngZoom(LatLng(mMap!!.cameraPosition.target.latitude, mMap!!.cameraPosition.target.longitude), 18.0f))
//                sourcepick!!.text = getAddress(mMap!!.cameraPosition.target.latitude.toString(), mMap!!.cameraPosition.target.longitude.toString())
//                frmSource!!.setText(getAddress(mMap!!.cameraPosition.target.latitude.toString(), mMap!!.cameraPosition.target.longitude.toString()))
//                source_lat = mMap!!.cameraPosition.target.latitude.toString()
//                source_lng = mMap!!.cameraPosition.target.longitude.toString()
//                putKey(requireActivity(), "s_latitude", mMap!!.cameraPosition.target.latitude.toString())
//                putKey(requireActivity(), "s_longitude", mMap!!.cameraPosition.target.longitude.toString())
//                putKey(requireActivity(), "s_address", sourcepick!!.text.toString())
//            }
//        }
//    }
//
//    private fun checkLocationPermission() {
//        if (ContextCompat.checkSelfPermission(requireActivity(), Manifest.permission.ACCESS_FINE_LOCATION)
//            != PackageManager.PERMISSION_GRANTED) {
//
//            // Should we show an explanation?
//            if (ActivityCompat.shouldShowRequestPermissionRationale(requireActivity(),
//                    Manifest.permission.ACCESS_FINE_LOCATION)) {
//
//                // Show an explanation to the user *asynchronously* -- don't block
//                // this thread waiting for the user's response! After the user
//                // sees the explanation, try again to request the permission.
//                androidx.appcompat.app.AlertDialog.Builder(requireActivity())
//                    .setTitle("Location Permission Needed")
//                    .setMessage("This app needs the Location permission, please accept to use location functionality")
//                    .setPositiveButton("OK") { dialogInterface, i -> //Prompt the user once explanation has been shown
//                        ActivityCompat.requestPermissions(requireActivity(), arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
//                            1)
//                    }
//                    .create()
//                    .show()
//            } else {
//                // No explanation needed, we can request the permission.
//                ActivityCompat.requestPermissions(requireActivity(), arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
//                    1)
//            }
//        }
//    }
//
//    @Synchronized
//    protected fun buildGoogleApiClient() {
//        mGoogleApiClient = GoogleApiClient.Builder(requireActivity())
//            .addConnectionCallbacks(this)
//            .addOnConnectionFailedListener(this)
//            .addApi(LocationServices.API)
//            .build()
//        mGoogleApiClient!!.connect()
//    }
//
//    private fun setmapType(googleMap: GoogleMap?) {
//        if (googleMap != null) {
//            if (getKey(requireActivity(), "map_type") != null && getKey(requireActivity(), "map_type") == "satellite") {
//                mMap!!.mapType = GoogleMap.MAP_TYPE_SATELLITE
//            } else {
//                mMap!!.mapType = GoogleMap.MAP_TYPE_NORMAL
//            }
//        }
//    }
//
//    private fun setMapStyle(googleMap: GoogleMap?) {
//        if (googleMap != null) {
//            try {
//                val success: Boolean
//                success = if (getKey(requireActivity(), "map_mode") != null && getKey(requireActivity(), "map_mode") == "night") {
//                    googleMap.setMapStyle(
//                        MapStyleOptions.loadRawResourceStyle(
//                            getActivity(), R.raw.style_map_night))
//                } else {
//                    googleMap.setMapStyle(
//                        MapStyleOptions.loadRawResourceStyle(
//                            getActivity(), R.raw.map_style_silver))
//                }
//                if (!success) {
//                    Utilities.print("Map:Style", "Style parsing failed.")
//                } else {
//                    Utilities.print("Map:Style", "Style Applied.")
//                }
//            } catch (e: NotFoundException) {
//                Utilities.print("Map:Style", "Can't find style. Error: ")
//            }
//        }
//    }
//
//    fun onLocationChanged(latitude: Double, longitude: Double) {
//        /*  if (rtlStaticMarker.getVisibility() == View.VISIBLE) {
//            return;
//        }*/
//        /* if (loadingDialog.isShowing()) {
//            loadingDialog.hideDialog();
//        }*/
//        if (frmSource!!.text!!.length <= 0 && frmDest!!.text!!.length <= 0) {
//            mMap!!.clear()
//            mapfocus!!.visibility = View.VISIBLE
//            //Getting longitude and latitude
//
//
//            //  Log.e("onLocationChanged current :", "" + latitude + " ," + longitude);
//            println("Cuurent Address = " + "" + frmSource!!.text.toString())
//
//
//            //moving the map to location
//            if (source_lat.equals("", ignoreCase = true) || source_lat!!.length < 0) {
//                source_lat = latitude.toString()
//            }
//            if (source_lng.equals("", ignoreCase = true) || source_lng!!.length < 0) {
//                source_lng = longitude.toString()
//            }
//            if (locationFlag) {
//                locationFlag = false
//                val latLng = LatLng(latitude, longitude)
//                val h = resources.getDimensionPixelSize(R.dimen._30sdp)
//                val w = resources.getDimensionPixelSize(R.dimen._30sdp)
//                val b = requireActivity().resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                val bb = b.bitmap
//                val s = Bitmap.createScaledBitmap(bb, w, h, false)
//                val currentMarkerOptionss = MarkerOptions()
//                currentMarkerOptionss.anchor(0.5f, 0.75f)
//                    .position(latLng).draggable(true) //.rotation(getBearing(sourceLatLng,destLatLng))
//                    .icon(BitmapDescriptorFactory.fromBitmap(s))
//                mMap!!.addMarker(currentMarkerOptionss)
//
//
//                // mMap.addMarker(new MarkerOptions().position(latLng).draggable(true).anchor(0.5f, 0.75f).icon(BitmapDescriptorFactory.fromResource(R.drawable.marker))).showInfoWindow();
//                /*  mMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
//            mMap.animateCamera(CameraUpdateFactory.zoomTo(16.0f));*/mMap!!.animateCamera(CameraUpdateFactory.newLatLngZoom(LatLng(latitude, longitude), 16f))
//
//                /*             CameraPosition cameraPosition = new CameraPosition.Builder()
//                        .target(new LatLng(latitude, longitude))      // Sets the center of the map to location user
//                        .zoom(17)                   // Sets the zoom
//                        .bearing(90)                // Sets the orientation of the camera to east
//                        .tilt(40)                   // Sets the tilt of the camera to 30 degrees
//                        .build();                   // Creates a CameraPosition from the builder
//                mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));*/mMap!!.setPadding(0, 0, 0, 0)
//                mMap!!.uiSettings.isZoomControlsEnabled = false
//                mMap!!.uiSettings.isMyLocationButtonEnabled = true
//                mMap!!.uiSettings.isMapToolbarEnabled = false
//                mMap!!.uiSettings.isCompassEnabled = false
//            }
//            currentLatLng = LatLng(latitude, longitude)
//            databaseReference!!.addChildEventListener(valueEventListener!!)
//            currentAddress = utils.getCompleteAddressString(activity, currentLatLng!!.latitude, currentLatLng!!.longitude)
//            source_lat = "" + currentLatLng!!.latitude
//            source_lng = "" + currentLatLng!!.longitude
//            source_address = currentAddress
//            current_address = currentAddress
//            frmSource!!.setText(currentAddress)
//            staticDest!!.text = currentAddress
//            sourcepick!!.text = currentAddress
//            putKey(requireActivity(), "s_address", frmSource!!.text.toString())
//            putKey(requireActivity(), "s_latitude", source_lat)
//            putKey(requireActivity(), "s_longitude", source_lng)
//            if (frmSource!!.text.toString().isEmpty()) {
//                try {
//                    val lat = latitude.toString()
//                    val log = longitude.toString()
//                    if (lat == "0.0" && log == "0.0") {
//                    } else {
//                        frmSource!!.setText(getAddress(lat, log))
//                    }
//                    putKey(requireActivity(), "s_address", frmSource!!.text.toString())
//                    putKey(requireActivity(), "s_latitude", source_lat)
//                    putKey(requireActivity(), "s_longitude", source_lng)
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                }
//            }
//
//
//            // frmSource.setText(current_lat + " , " + current_lng);
////                UpdateLocationToServer();
//        }
//
//
//
//    }
//
//    fun getAddress(strLatitude: String, strLongitude: String): String {
//        val geocoder: Geocoder
//        val addresses: List<Address>
//
//        geocoder = Geocoder(activity, Locale.getDefault())
//
//        val latitude = strLatitude.toDouble()
//        val longitude = strLongitude.toDouble()
//        var address = ""
//        var city = ""
//        var state: String? = ""
//        try {
//            addresses = geocoder.getFromLocation(
//                latitude,
//                longitude,
//                1
//            ) // Here 1 represent max location result to returned, by documents it recommended 1 to 5
//            address =
//                addresses[0].getAddressLine(0) // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//            city = addresses[0].locality
//            state = addresses[0].adminArea
//            val country = addresses[0].countryName
//            val postalCode = addresses[0].postalCode
//            val knownName = addresses[0].featureName
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
//
//        return if (address.length > 0 || city.length > 0) "$address, $city" else getString(R.string.no_address)
//
//    }
//
//    private fun UpdateLocationToServer() {
//        val `object` = JSONObject()
//        Utilities.PrintAPI_URL(URLHelper.UPDATE_LOCATION, "POST")
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.UPDATE_LOCATION, `object`, Response.Listener { response -> Utilities.printAPI_Response(response.toString()) }, Response.ErrorListener { error ->
//            try {
//                if (error is TimeoutError) {
//                    // Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                } else if (error is NoConnectionError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                } else if (error is AuthFailureError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                } else if (error is ServerError) {
//                    //  Toast.makeText(getActivity(), requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                } else if (error is NetworkError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                } else if (error is ParseError) {
//                    Toast.makeText(getActivity(), requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                } else {
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//                Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = "en"
//                headers["Content-Type"] = "application/json"
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//    }
//
//    override fun onResume() {
//
//        if (isRunning) {
//            handler()
//            isRunning = false
//        }
//        //  handlerroute();
//        listAddress
//        super.onResume()
//        databaseReference = FirebaseDatabase.getInstance("https://unico-del-default-rtdb.firebaseio.com/").reference.child("online_drivers")
//        ridedatabaseReference = FirebaseDatabase.getInstance("https://unico-del-default-rtdb.firebaseio.com/").reference.child("current_ride")
//        // if(valueEventListener!=null)
//        valueEventListener = FirebaseEventListenerHelper(this)
//        // databaseReference.addChildEventListener(valueEventListener);
//        Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//        //  mapFragment.onResume();
//        setMapStyle(mMap)
//        //setmapType(mMap);
//    }
//
//    override fun onDestroy() {
//        try {
//            handleCheckStatus!!.removeCallbacksAndMessages(null)
//            //  handleCheckStatusRoute.removeCallbacksAndMessages(null);
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
//        //  LocationServices.getFusedLocationProviderClient(requireActivity()).removeLocationUpdates(LocationCallback())
//        databaseReference!!.removeEventListener(valueEventListener!!)
//        ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//        clearMarkers()
//        super.onDestroy()
//    }
//
//    override fun onCameraMove() {
//        Utilities.print("Current marker", "Zoom Level " + mMap!!.cameraPosition.zoom)
//        cmPosition = mMap!!.cameraPosition
//        if (myMarker != null) {
//            if (!mMap!!.projection.visibleRegion.latLngBounds.contains(myMarker!!.position)) {
//                Utilities.print("Current marker", "Current Marker is not visible")
//                if (mapfocus!!.visibility == View.INVISIBLE) {
//                    mapfocus!!.visibility = View.VISIBLE
//                }
//            } else {
//                Utilities.print("Current marker", "Current Marker is visible")
//                if (mapfocus!!.visibility == View.VISIBLE) {
//                    mapfocus!!.visibility = View.INVISIBLE
//                }
//                if (mMap!!.cameraPosition.zoom < 18.0f) {
//                    if (mapfocus!!.visibility == View.INVISIBLE) {
//                        mapfocus!!.visibility = View.VISIBLE
//                    }
//                }
//            }
//        }
//    }
//
//    fun changeMap() {
//        setMapStyle(mMap)
//    }
//
//    // c2.add(Calendar.DATE, -90);
//    private val datesFromCalender: Array<String>
//        private get() {
//            val c1 = Calendar.getInstance()
//            val c2 = Calendar.getInstance()
//            val today = Calendar.getInstance()
//            val dates: MutableList<String> = ArrayList()
//            val dateFormat: DateFormat = SimpleDateFormat("dd MMM")
//            dates.add(dateFormat.format(c1.time))
//            for (i in 0..89) {
//                c1.add(Calendar.DATE, 1)
//                if (c1.after(today) || c1 == today) {
//                    dates.add(dateFormat.format(c1.time))
//                }
//            }
//            // c2.add(Calendar.DATE, -90);
//            for (i in 0..89) {
//                c2.add(Calendar.DATE, 1)
//                if (c2.after(today) || c2 == today) {
//                    dates.add(dateFormat.format(c2.time))
//                }
//            }
//            return dates.toTypedArray()
//        }
//
//    //overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
//    private val passengerDetails: Unit
//        private get() {
//            Utilities.PrintAPI_URL(URLHelper.GET_PROFILE_DETAILS, "GET")
//            if (loadingDialog != null) loadingDialog!!.showDialog()
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(URLHelper.GET_PROFILE_DETAILS, null, Response.Listener { response ->
//                Utilities.printAPI_Response(response.toString())
//                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                if (response != null) {
//                    putKey(requireActivity(), "loggedIn", "true")
//                    putKey(requireActivity(), "wallet_balance", response.optString("wallet_balance"))
//                    putKey(requireActivity(), "user_name", response.optString("user_name"))
//                    putKey(requireActivity(), "user_mail", response.optString("email"))
//                    putKey(requireActivity(), "user_mobile", response.optString("mobile"))
//                    putKey(requireActivity(), "user_gender", response.optString("gender"))
//                    putKey(requireActivity(), "user_picture", response.optString("picture"))
//                    putKey(requireActivity(), "currency", response.optString("currency"))
//                    //overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
//                }
//            }, Response.ErrorListener { error ->
//                try {
//                    if (error is TimeoutError) {
//                        // Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                    } else if (error is NoConnectionError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                    } else if (error is AuthFailureError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                    } else if (error is ServerError) {
//                        //  Toast.makeText(getActivity(), requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                    } else if (error is NetworkError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                    } else if (error is ParseError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                    } else {
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }
//
//    fun handler() {
//        handleCheckStatus!!.postDelayed(object : Runnable {
//            override fun run() {
//                try {
//
//                   /* val myAsyncTasks = MyAsyncTasks()
//                    myAsyncTasks.execute()*/
//                    checkStaus()
//                    Utilities.print("Handler", "called in handler thread")
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                }
//                handleCheckStatus!!.postDelayed(this, (3 * 1000).toLong())
//            }
//        }, (3 * 1000).toLong())
//    }
//
//
//    private inner class MyAsyncTasks : AsyncTask<String?, Void?, String>() {
//        protected override fun doInBackground(vararg url: String?): String?
//        {
//            // implement API in background and store the response in current variable
//            var current: String = ""
//            if (logVal == "false") {
//                println("Logged val$logVal")
//
//                // btn_Payment.setVisibility(View.VISIBLE);
//            } else
//            {
//
//                val `object` = JSONObject()
//                try {
//                    val sgps = GPSTracker(requireActivity())
//                    current_latitude = sgps.latitude
//                    current_longitude = sgps.longitude
//                    if (current_latitude == 0.0 && current_longitude == 0.0) {
//                        `object`.put("latitude", 11.222)
//                        `object`.put("longitude", 77.3255)
//                    } else {
//                        `object`.put("latitude", current_latitude)
//                        `object`.put("longitude", current_longitude)
//                    }
//                } catch (e: JSONException) {
//                    e.printStackTrace()
//                }
//                Utilities.PrintAPI_URL(URLHelper.UPDATE_LOCATION_GET_STATUS, `object`.toString())
//                val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.POST, URLHelper.UPDATE_LOCATION_GET_STATUS, `object`, Response.Listener { response ->
//                    if (response != null) {
//
//                        //Utilities.printAPI_Response(response.toString())
//                        current = response.toString()
//
//
//                    }
//                }, Response.ErrorListener
//                { error ->
//                    try {
//                        var json: String? = null
//                        var Message: String
//                        val response = error.networkResponse
//                        if (response != null && response.data != null) {
//                            try {
//                                val errorObj = JSONObject(String(response.data))
//                                println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                                if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                                    try {
//                                        // Toast.makeText(getActivity(), errorObj.optString("message"), Toast.LENGTH_LONG).show();
//                                    } catch (e: Exception) {
//                                        //  Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();
//                                    }
//                                } else if (response.statusCode == 401) {
////                            refreshAccessToken("PAYMENT_LIST");
//                                } else if (response.statusCode == 422) {
//                                    json = NTApplication.trimMessage(String(response.data))
//                                    if (json !== "" && json != null) {
//                                        //  Toast.makeText(getActivity(), json, Toast.LENGTH_LONG).show();
//                                    } else {
//                                        //  Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                                    }
//                                } else if (response.statusCode == 503) {
//                                    // Toast.makeText(getActivity(), getString(R.string.server_down), Toast.LENGTH_LONG).show()
//                                } else {
//                                    //  Toast.makeText(getActivity(), getString(R.string.please_try_again), Toast.LENGTH_LONG).show()
//                                }
//                            } catch (e: Exception) {
//                                //  Toast.makeText(getActivity(), getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();
//                            }
//                        } else {
//                            if (error is NoConnectionError) {
//                                //     Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show();
//                            } else if (error is NetworkError) {
//                                //  Toast.makeText(getActivity(), getString(R.string.oops_connect_your_internet), Toast.LENGTH_LONG).show();
//                            } else if (error is TimeoutError) {
//                            }
//                        }
//                    } catch (e: Exception) {
//                        e.printStackTrace()
//                        //  Toast.makeText(getActivity(), getResources().getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show();
//                    }
//                }) {
//                    @Throws(AuthFailureError::class)
//                    override fun getHeaders(): Map<String, String> {
//                        val headers = HashMap<String, String>()
//                        headers["X-localization"] = "en"
//                        headers["Content-Type"] = "application/json"
//                        headers["X-Requested-With"] = "XMLHttpRequest"
//                        headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                        Log.d("Error:", headers.toString())
//                        return headers
//                    }
//                }
//
//                NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//                return current;
//            }
//            return current.toString();
//        }
//
//        override fun onPostExecute(result: String)
//        {
//            super.onPostExecute(result)
//            Utilities.printAPI_Response(result.toString())
//               // Log.e("data", result.toString());
//                // JSON Parsing of data
//             //   val jsonObject =  JSONObject(result);
//
//               // val oneObject = jsonArray.getJSONObject(0);
//
//                /* if (!response.optString("data").isEmpty())
//                     {
//                         putKey(requireActivity(), "request_id", response.optString("trip_id"))
//                         current_provider_id = response.optString("provider_id")
//                         putKey(requireActivity(), "driver_name", response.optString("provider_name"))
//                         putKey(requireActivity(), "driver_image",response.optString("avatar"))
//                         putKey(requireActivity(), "pro_id", current_provider_id)
//                         activeStatus = response.optString("status")
//                         imgSos!!.visibility = View.GONE
//                         mapfocus!!.visibility = View.VISIBLE
//                         when (response.optString("data")) {
//                             "STARTED" -> {
//                                 CurrentStatus = "STARTED"
//                                 databaseReference!!.removeEventListener(valueEventListener!!)
//
//                                 //  databaseReference.removeEventListener(valueEventListener);
//                                 //  MarkerCollection.INSTANCE.clearMarkers();
//                                 ridedatabaseReference!!.addChildEventListener(valueEventListener!!)
//                                 hidetriplayout()
//                                 startedTripDetail
//                             }
//                             "ARRIVED" -> {
//                                 CurrentStatus = "ARRIVED"
//                                 if (getKey(requireActivity(), "pro_id") != null && getKey(requireActivity(), "pro_id") == getKey(requireActivity(), "DriverId")) {
//                                     // MarkerCollection.INSTANCE.clearMarkers();
//                                     databaseReference!!.addChildEventListener(valueEventListener!!)
//                                     ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                                 }
//                                 hidetriplayout()
//                                 arrivedTripDetail
//                             }
//                             "PICKEDUP" -> {
//                                 CurrentStatus = "PICKEDUP"
//                                 databaseReference!!.removeEventListener(valueEventListener!!)
//                                 // MarkerCollection.INSTANCE.clearMarkers();
//                                 ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                                 ridedatabaseReference!!.addChildEventListener(valueEventListener!!)
//                                 hidetriplayout()
//                                 pickedupTripDetail
//                             }
//                             "DROPPED" -> {
//                                 CurrentStatus = "DROPPED"
//                                 databaseReference!!.removeEventListener(valueEventListener!!)
//                                 //  MarkerCollection.INSTANCE.clearMarkers();
//                                 ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                                 // ridedatabaseReference.addChildEventListener(valueEventListener);
//                                 hidetriplayout()
//                                 //if(droppedcount<=1) {
//                                 //  droppedcount++;
//                                 droppedTripDetail
//                             }
//                             "COMPLETED" -> {
//                                 CurrentStatus = "COMPLETED"
//                                 databaseReference!!.addChildEventListener(valueEventListener!!)
//                                 //  MarkerCollection.INSTANCE.clearMarkers();
//                                 ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                                 // ridedatabaseReference.addChildEventListener(valueEventListener);
//                                 hidetriplayout()
//                                 Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//
//                                 //  driver_name.setText("Help " + SharedHelper.getKey(getActivity(), "driver_name") + " Improve");
//                                 driver_name_blow!!.text = "How would you rate communication between you and " + getKey(requireActivity(), "driver_name")
//                                 rateDriver()
//                                 if (mMap != null) {
//                                     MapAnimator.getInstance().stopAnim()
//                                 }
//                                 putKey(requireActivity(), "pro_id", null)
//                             }
//                             "CANCELLED" -> {
//                                 CurrentStatus = "CANCELLED"
//                                 if(response.optString("cancelled_by")!="USER") {
//                                     clearTripStatus(
//                                         response.optString("cancelled_by"),
//                                         response.optString("trip_id"),
//                                         response.optString("cancel_reason")
//                                     )
//                                     homeBottomsheet!!.visibility=View.VISIBLE
//                                     /*  lnrWaitingForProviders?.visibility = View.GONE
//                                       llOnTrip?.visibility=View.GONE*/
//                                     if(llOnTrip?.visibility==View.VISIBLE) {
//                                         llOnTrip?.visibility = View.GONE
//                                     }
//                                     if(lnrWaitingForProviders?.visibility==View.VISIBLE) {
//                                         lnrWaitingForProviders?.visibility = View.GONE
//                                     }
//                                     BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
//                                     BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
//                                     //  llbottomsheet!!.visibility = View.VISIBLE
//                                     imgMenu!!.visibility = View.VISIBLE
//                                     Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//                                     /*   LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;
//                                           layoutChange();*/
//                                     putKey(requireActivity(), "driver_name", "")
//                                     putKey(requireActivity(), "driver_image","")
//                                     countstarted = 0
//                                     countpicked = 0
//                                     droppedcount = 0
//
//
//                                     params = llMapView!!.layoutParams
//                                     params!!.height = ViewGroup.LayoutParams.MATCH_PARENT
//                                     llMapView!!.layoutParams = params
//                                     txt_source_view!!.text = ""
//                                     txt_dest_view!!.text = ""
//
//                                     mapfocus!!.visibility = View.VISIBLE
//                                     lnrSearch!!.visibility = View.VISIBLE
//                                     if (mMap != null) {
//                                         MapAnimator.getInstance().stopAnim()
//                                     }
//                                     putKey(requireActivity(), "corporate", "0")
//                                     img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                                     img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//                                     txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.personal)
//                                     // txt_personal_corporate!!.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_arrow_forward_ios_24, 0)
//                                     txt_personal_corporate!!.isEnabled = true
//                                     txt_paymode_mode!!.visibility = View.VISIBLE
//                                     // mMap.clear();
//                                     mapfocus()
//                                     val gps = GPSTracker(requireActivity())
//
//                                     val cal = Calendar.getInstance(Locale.getDefault())
//
//                                     val sunHeight: Double = SolarCalulations.CalculateSunHeight(gps.latitude, gps.longitude, cal)
//                                     if (sunHeight > 0) { //daylight mode
//                                         txt_welcome!!.text = requireActivity().resources.getString(R.string.good_morning) + getKey(requireActivity(), "user_name")
//                                     } else if (sunHeight < 0 && sunHeight >= -6) { //civil dusk
//                                         txt_welcome!!.text = requireActivity().resources.getString(R.string.good_noon) + getKey(requireActivity(), "user_name")
//                                     } else if (sunHeight < -6) { //night mode
//                                         txt_welcome!!.text =  requireActivity().resources.getString(R.string.good_eve) + getKey(requireActivity(), "user_name")
//                                     }
//
//
//                                 }
//
//
//                             }
//                             "SEARCHING" -> {
//                                 // CurrentStatus="SEARCHING";
//                                 Utilities.LAYOUT_VALUE = SHOW_FINDING_DRIVER_LAYOUT
//                                 layoutChange()
//                                 llOnTrip!!.visibility = View.GONE
//                             }
//                             "" ->                                 /*    LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;
//
//                                     layoutChange();*/ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                         }
//                     } else {
//                         /*    LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;
//                                   layoutChange();*/
//
//                         // mapfocus();
//                         lnrWaitingForProviders?.visibility = View.GONE
//                         if(sourceMarker!=null){
//                             sourceMarker!!.hideInfoWindow()
//                         }
//                         ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//                         llOnTrip!!.visibility = View.GONE
//                     } */
//
//
//
//
//        }
//    }
//
//    /*    public void handlerroute() {
//        handleCheckStatusRoute.postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                try {
//
//                    if(CurrentStatus.equals("STARTED")) {
//                        if (SharedHelper.getKey(activity, "pro_id") != null && SharedHelper.getKey(activity, "pro_id").equals(SharedHelper.getKey(activity, "DriverId"))) {
//
//                            showPathFromCurrentToPickup(Double.parseDouble(SharedHelper.getKey(activity, "Driverlat")), Double.parseDouble(SharedHelper.getKey(activity, "Driverlng")));
//
//
//                        }
//                    }else if(CurrentStatus.equals("PICKEDUP")) {
//                        if (SharedHelper.getKey(activity, "pro_id") != null && SharedHelper.getKey(activity, "pro_id").equals(SharedHelper.getKey(activity, "DriverId"))) {
//
//                            showPathFromPickupToDrop(Double.parseDouble(SharedHelper.getKey(activity, "Driverlat")), Double.parseDouble(SharedHelper.getKey(activity, "Driverlng")));
//
//
//                        }
//                    }else{
//
//                    }
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//
//                handleCheckStatusRoute.postDelayed(this, 10000);
//            }
//        }, 10000);
//
//
//    }*/
//    override fun onStart() {
//        super.onStart()
//    }
//
//    override fun onPause() {
//      /*  if (isRunning) {
//            handleCheckStatus!!.removeCallbacksAndMessages(null)
//            isRunning = true
//        }*/
//
//        // handleCheckStatusRoute.removeCallbacksAndMessages(null);
//     //   Toast.makeText(activity,"yes", Toast.LENGTH_LONG).show()
//        super.onPause()
//    }
//
//    override fun onStop() {
//     //   Toast.makeText(activity,"yess", Toast.LENGTH_LONG).show()
//       /* if (isRunning) {
//            handleCheckStatus!!.removeCallbacksAndMessages(null)
//        }*/
//        //  LocationServices.getFusedLocationProviderClient(requireActivity()).removeLocationUpdates(LocationCallback())
//        //  handleCheckStatusRoute.removeCallbacksAndMessages(null);
//
//        super.onStop()
//    }
//
//    //    public void onLocationChanged(double current_latitude, double current_longitude) {
//    //
//    //
//    //        if (mMap != null) {
//    //            if (currentMarker != null) {
//    //                currentMarker.remove();
//    //            }
//    //
//    //            MarkerOptions markerOptions1 = new MarkerOptions()
//    //                    .position(new LatLng(current_latitude, current_longitude))
//    //                    .anchor(0.5f, 0.5f).icon(BitmapDescriptorFactory.fromResource(R.drawable.marker));
//    //            currentMarker = mMap.addMarker(markerOptions1);
//    //
//    //
//    ////            if (value == 0) {
//    //
//    //
//    //            LatLng myLocation = new LatLng(current_latitude, current_longitude);
//    ////            CameraPosition cameraPosition = new CameraPosition.Builder().target(myLocation).zoom(mMap.getCameraPosition().zoom).build();
//    //            CameraPosition cameraPosition = new CameraPosition.Builder().target(myLocation).zoom(zoomValue).build();
//    //
//    //            Location location = new Location("");
//    //            location.setLatitude(current_latitude);
//    //            location.setLongitude(current_longitude);
//    //            utils.printAPI_Response("location = " + location);
//    //            moveVechile(currentMarker, location);
//    //            rotateMarker(currentMarker, location.getBearing(), start_rotation);
//    //
//    ////                    Marker marker = mMap.addMarker(markerOptions);
//    ////                    marker.setIcon(BitmapDescriptorFactory.fromResource(R.drawable.ic_marker));
//    //            mMap.moveCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
//    ////                    mMap.setPadding(0, 0, 0, 135);
//    ////                    mMap.getUiSettings().setZoomControlsEnabled(true);
//    ////                    mMap.getUiSettings().setMyLocationButtonEnabled(true);
//    ////                value++;
//    ////            }
//    //
//    //
//    //            // currentLatLng = new LatLng(current_latitude, current_longitude);
//    //
//    //
//    //
//    //            if (source_lat.equalsIgnoreCase("") || source_lat.length() < 0) {
//    //                source_lat = String.valueOf(current_latitude);
//    //            }
//    //            if (source_lng.equalsIgnoreCase("") || source_lng.length() < 0) {
//    //                source_lng = String.valueOf(current_longitude);
//    //            }
//    //
//    //            currentLatLng = new LatLng(current_latitude, current_longitude);
//    //
//    //            Geocoder geocoder;
//    //            List<Address> addresses = null;
//    //            geocoder = new Geocoder(getActivity(), Locale.getDefault());
//    //
//    //            source_lat = current_latitude + "";
//    //            source_lng = current_longitude + "";
//    //            Double lat = Double.valueOf(current_latitude + "");
//    //            Double longg = Double.valueOf(current_longitude + "");
//    //            try {
//    //                addresses = geocoder.getFromLocation(lat, longg, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
//    //                if (addresses.size() > 0) {
//    //                    String address = addresses.get(0).getAddressLine(0); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//    //                    String city = addresses.get(0).getLocality();
//    //                    String state = addresses.get(0).getAdminArea();
//    //                    ; // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//    //                    SharedHelper.putKey(getActivity(), "source", "" + address + "," + city + "," + state);
//    //                    frmSource.setText("" + address + "," + city + "," + state);
//    //                }
//    //
//    //                SharedHelper.putKey(getActivity(), "s_address", frmSource.getText().toString());
//    //                SharedHelper.putKey(getActivity(), "s_latitude", source_lat);
//    //                SharedHelper.putKey(getActivity(), "s_longitude", source_lng);
//    //
//    //            } catch (Exception e) {
//    //                e.printStackTrace();
//    //            }
//    //            // frmSource.setText(current_lat + " , " + current_lng);
//    ////                UpdateLocationToServer();
//    //            checkStaus();
//    //
//    //        }
//    //    }
//    fun setCategoryChips(categorys: ArrayList<String?>) {
//        for (category in categorys) {
//            // Chip mChip = (Chip) this.getLayoutInflater().inflate(R.layout.item_chip_category, null, false)
//            // ;
//            mChipView = this.layoutInflater.inflate(R.layout.item_chip, null, false) as Chip
//            mChipView!!.text = category
//            val paddingDp = TypedValue.applyDimension(
//                TypedValue.COMPLEX_UNIT_DIP, 10f,
//                resources.displayMetrics
//            ).toInt()
//            mChipView!!.setPadding(paddingDp, 0, paddingDp, 0)
//            mChipView!!.setOnCheckedChangeListener { compoundButton, b -> }
//            chip_group!!.addView(mChipView)
//            mChipView!!.setOnClickListener { view ->
//                val text = (view as Chip).text.toString()
//                tv_pickup_note!!.visibility = View.GONE
//                tl_pickup_note_edit!!.visibility = View.VISIBLE
//                edt_pickup_note!!.setText(text)
//                // ll_add_note_for_driver.setVisibility(View.VISIBLE);
//                chip_group!!.visibility = View.GONE
//                // Toast.makeText(activity,text,Toast.LENGTH_SHORT).show();
//                //...
//            }
//        }
//    }
//
//    fun setCategoryChipComments(categorys: ArrayList<String?>) {
//        for (category in categorys) {
//            // Chip mChip = (Chip) this.getLayoutInflater().inflate(R.layout.item_chip_category, null, false)
//            // ;
//            mChipViewComment = this.layoutInflater.inflate(R.layout.item_chip_comment, null, false) as Chip
//            mChipViewComment!!.text = category
//            val paddingDp = TypedValue.applyDimension(
//                TypedValue.COMPLEX_UNIT_DIP, 10f,
//                resources.displayMetrics
//            ).toInt()
//            mChipViewComment!!.setPadding(paddingDp, 0, paddingDp, 0)
//            mChipViewComment!!.setOnCheckedChangeListener { compoundButton, b -> }
//            chip_group_comment!!.addView(mChipViewComment)
//            mChipViewComment!!.setOnClickListener { view ->
//                val text = (view as Chip).text.toString()
//                //  mChipViewComment.setBackgroundColor(getResources().getColor(R.color.black));
//                // mChipViewComment.setTextColor(getResources().getColor(R.color.white));
//                ratingComments = text
//                et_rateComment!!.setText(text)
//                // Toast.makeText(activity,text,Toast.LENGTH_SHORT).show();
//                //...
//            }
//        }
//    }
//
//    fun moveVechile(myMarker: Marker, finalPosition: Location) {
//        val startPosition = myMarker.position
//        val handler = Handler()
//        val start = SystemClock.uptimeMillis()
//        val interpolator: Interpolator = AccelerateDecelerateInterpolator()
//        val durationInMs = 3000f
//        val hideMarker = false
//        handler.post(object : Runnable {
//            var elapsed: Long = 0
//            var t = 0f
//            var v = 0f
//            override fun run() {
//                // Calculate progress using interpolator
//                elapsed = SystemClock.uptimeMillis() - start
//                t = elapsed / durationInMs
//                v = interpolator.getInterpolation(t)
//                val currentPosition = LatLng(
//                    startPosition.latitude * (1 - t) + finalPosition.latitude * t,
//                    startPosition.longitude * (1 - t) + finalPosition.longitude * t)
//                myMarker.position = currentPosition
//                // myMarker.setRotation(finalPosition.getBearing());
//
//
//                // Repeat till progress is completeelse
//                if (t < 1) {
//                    // Post again 16ms later.
//                    handler.postDelayed(this, 16)
//                    // handler.postDelayed(this, 100);
//                } else {
//                    if (hideMarker) {
//                        myMarker.isVisible = false
//                    } else {
//                        myMarker.isVisible = true
//                    }
//                }
//            }
//        })
//    }
//
//    private fun sendTripRequest() {
//        putKey(requireActivity(), "fav_service_id", getKey(requireActivity(), "service_type"))
//        try {
//            Utilities.LAYOUT_VALUE = SHOW_FINDING_DRIVER_LAYOUT
//            layoutChange()
//            mMap!!.clear()
//            MapAnimator.getInstance().stopAnim()
//            /*    loadingDialog = new LoadingDialog(getActivity());
//            if (loadingDialog != null)
//                loadingDialog.showDialog();*/
//
//            // utils.PrintAPI_URL(URLHelper.SEND_TRIP_REQUEST,"date = " +selected_date.getText().toString()+ "Time =" +selected_time.getText().toString());
//
//
//                /*     try {
//                    if (booklater_status == false) {
//                        object.put("schedule_date", "");
//                        object.put("schedule_time", "");
//                    } else {
//                        object.put("schedule_date", selected_date.getText().toString());
//                        object.put("schedule_time", selected_time.getText().toString());
//                    }
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }*/
//
//                /* if (SharedHelper.getKey(getActivity(), "corporate") == null || SharedHelper.getKey(getActivity(), "corporate").isEmpty()) {
//                object.put("corporate", 0);
//            } else {
//                object.put("corporate", 1);
//            }*/
//
//                //object.put("handicap_access", SharedHelper.getKey(getActivity(), "handicap_access"));
//                // object.put("travel_pet", SharedHelper.getKey(getActivity(), "travel_pet"));
//                //object.put("station_wagon", SharedHelper.getKey(getActivity(), "station_wagon"));
//                //object.put("fixed_rate", SharedHelper.getKey(getActivity(), "fixed_rate"));
//                //object.put("handicap_access",SharedHelper.getKey(getActivity(), "handicap_access"));
//                //object.put("corporate", SharedHelper.getKey(getActivity(), "corporate"));
//
//        //    Utilities.PrintAPI_URL(URLHelper.SEND_TRIP_REQUEST, `object`.toString())
//            val jsonObjectRequest:  VolleyMultipartRequest = object : VolleyMultipartRequest(Method.POST, URLHelper.SEND_TRIP_REQUEST, Response.Listener { response ->
//                /*   if ((loadingDialog != null) && (loadingDialog.isShowing()))
//                          loadingDialog.hideDialog();*/
//                Utilities.printAPI_Response(response.toString())
//                if (response != null) {
//                    val res = String(response.data)
//                    val jsonObject = JSONObject(res)
//                    Utilities.printAPI_Response(response.toString())
//                    putKey(requireActivity(), "handicap_access", "0")
//                    putKey(requireActivity(), "travel_pet", "0")
//                    putKey(requireActivity(), "station_wagon", "0")
//                    putKey(requireActivity(), "fixed_rate", "1")
//                    putKey(requireActivity(), "corporate", "0")
//                    putKey(requireActivity(), "ladies_only", "0")
//                    putKey(requireActivity(), "booster_seat", "0")
//                    putKey(requireActivity(), "extra_message", "")
//                    putKey(requireActivity(), "service_type", "")
//                    putKey(requireActivity(), "service_type_onclick", "")
//                    putKey(requireActivity(), "distancevalue", "")
//                    putKey(requireActivity(), "timevalue", "")
//                    putKey(requireActivity(), "cardid","")
//                    booklater = false
//                    putKey(requireActivity(), "stop1_latitude", "")
//                    putKey(requireActivity(), "stop1_longitude", "")
//                    putKey(requireActivity(), "stop1_address", "")
//                    putKey(requireActivity(), "stop2_latitude", "")
//                    putKey(requireActivity(), "stop2_longitude", "")
//                    putKey(requireActivity(), "stop2_address", "")
//                    putKey(requireActivity(), "drivernote", "")
//                    putKey(requireActivity(), "corporate","0")
//                    putKey(requireActivity(), "goods","0")
//                    driver_note_added_text!!.text = ""
//                    driver_note_added!!.visibility = View.GONE
//                    add_note_to_driver!!.visibility = View.VISIBLE
//
//                    /*SharedHelper.putKey(getActivity(), "s_latitude", "");
//                          SharedHelper.putKey(getActivity(), "s_longitude","");
//                          SharedHelper.putKey(getActivity(), "s_address","");
//                          SharedHelper.putKey(getActivity(), "d_latitude","");
//                          SharedHelper.putKey(getActivity(), "d_longitude","");
//                          SharedHelper.putKey(getActivity(), "d_address","");*/
///*
//                        Intent mainIntent = new Intent(getActivity(), MainActivity.class);
//                        mainIntent.putExtra("message", response.optString("message"));
//                        startActivity(mainIntent);
//                        getActivity().overridePendingTransition(R.anim.slide_in, R.anim.slide_out);
//                        getActivity().finish();*/if (jsonObject.optString("message") == "New request Created!") {
//                        // Utilities.showCustomAlert(activity, ALERT_SUCCESS, "Message", response.optString("message").toString());
////                        Utilities.LAYOUT_VALUE = SHOW_FINDING_DRIVER_LAYOUT
////                        layoutChange()
//
//                    } else {
//                        main!!.visibility=View.VISIBLE
//                        llMapView!!.visibility=View.GONE
//                        Utilities.showCustomAlert(activity, Utilities.ALERT_SUCCESS, "Message", jsonObject.optString("message").toString())
//                        Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//                        layoutChange()
//                        mMap!!.clear()
//                        MapAnimator.getInstance().stopAnim()
//                    }
//
//                }
//            }, Response.ErrorListener { error -> /* if ((loadingDialog != null) && (loadingDialog.isShowing()))
//                        loadingDialog.hideDialog();*/
//                try {
//                    if (error is TimeoutError) {
//                        //  Toast.makeText(activity, requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                    } else if (error is NoConnectionError) {
//                        Toast.makeText(activity, requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                    } else if (error is AuthFailureError) {
//                        Toast.makeText(activity, requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                    } else if (error is ServerError) {
//                        //  Toast.makeText(activity, requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                    } else if (error is NetworkError) {
//                        Toast.makeText(activity, requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                    } else if (error is ParseError) {
//                        Toast.makeText(activity, requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                    } else {
//                        try {
//                            /* val responseBody = String(error.networkResponse.data, "utf-8")
//                             val data = JSONObject(responseBody)
//                             val errorMessage = data.optString("error")
//                             utils.showAlert(getActivity(), errorMessage)*/
//
//                            utils.showAlert(getActivity(), "Try Again Later")
//                        } catch (e: JSONException) {
//                            utils.showAlert(getActivity(), "Try Again Later")
//                        } catch (errorr: UnsupportedEncodingException) {
//                            utils.showAlert(getActivity(), "Try Again Later")
//                        }
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                override fun getParams(): MutableMap<String, String> {
//                    val params: MutableMap<String, String> = HashMap()
//                      val `object` = JSONObject()
//
//                params["s_latitude"] =  getKey(requireActivity(), "s_latitude").toString()
//                params["s_longitude"] =  getKey(requireActivity(), "s_longitude").toString()
//                params["s_address"] =  getKey(requireActivity(), "s_address").toString()
//                params["d_latitude"] =  getKey(requireActivity(), "d_latitude").toString()
//                params["d_longitude"] =  getKey(requireActivity(), "d_longitude").toString()
//                params["d_address"] =  getKey(requireActivity(), "d_address").toString()
//                params["stop1_latitude"] =  getKey(requireActivity(), "stop1_latitude").toString()
//                params["stop1_longitude"] =  getKey(requireActivity(), "stop1_longitude").toString()
//                params["stop1_address"] =  getKey(requireActivity(), "stop1_address").toString()
//                params["stop2_latitude"] =  getKey(requireActivity(), "stop2_latitude").toString()
//                params["stop2_longitude"] =  getKey(requireActivity(), "stop2_longitude").toString()
//                params["stop2_address"] =  getKey(requireActivity(), "stop2_address").toString()
//                params["service_type"] =  getKey(requireActivity(), "service_type").toString()
//              //...
//                //object.put("service_type", SharedHelper.getKey(getActivity(),""));
//                params["user_notes"] =  getKey(requireActivity(), "drivernote").toString()
//                params["message"] =  getKey(requireActivity(), "extra_message").toString()
//                params["promo_code"] =  getKey(requireActivity(), "promocode").toString()
//                params["distance"] = getKey(requireActivity(), "distancevalue").toString()
//                params["minutes"] =  getKey(requireActivity(), "timevalue").toString()
//                params["service_category"] =  getKey(requireActivity(), "service_category").toString()
//                params["package_deliver_id"] =  getKey(requireContext(),"Package_deliver_id").toString()
//                params["package_detail"] =  getKey(requireActivity(), "Task_Item_Dec").toString()
//                    params["package_type"] =  getKey(requireActivity(), "Task_Item_Name").toString()
//
//              //  `object`.put("package_image", getKey(requireActivity(), "service_category"))
//                params["receiver_mobile"] = getKey(requireActivity(), "home_contact_phoneNo").toString()
//                params["goods_loader"] = getKey(requireActivity(),"goods").toString()
//
//                /*if (SharedHelper.getKey(activity, "cashstatues").equals("card")) {
//                    object.put("payment_mode", "CARD");
//                    object.put("card_id", SharedHelper.getKey(activity, "str_card_id"));
//                } else if (SharedHelper.getKey(activity, "cashstatues").equals("wallet")) {
//                    object.put("payment_mode", "WALLET");
//                } else {
//                    object.put("payment_mode", "CASH");
//
//                }*/
//                if (getKey(requireActivity(), "handicap_access") == null || getKey(requireActivity(), "handicap_access")!!.isEmpty()) {
//                    params["handicap_access"] =  0.toString()
//                } else {
//                    params["handicap_access"] =  getKey(requireActivity(), "handicap_access").toString()
//                }
//                if (getKey(requireActivity(), "travel_pet") == null || getKey(requireActivity(), "travel_pet")!!.isEmpty()) {
//                    params["travel_pet"] =  0.toString()
//                } else {
//                    params["travel_pet"] = getKey(requireActivity(), "travel_pet").toString()
//                }
//                if (getKey(requireActivity(), "station_wagon") == null || getKey(requireActivity(), "station_wagon")!!.isEmpty()) {
//                    params["station_wagon"] =  0.toString()
//                } else {
//                    params["station_wagon"] =  getKey(requireActivity(), "station_wagon").toString()
//                }
//                if (getKey(requireActivity(), "fixed_rate") == null || getKey(requireActivity(), "fixed_rate")!!.isEmpty()) {
//                    params["fixed_rate"] = 0.toString()
//                } else {
//                    params["fixed_rate"] =  getKey(requireActivity(), "fixed_rate").toString()
//                }
//                if (getKey(requireActivity(), "ladies_only") == null || getKey(requireActivity(), "ladies_only")!!.isEmpty()) {
//                    params["ladies_only"] = 0.toString()
//                } else {
//                    params["ladies_only"] = getKey(requireActivity(), "ladies_only").toString()
//                }
//                if (getKey(requireActivity(), "booster_seat") == null || getKey(requireActivity(), "booster_seat")!!.isEmpty()) {
//                    params["booster_seat"] = 0.toString()
//                } else {
//                    params["booster_seat"] = getKey(requireActivity(), "booster_seat").toString()
//                }
//
//                //System.out.println("Corporate = " + SharedHelper.getKey(getActivity(), "booster_seat"));
//
//                //object.put("corporate", 0);
//                if (getKey(requireActivity(), "corporate") == null || getKey(requireActivity(), "corporate")!!.isEmpty() || getKey(requireActivity(), "corporate") == "0") {
//                    if(getKey(requireActivity(), "cashstatues").equals("cash")) {
//                        params["corporate"]= 0.toString()
//                        params["payment_mode"]= "CASH"
//                    }else if(getKey(requireActivity(), "cashstatues").equals("card")){
//                        params["corporate"]= 0.toString()
//                        params["card_id"]= getKey(requireActivity(), "cardid").toString()
//
//                        params["payment_mode"]="CARD"
//                    }else if(getKey(requireActivity(), "cashstatues").equals("wallet")){
//                        params["corporate"]= 0.toString()
//                        params["payment_mode"]= "WALLET"
//                    }else{
//                        params["corporate"]= 0.toString()
//                        params["payment_mode"]= "CASH"
//                    }
//
//                } else {
//                    params["corporate"]= getKey(requireActivity(), "corporate").toString()
//                    params["payment_mode"]= "CORPORATE"
//                }
//                if (booklater == false) {
//                    params["schedule_date"]= ""
//                    params["schedule_time"]= ""
//                } else {
//                    params["schedule_date"]= utils.parseDateToddMMYYY(dates!![datePicker!!.value])
//                    params["schedule_time"]= time.toString()
//                }
////                val params: MutableMap<String, VolleyMultipartRequest.DataPart> = HashMap()
//              //  params["package_image",VolleyMultipartRequest.DataPart("userImage.jpg", AppHelper.getFileDataFromDrawable(img_profile_task!!.drawable), "image/jpeg"))
//               // params["package_image",insuranceBitmap)
//                    Utilities.PrintAPI_URL(URLHelper.SEND_TRIP_REQUEST, params.toString())
//                    return params
//
//                }
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                 //   headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                 //   headers["package_image"] =VolleyMultipartRequest.DataPart("userImage.jpg", AppHelper.getFileDataFromDrawable(img_profile_task!!.drawable), "image/jpeg")
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    println("Header$headers")
//                    return headers
//                }
//
//                     @Throws(AuthFailureError::class)
//            override fun getByteData(): Map<String, DataPart> {
//                         val params: MutableMap<String, DataPart> = HashMap()
//                         if ((getKey(requireActivity(), "service_type").equals("6"))||(getKey(requireActivity(), "service_type").equals("9"))) {
//
//                             if (img_profile_task!!.drawable!=null)
//                             {
//                                 params["package_image"] = DataPart("userImage.jpg", getFileDataFromDrawable(img_profile_task!!.drawable), "image/jpeg")
//                             //    params["package_image1"] = DataPart("userImage1.jpg", getFileDataFromDrawable(img_profile_task1!!.drawable), "image/jpeg")
//                             //    params["package_image2"] = DataPart("userImage2.jpg", getFileDataFromDrawable(img_profile_task2!!.drawable), "image/jpeg")
//                                 println(DataPart("userImage.jpg", getFileDataFromDrawable(img_profile_task!!.drawable), "image/jpeg"))
//                             }
//                             if (img_profile_task1!!.drawable!=null)
//                             {
//                                // params["package_image"] = DataPart("userImage.jpg", getFileDataFromDrawable(img_profile_task!!.drawable), "image/jpeg")
//                                     params["package_image1"] = DataPart("userImage1.jpg", getFileDataFromDrawable(img_profile_task1!!.drawable), "image/jpeg")
//                                 //    params["package_image2"] = DataPart("userImage2.jpg", getFileDataFromDrawable(img_profile_task2!!.drawable), "image/jpeg")
//                                 println(DataPart("userImage.jpg", getFileDataFromDrawable(img_profile_task1!!.drawable), "image/jpeg"))
//
//                             }
//                             if (img_profile_task2!!.drawable!=null)
//                             {
//                                // params["package_image"] = DataPart("userImage.jpg", getFileDataFromDrawable(img_profile_task!!.drawable), "image/jpeg")
//                                 //    params["package_image1"] = DataPart("userImage1.jpg", getFileDataFromDrawable(img_profile_task1!!.drawable), "image/jpeg")
//                                     params["package_image2"] = DataPart("userImage2.jpg", getFileDataFromDrawable(img_profile_task2!!.drawable), "image/jpeg")
//                                 println(DataPart("userImage.jpg", getFileDataFromDrawable(img_profile_task2!!.drawable), "image/jpeg"))
//
//                             }
//
//
////                               //
//                         }
//                         return params
//            }
//
//            }
//
//
//
//
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }  catch (e: Exception) {
//            e.printStackTrace()
//        }
//    }
//
//    fun rotateMarker(marker: Marker, toRotation: Float, st: Float) {
//        val handler = Handler()
//        val start = SystemClock.uptimeMillis()
//        val duration: Long = 1555
//        val interpolator: Interpolator = LinearInterpolator()
//        handler.post(object : Runnable {
//            override fun run() {
//                val elapsed = SystemClock.uptimeMillis() - start
//                val t = interpolator.getInterpolation(elapsed.toFloat() / duration)
//                val rot = t * toRotation + (1 - t) * st
//                marker.rotation = if (-rot > 180) rot / 2 else rot
//                start_rotation = if (-rot > 180) rot / 2 else rot
//                if (t < 1.0) {
//                    // Post again 16ms later.
//                    handler.postDelayed(this, 16)
//                }
//            }
//        })
//    }
//
//    private fun showPathFromCurrentToPickup(source_lat: Double, source_lng: Double) {
//        mMap!!.clear()
//        sourceLatLng = LatLng(source_lat, source_lng)
//        destLatLng = LatLng(srcLatitude, srcLongitude)
//        val location1 = Location("")
//        location1.latitude = source_lat
//        location1.longitude = source_lng
//        val location2 = Location("")
//        location2.latitude = srcLatitude
//        location2.longitude = srcLongitude
//        val distance = (location1.distanceTo(location2) / 1000).toDouble()
//        val estimate = distance / 0.5
//        val total = estimate.toInt()
//        timetaken = if (total < 60) {
//            Log.e("time", total.toString())
//            "$total Mins "
//            //  time.setText(total + " Mins ");
//        } else {
//            val min = Integer.toString(total % 60)
//            (total / 60).toString() + " Hr" + min + " Mins"
//            //  time.setText((total / 60) + " Hr" + min + " Mins");
//        }
//        Log.e("FinalDestBefore", destLatLng.toString())
//        val url = getUrlFromCurrentToPickup(sourceLatLng!!.latitude, sourceLatLng!!.longitude, destLatLng!!.latitude, destLatLng!!.longitude)
//        val fetchUrl = FetchUrl()
//        fetchUrl.execute(url)
//    }
//
//    private fun showPathFromPickupToDrop(source_latt: Double, source_lngg: Double) {
//        val size = Point()
//        this.display!!.getSize(size)
//        val height: Int = size.y
//
//        params = llMapView!!.layoutParams
//        // String dimen =activity.getResources().getString(R.dimen._500sdp);
//        // params!!.height = requireActivity().resources.getDimensionPixelSize(R.dimen._230sdp)
//        params!!.height = (height/2).toInt()
//        llMapView!!.layoutParams = params
//
//        //        sourceLatLng = currentLatLng;
//        sourceLatLng = LatLng(source_latt, source_lngg)
//        destLatLng = LatLng(destLatitude, destLongitude)
//        stop1LatLng = LatLng(stop1Latitude, stop1Longitude)
//        stop2LatLng = LatLng(stop2Latitude, stop2Longitude)
//        if (sourceLatLng != null && destLatLng != null && stop1LatLng!!.latitude != 0.0 && stop2LatLng!!.latitude != 0.0) {
//            Utilities.print("LatLng", "Source:$sourceLatLng Destination: $destLatLng")
//            val url = getUrl(sourceLatLng!!.latitude, sourceLatLng!!.longitude, destLatLng!!.latitude, destLatLng!!.longitude, stop1LatLng!!.latitude, stop1LatLng!!.longitude, stop2LatLng!!.latitude, stop2LatLng!!.longitude)
//            val fetchUrl = FetchUrl()
//            fetchUrl.execute(url)
//        } else if (sourceLatLng != null && destLatLng != null && stop1LatLng!!.latitude != 0.0) {
//            val url = getUrl(sourceLatLng!!.latitude, sourceLatLng!!.longitude, destLatLng!!.latitude, destLatLng!!.longitude, stop1LatLng!!.latitude, stop1LatLng!!.longitude, 0.0, 0.0)
//            val fetchUrl = FetchUrl()
//            fetchUrl.execute(url)
//        } else if (sourceLatLng != null && destLatLng != null) {
//            Utilities.print("LatLng", "Source:$sourceLatLng Destination: $destLatLng")
//            val url = getUrl(sourceLatLng!!.latitude, sourceLatLng!!.longitude, destLatLng!!.latitude, destLatLng!!.longitude, 0.0, 0.0, 0.0, 0.0)
//            val fetchUrl = FetchUrl()
//            fetchUrl.execute(url)
//        }
//    }
//
//    /*  private String getUrl(double source_latitude, double source_longitude, double dest_latitude, double dest_longitude,double stop1_latitude, double stop1_longitude,double stop2_latitude, double stop2_longitude) {
//
//          // Origin of route
//          String str_origin = "origin=" + source_latitude + "," + source_longitude;
//
//          // Destination of route
//          String str_dest = "destination=" + dest_latitude + "," + dest_longitude;
//
//
//          // Sensor enabled
//          String sensor = "sensor=false";
//          String key = "key=" + getString(R.string.google_map_api);
//
//          // Building the parameters to the web service
//          String parameters = str_origin + "&" + str_dest + "&" + sensor + "&" + key;
//
//          // Output format
//          String output = "json";
//
//          // Building the url to the web service
//          String url = "https://maps.googleapis.com/maps/api/directions/" + output + "?" + parameters;
//
//
//          return url;
//      }*/
//    private fun getUrl(
//        source_latitude: Double, source_longitude: Double, dest_latitude: Double, dest_longitude: Double,
//        s1Lat: Double,
//        s1Long: Double, s2Lat: Double, s2Long: Double
//    ): String {
//
//        // Origin of route
//        val str_origin = "origin=$source_latitude,$source_longitude"
//
//        // Destination of route
//        val str_dest = "destination=$dest_latitude,$dest_longitude"
//        val waypoints1 = "waypoints=via:$s1Lat,$s1Long"
//        val waypoints2 = "|via:$s2Lat,$s2Long"
//        val sensor = "sensor=false"
//        val key = "key=" + resources.getString(R.string.google_map_api)
//        var parameters: String? = null
//        parameters = if (s1Lat == 0.0) {
//            "$str_origin&$str_dest&$sensor&$key"
//        } else if (s2Lat == 0.0) {
//            "$str_origin&$str_dest&$waypoints1&$sensor&$key"
//        } else {
//            "$str_origin&$str_dest&$waypoints1$waypoints2&$sensor&$key"
//        }
//        // String parameters = str_origin + "&"  + str_dest + "&" + sensor + "&" + key;
//        // Output format
//        val output = "json"
//
//        // Building the url to the web service
//        return "https://maps.googleapis.com/maps/api/directions/$output?$parameters"
//    }
//
//    private fun getUrlFromCurrentToPickup(
//        source_latitude: Double, source_longitude: Double, dest_latitude: Double, dest_longitude: Double
//    ): String {
//
//        // Origin of route
//        val str_origin = "origin=$source_latitude,$source_longitude"
//
//        // Destination of route
//        val str_dest = "destination=$dest_latitude,$dest_longitude"
//        val sensor = "sensor=false"
//        val key = "key=" + resources.getString(R.string.google_map_api)
//        var parameters: String? = null
//        parameters = "$str_origin&$str_dest&$sensor&$key"
//
//        // String parameters = str_origin + "&"  + str_dest + "&" + sensor + "&" + key;
//        // Output format
//        val output = "json"
//
//        // Building the url to the web service
//        return "https://maps.googleapis.com/maps/api/directions/$output?$parameters"
//    }
//
//    override fun onBackPressed(): Boolean {
//
//        return false
//    }
//
//    // Fetches data from url passed
//    private inner class FetchUrl : AsyncTask<String?, Void?, String>() {
//        protected override fun doInBackground(vararg url: String?): String {
//
//            // For storing data from web service
//            var data = ""
//            try {
//                // Fetching the data from web service
//                data = downloadUrl(url[0].toString())
//                Log.d("Background Task data", data)
//            } catch (e: Exception) {
//                Log.d("Background Task", e.toString())
//            }
//            return data
//        }
//
//        override fun onPostExecute(result: String) {
//            super.onPostExecute(result)
//            val parserTask = ParserTask()
//
//            // Invokes the thread for parsing the JSON data
//            parserTask.execute(result)
//        }
//    }
//
//    @Throws(IOException::class)
//    private fun downloadUrl(strUrl: String): String {
//        var data = ""
//        var iStream: InputStream? = null
//        var urlConnection: HttpURLConnection? = null
//        try {
//            val url = URL(strUrl)
//
//            // Creating an http connection to communicate with url
//            urlConnection = url.openConnection() as HttpURLConnection
//
//            // Connecting to url
//            urlConnection!!.connect()
//
//            // Reading data from url
//            iStream = urlConnection.inputStream
//            val br = BufferedReader(InputStreamReader(iStream))
//            val sb = StringBuffer()
//            var line: String? = ""
//            while (br.readLine().also { line = it } != null) {
//                sb.append(line)
//            }
//            data = sb.toString()
//            Log.d("downloadUrl", data)
//            br.close()
//        } catch (e: Exception) {
//            Log.d("Exception", e.toString())
//        } finally {
//            iStream!!.close()
//            urlConnection!!.disconnect()
//        }
//        return data
//    }
//
//    /**
//     * A class to parse the Google Places in JSON format
//     */
//
//    private inner class ParserTask : AsyncTask<String?, Int?, List<List<HashMap<String, String>>>?>() {
//        // Parsing the data in non-ui thread
//        override fun doInBackground(vararg jsonData: String?): List<List<HashMap<String, String>>>? {
//            val jObject: JSONObject
//
//
//            SharedHelper.putKey(activity!!,"check","0")
//            var routes: List<List<HashMap<String, String>>>? = null
//            try {
//                jObject = JSONObject(jsonData[0])
//
//                // Log.d("ParserTask", jsonData[0])
//                val parser = DataParser()
//                Log.d("ParserTask", parser.toString())
//
//                // Starts parsing data
//                routes = parser.parse(jObject)
//                var routes: JSONArray = jObject.getJSONArray("routes")
//
//                val routes1: JSONObject = routes.getJSONObject(0)
//
//                val legs: JSONArray = routes1.getJSONArray("legs")
//
//                val legs1: JSONObject = legs.getJSONObject(0)
//
//                val distance = legs1.getJSONObject("distance")
//
//                val duration = legs1.getJSONObject("duration")
//
//                val distanceText = distance.getString("text")
//
//                val  durationText = (duration.getString("value").toInt())/60
//
//
//                val splitdistance: List<String> = distanceText.split(" ")
//                SharedHelper.putKey(activity!!,"distancevalue",splitdistance[0])
//
//                SharedHelper.putKey(activity!!,"timevalue", durationText.toString())
//                SharedHelper.putKey(activity!!,"check","1")
//                Log.d("distanceText",distanceText)
//                Log.d("durationText", durationText.toString())
//                Log.d("ParserTask", "Executing routes")
//                Log.d("ParserTask", routes.toString())
//
//
//
//            } catch (e: Exception) {
//                Log.d("ParserTask", e.toString())
//                e.printStackTrace()
//               //
//            }
//            return routes
//        }
//
//        // Executes in UI thread, after the parsing process
//        override fun onPostExecute(result: List<List<HashMap<String, String>>>?) {
//
//            results = result
//            // Traversing through all the routes
//            for (i in result!!.indices)
//            {
//                points = ArrayList()
//                lineOptions = PolylineOptions()
//
//                // Fetching i-th route
//                path = result[i]
//
//                // Fetching all the points in i-th route
//                for (j in path!!.indices) {
//                    val point = path!![j]
//                    val lat = point["lat"]!!.toDouble()
//                    val lng = point["lng"]!!.toDouble()
//                    val position = LatLng(lat, lng)
//                    points!!.add(position)
//                }
//                //                mMap.clear();
//
////                MarkerOptions markerOptions_current = new MarkerOptions().title("Source").anchor(0.5f, 0.75f)
////                        .position(currentLatLng).icon(BitmapDescriptorFactory.fromResource(R.drawable.provider_location_icon));
//
//                /*      MarkerOptions markerOptions_source = new MarkerOptions().title("Source").anchor(0.5f, 0.75f)
//                        .position(sourceLatLng).icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity,R.drawable.ic_person)));
//
//
//                MarkerOptions markerOptions_dest = new MarkerOptions().title("Destination").anchor(0.5f, 0.75f)
//                        .position(destLatLng).icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity,R.drawable.ic_navigate)));*/
//
////                mMap.addMarker(markerOptions_current);
//                /*     mMap.addMarker(markerOptions_source);
//                mMap.addMarker(markerOptions_dest);*/
//
//
//                /*  if (!CurrentStatus.equalsIgnoreCase("END")) {
//                    LatLngBounds.Builder builder = new LatLngBounds.Builder();
//                    LatLngBounds bounds;
//                    builder.include(sourceLatLng);
//                    builder.include(destLatLng);
//                    bounds = builder.build();
//
//                    int width = getResources().getDisplayMetrics().widthPixels;
//                    int height = getResources().getDisplayMetrics().heightPixels;
//                    int padding = (int) (width * 0.20); // offset from edges of the map 10% of screen
////                                int padding = 150; // offset from edges of the map in pixels
//                    CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, padding);
//
//                    mMap.moveCamera(cu);
//                }*/
//
//
//                if (!CurrentStatus.equals("END", ignoreCase = true) || !CurrentStatus.equals("DROPPED", ignoreCase = true)) {
//                    mMap!!.clear()
//                    if (stop1LatLng != null) {
//                        if (stop1LatLng!!.latitude != 0.0) {
//                            if (stop1Marker != null) stop1Marker!!.remove()
//                            val hs1 = 30
//                            val ws1 = 30
//                            val bs1 = activity!!.resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                            val bbs1 = bs1.bitmap
//                            val ss1 = Bitmap.createScaledBitmap(bbs1, ws1, hs1, false)
//                            //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                            val s1Marker = MarkerOptions()
//                                .anchor(0.5f, 0.75f)
//                                .position(stop1LatLng!!).draggable(true)
//                                .icon(BitmapDescriptorFactory.fromBitmap(ss1))
//                            myMarker = mMap!!.addMarker(s1Marker)
//                            stop1Marker = mMap!!.addMarker(s1Marker)
//                        }
//                    }
//                    if (stop2LatLng != null) {
//                        if (stop2LatLng!!.latitude != 0.0) {
//                            if (stop2Marker != null) stop2Marker!!.remove()
//                            val hs2 = 30
//                            val ws2 = 30
//                            val bs2 = activity!!.resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                            val bbs2 = bs2.bitmap
//                            val ss2 = Bitmap.createScaledBitmap(bbs2, ws2, hs2, false)
//                            //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                            val s2Marker = MarkerOptions()
//                                .anchor(0.5f, 0.75f)
//                                .position(stop2LatLng!!).draggable(true)
//                                .icon(BitmapDescriptorFactory.fromBitmap(ss2))
//                            myMarker = mMap!!.addMarker(s2Marker)
//                            stop2Marker = mMap!!.addMarker(s2Marker)
//                        }
//                    }
//                    if (CurrentStatus == "STARTED") {
//                        if (sourceMarker != null) sourceMarker!!.remove()
//
//
//                        /*     int hs2 = 50;
//                        int ws2 = 50;
//                        BitmapDrawable bs2 = (BitmapDrawable) getResources().getDrawable(R.drawable.provider_location_icon);
//                        Bitmap bbs2 = bs2.getBitmap();
//                        Bitmap ss2 = Bitmap.createScaledBitmap(bbs2, ws2, hs2, false);
//                        //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                        MarkerOptions currentMarkerOptionss = new MarkerOptions()
//                                .anchor(0.5f, 0.75f)
//                                .position(sourceLatLng).draggable(true)
//                                .icon(BitmapDescriptorFactory.fromBitmap(ss2));*/
//                        val currentMarkerOptionss = MarkerOptions().anchor(0.5f, 0.5f)
//                            .position(sourceLatLng!!).draggable(true)
//                            .icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.provider_location_icon)))
//                        // currentMarker = mMap.addMarker(currentMarkerOptionss);
//                        sourceMarker = mMap!!.addMarker(currentMarkerOptionss)
//                        val markerWindowView = CustomInfoWindowAdapter(getActivity(), timetaken)
//                        mMap!!.setInfoWindowAdapter(markerWindowView)
//                        sourceMarker!!.showInfoWindow()
//                        // if (CurrentStatus.equals("ARRIVED")) {
//
//                        // }
//
//
//                        //   if (LiveTracking != true) {
//                        if (destinationMarker != null) destinationMarker!!.remove()
//                        val destMarker = MarkerOptions().title("Destination").anchor(0.5f, 0.75f)
//                            .position(destLatLng!!).icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.ic_person)))
//                        //  currentMarker = mMap.addMarker(destMarker);
//                        destinationMarker = mMap!!.addMarker(destMarker)
//                        mMap!!.uiSettings.isMapToolbarEnabled = false
//
//
//                    } else if (CurrentStatus == "ARRIVED") {
//                        /*    if (sourceMarker != null)
//                            sourceMarker.remove();
//                        MarkerOptions currentMarkerOptionss = new MarkerOptions().anchor(0.5f, 0.5f)
//                                .position(sourceLatLng).draggable(true)
//                                .icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity,R.drawable.provider_location_icon)));
//                        // currentMarker = mMap.addMarker(currentMarkerOptionss);
//                        sourceMarker = mMap.addMarker(currentMarkerOptionss);*/
//                    } else if (CurrentStatus == "PICKEDUP")
//                    {
//                        if (sourceMarker != null) sourceMarker!!.remove()
//                        /*    int hs2 = 50;
//                        int ws2 = 50;
//                        BitmapDrawable bs2 = (BitmapDrawable) getResources().getDrawable(R.drawable.provider_location_icon);
//                        Bitmap bbs2 = bs2.getBitmap();
//                        Bitmap ss2 = Bitmap.createScaledBitmap(bbs2, ws2, hs2, false);
//                        //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                        MarkerOptions currentMarkerOptionss = new MarkerOptions()
//                                .anchor(0.5f, 0.75f)
//                                .position(sourceLatLng).draggable(true)
//                                .icon(BitmapDescriptorFactory.fromBitmap(ss2));*/
//                        val currentMarkerOptionss = MarkerOptions().anchor(0.5f, 0.5f)
//                            .position(sourceLatLng!!).draggable(true)
//                            .icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.provider_location_icon)))
//                        // currentMarker = mMap.addMarker(currentMarkerOptionss);
//                        sourceMarker = mMap!!.addMarker(currentMarkerOptionss)
//
//                        /*             if (sourceMarker != null)
//                            sourceMarker.remove();
//
//                        MarkerOptions currentMarkerOptionss = new MarkerOptions().title("Source").anchor(0.5f, 0.75f)
//                                .position(sourceLatLng).icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.ic_person)));
//
//                        sourceMarker = mMap.addMarker(currentMarkerOptionss);*/
//
//                        /*  CustomInfoWindowAdapter markerWindowView = new CustomInfoWindowAdapter(getActivity());
//                    mMap.setInfoWindowAdapter(markerWindowView);
//                    sourceMarker.showInfoWindow();*/
//
//
//                        //   if (LiveTracking != true) {
//                        if (destinationMarker != null) destinationMarker!!.remove()
//                        val hd2 = 30
//                        val wd2 = 30
//                        val bd2 = resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                        val bbd2 = bd2.bitmap
//                        val sd2 = Bitmap.createScaledBitmap(bbd2, wd2, hd2, false)
//                        //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                        val destMarker = MarkerOptions()
//                            .anchor(0.5f, 0.75f)
//                            .position(destLatLng!!).draggable(true)
//                            .icon(BitmapDescriptorFactory.fromBitmap(sd2))
//                        // currentMarker = mMap.addMarker(destMarker);
//                        destinationMarker = mMap!!.addMarker(destMarker)
//                        mMap!!.uiSettings.isMapToolbarEnabled = false
//
//
//
//                    } else {
//
//
//                        if (sourceMarker != null) sourceMarker!!.remove()
//                        val currentMarkerOptionss = MarkerOptions().title("Source").anchor(0.5f, 0.75f)
//                            .position(sourceLatLng!!).icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.ic_person)))
//                        sourceMarker = mMap!!.addMarker(currentMarkerOptionss)
//
//                        /*  CustomInfoWindowAdapter markerWindowView = new CustomInfoWindowAdapter(getActivity());
//                    mMap.setInfoWindowAdapter(markerWindowView);
//                    sourceMarker.showInfoWindow();*/
//
//
//                        //   if (LiveTracking != true) {
//                        if (destinationMarker != null) destinationMarker!!.remove()
//                        val hd2 = 30
//                        val wd2 = 30
//                        val bd2 = resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                        val bbd2 = bd2.bitmap
//                        val sd2 = Bitmap.createScaledBitmap(bbd2, wd2, hd2, false)
//                        //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                        val destMarker = MarkerOptions()
//                            .anchor(0.5f, 0.75f)
//                            .position(destLatLng!!).draggable(true)
//                            .icon(BitmapDescriptorFactory.fromBitmap(sd2))
//                        // currentMarker = mMap.addMarker(destMarker);
//                        destinationMarker = mMap!!.addMarker(destMarker)
//                        val builder = LatLngBounds.Builder()
//                        builder.include(sourceMarker!!.getPosition())
//                        builder.include(destinationMarker!!.getPosition())
//                        if (stop1Marker != null) {
//                            builder.include(stop1Marker!!.position)
//                        }
//                        if (stop2Marker != null) {
//                            builder.include(stop2Marker!!.position)
//                        }
//                        val bounds = builder.build()
//                        val width = resources.displayMetrics.widthPixels
//                        val height = resources.displayMetrics.heightPixels
//                        val padding = (width * 0.20).toInt()
//                        val cu = CameraUpdateFactory.newLatLngBounds(bounds, padding)
//                        mMap!!.animateCamera(cu)
//                        mMap!!.uiSettings.isMapToolbarEnabled = false
//
//
//                        // Adding all the points in the route to LineOptions
//
//                        serviceList
//
//                    }
//                }
//
//
//
//
//                // Adding all the points in the route to LineOptions
//                lineOptions!!.addAll(points)
//                lineOptions!!.width(5f)
//                lineOptions!!.color(Color.BLACK)
//                lineOptions!!.startCap(SquareCap())
//                lineOptions!!.endCap(SquareCap())
//                lineOptions!!.jointType(JointType.ROUND)
//                Log.d("onPostExecute", "onPostExecute lineoptions decoded")
//            }
//           if (getKey(context!!,"check").equals("0")){
//               if ((CurrentStatus == "") || (CurrentStatus == " ")){
//                   Log.d("onPostExecute", "without Polylines drawn")
//                   mMap!!.clear()
//                   stop1_lat = ""
//                   stop1_lng = ""
//                   stop2_lat = ""
//                   stop2_lng = ""
//                   stop2LatLng = null
//                   stop1LatLng = null
//                   if (mMap != null) {
//                       MapAnimator.getInstance().stopAnim()
//                   }
//                   mMap!!.clear()
//                   hidetriplayout()
//                   frmSource!!.setText(getKey(requireActivity(), "s_address"))
//                   source_lat = getKey(requireActivity(), "s_latitude")
//                   source_lng = getKey(requireActivity(), "s_longitude")
//                   imgMenu!!.visibility = View.VISIBLE
////                Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT_EXPANDED
////                layoutChange()
//                   stop1address!!.setText("")
//                   ll_stop_one!!.visibility = View.GONE
//                   stop2address!!.setText("")
//                   ll_stop_two!!.visibility = View.GONE
//                   ll_pickup!!.visibility = View.VISIBLE
//                   putKey(requireActivity(), "stop1_latitude", "")
//                   putKey(requireActivity(), "stop1_longitude", "")
//                   putKey(requireActivity(), "stop1_address", "")
//                   putKey(requireActivity(), "stop2_latitude", "")
//                   putKey(requireActivity(), "stop2_longitude", "")
//                   putKey(requireActivity(), "stop2_address", "")
//                   //  mapfocus()
//                   main!!.visibility = View.VISIBLE
//                   bottom_sheet!!.visibility = View.GONE
//                   llMapView!!.visibility = View.GONE
//                   mapfocus?.visibility = View.GONE
//                   showCustomAlert(activity!!, Utilities.ALERT_WARNING, "UnicoDel", getString(R.string.no_avaliable_service))
//               }
//           }
//            // Drawing polyline in the Google Map for the i-th route
//            if (lineOptions != null && points != null) {
//                mMap!!.addPolyline(lineOptions)
//
//
//                //   startAnim(points);
//            } else {
//              //  Toast.makeText(context!!,""+CurrentStatus,Toast.LENGTH_SHORT).show()
//            if (CurrentStatus == ""){
//                Log.d("onPostExecute", "without Polylines drawn")
//                mMap!!.clear()
//                stop1_lat = ""
//                stop1_lng = ""
//                stop2_lat = ""
//                stop2_lng = ""
//                stop2LatLng = null
//                stop1LatLng = null
//                if (mMap != null) {
//                    MapAnimator.getInstance().stopAnim()
//                }
//                mMap!!.clear()
//                hidetriplayout()
//                frmSource!!.setText(getKey(requireActivity(), "s_address"))
//                source_lat = getKey(requireActivity(), "s_latitude")
//                source_lng = getKey(requireActivity(), "s_longitude")
//                imgMenu!!.visibility = View.VISIBLE
////                Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT_EXPANDED
////                layoutChange()
//                stop1address!!.setText("")
//                ll_stop_one!!.visibility = View.GONE
//                stop2address!!.setText("")
//                ll_stop_two!!.visibility = View.GONE
//                ll_pickup!!.visibility = View.VISIBLE
//                putKey(requireActivity(), "stop1_latitude", "")
//                putKey(requireActivity(), "stop1_longitude", "")
//                putKey(requireActivity(), "stop1_address", "")
//                putKey(requireActivity(), "stop2_latitude", "")
//                putKey(requireActivity(), "stop2_longitude", "")
//                putKey(requireActivity(), "stop2_address", "")
//              //  mapfocus()
//                main!!.visibility=View.VISIBLE
//                bottom_sheet!!.visibility=View.GONE
//                llMapView!!.visibility=View.GONE
//                mapfocus?.visibility=View.GONE
//                showCustomAlert(activity!!, Utilities.ALERT_WARNING, "Unicodel", getString(R.string.no_avaliable_service))
//
//                //  putKey(requireActivity(), "fromexit", "fromexit")
////                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
////                BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
////
////                showCustomAlert(activity!!, Utilities.ALERT_WARNING, "Unico Taxi", getString(R.string.no_avaliable_service))
//            }}
//        }
//    }
//    private fun callFrage(fragment: Fragment, aBackStackName: String) {
//        try {
//            (getActivity() as MainActivity?)!!.loadFragment(fragment, aBackStackName)
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
//    }
//
//    fun showCustomAlert(context: Context, msg_type: Int, title: String?, desc: String?) {
//// public void showCustomAlert(Context context,String msg_type,String msg,String desc){
//        val builder = androidx.appcompat.app.AlertDialog.Builder(context)
//        // Get the layout inflater
//        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
//        val layout = inflater.inflate(R.layout.layout_custom_alert, null)
//        builder.setCancelable(false)
//        builder.setView(layout)
//        builder.create()
//        val alertDialog = builder.create()
//        val imageView = layout.findViewById<View>(R.id.alert_image) as ImageView
//        val alert_title = layout.findViewById<View>(R.id.alert_title) as NTBoldTextView
//        val alert_desc = layout.findViewById<View>(R.id.alert_desc) as NTTextView
//        val btnOk = layout.findViewById<View>(R.id.btnOk) as NTBoldTextView
//        var res: Drawable? = null
//        when (msg_type) {
//            Utilities.ALERT_ERROR -> {
//                alert_title.setTextColor(context.resources.getColor(R.color.red))
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                    res = context.getDrawable(R.drawable.icon_error)
//                }
//            }
//            Utilities.ALERT_WARNING -> {
//                alert_title.setTextColor(context.resources.getColor(R.color.quantum_yellow))
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                    res = context.getDrawable(R.drawable.icon_warning)
//                }
//            }
//            Utilities.ALERT_SUCCESS -> {
//                alert_title.setTextColor(context.resources.getColor(R.color.green))
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                    res = context.getDrawable(R.drawable.icon_success)
//                }
//            }
//        }
//        imageView.setImageDrawable(res)
//
//        /* Glide.with(this)
//                .load("IMAGE URL HERE")
//                .into(imageView);
//*/alert_title.text = title
//        alert_desc.text = desc
//        btnOk.setOnClickListener { alertDialog.dismiss() }
//        alertDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        alertDialog.window!!.attributes.windowAnimations = R.style.dialog_animation
//        // alertDialog.getWindow().addFlags(WindowManager.LayoutParams.DIM_AMOUNT_CHANGED);
//        alertDialog.window!!.setBackgroundDrawableResource(android.R.color.transparent)
//        alertDialog.show()
//    }
//
//    /*       TextView dynaText = new TextView(activity);
//
//                       dynaText.setText(response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                       dynaText.setTextSize(activity.getResources().getDimension(R.dimen._10sdp));
//                       dynaText.setBackground(activity.getResources().getDrawable(R.drawable.border_stroke_gray));
//                       dynaText.setTag("" + response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                       dynaText.setClickable(true);
//                       dynaText.setGravity(Gravity.CENTER_HORIZONTAL);
//                       dynaText.setPadding(0, (i * 30), 0, 0);
//
//                       notes_layout.addView(dynaText);
//                       dynaText.setOnClickListener(new View.OnClickListener() {
//                           @Override
//                           public void onClick(View v) {
//
//                               Toast.makeText(activity, "TextView Clicked : "+v.getTag(),
//                                       Toast.LENGTH_SHORT).show();
//                           }
//                       });*/
//    // mChipView.setText(response.optJSONArray("message").optJSONObject(i).optString("notes"));
//    //  chip_group.addView(mChipView);
//    private val driverNotes: Unit
//        private get() {
//            loadingDialog = LoadingDialog(requireActivity())
//            if (loadingDialog != null) loadingDialog!!.showDialog()
//            Utilities.PrintAPI_URL(URLHelper.DRIVER_NOTE, "GET")
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URLHelper.DRIVER_NOTE, null, Response.Listener { response ->
//                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                Utilities.printAPI_Response(response.toString())
//                tags = ArrayList()
//                for (i in 0 until response.optJSONArray("message").length()) {
//                    if (!tags!!.contains(response.optJSONArray("message").optJSONObject(i).optString("notes"))) {
//                        tags!!.add(response.optJSONArray("message").optJSONObject(i).optString("notes"))
//                    }
//                    /*       TextView dynaText = new TextView(activity);
//
//                         dynaText.setText(response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                         dynaText.setTextSize(activity.getResources().getDimension(R.dimen._10sdp));
//                         dynaText.setBackground(activity.getResources().getDrawable(R.drawable.border_stroke_gray));
//                         dynaText.setTag("" + response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                         dynaText.setClickable(true);
//                         dynaText.setGravity(Gravity.CENTER_HORIZONTAL);
//                         dynaText.setPadding(0, (i * 30), 0, 0);
//
//                         notes_layout.addView(dynaText);
//                         dynaText.setOnClickListener(new View.OnClickListener() {
//                             @Override
//                             public void onClick(View v) {
//
//                                 Toast.makeText(activity, "TextView Clicked : "+v.getTag(),
//                                         Toast.LENGTH_SHORT).show();
//                             }
//                         });*/
//                    // mChipView.setText(response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                }
//                chip_group!!.removeAllViews()
//                setCategoryChips((tags as ArrayList<String?>?)!!)
//                //  chip_group.addView(mChipView);
//            }, Response.ErrorListener { error ->
//                if (loadingDialog != null && loadingDialog!!.isShowing()) loadingDialog!!.hideDialog()
//                try {
//                    if (error is TimeoutError) {
//                        //  Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                    } else if (error is NoConnectionError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                    } else if (error is AuthFailureError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                    } else if (error is ServerError) {
//                        // Toast.makeText(getActivity(), requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                    } else if (error is NetworkError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                    } else if (error is ParseError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                    } else {
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }/* if ((loadingDialog != null) && (loadingDialog.isShowing()))
//                    loadingDialog.hideDialog();*//*       TextView dynaText = new TextView(activity);
//
//                    dynaText.setText(response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                    dynaText.setTextSize(activity.getResources().getDimension(R.dimen._10sdp));
//                    dynaText.setBackground(activity.getResources().getDrawable(R.drawable.border_stroke_gray));
//                    dynaText.setTag("" + response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                    dynaText.setClickable(true);
//                    dynaText.setGravity(Gravity.CENTER_HORIZONTAL);
//                    dynaText.setPadding(0, (i * 30), 0, 0);
//
//                    notes_layout.addView(dynaText);
//                    dynaText.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//
//                            Toast.makeText(activity, "TextView Clicked : "+v.getTag(),
//                                    Toast.LENGTH_SHORT).show();
//                        }
//                    });*/
//
//    // mChipView.setText(response.optJSONArray("message").optJSONObject(i).optString("notes"));
//    //  chip_group.addView(mChipView);
///* if ((loadingDialog != null) && (loadingDialog.isShowing()))
//                    loadingDialog.hideDialog();*/
//    // utils.printAPI_Response(response.toString());
//    //loadingDialog = new LoadingDialog(getActivity());
//    /* if (loadingDialog != null)
//            loadingDialog.showDialog();
//*/
//    private val userRatingText: Unit
//        private get() {
//            //loadingDialog = new LoadingDialog(getActivity());
//            /* if (loadingDialog != null)
//                    loadingDialog.showDialog();
//        */
//            Utilities.PrintAPI_URL(URLHelper.USER_RATING_COMMENTS, "GET")
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URLHelper.USER_RATING_COMMENTS, null, Response.Listener { response ->
//                /* if ((loadingDialog != null) && (loadingDialog.isShowing()))
//                                   loadingDialog.hideDialog();*/
//                // utils.printAPI_Response(response.toString());
//                commenttags = ArrayList()
//                for (i in 0 until response.optJSONArray("message").length()) {
//                    if (!commenttags!!.contains(response.optJSONArray("message").optJSONObject(i).optString("ratings"))) {
//                        commenttags!!.add(response.optJSONArray("message").optJSONObject(i).optString("ratings"))
//                    }
//                    /*       TextView dynaText = new TextView(activity);
//
//                         dynaText.setText(response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                         dynaText.setTextSize(activity.getResources().getDimension(R.dimen._10sdp));
//                         dynaText.setBackground(activity.getResources().getDrawable(R.drawable.border_stroke_gray));
//                         dynaText.setTag("" + response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                         dynaText.setClickable(true);
//                         dynaText.setGravity(Gravity.CENTER_HORIZONTAL);
//                         dynaText.setPadding(0, (i * 30), 0, 0);
//
//                         notes_layout.addView(dynaText);
//                         dynaText.setOnClickListener(new View.OnClickListener() {
//                             @Override
//                             public void onClick(View v) {
//
//                                 Toast.makeText(activity, "TextView Clicked : "+v.getTag(),
//                                         Toast.LENGTH_SHORT).show();
//                             }
//                         });*/
//                    // mChipView.setText(response.optJSONArray("message").optJSONObject(i).optString("notes"));
//                }
//                chip_group_comment!!.removeAllViews()
//                setCategoryChipComments((commenttags as ArrayList<String?>?)!!)
//                //  chip_group.addView(mChipView);
//            }, Response.ErrorListener { error -> /* if ((loadingDialog != null) && (loadingDialog.isShowing()))
//                            loadingDialog.hideDialog();*/
//                try {
//                    if (error is TimeoutError) {
//                        //  Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//                    } else if (error is NoConnectionError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//                    } else if (error is AuthFailureError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//                    } else if (error is ServerError) {
//                        //  Toast.makeText(getActivity(), requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//                    } else if (error is NetworkError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//                    } else if (error is ParseError) {
//                        Toast.makeText(getActivity(), requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//                    } else {
//                    }
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = "en"
//                    headers["Content-Type"] = "application/json"
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }
//
//    fun clearTripStatus(cancelled_by: String?, tripid: String,reason:String) {
//        main!!.visibility=View.VISIBLE
//        llMapView!!.visibility=View.GONE
//        when (cancelled_by) {
//            "DISPATCHER" -> Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, resources.getString(R.string.app_name), resources.getString(R.string.reject_despatcher))
//            "PROVIDER" -> Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, resources.getString(R.string.app_name), reason)
//            "USER" -> Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, resources.getString(R.string.app_name), resources.getString(R.string.you_cancel_ride))
//            "NONE" -> Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, resources.getString(R.string.app_name), reason)
//            "REJECTED" -> Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, resources.getString(R.string.app_name), resources.getString(R.string.reject_driver))
//            else -> Utilities.showCustomAlert(getActivity(), Utilities.ALERT_WARNING, resources.getString(R.string.app_name), resources.getString(R.string.cancel_ridee))
//        }
//        val `object` = JSONObject()
//        try {
//            `object`.put("request_id", tripid)
//        } catch (e: JSONException) {
//            e.printStackTrace()
//        }
//        Utilities.PrintAPI_URL(URLHelper.CLEAR_STATUS, "GET")
//        println("PassengerAPI Header: " + "X-Requested-With : XMLHttpRequest " + "Authorization : " + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token"))
//        val jsonArrayRequest: JsonArrayRequest = object : JsonArrayRequest(URLHelper.CLEAR_STATUS + "request_id=" + tripid, Response.Listener { response ->
//            Utilities.printAPI_Response(response.toString())
//            SharedHelper.putKey(requireContext(),"service_category","")
//            SharedHelper.putKey(requireContext(),"Package_deliver_id","")
//            SharedHelper.putKey(requireContext(),"Task_Item_Name","")
//            SharedHelper.putKey(requireContext(),"Task_Item_Dec","")
//            SharedHelper.putKey(requireContext(),"package_image","")
//            SharedHelper.putKey(requireContext(),"home_contact_phoneNo","")
//            SharedHelper.putKey(requireContext(),"invoice","")
//            ll_totalFair!!.visibility= View.GONE
//            img_profile_task!!.setImageDrawable(null)
//            img_profile_task1!!.setImageDrawable(null)
//            img_profile_task2!!.setImageDrawable(null)
//            /*   val i = Intent(activity, MainActivity::class.java)
//               startActivity(i)*/
//
//
//            /*              // hidetriplayout();
//
//                  if (mMap != null) {
//                      MapAnimator.getInstance().stopAnim();
//                  }
//                  mMap.clear();
//                  LAYOUT_VALUE = SHOW_LOCATION_LAYOUT;*/
//            homeBottomsheet!!.visibility=View.GONE
//            databaseReference!!.removeEventListener(valueEventListener!!)
//
//            ridedatabaseReference!!.removeEventListener(valueEventListener!!)
//
//
//            llOnTrip!!.visibility = View.GONE
//            countstarted = 0
//            countpicked = 0
//            droppedcount = 0
//            providerfinalRating!!.rating = 5.0f
//            selectedRating = "5".toInt()
//            lnrWaitingForProviders!!.visibility=View.GONE
//            llOnTrip!!.visibility = View.GONE
//            llOnTrip_invoice!!.visibility = View.GONE
//            llRating!!.visibility = View.GONE
//            main!!.visibility=View.VISIBLE
//            llMapView!!.visibility=View.GONE
//            bottom_sheet!!.visibility=View.GONE
//            llMapView!!.visibility=View.GONE
//            mapfocus?.visibility=View.GONE
//          //  Utilities.LAYOUT_VALUE = SHOW_LOCATION_LAYOUT
//            // layoutChange()
//            params = llMapView!!.layoutParams
//            params!!.height = ViewGroup.LayoutParams.MATCH_PARENT
//            llMapView!!.layoutParams = params
//            txt_source_view!!.text = ""
//            txt_dest_view!!.text = ""
//            mapfocus!!.visibility = View.GONE
//            lnrSearch!!.visibility = View.GONE
//            sourceMarker!!.remove()
//            if (mMap != null) {
//                MapAnimator.getInstance().stopAnim()
//            }
//            mMap!!.clear();
//
//          //  mapfocus();
//            val gps = GPSTracker(requireActivity())
//
//            val cal = Calendar.getInstance(Locale.getDefault())
//
//            val sunHeight: Double = SolarCalulations.CalculateSunHeight(gps.latitude, gps.longitude, cal)
//            if (sunHeight > 0) { //daylight mode
//                txt_welcome!!.text = requireActivity().resources.getString(R.string.good_morning) + getKey(requireActivity(), "user_name")
//            } else if (sunHeight < 0 && sunHeight >= -6) { //civil dusk
//                txt_welcome!!.text = requireActivity().resources.getString(R.string.good_noon) + getKey(requireActivity(), "user_name")
//            } else if (sunHeight < -6) { //night mode
//                txt_welcome!!.text =  requireActivity().resources.getString(R.string.good_eve) + getKey(requireActivity(), "user_name")
//            }
//            //  llbottomsheet!!.visibility = View.VISIBLE
//            imgMenu!!.visibility = View.VISIBLE
//            // SharedHelper.putKey(activity,"fromexit","fromexit");
////            BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).peekHeight = requireActivity().resources.getDimensionPixelSize(R.dimen._250sdp)
////            BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_COLLAPSED
////            // BottomSheetBehavior.from(rootview.findViewById(R.id.bottom_sheet)).setPeekHeight(activity.getResources().getDimensionPixelSize(R.dimen._220sdp));
//
//            // mapfocus();
//
//        }, Response.ErrorListener { error -> //                if ((loadingDialog != null)&& (loadingDialog.isShowing()))
////                    loadingDialog.hideDialog();
//            var json: String? = null
//            var Message: String
//            val response = error.networkResponse
//            if (response != null && response.data != null) {
//                try {
//                    val errorObj = JSONObject(String(response.data))
//                    println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                    if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                        try {
//                            Utilities.commonAlert(activity, errorObj.optString("message"))
//                        } catch (e: Exception) {
//                            Utilities.commonAlert(activity, getString(R.string.something_went_wrong))
//                        }
//                    } else if (response.statusCode == 401) {
//                    } else if (response.statusCode == 422) {
//                        json = NTApplication.trimMessage(String(response.data))
//                        if (json !== "" && json != null) {
//                            Utilities.commonAlert(activity, json)
//                        } else {
//                            Utilities.commonAlert(activity, getString(R.string.please_try_again))
//                        }
//                    } else if (response.statusCode == 503) {
//                        Utilities.commonAlert(activity, getString(R.string.server_down))
//                    } else {
//                        Utilities.commonAlert(activity, getString(R.string.please_try_again))
//                    }
//                } catch (e: Exception) {
//                    Utilities.commonAlert(activity, getString(R.string.something_went_wrong))
//                }
//            } else {
//                if (error is NoConnectionError) {
//                    Utilities.commonAlert(activity, getString(R.string.oops_connect_your_internet))
//                } else if (error is NetworkError) {
//                    Utilities.commonAlert(activity, getString(R.string.oops_connect_your_internet))
//                } else if (error is TimeoutError) {
//                }
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = getKey(requireActivity(), "lang")!!
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "" + getKey(requireActivity(), "token_type") + " " + getKey(requireActivity(), "access_token")
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonArrayRequest)
//    }
//
//    fun paymentmode() {
//        txt_personal_corporate!!.text = "Cash"
//    }
//
//    fun showAlert(context: Context?, message: String?) {
//        try {
//            val builder = androidx.appcompat.app.AlertDialog.Builder(requireContext())
//            val inflater = requireContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
//            builder.setMessage(message)
//                .setTitle(requireContext().getString(R.string.app_name))
//                .setCancelable(true)
//                .setIcon(R.mipmap.ic_launcher)
//                .setPositiveButton("OK") { dialog, id ->
//                    dialog.dismiss()
//                    corporate_personal_switch!!.toggle()
//                    putKey(requireActivity(), "corporate", "0")
//                    img_personal!!.background = requireActivity().getDrawable(R.drawable.selected_corporate_personal)
//                    img_corporate!!.background = requireActivity().getDrawable(R.drawable.selected_service_type)
//                    txt_personal_corporate!!.text = requireActivity().resources.getString(R.string.personal)
//                    ic_arrow!!.visibility = View.VISIBLE
//                    // txt_personal_corporate.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_arrow_forward_ios_24, 0);
//                    txt_personal_corporate!!.isEnabled = true
//                    txt_paymode_mode!!.visibility = View.VISIBLE
//                }
//            val alert = builder.create()
//            alert.show()
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
//    }
//
//    fun hidekeyboard() {
//        // Check if no view has focus:
//        val view = requireActivity().currentFocus
//        if (view != null) {
//            inputManager!!.hideSoftInputFromWindow(view.windowToken, InputMethodManager.HIDE_NOT_ALWAYS)
//        }
//        /*  InputMethodManager in = (InputMethodManager)activity.getSystemService(Context.INPUT_METHOD_SERVICE);
//        in.hideSoftInputFromWindow(activity.getCurrentFocus().getApplicationWindowToken(), 0);*/
//    }
//
//    private fun getstopsdesc() {
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URLHelper.GET_STOPS_DESC, null, Response.Listener { response ->
//            if (response != null) {
//                Utilities.printAPI_Response(response.toString())
//                if (response.optString("success") == "1") {
//                    txt_stop_title!!.text = response.optString("stop_title")
//                    txt_stop_desc!!.text = response.optString("stop_description")
//                    txt_stop_desc!!.movementMethod = ScrollingMovementMethod()
//                }
//            } else {
//            }
//        }, Response.ErrorListener { error ->
//            try {
//                Utilities.commonAlert(getActivity(), error.toString())
//            } catch (e: Exception) {
//                e.printStackTrace()
//                Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = getKey(requireActivity(), "lang")!!
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "Bearer " + getKey(requireActivity(), "access_token")
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//    }
//
//    private val tips: Unit
//        private get() {
//            val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URLHelper.GET_TIPS, null, Response.Listener { response ->
//                if (response != null) {
//                    if (response.optString("success") == "1") {
//                        if (response.optString("tips_0") == "0") {
//                            notip!!.text = "No tip"
//                            str_notip = "0"
//                        } else {
//                            notip!!.text = response.optString("currency") + " " + response.optString("tips_0")
//                            str_notip = response.optString("tips_0")
//                        }
//                        tip1!!.text = response.optString("currency") + " " + response.optString("tips_1")
//                        tip2!!.text = response.optString("currency") + " " + response.optString("tips_2")
//                        tip3!!.text = response.optString("currency") + " " + response.optString("tips_3")
//                        tip4!!.text = response.optString("currency") + " " + response.optString("tips_4")
//                        str_tip1 = response.optString("tips_1")
//                        str_tip2 = response.optString("tips_2")
//                        str_tip3 = response.optString("tips_3")
//                        str_tip4 = response.optString("tips_4")
//
//                        if(response.optString("fav_driver").equals("1")){
//                            add_to_fav!!.setText("Favorited")
//                            add_to_fav!!.setBackground(requireActivity().getDrawable(R.drawable.rounded_button_primary_pink))
//                            // add_to_fav!!.isEnabled==false
//                            add_to_fav!!.setOnClickListener(null)
//                        }else{
//                            add_to_fav!!.setText("Add to favorites")
//                            add_to_fav!!.setBackground(requireActivity().getDrawable(R.drawable.rounded_button_primary_blue))
//                            add_to_fav!!.setOnClickListener(this)
//                        }
//                    }
//                } else {
//                }
//            }, Response.ErrorListener { error ->
//                try {
//                    Utilities.commonAlert(getActivity(), error.toString())
//                } catch (e: Exception) {
//                    e.printStackTrace()
//                    Toast.makeText(getActivity(), resources.getString(R.string.something_went_wrong), Toast.LENGTH_LONG).show()
//                }
//            }) {
//                @Throws(AuthFailureError::class)
//                override fun getHeaders(): Map<String, String> {
//                    val headers = HashMap<String, String>()
//                    headers["X-localization"] = getKey(requireActivity(), "lang")!!
//                    headers["X-Requested-With"] = "XMLHttpRequest"
//                    headers["Authorization"] = "Bearer " + getKey(requireActivity(), "access_token")
//                    return headers
//                }
//            }
//            NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//        }
//
//    fun showErrorLayout(type: String) {
//        if (type == "INTERNET") {
//            Utilities.displayNetworkerrorFragment(activity, Utilities.ENABLE_NETWORK)
//        }
//    }
//
//    private fun GetEmergencyContactList() {
//        /*  loadingDialog.showDialog();*/
//        val `object` = JSONObject()
//        Utilities.PrintAPI_URL(URLHelper.EMERGENCY_CONTACT_LIST, "GET")
//        val jsonArrayRequest: JsonArrayRequest = object : JsonArrayRequest(URLHelper.EMERGENCY_CONTACT_LIST, Response.Listener { response ->
//            Utilities.printAPI_Response(response.toString())
//            /*  loadingDialog.hideDialog();*/
//            var phoneNo: String? = null
//            var name: String? = null
//            try {
//                contactList.clear()
//                if (response != null && response.length() > 0) {
//                    for (i in 0 until response.length()) {
//                        val jsonObject = response.getJSONObject(i)
//                        name = jsonObject.optString("contact_name")
//                        phoneNo = jsonObject.optString("contact_number")
//                        contactList.add(EmergencyContactData(name, phoneNo))
//
//                        // mAdapter.notifyDataSetChanged();
//                    }
//                }
//            } catch (e: JSONException) {
//                e.printStackTrace()
//            }
//        }, Response.ErrorListener { error ->
//            if (error is TimeoutError) {
//                //  Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network_timeout), Toast.LENGTH_LONG).show()
//            } else if (error is NoConnectionError) {
//                Toast.makeText(getActivity(), requireActivity().getString(R.string.error_no_network), Toast.LENGTH_LONG).show()
//            } else if (error is AuthFailureError) {
//                Toast.makeText(getActivity(), requireActivity().getString(R.string.error_auth_failure), Toast.LENGTH_LONG).show()
//            } else if (error is ServerError) {
//                // Toast.makeText(getActivity(), requireActivity().getString(R.string.error_server_connection), Toast.LENGTH_LONG).show()
//            } else if (error is NetworkError) {
//                Toast.makeText(getActivity(), requireActivity().getString(R.string.error_network), Toast.LENGTH_LONG).show()
//            } else if (error is ParseError) {
//                Toast.makeText(getActivity(), requireActivity().getString(R.string.error_parse), Toast.LENGTH_LONG).show()
//            } else {
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                headers["X-localization"] = getKey(requireActivity(), "lang")!!
//                headers["X-Requested-With"] = "XMLHttpRequest"
//                headers["Authorization"] = "Bearer " + getKey(requireActivity(), "access_token")
//                Log.e("", "Access_Token" + getKey(requireActivity(), "access_token"))
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonArrayRequest)
//    }
//
//
//    private fun redrawLine(driverMarker:Marker,latLng: LatLng,trueheading : Float) {
//        var index = 0;
//        mMap?.clear()
//
//        if (!CurrentStatus.equals("END", ignoreCase = true) || !CurrentStatus.equals("DROPPED", ignoreCase = true)) {
//            mMap!!.clear()
//            if (stop1LatLng != null) {
//                if (stop1LatLng!!.latitude != 0.0) {
//                    if (stop1Marker != null) stop1Marker!!.remove()
//                    val hs1 = 30
//                    val ws1 = 30
//                    val bs1 = requireActivity().resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                    val bbs1 = bs1.bitmap
//                    val ss1 = Bitmap.createScaledBitmap(bbs1, ws1, hs1, false)
//                    //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                    val s1Marker = MarkerOptions()
//                        .anchor(0.5f, 0.75f)
//                        .position(stop1LatLng!!).draggable(true)
//                        .icon(BitmapDescriptorFactory.fromBitmap(ss1))
//                    myMarker = mMap!!.addMarker(s1Marker)
//                    stop1Marker = mMap!!.addMarker(s1Marker)
//                }
//            }
//            if (stop2LatLng != null) {
//                if (stop2LatLng!!.latitude != 0.0) {
//                    if (stop2Marker != null) stop2Marker!!.remove()
//                    val hs2 = 30
//                    val ws2 = 30
//                    val bs2 = requireActivity().resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                    val bbs2 = bs2.bitmap
//                    val ss2 = Bitmap.createScaledBitmap(bbs2, ws2, hs2, false)
//                    //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                    val s2Marker = MarkerOptions()
//                        .anchor(0.5f, 0.75f)
//                        .position(stop2LatLng!!).draggable(true)
//                        .icon(BitmapDescriptorFactory.fromBitmap(ss2))
//                    myMarker = mMap!!.addMarker(s2Marker)
//                    stop2Marker = mMap!!.addMarker(s2Marker)
//                }
//            }
//            if (CurrentStatus == "STARTED") {
//                if (sourceMarker != null) sourceMarker!!.remove()
//
//
//                /*     int hs2 = 50;
//                int ws2 = 50;
//                BitmapDrawable bs2 = (BitmapDrawable) getResources().getDrawable(R.drawable.provider_location_icon);
//                Bitmap bbs2 = bs2.getBitmap();
//                Bitmap ss2 = Bitmap.createScaledBitmap(bbs2, ws2, hs2, false);
//                //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                MarkerOptions currentMarkerOptionss = new MarkerOptions()
//                        .anchor(0.5f, 0.75f)
//                        .position(sourceLatLng).draggable(true)
//                        .icon(BitmapDescriptorFactory.fromBitmap(ss2));*/
//                val currentMarkerOptionss = MarkerOptions().anchor(0.5f, 0.5f)
//                    .position(sourceLatLng!!).draggable(true)
//                    .icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.provider_location_icon)))
//                // currentMarker = mMap.addMarker(currentMarkerOptionss);
//                sourceMarker = mMap!!.addMarker(currentMarkerOptionss)
//                val markerWindowView = CustomInfoWindowAdapter(getActivity(), timetaken)
//                mMap!!.setInfoWindowAdapter(markerWindowView)
//                sourceMarker!!.showInfoWindow()
//                // if (CurrentStatus.equals("ARRIVED")) {
//
//                // }
//
//
//                //   if (LiveTracking != true) {
//                if (destinationMarker != null) destinationMarker!!.remove()
//                val destMarker = MarkerOptions().title("Destination").anchor(0.5f, 0.75f)
//                    .position(destLatLng!!).icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.ic_person)))
//                //   currentMarker = mMap.addMarker(destMarker);
//                destinationMarker = mMap!!.addMarker(destMarker)
//            } else if (CurrentStatus == "ARRIVED") {
//                /*    if (sourceMarker != null)
//                    sourceMarker.remove();
//                MarkerOptions currentMarkerOptionss = new MarkerOptions().anchor(0.5f, 0.5f)
//                        .position(sourceLatLng).draggable(true)
//                        .icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity,R.drawable.provider_location_icon)));
//                // currentMarker = mMap.addMarker(currentMarkerOptionss);
//                sourceMarker = mMap.addMarker(currentMarkerOptionss);*/
//            } else if (CurrentStatus == "PICKEDUP") {
//                if (sourceMarker != null) sourceMarker!!.remove()
//                /*    int hs2 = 50;
//                int ws2 = 50;
//                BitmapDrawable bs2 = (BitmapDrawable) getResources().getDrawable(R.drawable.provider_location_icon);
//                Bitmap bbs2 = bs2.getBitmap();
//                Bitmap ss2 = Bitmap.createScaledBitmap(bbs2, ws2, hs2, false);
//                //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                MarkerOptions currentMarkerOptionss = new MarkerOptions()
//                        .anchor(0.5f, 0.75f)
//                        .position(sourceLatLng).draggable(true)
//                        .icon(BitmapDescriptorFactory.fromBitmap(ss2));*/
//                val currentMarkerOptionss = MarkerOptions().anchor(0.5f, 0.5f)
//                    .position(sourceLatLng!!).draggable(true)
//                    .icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.provider_location_icon)))
//                // currentMarker = mMap.addMarker(currentMarkerOptionss);
//                //  sourceMarker = mMap!!.addMarker(currentMarkerOptionss)
//
//                /*             if (sourceMarker != null)
//                    sourceMarker.remove();
//
//                MarkerOptions currentMarkerOptionss = new MarkerOptions().title("Source").anchor(0.5f, 0.75f)
//                        .position(sourceLatLng).icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.ic_person)));
//
//                sourceMarker = mMap.addMarker(currentMarkerOptionss);*/
//
//                /*  CustomInfoWindowAdapter markerWindowView = new CustomInfoWindowAdapter(getActivity());
//            mMap.setInfoWindowAdapter(markerWindowView);
//            sourceMarker.showInfoWindow();*/
//
//
//                //   if (LiveTracking != true) {
//                if (destinationMarker != null) destinationMarker!!.remove()
//                val hd2 = 30
//                val wd2 = 30
//                val bd2 = resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                val bbd2 = bd2.bitmap
//                val sd2 = Bitmap.createScaledBitmap(bbd2, wd2, hd2, false)
//                //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                val destMarker = MarkerOptions()
//                    .anchor(0.5f, 0.75f)
//                    .position(destLatLng!!).draggable(true)
//                    .icon(BitmapDescriptorFactory.fromBitmap(sd2))
//                // currentMarker = mMap.addMarker(destMarker);
//                destinationMarker = mMap!!.addMarker(destMarker)
//            } else {
//                if (sourceMarker != null) sourceMarker!!.remove()
//                val currentMarkerOptionss = MarkerOptions().title("Source").anchor(0.5f, 0.75f)
//                    .position(sourceLatLng!!).icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.ic_person)))
//                sourceMarker = mMap!!.addMarker(currentMarkerOptionss)
//
//                /*  CustomInfoWindowAdapter markerWindowView = new CustomInfoWindowAdapter(getActivity());
//            mMap.setInfoWindowAdapter(markerWindowView);
//            sourceMarker.showInfoWindow();*/
//
//
//                //   if (LiveTracking != true) {
//                if (destinationMarker != null) destinationMarker!!.remove()
//                val hd2 = 30
//                val wd2 = 30
//                val bd2 = resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                val bbd2 = bd2.bitmap
//                val sd2 = Bitmap.createScaledBitmap(bbd2, wd2, hd2, false)
//                //.icon(BitmapDescriptorFactory.fromBitmap(ss));
//                val destMarker = MarkerOptions()
//                    .anchor(0.5f, 0.75f)
//                    .position(destLatLng!!).draggable(true)
//                    .icon(BitmapDescriptorFactory.fromBitmap(sd2))
//                // currentMarker = mMap.addMarker(destMarker);
//                destinationMarker = mMap!!.addMarker(destMarker)
//                val builder = LatLngBounds.Builder()
//                builder.include(sourceMarker!!.getPosition())
//                builder.include(destinationMarker!!.getPosition())
//                if (stop1Marker != null) {
//                    builder.include(stop1Marker!!.position)
//                }
//                if (stop2Marker != null) {
//                    builder.include(stop2Marker!!.position)
//                }
//                val bounds = builder.build()
//                val width = resources.displayMetrics.widthPixels
//                val height = resources.displayMetrics.heightPixels
//                val padding = (width * 0.20).toInt()
//                val cu = CameraUpdateFactory.newLatLngBounds(bounds, padding)
//                mMap!!.animateCamera(cu)
//            }
//        }
//
//        mMap!!.uiSettings.isMapToolbarEnabled = false
//        //clears all Markers and Polylines
//        val options = PolylineOptions().width(5f).color(Color.BLACK).geodesic(true)
//
//        for (i in path!!.indices) {
//            val point = path!![i]
//            val lat = point["lat"]!!.toDouble()
//            val lng = point["lng"]!!.toDouble()
//            val position = LatLng(lat, lng)
//            val df = DecimalFormat("#.###")
//            df.roundingMode = RoundingMode.CEILING
//            if(df.format(latLng.latitude).equals(df.format(position.latitude)) && df.format(latLng.longitude).equals(df.format(position.longitude))){
//                index=i;
//                break;
//            }
//            if(destLatLng!=null) {
//                if (df.format(destLatLng?.latitude)
//                        .equals(df.format(position.latitude)) && df.format(destLatLng?.longitude)
//                        .equals(df.format(position.longitude))
//                ) {
//                    mMap?.clear()
//                    break;
//                }
//            }
//        }
//        for(i in index..path!!.indices.endInclusive) {
//            val point = path!![i]
//            val lat = point["lat"]!!.toDouble()
//            val lng = point["lng"]!!.toDouble()
//            val position = LatLng(lat, lng)
//            options.add(position)
//
//        }
//        val myLocation = LatLng(latLng.latitude, latLng.longitude)
//        // val cameraPosition = CameraPosition.Builder().target(myLocation).zoom(17.0f).build()
//        val location = CameraUpdateFactory.newLatLngZoom(myLocation, 17F)
//        mMap!!.animateCamera(location)
//        var markerOptions1 = MarkerOptions()
//            .position(LatLng(latLng.latitude, latLng.longitude))
//            .anchor(0.5f, 0.5f).icon(BitmapDescriptorFactory.fromBitmap(getBitmapFromVectorDrawable(activity, R.drawable.provider_location_icon)))
//        currentdriverMarker=  mMap!!.addMarker(markerOptions1)
//        val location1 = Location("")
//        location1.latitude = latLng.latitude
//        location1.longitude = latLng.longitude
//        moveVechile(currentdriverMarker!!, location1)
//        rotateMarker(currentdriverMarker!!, trueheading, start_rotation)
//        mMap?.addPolyline(options)
//        mMap!!.uiSettings.isMapToolbarEnabled = false
//
//
//        // addMarker() //add Marker in current position
//        //add Polyline
//
//
//    }
//
//    fun getBitmapFromVectorDrawable(context: Context?, drawableId: Int): Bitmap {
//        var drawable = ContextCompat.getDrawable(requireContext(), drawableId)
//        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
//            drawable = DrawableCompat.wrap(drawable!!).mutate()
//        }
//        val bitmap = Bitmap.createBitmap(drawable!!.intrinsicWidth,
//            drawable.intrinsicHeight, Bitmap.Config.ARGB_8888)
//        val canvas = Canvas(bitmap)
//        drawable.setBounds(0, 0, canvas.width, canvas.height)
//        drawable.draw(canvas)
//        return bitmap
//    }
//
//    fun slideView(
//        view: View,
//        currentHeight: Int,
//        newHeight: Int
//    ) {
//        val slideAnimator = ValueAnimator
//            .ofInt(currentHeight, newHeight)
//            .setDuration(500)
//
//        /* We use an update listener which listens to each tick
//     * and manually updates the height of the view  */slideAnimator.addUpdateListener { animation1: ValueAnimator ->
//            val value = animation1.animatedValue as Int
//            view.layoutParams.height = value
//            view.requestLayout()
//        }
//
//        /*  We use an animationSet to play the animation  */
//        val animationSet = AnimatorSet()
//        animationSet.interpolator = AccelerateDecelerateInterpolator()
//        animationSet.play(slideAnimator)
//        animationSet.start()
//    }
//
//
//    fun SearchAlert(desc: String?) {
//        val builder = androidx.appcompat.app.AlertDialog.Builder(requireActivity(), R.style.DialogTheme)
//        // Get the layout inflater
//        val inflater = requireActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
//        val layout = inflater.inflate(R.layout.fragment_search, null)
//        builder.setCancelable(false)
//        builder.setView(layout)
//        builder.create()
//        alertDialog = builder.create()
//        alertDialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        val wmlp: WindowManager.LayoutParams = alertDialog!!.getWindow()!!.getAttributes()
//        wmlp.gravity = Gravity.TOP
//        val search_places = layout.findViewById<View>(R.id.search_places) as EditText
//        val search_wh = layout.findViewById<View>(R.id.ll_search) as LinearLayout
//        search_wh!!.visibility=View.VISIBLE
//        search_places.requestFocus()
//        search_places.setEnabled(true)
//        /*      val inputMethodManager =
//                  requireActivity().getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager
//              search_places.requestFocus()
//              search_places.setEnabled(true)
//              inputMethodManager.toggleSoftInput(InputMethodManager.SHOW_FORCED, 0)*/
//
//        val img_exit = layout.findViewById<View>(R.id.img_exit) as ImageView
//        // val txtPickSourceLocation = layout.findViewById<View>(R.id.txtPickLocation) as NTBoldTextView
//
//
//        search_place_recyclerView = layout.findViewById<View>(R.id.search_place_recyclerView) as RecyclerView
//        ll_errorLayout = layout.findViewById<View>(R.id.ll_errorLayout) as LinearLayout
//        val add_home = layout!!.findViewById<View>(R.id.add_home) as NTBoldTextView
//        val add_work = layout!!.findViewById<View>(R.id.add_work) as NTBoldTextView
//        val ll_current_loc = layout!!.findViewById<View>(R.id.current_loc) as LinearLayout
////        txtPickSourceLocation.setOnClickListener{
////            if(desc.equals("source")) {
////                frmSource!!.isEnabled=true
////                SharedHelper.putKey(requireActivity(), "sourcepickedup", "sourcepickedup")
////                mMap!!.clear()
////                frmSource!!.setText(currentAddress)
////                bottom_sheet!!.visibility = View.GONE
////                rtlStaticMarker!!.visibility = View.VISIBLE
////                work_text!!.isEnabled=true
////            }else  if(desc.equals("stop1")) {
////                SharedHelper.putKey(requireActivity(), "stop1pickedup", "stop1pickedup")
////                mMap!!.clear()
////                stop1address!!.setText(currentAddress)
////                txt_stop_one!!.isEnabled=true
////                bottom_sheet!!.visibility = View.GONE
////                rtlStaticMarker!!.visibility = View.VISIBLE
////
////            }else  if(desc.equals("stop2")) {
////                SharedHelper.putKey(requireActivity(), "stop2pickedup", "stop2pickedup")
////                mMap!!.clear()
////                stop2address!!.setText(currentAddress)
////                txt_stop_two!!.isEnabled=true
////                bottom_sheet!!.visibility = View.GONE
////                rtlStaticMarker!!.visibility = View.VISIBLE
////
////            }else  if(desc.equals("stop3")) {
////                SharedHelper.putKey(requireActivity(), "stop3pickedup", "stop3pickedup")
////                mMap!!.clear()
////             //   stop3address!!.setText(currentAddress)
////              //  txt_stop_three!!.isEnabled=true
////                bottom_sheet!!.visibility = View.GONE
////                rtlStaticMarker!!.visibility = View.VISIBLE
////
////            }
////            else if (desc.equals("destination"))
////            {
////                frmDest!!.isEnabled=true
////                home_text!!.isEnabled=true
////            }
////            alertDialog?.dismiss()
////        }
//        ll_current_loc?.setOnClickListener(
//                {
//                    frmSource!!.isEnabled=true
//                    frmDest!!.isEnabled=true
//                    hidekeyboard()
//                    alertDialog?.dismiss()
//                    if (desc.equals("source"))
//                    {
//                        frmSource!!.text=currentAddress
//                        work_text!!.text=currentAddress
//                        work_text!!.isEnabled=true
//                       ll_work_text!!.isEnabled=true
//                    }
//                    else{
//                        frmDest!!.text=currentAddress
//                        home_text!!.setText(currentAddress)
//                        dest_lat=current_latitude.toString()
//                        dest_lng=current_longitude.toString()
//                        ll_home_text!!.isEnabled=true
//                        home_text!!.isEnabled=true
//                    }
//                })
//        add_home?.setOnClickListener(
//                { hidekeyboard()
//                    SharedHelper.putKey(activity!!, "addr",desc)
//                    frmSource!!.isEnabled=true
//                    frmDest!!.isEnabled=true
//                    alertDialog?.dismiss()
//
//                    if (home_address != null) {
//                        if (desc.equals("source"))
//                        {
//                            work_text!!.text=home_address
//                            work_text!!.isEnabled=true
//                            ll_work_text!!.isEnabled=true
//                        }
//                        else
//                        {
//                            home_text!!.setText(home_address)
//                            ll_home_text!!.isEnabled=true
//                            home_text!!.isEnabled=true
//                        }
//                        frmDest!!.setText(home_address)
//                        dest_address = home_address
//                        BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_EXPANDED
//                      try{
//                        val wl = java.lang.Double.valueOf(home_latitude)
//                        val wlong = java.lang.Double.valueOf(home_longitiude)
//                          destLatLng = LatLng(wl, wlong)
//                      }catch(e:NumberFormatException)
//                      {
//                            e.printStackTrace()
//                        }
//
//                        dest_lat = home_latitude + ""
//                        dest_lng = home_longitiude + ""
//                        if (destinationMarker != null) destinationMarker!!.remove()
//                        putKey(requireActivity(), "d_address", dest_address)
//                        putKey(requireActivity(), "d_latitude", dest_lat)
//                        putKey(requireActivity(), "d_longitude", dest_lng)
//
//                    } else if (home_address == null) {
//
//                        putKey(requireActivity(), "FragmentListAddress", "menu")
//                        callFrage(FragmentListAddress(), "List Address")
//
//                        work_text!!.isEnabled=true
//                        ll_work_text!!.isEnabled=true
//                        ll_home_text!!.isEnabled=true
//                        home_text!!.isEnabled=true
//
//                    }
//                }
//        )
//        add_work?.setOnClickListener(
//                {
//                    SharedHelper.putKey(activity!!, "addr",desc)
//                    frmSource!!.isEnabled=true
//                    frmDest!!.isEnabled=true
//                    hidekeyboard()
//
//                    alertDialog?.dismiss()
//                      frmSource!!.setText(current_address)
//                source_lat = current_latitude.toString()
//                source_lng = current_longitude.toString()
//                putKey(requireActivity(), "s_address", current_address)
//                putKey(requireActivity(), "s_latitude", current_latitude.toString())
//                putKey(requireActivity(), "s_longitude", current_longitude.toString())
//                if (work_address != null) {
//                    if (desc.equals("source"))
//                    {
//                        work_text!!.text=work_address
//                        work_text!!.isEnabled=true
//                        ll_work_text!!.isEnabled=true
//                    }
//                    else
//                    {
//                        home_text!!.setText(work_address)
//                        ll_home_text!!.isEnabled=true
//                        home_text!!.isEnabled=true
//                    }
//                    frmDest!!.setText(work_address)
//                    BottomSheetBehavior.from(rootview!!.findViewById<View>(R.id.bottom_sheet)).state = BottomSheetBehavior.STATE_EXPANDED
//                    dest_address = work_address
//                    val wl = java.lang.Double.valueOf(work_latitude)
//                    val wlong = java.lang.Double.valueOf(work_longitiude)
//                    destLatLng = LatLng(wl, wlong)
//                    dest_lat = work_latitude + ""
//                    dest_lng = work_longitiude + ""
//                    if (destinationMarker != null) destinationMarker!!.remove()
//                    putKey(requireActivity(), "d_address", dest_address)
//                    putKey(requireActivity(), "d_latitude", dest_lat)
//                    putKey(requireActivity(), "d_longitude", dest_lng)
//
//                } else if (work_address == null) {
//
//                    putKey(requireActivity(), "FragmentListAddress", "menu")
//                    callFrage(FragmentListAddress(), "List Address")
//
//                    work_text!!.isEnabled=true
//                    ll_work_text!!.isEnabled=true
//                    ll_home_text!!.isEnabled=true
//                    home_text!!.isEnabled=true
//                }
//                })
//
//
//
//                img_exit.setOnClickListener {
//            hidekeyboard()
//                    txt_stop_one!!.isEnabled=true
//                    txt_stop_two!!.isEnabled=true
//                   // txt_stop_three!!.isEnabled=true
//                    frmSource!!.isEnabled=true
//                    frmDest!!.isEnabled=true
//                    ll_home_text!!.isEnabled=true
//                    home_text!!.isEnabled=true
//                    work_text!!.isEnabled=true
//                    ll_work_text!!.isEnabled=true
//            alertDialog?.dismiss() }
//        try {
//            alertDialog?.setOnCancelListener(DialogInterface.OnCancelListener { alertDialog?.dismiss() })
//            search_places.addTextChangedListener(object : TextWatcher {
//                override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {
//
//                }
//                override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
//                    if (search_places.text.toString().isEmpty()) {
//                        search_place_recyclerView!!.visibility=View.GONE
//                        //  ll_Stopsdesc!!.visibility=View.VISIBLE
//                        // getPlaces(search_places.text.toString(), desc)
//                        // ll_errorLayout?.setVisibility(View.GONE)
//                    } else {
//                        if (search_places.text.toString().length > 3) {
//                            search_place_recyclerView!!.visibility=View.VISIBLE
//                            getPlaces(search_places.text.toString(), desc)
//                        }
//                    }
//                }
//
//                override fun afterTextChanged(s: Editable) {
//
//                }
//            })
//        } catch (e: java.lang.Exception) {
//            e.printStackTrace()
//        }
//        alertDialog!!.requestWindowFeature(Window.FEATURE_NO_TITLE)
//        alertDialog!!.getWindow()!!.getAttributes().windowAnimations = R.style.dialog_animation
//        alertDialog!!.getWindow()!!.setBackgroundDrawableResource(android.R.color.transparent)
//        alertDialog!!.getWindow()!!.setSoftInputMode(
//            WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
//        alertDialog!!.show()
//
//    }
//
//    fun getPlaces(searchPlaces: String, desc: String?) {
//        val URl = "https://maps.googleapis.com/maps/api/place/autocomplete/json?input=" + searchPlaces + "&sensor=true&key=" + resources.getString(R.string.google_map_api)
//        Utilities.printAPI_Response("$URl GET")
//        val `object` = JSONObject()
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, URl, `object`, Response.Listener { response ->
//            Utilities.printAPI_Response(response.toString())
//            try {
//                val place_array = response.getJSONArray("predictions")
//                Utilities.printAPI_Response("place_array = " + place_array.toString() + "" + "place_array = " + place_array.length())
//                if (place_array.length() > 1) {
//                    Utilities.printAPI_Response("place_array = " + place_array.toString() + "" + "place_array = " + place_array.length())
//                    // search_place_recyclerView!!.visibility = View.VISIBLE
//                    //  ll_errorLayout!!.visibility = View.GONE
//                    val mLayoutManager: RecyclerView.LayoutManager = LinearLayoutManager(activity)
//                    search_place_recyclerView!!.layoutManager = mLayoutManager
//                    placesearchAdapter = PlaceSearchAdapter(place_array, desc, alertDialog, activity,search_place_recyclerView, "List", "addressID",object : PlaceSearchAdapter.PlacesClickListener {
//                        override fun onBtnClick(PLACE_ID: String, desc: String?, address: String) {
//                            // ll_Stopsdesc!!.visibility=View.VISIBLE
//                            search_place_recyclerView!!.visibility = View.GONE
//
//                            getPlacesFetched(PLACE_ID, desc, address)
//
//                        }
//                    })
//
//                    search_place_recyclerView!!.adapter = placesearchAdapter
//                } else {
//                    search_place_recyclerView!!.visibility = View.GONE
//                    //  ll_Stopsdesc!!.visibility=View.VISIBLE
//                    //  ll_errorLayout!!.visibility = View.VISIBLE
//                }
//            } catch (e: java.lang.Exception) {
//                e.printStackTrace()
//            }
//        }, Response.ErrorListener { error -> //hideLoadingDialog();
//            var json: String? = null
//            var Message: String
//            val response = error.networkResponse
//            if (response != null && response.data != null) {
//                try {
//                    search_place_recyclerView!!.visibility = View.GONE
//                    //  ll_Stopsdesc!!.visibility=View.VISIBLE
//                    val errorObj = JSONObject(String(response.data))
//                    println("PassengerAPI response error : " + error + " " + error.networkResponse + " " + response.statusCode + " " + errorObj.optString("error"))
//                    if (response.statusCode == 400 || response.statusCode == 405 || response.statusCode == 500) {
//                        try {
//                            displayMessage(errorObj.optString("message"))
//                        } catch (e: java.lang.Exception) {
//                            displayMessage(getString(R.string.something_went_wrong))
//                        }
//                    } else if (response.statusCode == 401) {
//                    } else if (response.statusCode == 422) {
//                        json = NTApplication.trimMessage(String(response.data))
//                        if (json !== "" && json != null) {
//                            displayMessage(json)
//                        } else {
//                            displayMessage(getString(R.string.please_try_again))
//                        }
//                    } else if (response.statusCode == 503) {
//                        displayMessage(getString(R.string.server_down))
//                    } else {
//                        displayMessage(getString(R.string.please_try_again))
//                    }
//                } catch (e: java.lang.Exception) {
//                    displayMessage(getString(R.string.something_went_wrong))
//                }
//            } else {
//                if (error is NoConnectionError) {
//                    displayMessage(getString(R.string.oops_connect_your_internet))
//                } else if (error is NetworkError) {
//                    displayMessage(getString(R.string.oops_connect_your_internet))
//                } else if (error is TimeoutError) {
//                }
//            }
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                //                headers.put("X-localization", SharedHelper.getKey(context, "lang"));
////                headers.put("X-Requested-With", "XMLHttpRequest");
////                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " "
////                        + SharedHelper.getKey(context, "access_token"));
////                utils.print("authoization", "" + SharedHelper.getKey(context, "token_type") + " "
////                        + SharedHelper.getKey(context, "access_token"));
//                Utilities.print("authoization", headers.toString())
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//    }
//    fun displayMessage(toastString: String?) {
//        dispalyDialog(activity, resources.getString(R.string.app_name), toastString)
//    }
//    fun dispalyDialog(
//        context: Context?,
//        title: String?,
//        message: String?
//    ) {
//        val builder = androidx.appcompat.app.AlertDialog.Builder(requireContext())
//        builder.setMessage(message)
//            .setTitle(title)
//            .setCancelable(false)
//            .setPositiveButton("ok") { dialog, id -> dialog.dismiss() }
//        val alert = builder.create()
//        alert.show()
//    }
//
//
//
//    fun getPlacesFetched(PLACE_ID: String, desc: String?, address: String) {
//        val encode_url = "https://maps.googleapis.com/maps/api/place/details/json?placeid=" + PLACE_ID +"&key="+ resources.getString(R.string.google_map_api)
//        val `object` = JSONObject()
//        val jsonObjectRequest: JsonObjectRequest = object : JsonObjectRequest(Method.GET, encode_url, `object`, Response.Listener { response ->
//            frmSource!!.isEnabled=true
//            frmDest!!.isEnabled=true
//            txt_stop_one!!.isEnabled=true
//            txt_stop_two!!.isEnabled=true
//            work_text!!.isEnabled=true
//            ll_home_text!!.isEnabled=true
//            ll_work_text!!.isEnabled=true
//            home_text!!.isEnabled=true
//            try {
//
//                val result = response.getJSONObject("result")
//
//                val place_array = result.getJSONArray("address_components")
//
//                val geometry = result.getJSONObject("geometry").getJSONObject("location")
//                val lat = geometry.getString("lat")
//                val lng = geometry.getString("lng")
//                val latlng = LatLng(lat.toDouble(), lng.toDouble())
//                if (desc.equals("source", ignoreCase = true)) {
//                    frmSource!!.setText(address)
//                    work_text!!.setText(address)
//                    source_address = address
//                    source_lat = lat
//                    source_lng = lng
//                    sourceLatLng = LatLng(source_lat!!.toDouble(), source_lng!!.toDouble())
//
//                    putKey(requireActivity(), "s_address", source_address)
//                    putKey(requireActivity(), "s_latitude", source_lat)
//                    putKey(requireActivity(), "s_longitude", source_lng)
//                } else if (desc.equals("sourcepick", ignoreCase = true)) {
//                    frmSource!!.setText(address)
//                    work_text!!.setText(address)
//                    sourcepick!!.text = address
//                    source_address = address
//                    source_lat = lat
//                    source_lng = lng
//                    sourceLatLng = LatLng(source_lat!!.toDouble(), source_lng!!.toDouble())
//                    Log.i("centerLat", source_lat.toString())
//                    Log.i("centerLong", source_lng.toString())
//                    mMap!!.clear()
//                    val newloc = sourceLatLng
//                    val h = resources.getDimensionPixelSize(R.dimen._30sdp)
//                    val w = resources.getDimensionPixelSize(R.dimen._30sdp)
//                    val b = resources.getDrawable(R.drawable.marker) as BitmapDrawable
//                    val bb = b.bitmap
//                    val s = Bitmap.createScaledBitmap(bb, w, h, false)
//                    val currentMarkerOptionss = MarkerOptions()
//                    newloc?.let {
//                        currentMarkerOptionss.anchor(0.5f, 0.75f)
//                            .position(it!!).draggable(true) //.rotation(getBearing(sourceLatLng,destLatLng))
//                            .icon(BitmapDescriptorFactory.fromBitmap(s))
//                    }
//                    mMap!!.addMarker(currentMarkerOptionss)
//                    // if (cameraPosition.target.latitude != null && cameraPosition.target.latitude != null) {
//
//                    val cameraPosition1 = CameraPosition.Builder()
//                        .target(sourceLatLng) // Sets the center of the map to location user
//                        .zoom(17f) // Sets the zoom
//                        .bearing(90f) // Sets the orientation of the camera to east
//                        // .tilt(40)                   // Sets the tilt of the camera to 30 degrees
//                        .build() // Creates a CameraPosition from the builder
//                    mMap!!.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition1))
//                    putKey(requireActivity(), "s_address", source_address)
//                    putKey(requireActivity(), "s_latitude", source_lat)
//                    putKey(requireActivity(), "s_longitude", source_lng)
//                } else if (desc.equals("stop1", ignoreCase = true)) {
//                    stop1address!!.setText(address)
//                    stop1_address = address
//                    stop1_lat = lat
//                    stop1_lng = lng
//                    sourceLatLng = LatLng(stop1_lat.toDouble(), stop1_lng.toDouble())
//                    putKey(requireActivity(), "stop1_address", stop1_address)
//                    putKey(requireActivity(), "stop1_latitude", stop1_lat)
//                    putKey(requireActivity(), "stop1_longitude", stop1_lng)
//                } else if (desc.equals("stop2", ignoreCase = true)) {
//                    stop2address!!.setText(address)
//                    stop2_address = address
//
//                    stop2_lat =lat
//                    stop2_lng = lng
//                    sourceLatLng = LatLng(stop2_lat.toDouble(), stop2_lng.toDouble())
//                    putKey(requireActivity(), "stop2_address", stop2_address)
//                    putKey(requireActivity(), "stop2_latitude", stop2_lat)
//                    putKey(requireActivity(), "stop2_longitude", stop2_lng)
//                } else {
//
//                    frmDest!!.setText(address)
//                    dest_address = address
//                    home_text!!.setText(address)
//                    dest_lat = lat
//                    dest_lng = lng
//                    destLatLng =LatLng(dest_lat.toDouble(), dest_lng.toDouble())
//                    SharedHelper.putKey(requireActivity(), "d_latitude", dest_lat)
//                    SharedHelper.putKey(requireActivity(), "d_longitude", dest_lng)
//                    SharedHelper.putKey(requireActivity(), "d_address", dest_address)
//
//                }
//
//
//
//
//
//
//                /*  if(desc.equals("Home")){
//                      FragmentListAddress.newInstance().AddAddress(address,lat,lng,desc)
//                  }else if(desc.equals("Work")) {
//                      FragmentListAddress.newInstance().AddAddress(address,lat,lng,desc)
//                  }
//                  else{
//                      FragmentHome.newInstance().autocompleteresult(address, lat, lng, LatLng(lat.toDouble(), lng.toDouble()), desc)
//                  }*/
//                /* if (statuss.equals("List")) {
//                     AddAddress(address, lat, lng, descplaces, alertDialog)
//                 } else if (statuss.equals("Edit")) {
//                     EditAddress(address, lat, lng, descplaces, alertDialog)
//                 }*/
//            } catch (e: java.lang.Exception) {
//                e.printStackTrace()
//            }
//        }, Response.ErrorListener { error -> //hideLoadingDialog();
//            var json: String? = null
//            var Message: String
//
//
//        }) {
//            @Throws(AuthFailureError::class)
//            override fun getHeaders(): Map<String, String> {
//                val headers = HashMap<String, String>()
//                //                headers.put("X-localization", SharedHelper.getKey(context, "lang"));
////                headers.put("X-Requested-With", "XMLHttpRequest");
////                headers.put("Authorization", "" + SharedHelper.getKey(context, "token_type") + " "
////                        + SharedHelper.getKey(context, "access_token"));
////                utils.print("authoization", "" + SharedHelper.getKey(context, "token_type") + " "
////                        + SharedHelper.getKey(context, "access_token"));
//
//                return headers
//            }
//        }
//        NTApplication.getInstance().addToRequestQueue(jsonObjectRequest)
//    }
//
//
//    fun autocompleteresult(address: String, lat: String, lng:String,latlng : LatLng?,desc: String?) {
//        if (desc.equals("source", ignoreCase = true)) {
//            frmSource!!.setText(address)
//            source_address = address
//            source_lat = lat
//            source_lng = lng
//            sourceLatLng = latlng
//
//            putKey(requireActivity(), "s_address", source_address)
//            putKey(requireActivity(), "s_latitude", source_lat)
//            putKey(requireActivity(), "s_longitude", source_lng)
//        } else if (desc.equals("sourcepick", ignoreCase = true)) {
//            frmSource!!.setText(address)
//            sourcepick!!.text = address
//            source_address = address
//            sourceLatLng = latLng
//            source_lat = lat
//            source_lng = lng
//            Log.i("centerLat", source_lat.toString())
//            Log.i("centerLong", source_lng.toString())
//            mMap!!.clear()
//            val newloc = LatLng(latlng!!.latitude, latlng!!.longitude)
//            val h = resources.getDimensionPixelSize(R.dimen._30sdp)
//            val w = resources.getDimensionPixelSize(R.dimen._30sdp)
//            val b = resources.getDrawable(R.drawable.marker) as BitmapDrawable
//            val bb = b.bitmap
//            val s = Bitmap.createScaledBitmap(bb, w, h, false)
//            val currentMarkerOptionss = MarkerOptions()
//            newloc?.let {
//                currentMarkerOptionss.anchor(0.5f, 0.75f)
//                    .position(it!!).draggable(true) //.rotation(getBearing(sourceLatLng,destLatLng))
//                    .icon(BitmapDescriptorFactory.fromBitmap(s))
//            }
//            mMap!!.addMarker(currentMarkerOptionss)
//            // if (cameraPosition.target.latitude != null && cameraPosition.target.latitude != null) {
//
//            val cameraPosition1 = CameraPosition.Builder()
//                .target(latLng) // Sets the center of the map to location user
//                .zoom(17f) // Sets the zoom
//                .bearing(90f) // Sets the orientation of the camera to east
//                // .tilt(40)                   // Sets the tilt of the camera to 30 degrees
//                .build() // Creates a CameraPosition from the builder
//            mMap!!.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition1))
//            putKey(requireActivity(), "s_address", source_address)
//            putKey(requireActivity(), "s_latitude", source_lat)
//            putKey(requireActivity(), "s_longitude", source_lng)
//        } else if (desc.equals("stop1", ignoreCase = true)) {
//            stop1address!!.setText(address)
//            stop1_address = address
//            stop1LatLng = latLng
//            stop1_lat = lat
//            stop1_lng = lng
//            putKey(requireActivity(), "stop1_address", stop1_address)
//            putKey(requireActivity(), "stop1_latitude", stop1_lat)
//            putKey(requireActivity(), "stop1_longitude", stop1_lng)
//        } else if (desc.equals("stop2", ignoreCase = true)) {
//            stop2address!!.setText(address)
//            stop2_address = address
//            stop2LatLng = latlng
//            stop2_lat =lat
//            stop2_lng = lng
//            putKey(requireActivity(), "stop2_address", stop2_address)
//            putKey(requireActivity(), "stop2_latitude", stop2_lat)
//            putKey(requireActivity(), "stop2_longitude", stop2_lng)
//        } else {
//            /*   frmDest!!.text = address
//               dest_address= address
//               destLatLng =latlng
//               dest_lat = lat
//               dest_lng = lng
//               putKey(requireActivity(), "d_address", dest_address)
//               putKey(requireActivity(), "d_latitude", dest_lat)
//               putKey(requireActivity(), "d_longitude", dest_lng)*/
//
//            frmDest!!.setText(address)
//            home_text!!.setText(address)
//            dest_address = address
//            destLatLng =LatLng(lat.toDouble(), lng.toDouble())
//            dest_lat = lat
//            dest_lng = lng
//            SharedHelper.putKey(requireActivity(), "d_latitude", dest_lat)
//            SharedHelper.putKey(requireActivity(), "d_longitude", dest_lng)
//            SharedHelper.putKey(requireActivity(), "d_address", dest_address)
//
//        }
//
//    }
//
//    override fun setUserVisibleHint(isVisibleToUser: Boolean) {
//        super.setUserVisibleHint(isVisibleToUser)
//        if(isVisibleToUser){
//            if (getFragmentManager() != null) {
//                getFragmentManager()
//                    ?.beginTransaction()
//                    ?.detach(this)
//                    ?.attach(this)
//                    ?.commit();
//            }
//        }
//    }
//}
