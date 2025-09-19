package com.eviort.cabeuser.NTRetrofit

import com.google.gson.JsonObject
import retrofit2.Call
import retrofit2.http.GET

interface SigninApiService {
    // @Headers({"Content-Type: application/json", "X-Requested-With: XMLHttpRequest", "X-localization: en"})
    @GET("api/user/restaurant/popular")
    fun postData(): Call<JsonObject?>?
}