package com.eviort.cabeuser.NTRetrofit

import com.google.gson.JsonObject
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface AddAddressApi {
    // @Headers({"Content-Type: application/json", "X-Requested-With: XMLHttpRequest", "X-localization: en"})
    @POST("/api/user/address/add")
    fun postData(
            @Body body: JsonObject?
    ): Call<JsonObject?>?
}