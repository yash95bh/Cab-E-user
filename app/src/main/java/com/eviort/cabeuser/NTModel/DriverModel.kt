package com.eviort.cabeuser.NTModel

class DriverModel constructor() {

    var lat: String = "0.0";
    var lng: String = "0.0";
    var true_heading: String = "00.0";
    var driverId: String = ""

    fun setLat(lat: String) = apply { this.lat = lat }

    fun setLng(lng: String) = apply { this.lng = lng }
    fun settrueheading(true_heading: String) = apply { this.true_heading = true_heading }
    fun setDriverId(driverId: String) = apply { this.driverId = driverId }

    fun updateDriver(lat: String, lng: String) {
        this.lat = lat
        this.lat = lng
    }
}