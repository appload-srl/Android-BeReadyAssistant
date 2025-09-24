package it.bereadysoftware.assistant.home.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.wear.compose.foundation.lazy.itemsIndexed
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.Text
import androidx.wear.tooling.preview.devices.WearDevices
import it.bereadysoftware.assistant.common.R as commonR
import it.bereadysoftware.assistant.common.data.prefs.impl.entities.TemplateTileConfig
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistanttheme.getFilledTonalButtonColors
import it.bereadysoftware.assistantviews.ListHeader
import it.bereadysoftware.assistantviews.ThemeLazyColumn

@Composable
fun SelectTemplateTileView(templateTiles: Map<Int, TemplateTileConfig>, onSelectTemplateTile: (tileId: Int) -> Unit) {
    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        _root_ide_package_.it.bereadysoftware.assistant.views.ThemeLazyColumn {
            item {
                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(id = commonR.string.template_tiles)
            }
            if (templateTiles.isEmpty()) {
                item {
                    Text(
                        text = stringResource(commonR.string.template_tile_no_tiles_yet),
                        textAlign = TextAlign.Center,
                    )
                }
            } else {
                itemsIndexed(templateTiles.keys.toList()) { index, templateTileId ->
                    Button(
                        modifier = Modifier
                            .fillMaxWidth(),
                        label = {
                            Text(stringResource(commonR.string.template_tile_n, index + 1))
                        },
                        onClick = { onSelectTemplateTile(templateTileId) },
                        colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
                    )
                }
            }
        }
    }
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
private fun PreviewSelectTemplateTileView() {
    SelectTemplateTileView(
        templateTiles = mapOf(
            -1 to TemplateTileConfig("Old template", 0),
            1111 to TemplateTileConfig("New template #1", 10),
            2222 to TemplateTileConfig("New template #2", 20),
        ),
        onSelectTemplateTile = {},
    )
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
private fun PreviewSelectTemplateTileEmptyView() {
    SelectTemplateTileView(
        templateTiles = mapOf(),
        onSelectTemplateTile = {},
    )
}
