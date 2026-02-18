package com.example.carwindowcontroller;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public enum VehicleState implements Parcelable {


    ALL_WINDOW_CONTROL(207),

    ALL_FRONT_WINDOW_CONTROL(210),
    ALL_REAR_WINDOW_CONTROL(211),
    ALL_LEFT_WINDOW_CONTROL(CarSignalCommType.KEY_EVENT.CCP_DOWN_RIGHT),
    ALL_RIGHT_WINDOW_CONTROL(209),
    DRIVER_WINDOW_CONTROL(BAPCmdCommType.BAPOpsCMD.BAP_OPS_INFO_REQUEST_4_CMD),
    PAS_WIDOW_CONTROL(BAPCmdCommType.BAPOpsCMD.BAP_OPS_INFO_REQUEST_5_CMD),
    LEFT_BACK_WINDOW_CONTROL(205),
    RIGHT_BACK_WINDOW_CONTROL(206);
    public static final int AutoCloseWindowsMode_BY_LOCKDOOR = 1;
    public static final int AutoCloseWindowsMode_BY_RKE = 0;
    public static final Creator<VehicleState> CREATOR = new Creator<VehicleState>() {
        @Override
        public VehicleState createFromParcel(Parcel source) {
            VehicleState state = VehicleState.values()[source.readInt()];
            state.value = source.readInt();
            return state;
        }

        @Override
        public VehicleState[] newArray(int size) {
            return new VehicleState[size];
        }
    };
    private int value;

    VehicleState(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(ordinal());
        dest.writeInt(this.value);
    }

    static class AnonymousClass1 implements Creator<VehicleState> {

        @Override
        public VehicleState createFromParcel(Parcel source) {
            VehicleState state = VehicleState.values()[source.readInt()];
            state.value = source.readInt();
            return state;
        }

        @Override
        public VehicleState[] newArray(int size) {
            return new VehicleState[size];
        }
    }

    public static VehicleState getVehicleState(int value) {
        for (VehicleState state : values()) {
            if (state.getValue() == value) {
                return state;
            }
        }
        return null;
    }
}