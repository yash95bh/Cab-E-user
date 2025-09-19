package com.eviort.cabeuser.NTModel

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class Servicelist {
    @SerializedName("data")
    @Expose
    var data: List<Datum>? = null

    @SerializedName("success")
    @Expose
    var success: Int? = null
}