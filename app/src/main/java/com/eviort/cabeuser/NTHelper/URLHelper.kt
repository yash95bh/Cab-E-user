package com.eviort.cabeuser.NTHelper

object URLHelper {


    //    const val base ="https://UFF Rider.unicotaxi.com/" // TEST
    const val base = "https://www.cab-e.com/"
    //"https://cabe.uatdemo.in/"
    //https://cabe.appdemo.in/,

    const val client_id = 2
    const val client_secret =
        "a14HjS0NByjwNPZFJ4eHCJW0iEA1Uzju2pRDT7fo" //2 //https://dev.unicotaxi.com/

    //   Demo Live
    const val HELP_URL = base
    const val REDIRECT_SHARE_URL = "http://maps.google.com/maps?q=loc:"

    @JvmField
    var STRIPE_TOKEN = ""
    const val TERMS_URL = base + "terms-conditions"
    const val POLICY_URL = base
    val APP_URL = "https://play.google.com/store/apps/details?id=com.eviort.cabeuser&hl=en"
    //val DRIVER_APP_URL = "https://play.google.com/store/apps/details?id=com.ameriride.driver"
    val DRIVER_APP_URL = "https://play.google.com/store/apps/details?id=com.eviort.cabedriver"

    //GET METHOD
    const val GET_OAUTH_TOKEN = base + "oauth/token"

    //POST METHOD
    const val LOGIN = base + "api/user/login"

    //POST METHOD
    const val LOGIN_WITH_OTP = base + "api/user/mobile"

    const val LOGIN_OTP = base + "api/user/register/otp"

    //POST METHOD
    const val VERIFY_OTP = base + "api/user/otp"

    //POST METHOD
    const val SIGNUP = base + "api/user/signup"

    //POST METHOD
    const val DELETE_ACCOUNT = base + "api/user/delete"

    //GET METHOD
    const val SERVICE_LIST = base + "api/user/services"

    //GET METHOD
    const val PROMOCODE_LIST = base + "api/user/promocode/list"

    const val WALLET_HISTORY = base + "api/user/wallet/history"

    //POST METHOD
    const val APPLY_PROMOCODE = base + "api/user/promocode/add"

    //POST METHOD
    const val CHANGE_PASSWORD = base + "api/user/change/password"

    //GET METHOD
    const val GET_PAST_HISTORY = base + "api/user/all/trips"

    //POST METHOD
    const val PAST_TRIP_DETAIL = base + "api/user/past/detail/"

    //GET METHOD
    const val GET_HISTORY_DETAILS_API = base + "api/user/trip/details"

    //GET METHOD
    const val LIST_AVAILABLE_PAYMENT_MODE = base + "api/user/payment_mode"

    //GET METHOD
    const val CARD_PAYMENT_LIST = base + "api/user/card"

    const val DELETE_CARD_FROM_ACCOUNT_API = base + "api/user/card/destory"

    //GET METHOD
    const val UPCOMING_TRIP_DETAILS = base + "api/user/upcoming/trip/details"

    //GET METHOD
    const val UPCOMING_TRIPS = base + "api/user/upcoming/trips"
    const val GET_PENDING_DUE_DETAILS = base + "api/user/get_pendingdue"
    const val PAY_PENDING_DUE = base + "api/user/pay_pendingdue"

    //POST METHOD
    const val FORGET_PASSWORD = base + "api/user/forgot/password"

    //POST METHOD
    const val RESET_PASSWORD = base + "api/user/reset/password"

    //GET METHOD
    const val LOGOUT = base + "api/user/logout"

    //GET METHOD
    const val HELP = base + "api/user/help"

    //GET METHOD
    const val COUNTRIES = base + "api/user/countries"

    //GET METHOD
    const val GET_PROFILE_DETAILS = base + "api/user/details"

    //GET METHOD
    const val GET_MAP_KEY = base + "api/user/mapkey"

    //POST METHOD
    const val UPDATE_PROFILE = base + "api/user/update/profile"

    //POST METHOD
    const val UPDATE_LOCATION = base + "api/user/update/location"

    //GET METHOD
    const val GET_ESTIMATED_FARE = base + "api/user/estimated/fare?"

    //GET METHOD
    const val DELETE_ADDRESS = base + "api/user/address/delete/"

    //GET METHOD
    const val RATE_CARD = base + "api/user/fare"

    //POST METHOD
    const val ADD_CARD_TO_ACCOUNT_API = base + "api/user/card"

    //POST METHOD
    const val EMERGENCY_CONTACT_ADD = base + "api/user/contact/add"

    //POST METHOD
    const val EMERGENCY_CONTACT_LIST = base + "api/user/contact/list"

    //POST METHOD
    const val EMERGENCY_CONTACT_DELETE = base + "api/user/contact/delete"

    //GET METHOD
    const val SCHEDULED_TRIPS = base + "api/user/scheduled/trips"

    //POST METHOD
    const val UPDATE_LOCATION_GET_STATUS = base + "api/user/status"

    //POST METHOD
    const val SEND_TRIP_REQUEST = base + "api/user/send/request"

    //POST METHOD
    const val PROFILE_UPDATE = base + "api/user/update/profile"

    //POST METHOD
    const val CANCEL_TRIP = base + "api/user/cancel/request"

    //GET METHOD
    const val STARTED_TRIP_DETAIL = base + "api/user/started/detail"

    //GET METHOD
    const val ARRIVED_TRIP_DETAIL = base + "api/user/arrived/detail"

    //GET METHOD
    const val PICKEDUP_TRIP_DETAIL = base + "api/user/pickedup/detail"

    //GET METHOD
    const val DROPPED_TRIP_DETAIL = base + "api/user/dropped/detail?"

    //POST METHOD
    const val RATING = base + "api/user/rate/provider"

    const val SENDTIPS = base + "api/user/update/tip"

    //POST METHOD
    const val PROFILE_CHANGE_PASSWORD = base + "api/user/change/password"
    const val GET_CARD_TOKEN = base + "api/user/cardkey"
    const val ADD_ENQUIRY = base + "api/user/complaint"
    const val RESEND_OTP = base + "api/user/resend"
    const val CLEAR_STATUS = base + "api/user/clear/status?"

    //GET METHOD
    const val REPEAT_REQUEST = base + "api/user/repeat/request"
    const val GET_NOTIFICATION = base + "api/user/pushnotification"
    const val LIST_ADDRESS = base + "api/user/address/list" //GET
    const val EDIT_ADDRESS = base + "api/user/address/update"
    const val DRIVER_NOTE = base + "api/user/user-notes"
    const val SUPPORT = base + "api/user/user-care" //POST
    const val SUPPORT_LIST = base + "api/user/user-care" //GET
    const val ADD_WALLET_MONEY = base + "api/user/add/money"
    const val USER_RATING_COMMENTS = base + "api/user/user-ratings"
    const val GET_INVOICE = base + "api/user/invoice-copy"
    const val POST_FAV_DRIVER = base + "api/user/fav/provider"
    const val GET_STOPS_DESC = base + "api/user/stops"
    const val GET_TIPS = base + "api/user/tips"
    const val GET_WALLET_SUGGEST = base + "api/user/wallet/suggestion"
    const val server_client_secret = "0000000000"
    const val server_client_secret_v8 = "0000000000"
}