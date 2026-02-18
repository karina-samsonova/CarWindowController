package com.example.carwindowcontroller

enum class WindowPositionControl(
    val commandValue: Int
) {
    FULL_OPEN(3),
    FULL_CLOSE(1),
    STEP_OPEN(4),
    STEP_CLOSE(2),
    VENT(6)
}