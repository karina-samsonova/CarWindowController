package com.example.carwindowcontroller;

import com.example.carwindowcontroller.WindowStatus;
import com.example.carwindowcontroller.VehicleState;

interface ICanBusService {
    void setVehicleState(in VehicleState vehicleState, int i);
    WindowStatus getWindowStatus();
}