package com.eviort.cabeuser.Helper

import com.eviort.cabeuser.NTHelper.URLHelper

class KURLHelper {

    // Demo
    // val base = "https://UFF Rider.unicotaxi.com/"
    val base = "https://www.cab-e.com/"
    //val base = "https://cab-e.com/"

    val client_secret = "uUXW9zqW5H0hGGmWQXAj8VKrBJk99mbJ4EQG2af4" //2

    val HELP_URL = base
    val TERMS_URL = base
    val POLICY_URL = base
    val REDIRECT_SHARE_URL = "https://maps.google.com/maps?q=loc:"

    val APP_URL = "https://play.google.com/store/apps/details?id=com.eviort.cabeuser&hl=en"
    val DRIVER_APP_URL = "https://play.google.com/store/apps/details?id=com.mamataxi.driver&hl=en"

    //    public static final int client_id = 2;
    val client_id = 2


    val login = base + "oauth/token"
    val register = base + "api/user/signup"
    val UserProfile = base + "api/user/details"

    //GET METHOD
    val LIST_ADDRESS = base + "api/user/address/list"

    //POST METHOD
    val ADD_ADDRESS = base + "api/user/address/add"

    //GET METHOD
    val DELETE_ADDRESS = base + "api/user/address/delete/"
    val EDIT_ADDRESS = URLHelper.base + "api/user/address/update"


}

