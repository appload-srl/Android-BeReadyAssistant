package it.bereadysoftware.assistant.android.sensors

import it.bereadysoftware.assistant.android.BuildConfig
import it.bereadysoftware.assistant.android.common.sensors.AppSensorManagerBase

class AppSensorManager : AppSensorManagerBase() {

    override fun getCurrentVersion(): String = BuildConfig.VERSION_NAME
}
