package it.bereadysoftware.assistantsensors

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import it.bereadysoftware.assistant.common.R
import it.bereadysoftware.assistant.common.sensors.SensorManager

class HealthConnectSensorManager : SensorManager {
    companion object {
        fun getPermissionResultContract(): ActivityResultContract<Set<String>, Set<String>>? = null

        fun getPermissionIntent(): Intent? = null
    }

    override val name: Int
        get() = R.string.sensor_name_health_connect

    override fun requiredPermissions(sensorId: String): Array<String> {
        return emptyArray()
    }

    override suspend fun requestSensorUpdate(context: Context) {
    }

    override suspend fun getAvailableSensors(context: Context): List<SensorManager.BasicSensor> {
        return listOf()
    }
}
