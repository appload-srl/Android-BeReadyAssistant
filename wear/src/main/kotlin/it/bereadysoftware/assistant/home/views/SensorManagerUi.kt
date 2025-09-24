package it.bereadysoftware.assistant.home.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.CircularProgressIndicator
import androidx.wear.tooling.preview.devices.WearDevices
import it.bereadysoftware.assistant.common.R
import it.bereadysoftware.assistant.common.sensors.SensorManager
import it.bereadysoftware.assistant.database.sensor.Sensor
import it.bereadysoftware.assistant.util.batterySensorManager
import it.bereadysoftware.assistant.util.sensorList
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistantviews.ListHeader
import it.bereadysoftware.assistantviews.ThemeLazyColumn

@Composable
fun SensorManagerUi(
    allSensors: List<Sensor>?,
    allAvailSensors: List<SensorManager.BasicSensor>?,
    sensorManager: SensorManager,
    onSensorClicked: (String, Boolean) -> Unit,
) {
    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        _root_ide_package_.it.bereadysoftware.assistant.views.ThemeLazyColumn {
            item {
                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(id = sensorManager.name)
            }
            val currentSensors = allSensors?.filter { sensor ->
                allAvailSensors?.firstOrNull { availableSensor ->
                    sensor.id == availableSensor.id
                } != null
            }

            if (allAvailSensors?.isEmpty() == true) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(id = R.string.loading)
                        CircularProgressIndicator()
                    }
                }
            } else {
                allAvailSensors?.size?.let { int ->
                    items(int, { allAvailSensors[it].id }) { index ->
                        val basicSensor = allAvailSensors[index]
                        val sensor = currentSensors?.firstOrNull { sensor ->
                            sensor.id == basicSensor.id
                        }
                        SensorUi(
                            sensor = sensor,
                            manager = sensorManager,
                            basicSensor = basicSensor,
                        ) { sensorId, enabled -> onSensorClicked(sensorId, enabled) }
                    }
                }
            }
        }
    }
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
private fun PreviewSensorManagerUI() {
    CompositionLocalProvider {
        SensorManagerUi(
            allSensors = listOf(),
            allAvailSensors = _root_ide_package_.it.bereadysoftware.assistant.util.sensorList,
            sensorManager = _root_ide_package_.it.bereadysoftware.assistant.util.batterySensorManager,
        ) { _, _ -> }
    }
}
