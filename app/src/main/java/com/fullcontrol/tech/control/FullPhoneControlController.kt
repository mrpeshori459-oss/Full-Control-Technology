package com.fullcontrol.tech.control

enum class ControlAction {
    OPEN_APP,
    GO_HOME,
    GO_BACK,
    SCROLL_UP,
    SCROLL_DOWN,
    TAP_ELEMENT,
    STOP_ALL
}

class FullPhoneControlController {
    private var isControlEnabled: Boolean = false
    private var lastAction: ControlAction? = null

    fun enableControl() {
        isControlEnabled = true
    }

    fun disableControl() {
        isControlEnabled = false
        lastAction = ControlAction.STOP_ALL
    }

    fun isEnabled(): Boolean = isControlEnabled

    fun getLastAction(): ControlAction? = lastAction

    // Aane wale waqton mein is function ko Android AccessibilityService se jorhenge
    fun dispatchAction(action: ControlAction, target: String = ""): Boolean {
        if (!isControlEnabled && action != ControlAction.STOP_ALL) {
            return false
        }
        lastAction = action
        return true
    }
}
