package com.fullcontrol.tech.camera

enum class PathStatus {
    CLEAR,
    CAUTION_LEFT,
    CAUTION_RIGHT,
    OBSTACLE_AHEAD
}

class CameraPathController {
    private var isMonitoring: Boolean = false

    fun startPathMonitoring() {
        isMonitoring = true
    }

    fun stopPathMonitoring() {
        isMonitoring = false
    }

    fun isActive(): Boolean = isMonitoring

    // Aane wale waqton mein is function ko camera frame / vision model se update karenge
    fun evaluateFrame(
        leftBlocked: Boolean = false,
        rightBlocked: Boolean = false,
        centerBlocked: Boolean = false
    ): PathStatus {
        if (!isMonitoring) return PathStatus.CLEAR
        return when {
            centerBlocked -> PathStatus.OBSTACLE_AHEAD
            leftBlocked -> PathStatus.CAUTION_LEFT
            rightBlocked -> PathStatus.CAUTION_RIGHT
            else -> PathStatus.CLEAR
        }
    }
}
