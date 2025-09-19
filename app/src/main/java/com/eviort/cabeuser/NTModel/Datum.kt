package com.eviort.cabeuser.NTModel

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

class Datum : Serializable {
    @SerializedName("estimated_fare")
    @Expose
    var estimatedFare: String? = null

    @SerializedName("distance")
    @Expose
    var distance: String? = null

    @SerializedName("distance_unit")
    @Expose
    var distanceUnit: String? = null

    @SerializedName("fare_type")
    @Expose
    var fareType: String? = null

    @SerializedName("fare_base")
    @Expose
    var fareBase: String? = null

    @SerializedName("base_dist")
    @Expose
    var baseDist: String? = null

    @SerializedName("distance_fare")
    @Expose
    var distanceFare: String? = null

    @SerializedName("min_fare")
    @Expose
    var minFare: String? = null

    @SerializedName("fare_waiting")
    @Expose
    var fareWaiting: String? = null

    @SerializedName("estimated_time")
    @Expose
    var estimatedTime: String? = null

    @SerializedName("time")
    @Expose
    var time: String? = null

    @SerializedName("id")
    @Expose
    var Id: String? = null

    @SerializedName("service_id")
    @Expose
    var serviceId: Int? = null

    @SerializedName("service_name")
    @Expose
    var serviceName: String? = null

    @SerializedName("service_image")
    @Expose
    var serviceImage: String? = null

    @SerializedName("description_image")
    @Expose
    var descriptionImage: String? = null

    @SerializedName("currency")
    @Expose
    var currency: String? = null

    @SerializedName("description")
    @Expose
    var description: String? = null

    @SerializedName("payment_description")
    @Expose
    var fareDescription: String? = null

    @SerializedName("seats_available")
    @Expose
    var seatsAvailable: String? = null
}