package it.bereadysoftware.assistant.home.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.Text
import androidx.wear.tooling.preview.devices.WearDevices
import com.mikepenz.iconics.compose.Image
import com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial
import it.bereadysoftware.assistant.common.R
import it.bereadysoftware.assistant.util.intervalToString
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistanttheme.getFilledTonalButtonColors
import it.bereadysoftware.assistanttheme.wearColorScheme
import it.bereadysoftware.assistantviews.ListHeader
import it.bereadysoftware.assistantviews.ThemeLazyColumn

@Composable
fun TemplateTileSettingsView(templateContent: String, refreshInterval: Int, onClickRefreshInterval: () -> Unit) {
    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        _root_ide_package_.it.bereadysoftware.assistant.views.ThemeLazyColumn {
            item {
                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(id = R.string.template_tile)
            }
            item {
                Button(
                    modifier = Modifier
                        .fillMaxWidth(),
                    icon = {
                        Image(
                            asset = CommunityMaterial.Icon3.cmd_timer_cog,
                            colorFilter = ColorFilter.tint(
                                _root_ide_package_.it.bereadysoftware.assistant.theme.wearColorScheme.onSurface,
                            ),
                        )
                    },
                    colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
                    label = { Text(stringResource(R.string.refresh_interval)) },
                    secondaryLabel = {
                        Text(
                            intervalToString(
                                LocalContext.current,
                                refreshInterval,
                            ),
                        )
                    },
                    onClick = onClickRefreshInterval,
                )
            }
            item {
                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(R.string.template_tile_content)
            }
            item {
                Text(stringResource(R.string.template_tile_change_message))
            }
            item {
                Text(
                    templateContent,
                    color = Color.DarkGray,
                )
            }
        }
    }
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
private fun PreviewTemplateTileSettingView() {
    CompositionLocalProvider {
        TemplateTileSettingsView(templateContent = "test", refreshInterval = 1) {}
    }
}
