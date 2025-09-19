package com.eviort.cabeuser.NTRetrofit

import com.google.gson.JsonObject
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface AddCouponApi {
    // @Headers({"Content-Type: application/json", "X-Requested-With: XMLHttpRequest", "X-localization: en"})
    @POST("api/user/request/edit")
    fun postData(
            @Body body: JsonObject?
    ): Call<JsonObject?>?
}