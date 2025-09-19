package com.eviort.cabeuser.NTInterface

import com.eviort.cabeuser.NTModel.DriverModel


interface FirebaseDriverListener {

    fun onDriverAdded(driver: DriverModel)

    fun onDriverRemoved(driver: DriverModel)

    fun onDriverUpdated(driver: DriverModel)
}