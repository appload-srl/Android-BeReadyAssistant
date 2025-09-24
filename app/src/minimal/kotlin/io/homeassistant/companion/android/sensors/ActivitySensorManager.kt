package it.bereadysoftware.assistant.android.sensors

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import it.bereadysoftware.assistant.android.common.R as commonR
import it.bereadysoftware.assistant.android.common.sensors.SensorManager

class ActivitySensorManager :
    BroadcastReceiver(),
    SensorManager {

    override fun onReceive(context: Context, intent: Intent) {
        // Noop
    }
    override val name: Int
        get() = commonR.string.sensor_name_activity

    override suspend fun getAvailableSensors(context: Context): List<SensorManager.BasicSensor> {
        return listOf()
    }

    override fun requiredPermissions(sensorId: String): Array<String> {
        // Noop
        return emptyArray()
    }

    override suspend fun requestSensorUpdate(context: Context) {
        // Noop
    }
}
