package com.example.carwindowcontroller

fun WindowSubject.toVehicleState(): VehicleState {
    return when (this) {
        WindowSubject.ALL_WINDOW -> VehicleState.ALL_WINDOW_CONTROL
        WindowSubject.FRONT_WINDOWS -> VehicleState.ALL_FRONT_WINDOW_CONTROL
        WindowSubject.REAR_WINDOWS -> VehicleState.ALL_REAR_WINDOW_CONTROL
        WindowSubject.LEFT_WINDOWS -> VehicleState.ALL_LEFT_WINDOW_CONTROL
        WindowSubject.RIGHT_WINDOWS -> VehicleState.ALL_RIGHT_WINDOW_CONTROL
        WindowSubject.DRIVER_WINDOW -> VehicleState.DRIVER_WINDOW_CONTROL
        WindowSubject.PAS_WINDOW -> VehicleState.PAS_WIDOW_CONTROL
        WindowSubject.LEFT_BACK_WINDOW -> VehicleState.LEFT_BACK_WINDOW_CONTROL
        WindowSubject.RIGHT_BACK_WINDOW -> VehicleState.RIGHT_BACK_WINDOW_CONTROL
    }
}