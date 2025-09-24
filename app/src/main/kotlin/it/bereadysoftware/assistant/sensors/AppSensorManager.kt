package it.bereadysoftware.assistant.sensors

import it.bereadysoftware.assistant.BuildConfig
import it.bereadysoftware.assistant.common.sensors.AppSensorManagerBase

class AppSensorManager : AppSensorManagerBase() {

    override fun getCurrentVersion(): String = BuildConfig.VERSION_NAME
}
