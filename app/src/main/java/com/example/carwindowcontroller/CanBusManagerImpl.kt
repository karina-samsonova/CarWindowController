package com.example.carwindowcontroller

import android.util.Log

class CanBusManagerImpl(
    canBusServiceProvider: CanBusServiceProvider
) {

    private val canBusService: ICanBusService by lazy { canBusServiceProvider.service }

    suspend fun setWindowPosition(
        subject: WindowSubject,
        windowControl: WindowPositionControl
    ) {
        Log.d(
            "GGLOG CanBusManagerImpl",
            "setWindowPosition subject=$subject, windowControl=$windowControl"
        )
        canBusService.setVehicleState(
            subject.toVehicleState(),
            windowControl.commandValue
        )
    }
}