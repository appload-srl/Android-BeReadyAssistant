package it.bereadysoftware.assistant.home.views

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.Text
import androidx.wear.tooling.preview.devices.WearDevices
import it.bereadysoftware.assistant.common.R as commonR
import it.bereadysoftware.assistant.common.sensors.SensorManager
import it.bereadysoftware.assistantsensors.SensorReceiver
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistanttheme.getFilledTonalButtonColors
import it.bereadysoftware.assistantviews.ListHeader
import it.bereadysoftware.assistantviews.ThemeLazyColumn

@Composable
fun SensorsView(onClickSensorManager: (SensorManager) -> Unit) {
    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        val sensorManagers = getSensorManagers()
        _root_ide_package_.it.bereadysoftware.assistant.views.ThemeLazyColumn {
            item {
                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(id = commonR.string.sensors)
            }
            items(sensorManagers.size, { sensorManagers[it].name }) { index ->
                val manager = sensorManagers[index]
                Row {
                    Button(
                        modifier = Modifier
                            .fillMaxWidth(),
                        colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
                        label = { Text(stringResource(manager.name)) },
                        onClick = { onClickSensorManager(manager) },
                    )
                }
            }
        }
    }
}

@Composable
fun getSensorManagers(): List<SensorManager> {
    val context = LocalContext.current
    return _root_ide_package_.it.bereadysoftware.assistant.sensors.SensorReceiver.Companion.MANAGERS.sortedBy {
        context.getString(it.name)
    }.filter { it.hasSensor(context) }
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
private fun PreviewSensorsView() {
    CompositionLocalProvider {
        SensorsView {}
    }
}
