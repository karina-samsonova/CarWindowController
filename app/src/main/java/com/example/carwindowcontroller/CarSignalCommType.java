package com.example.carwindowcontroller;

public interface CarSignalCommType {

    public static final class BUS_STATE {
        public static final int ERROR = 1;
        public static final int INVALID = 255;
        public static final int NORMAL = 0;
    }

    public static final class DEVICE_ANT {
        public static final int INVALID = 255;
        public static final int NORMAL = 0;
        public static final int OPEN = 1;
        public static final int SHORT = 2;
    }

    public static final class FACTORY_MODE_KEY {
        public static final int FACTORY_MODE = 1;
        public static final int NONE = 0;
        public static final int PHONE_MODE = 2;
    }

    public static final class KEY_EVENT {
        public static final int AUDIO = 22;
        public static final int BACK = 9;
        public static final int BACKLIGHT_DOWN = 26;
        public static final int BACKLIGHT_UP = 25;
        public static final int CCP_CAPTURE = 212;
        public static final int CCP_DOWN = 195;
        public static final int CCP_DOWN_LEFT = 207;
        public static final int CCP_DOWN_RIGHT = 208;
        public static final int CCP_KNOB_LEFT = 200;
        public static final int CCP_KNOB_RIGHT = 199;
        public static final int CCP_LEFT = 196;
        public static final int CCP_MEDIA = 213;
        public static final int CCP_OPERATE_OK = 198;
        public static final int CCP_RIGHT = 197;
        public static final int CCP_UP = 194;
        public static final int CCP_UP_LEFT = 205;
        public static final int CCP_UP_RIGHT = 206;
        public static final int FP_KNON_E = 37;
        public static final int FP_KNON_V = 36;
        public static final int FP_Knob = 32;
        public static final int FP_MEDIA = 23;
        public static final int FP_OPERATE = 24;
        public static final int HOME = 12;
        public static final int ICALL = 28;
        public static final int IVOKA = 20;
        public static final int LINK = 21;
        public static final int MFC_FP_Knob = 33;
        public static final int MUTE = 14;
        public static final int NAVI = 29;
        public static final int PHONE = 11;
        public static final int POWER = 17;
        public static final int RADIO = 30;
        public static final int RADIO_FREQUENCY_DOWN = 4;
        public static final int RADIO_FREQUENCY_UP = 3;
        public static final int RADIO_NEXT_STATION = 143;
        public static final int SEEK_DOWN = 16;
        public static final int SEEK_UP = 15;
        public static final int SETUP = 27;
        public static final int SRC = 18;
        public static final int SWC_ESC = 49;
        public static final int SWC_MUTE_SRC = 7;
        public static final int SWC_PHONE = 5;
        public static final int SWC_SEEK_DOWN = 1;
        public static final int SWC_SEEK_UP = 2;
        public static final int SWC_SEL = 48;
        public static final int TRANS_MODE_KEY = 241;
        public static final int VIDEO = 31;
        public static final int VOL_DOWN = 2;
        public static final int VOL_UP = 1;
    }

    public static final class KEY_STATE {
        public static final int KEY_LONG_PRESSED = 3;
        public static final int KEY_PRESSED = 1;
        public static final int KEY_RELEASE = 0;
    }

    public static final class MCU_COMMAND_REQUEST {
        public static final int CIS_BL_KEY_VALUE_CMD_ID_GET = 38;
        public static final int CIS_BL_KEY_VALUE_CMD_ID_SET = 39;
        public static final int CIS_BL_STATE_CMD_ID_GET = 35;
        public static final int CIS_BL_STATE_CMD_ID_SET = 40;
        public static final int CIS_BL_VALUE_CMD_ID_GET = 36;
        public static final int CIS_BL_VALUE_CMD_ID_SET = 37;
        public static final int CIS_CARSAFE_STATE_CMD_ID_GET = 47;
        public static final int CIS_DIAG_AM_INFO_CMD_ID = 88;
        public static final int CIS_DIAG_ANT_CMD_ID_GET = 132;
        public static final int CIS_DIAG_CANBUS_CMD_ID = 66;
        public static final int CIS_DIAG_FM_INFO_CMD_ID = 89;
        public static final int CIS_DIAG_LCD_BOARD_TEMP_CMD_ID = 53;
        public static final int CIS_DIAG_LINBUS_CMD_ID = 24;
        public static final int CIS_DIAG_MAIN_BOARD_TEMP_CMD_ID = 54;
        public static final int CIS_DIAG_MAIN_DAB_ANT_CMD_ID = 26;
        public static final int CIS_DIAG_MAIN_GPS_ANT_GET_CMD_ID = 21;
        public static final int CIS_DIAG_MAIN_MIC1_CMD_ID = 27;
        public static final int CIS_DIAG_MAIN_MIC2_CMD_ID = 28;
        public static final int CIS_DIAG_MAIN_SPEAKER_CMD_ID = 23;
        public static final int CIS_DIAG_MCU_WTD_CMD_ID = 25;
        public static final int CIS_DIAG_MUSIC_INFO_CMD_ID = 82;
        public static final int CIS_DIAG_TUNER_ANT_CMD_ID = 20;
        public static final int CIS_DIAG_USB1_STATE_CMD_ID = 31;
        public static final int CIS_DIAG_USB2_STATE_CMD_ID = 32;
        public static final int CIS_GET_MCU_POLICY = 74;
        public static final int CIS_KEY_CMD_ID_FACTORY_MODE_KEY_GET = 34;
        public static final int CIS_KEY_CMD_ID_RECOVERY_KEY_GET = 33;
        public static final int CIS_LIGHTSENSOR_STATE_CMD_ID_GET = 49;
        public static final int CIS_MCU_DOOR_STATE_GET = 67;
        public static final int CIS_MCU_VOLTAGE_STATE_GET = 68;
        public static final int CIS_PASDIAG_LCD_BOARD_TEMP_CMD_ID = 129;
        public static final int CIS_PASLIGHTSENSOR_STATE_CMD_ID_GET = 128;
        public static final int CIS_PA_GET_MUTE_STATE = 18;
        public static final int CIS_PA_SET_MUTE_STATE = 19;
        public static final int CIS_POWER_CMD_ID_GET_ACC = 43;
        public static final int CIS_POWER_CMD_ID_GET_MCU_PM_MODE = 16;
        public static final int CIS_POWER_CMD_ID_GET_MCU_PS = 17;
        public static final int CIS_POWER_CMD_ID_SET_MPU_PM_MODE = 15;
        public static final int CIS_POWER_OFF_CMD_ID_SET = 50;
        public static final int CIS_REVERSE_STATE_CMD_ID_GET = 46;
        public static final int CIS_SYS_ALARM_GET_CMD_ID = 8;
        public static final int CIS_SYS_ALARM_SET_CMD_ID = 9;
        public static final int CIS_SYS_ALARM_SW_GET_CMD_ID = 10;
        public static final int CIS_SYS_ALARM_SW_SET_CMD_ID = 11;
        public static final int CIS_SYS_BT_MAC_SET_CMD_ID = 113;
        public static final int CIS_SYS_CHC_MCU_CMD_ID = 4;
        public static final int CIS_SYS_CMD_ID_GET_AUDIO_SOURCE_TYPE = 84;
        public static final int CIS_SYS_CMD_ID_GET_BT_PHONE_STATE = 71;
        public static final int CIS_SYS_CMD_ID_SET_AUDIO_SOURCE_TYPE = 83;
        public static final int CIS_SYS_CMD_ID_SET_BT_PHONE_STATE = 70;
        public static final int CIS_SYS_CMD_ID_SET_VEHICLE_VIN_CODE = 93;
        public static final int CIS_SYS_ETHENET_LINK_SET_CMD = 115;
        public static final int CIS_SYS_ETHENET_STATUS_SET_CMD = 114;
        public static final int CIS_SYS_HW_VERS_MCU_CMD_ID = 1;
        public static final int CIS_SYS_KERNEL_VERS_CMD_ID = 116;
        public static final int CIS_SYS_KEY_CTL_CMD_ID_GET = 78;
        public static final int CIS_SYS_KEY_CTL_CMD_ID_SET = 79;
        public static final int CIS_SYS_MPU_CKSUM_SET_CMD_ID = 14;
        public static final int CIS_SYS_RTC_GET_CMD_ID = 6;
        public static final int CIS_SYS_RTC_SET_CMD_ID = 7;
        public static final int CIS_SYS_SW_DATE_MCU_CMD_ID = 3;
        public static final int CIS_SYS_SW_VERS_CAN_CMD_ID = 76;
        public static final int CIS_SYS_SW_VERS_MCU_CMD_ID = 2;
        public static final int CIS_SYS_VEHICLE_TYPE_CMD_ID = 112;
        public static final int CIS_SYS_VEHI_CONFIG_GET_CMD_ID = 13;
        public static final int CIS_SYS_VEHI_CONFIG_SET_CMD_ID = 96;
        public static final int CIS_SYS_VEHI_LOGISTICS = 105;
        public static final int CIS_SYS_VEHI_TYPE_GET_CMD_ID = 12;
        public static final int CIS_SYS_WAKEUP_SRC_CMD_ID = 5;
        public static final int CIS_SYS_WHEEL_KEY_CHANNEL_LINE1_CMD_ID_GET = 80;
        public static final int CIS_SYS_WHEEL_KEY_CHANNEL_LINE2_CMD_ID_GET = 81;
        public static final int CIS_TBOX_MUTE_PIN_STATE_ID_GET = 45;
        public static final int CIS_TIMERMODE_STATE_CMD_ID_GET = 55;
        public static final int CIS_TIMERMODE_STATE_CMD_ID_SET = 56;
        public static final int CIS_VBUS_STATE_CMD_ID_GET = 41;
        public static final int CIS_VBUS_STATE_CMD_ID_SET = 42;
    }

    public static final class MCU_COMMAND_REQUEST_LEN {
        public static final int CIS_BACKLIGHT_STATE_LEN = 1;
        public static final int CIS_BL_KEY_VALUE_CMD_ID_GET_LEN = 1;
        public static final int CIS_BL_KEY_VALUE_CMD_ID_SET_LEN = 1;
        public static final int CIS_BL_STATE_CMD_ID_GET_LEN = 1;
        public static final int CIS_BL_STATE_CMD_ID_SET_LEN = 1;
        public static final int CIS_BL_VALUE_CMD_ID_GET_LEN = 1;
        public static final int CIS_BL_VALUE_CMD_ID_SET_LEN = 1;
        public static final int CIS_DIAG_ANT_CMD_ID_GET_LEN = 2;
        public static final int CIS_DIAG_CANBUS_CMD_ID_LEN = 1;
        public static final int CIS_DIAG_LCD_BOARD_TEMP_CMD_ID_LEN = 1;
        public static final int CIS_DIAG_LINBUS_CMD_ID_LEN = 1;
        public static final int CIS_DIAG_MAIN_BOARD_TEMP_CMD_ID_LEN = 2;
        public static final int CIS_DIAG_MAIN_DAB_ANT_CMD_ID_LEN = 1;
        public static final int CIS_DIAG_MAIN_GPS_ANT_GET_CMD_ID_LEN = 1;
        public static final int CIS_DIAG_MAIN_MIC1_CMD_ID = 27;
        public static final int CIS_DIAG_MAIN_MIC2_CMD_ID = 28;
        public static final int CIS_DIAG_MAIN_SPEAKER_CMD_ID_LEN = 4;
        public static final int CIS_DIAG_MCU_WTD_CMD_ID_LEN = 1;
        public static final int CIS_DIAG_MUSIC_INFO_LEN = 2;
        public static final int CIS_DIAG_TUNER_ANT_CMD_ID_LEN = 1;
        public static final int CIS_DIAG_USB1_STATE_CMD_ID = 31;
        public static final int CIS_DIAG_USB2_STATE_CMD_ID = 32;
        public static final int CIS_GET_MCU_POLICY_LEN = 2;
        public static final int CIS_KEY_CMD_ID_FACTORY_MODE_KEY_GET_LEN = 1;
        public static final int CIS_KEY_CMD_ID_RECOVERY_KEY_GET_LEN = 1;
        public static final int CIS_KEY_CTL_CMD_ID_GET_LEN = 1;
        public static final int CIS_KEY_CTL_CMD_ID_SET_LEN = 1;
        public static final int CIS_LIGHTSENSOR_STATE_CMD_ID_GET_LEN = 1;
        public static final int CIS_MCU_DOOR_STATE_GET_LEN = 1;
        public static final int CIS_MCU_VOLTAGE_STATE_GET_LEN = 1;
        public static final int CIS_PA_GET_MUTE_STATE_LEN = 1;
        public static final int CIS_PA_SET_MUTE_STATE_LEN = 1;
        public static final int CIS_POWER_CMD_ID_GET_ACC_LEN = 1;
        public static final int CIS_POWER_CMD_ID_GET_MCU_PM_MODE_LEN = 1;
        public static final int CIS_POWER_CMD_ID_GET_MCU_PS_LEN = 1;
        public static final int CIS_POWER_CMD_ID_SET_MPU_PM_MODE_LEN = 2;
        public static final int CIS_SYS_ALARM_GET_CMD_ID = 8;
        public static final int CIS_SYS_ALARM_SET_CMD_ID = 9;
        public static final int CIS_SYS_ALARM_SW_GET_CMD_ID = 10;
        public static final int CIS_SYS_ALARM_SW_SET_CMD_ID = 11;
        public static final int CIS_SYS_CHC_MCU_CMD_ID = 4;
        public static final int CIS_SYS_CMD_ID_GET_AUDIO_SOURCE_YPE_LEN = 1;
        public static final int CIS_SYS_CMD_ID_GET_BT_PHONE_STATE_LEN = 1;
        public static final int CIS_SYS_CMD_ID_SET_AUDIO_SOURCE_YPE_LEN = 1;
        public static final int CIS_SYS_CMD_ID_SET_BT_PHONE_STATE_LEN = 1;
        public static final int CIS_SYS_CMD_ID_SET_VEHICLE_VIN_CODE_LEN = 17;
        public static final int CIS_SYS_ETHENET_LINK_SET_CMD_LEN = 2;
        public static final int CIS_SYS_ETHENET_STATUS_SET_CMD_LEN = 2;
        public static final int CIS_SYS_HW_VERS_MCU_CMD_ID_LEN = 5;
        public static final int CIS_SYS_KERNEL_VERS_CMD_ID_LEN = 24;
        public static final int CIS_SYS_MPU_CKSUM_SET_CMD_ID = 14;
        public static final int CIS_SYS_RTC_GET_CMD_ID = 6;
        public static final int CIS_SYS_RTC_SET_CMD_ID_LEN = 8;
        public static final int CIS_SYS_SW_DATE_MCU_CMD_ID_LEN = 10;
        public static final int CIS_SYS_SW_VERS_CAN_CMD_ID_LEN = 12;
        public static final int CIS_SYS_SW_VERS_MCU_CMD_ID_LEN = 32;
        public static final int CIS_SYS_VEHI_CONFIG_GET_CMD_ID = 13;
        public static final int CIS_SYS_VEHI_CONFIG_GET_CMD_LEN = 10;
        public static final int CIS_SYS_VEHI_CONFIG_SET_CMD_LEN = 10;
        public static final int CIS_SYS_VEHI_TYPE_GET_CMD_ID_LEN = 1;
        public static final int CIS_SYS_WAKEUP_SRC_CMD_ID_LEN = 2;
        public static final int CIS_TBOX_MUTE_PIN_CMD_ID_GET_LEN = 1;
        public static final int CIS_TIMERMODE_STATE_CMD_ID_GET_LEN = 1;
        public static final int CIS_TIMERMODE_STATE_CMD_ID_SET_LEN = 1;
        public static final int CIS_TP_STATE_CMD_ID_GET_LEN = 1;
        public static final int CIS_TP_STATE_CMD_ID_SET_LEN = 1;
        public static final int CIS_WHEEL_KEY_CHANNEL_LINE1_CMD_ID_GET_LEN = 2;
        public static final int CIS_WHEEL_KEY_CHANNEL_LINE2_CMD_ID_GET_LEN = 2;
    }

    public static final class MCU_COMMAND_RESPONSE {
        public static final int ACC_STATE = 4;
        public static final int BACKLIGHT_STATE = 46;
        public static final int BOARD_TEMP_STATE = 11;
        public static final int CARSAFE_STATE = 9;
        public static final int FACEPLATE_KEY_CODE = 3;
        public static final int GET_AP_POWER = 1;
        public static final int GET_CANBUS_STATE = 40;
        public static final int GET_KEY_CHANNEL_LINE1_VALUE = 44;
        public static final int GET_KEY_CHANNEL_LINE2_VALUE = 45;
        public static final int GET_MCU_STATE = 38;
        public static final int GET_VOLTAGE_LOW = 42;
        public static final int HEADLIGHT_STATE = 7;
        public static final int ICU_TIME_DATA = 47;
        public static final int KEY_LIGHT_STATE = 13;
        public static final int KEY_MUTE_STATE = 12;
        public static final int KEY_VOLUME_STATE = 14;
        public static final int LCD_TEMP_STATE = 15;
        public static final int LIGHTSENSOR_STATE = 10;
        public static final int MB_POWER_STATE = 2;
        public static final int MCU_DIAG_REQUEST = 48;
        public static final int PA_DISTORTION_STATE = 6;
        public static final int PEPS_STATUS = 49;
        public static final int POWERKEY_STATE = 5;
        public static final int REVERSE_STATE = 8;
        public static final int TBOX_MUTE_PIN_STATE = 50;
    }

    public static final class POWERKEY_STATE {
        public static final int KEY_LONG_PRESSED = 2;
        public static final int KEY_LONG_RESET = 3;
        public static final int KEY_PRESSED = 1;
        public static final int KEY_RELEASE = 0;
    }

    public static final class SPEAKER_STATE {
        public static final int INVALID = 255;
        public static final int OPEN = 4;
        public static final int SHORT2GND = 1;
        public static final int SHORT2LOAD = 8;
        public static final int SHORT2VCC = 2;
    }

    public static final class WAKEUP_SRC {
        public static final int ACC_PIN = 16;
        public static final int AP_REBOOT = 1;
        public static final int AP_TimeOut = 4;
        public static final int CAN = 2;
        public static final int PWR_KEY = 8;
        public static final int RESET = 32;
        public static final int Wtdog = 64;
        public static final int ill = 128;
    }

    public static final class WakeupSrc {
        public static final int ACC_PIN_WAKEUP = 5;
        public static final int AP_REBOOT_WAKEUP = 1;
        public static final int AP_TIMEOUT_WAKEUP = 3;
        public static final int CAN_WAKEUP = 2;
        public static final int ILL_WAKEUP = 8;
        public static final int POWERFAIL_WAKE_UP = 9;
        public static final int PWR_KEY_WAKEUP = 4;
        public static final int RESET_WAKEUP = 6;
        public static final int WTG_WAKEUP = 7;

        public static String getWakeupSrcName(int wakeupSrc) {
            switch (wakeupSrc) {
                case 1:
                    return "AP_REBOOT_WAKEUP";
                case 2:
                    return "CAN_WAKEUP";
                case 3:
                    return "AP_TIMEOUT_WAKEUP";
                case 4:
                    return "PWR_KEY_WAKEUP";
                case 5:
                    return "ACC_PIN_WAKEUP";
                case 6:
                    return "RESET_WAKEUP";
                case 7:
                    return "WTG_WAKEUP";
                case 8:
                    return "ILL_WAKEUP";
                case 9:
                    return "POWERFAIL_WAKE_UP";
                default:
                    return "UNKNOWN WAKEUP SOURCE";
            }
        }
    }

    public static final class CurCarType {
        public static final int AP13NSE = 4;
        public static final int AP13SGE = 3;
        public static final int AS21HL = 1;
        public static final int AS21ML = 2;
        public static final int ASTEROID = 5;

        public static String Int2String(int carType) {
            switch (carType) {
                case 1:
                    return "AS21HL";
                case 2:
                    return "AS21ML";
                case 3:
                    return "AP13-SGE";
                case 4:
                    return "AP13-NSE";
                case 5:
                    return "ASTEROID";
                default:
                    return "no use";
            }
        }
    }

    public static final class MPU_PW_MODE {
        public static final int AWAKE = 1;
        public static final int FULL_ON = 0;
        public static final int REBOOT = 3;
        public static final int STANDBY = 2;

        public static String getPowerModeString(int mode) {
            switch (mode) {
                case 0:
                    return "FULL_ON";
                case 1:
                    return "AWAKE";
                case 2:
                    return "STANDBY";
                case 3:
                    return "REBOOT";
                default:
                    return "UNKNOWN";
            }
        }
    }

    public static final class MCU_PW_MODE {
        public static final int AWAKE = 1;
        public static final int FULL_ON = 0;
        public static final int REBOOT = 3;
        public static final int STANDBY = 2;

        public static String getPowerModeString(int mode) {
            switch (mode) {
                case 0:
                    return "FULL_ON";
                case 1:
                    return "AWAKE";
                case 2:
                    return "STANDBY";
                case 3:
                    return "REBOOT";
                default:
                    return "UNKNOWN";
            }
        }
    }

    public static final class BATTERY_LEVEL {
        public static final int HIGH = 2;
        public static final int LOW = 1;
        public static final int NORMAL = 0;
        public static final int VERY_HIGH = 4;
        public static final int VERY_LOW = 3;

        public static String getBatteryLevelName(int batteryLevel) {
            switch (batteryLevel) {
                case 0:
                    return "NORMAL";
                case 1:
                    return "LOW";
                case 2:
                    return "HIGH";
                case 3:
                    return "VERY_LOW";
                case 4:
                    return "VERY_HIGH";
                default:
                    return "UNKNOWN BATTERY LEVEL";
            }
        }
    }

    public static final class BOARD_TEMP {
        public static final String ACTION_HIGH_BOARD_TEMP_VOLUME_WARN = "com.qinggan.carsignal.action.high_board_temp_warning_in_volume_raise";
        public static final int COLD = 19;
        public static final int HIGH = 1;
        public static final int HOT = 3;
        public static final int NORMAL = 0;
        public static final int VERY_COLD = 20;
        public static final int VERY_HIGH = 2;
        public static final int VERY_HOT = 4;

        public static String getTempLevelName(int tempLevel) {
            switch (tempLevel) {
                case 0:
                    return "NORMAL";
                case 1:
                    return "HIGH";
                case 2:
                    return "VERY_HIGH";
                case 3:
                    return "HOT";
                case 4:
                    return "VERY_HOT";
                case 19:
                    return "COLD";
                case 20:
                    return "VERY_COLD";
                default:
                    return "UNKNOWN TEMP LEVEL";
            }
        }
    }

    public static final class LCD_TEMP {
        public static final int COLD = 19;
        public static final int HIGH = 1;
        public static final int HOT = 3;
        public static final int LITTLE_LOW = 16;
        public static final int LOW = 17;
        public static final int NORMAL = 0;
        public static final int VERY_COLD = 20;
        public static final int VERY_HOT = 4;
        public static final int VERY_LOW = 18;

        public static String getTempLevelName(int tempLevel) {
            switch (tempLevel) {
                case 0:
                    return "NORMAL";
                case 1:
                    return "HIGH";
                case 2:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                default:
                    return "UNKNOWN TEMP LEVEL";
                case 3:
                    return "HOT";
                case 4:
                    return "VERY_HOT";
                case 16:
                    return "LITTLE_LOW";
                case 17:
                    return "LOW";
                case 18:
                    return "VERY_LOW";
                case 19:
                    return "COLD";
                case 20:
                    return "VERY_COLD";
            }
        }
    }
}