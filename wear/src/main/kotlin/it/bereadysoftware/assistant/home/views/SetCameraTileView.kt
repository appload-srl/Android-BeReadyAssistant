package it.bereadysoftware.assistant.home.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.Text
import com.mikepenz.iconics.compose.Image
import com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial
import it.bereadysoftware.assistant.common.R
import it.bereadysoftware.assistant.common.R as commonR
import it.bereadysoftware.assistant.common.data.integration.Entity
import it.bereadysoftware.assistant.common.data.integration.friendlyName
import it.bereadysoftware.assistant.common.data.integration.getIcon
import it.bereadysoftware.assistant.database.wear.CameraTile
import it.bereadysoftware.assistant.util.intervalToString
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistanttheme.getFilledTonalButtonColors
import it.bereadysoftware.assistanttheme.wearColorScheme
import it.bereadysoftware.assistanttiles.CameraTile.Companion.DEFAULT_REFRESH_INTERVAL
import it.bereadysoftware.assistantviews.ListHeader
import it.bereadysoftware.assistantviews.ThemeLazyColumn

@Composable
fun SetCameraTileView(
    tile: CameraTile?,
    entities: List<Entity>?,
    onSelectEntity: () -> Unit,
    onSelectRefreshInterval: () -> Unit,
) {
    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        _root_ide_package_.it.bereadysoftware.assistant.views.ThemeLazyColumn {
            item {
                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(commonR.string.camera_tile)
            }
            item {
                val entity = tile?.entityId?.let { tileEntityId ->
                    entities?.firstOrNull { it.entityId == tileEntityId }
                }
                val icon =
                    entity?.getIcon(LocalContext.current) ?: CommunityMaterial.Icon3.cmd_video
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    icon = {
                        Image(
                            asset = icon,
                            colorFilter = ColorFilter.tint(
                                _root_ide_package_.it.bereadysoftware.assistant.theme.wearColorScheme.onSurface,
                            ),
                        )
                    },
                    colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
                    label = {
                        Text(
                            text = stringResource(id = R.string.choose_entity),
                        )
                    },
                    secondaryLabel = {
                        Text(entity?.friendlyName ?: tile?.entityId ?: "")
                    },
                    onClick = onSelectEntity,
                )
            }

            item {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    icon = {
                        Image(
                            asset = CommunityMaterial.Icon3.cmd_timer_cog,
                            colorFilter = ColorFilter.tint(
                                _root_ide_package_.it.bereadysoftware.assistant.theme.wearColorScheme.onSurface,
                            ),
                        )
                    },
                    colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
                    label = {
                        Text(
                            text = stringResource(id = R.string.refresh_interval),
                        )
                    },
                    secondaryLabel = {
                        Text(
                            intervalToString(
                                LocalContext.current,
                                (
                                    tile?.refreshInterval
                                        ?: _root_ide_package_.it.bereadysoftware.assistant.tiles.CameraTile.Companion.DEFAULT_REFRESH_INTERVAL
                                    ).toInt(),
                            ),
                        )
                    },
                    onClick = onSelectRefreshInterval,
                )
            }
        }
    }
}
