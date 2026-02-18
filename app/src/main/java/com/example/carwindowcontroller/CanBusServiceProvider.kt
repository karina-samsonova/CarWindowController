package com.example.carwindowcontroller

import android.os.IBinder

class CanBusServiceProvider {

    val service: ICanBusService by lazy {
        val canBusBinder = Class.forName("android.os.ServiceManager")
            .getMethod("getService", String::class.java)
            .invoke(null, "qg.canbus") as IBinder

        return@lazy ICanBusService.Stub.asInterface(canBusBinder)
    }
}