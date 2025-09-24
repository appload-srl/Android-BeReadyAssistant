package it.bereadysoftware.assistant.home.views

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.Text
import androidx.wear.tooling.preview.devices.WearDevices
import it.bereadysoftware.assistant.common.R as commonR
import it.bereadysoftware.assistant.common.data.integration.Entity
import it.bereadysoftware.assistant.util.playPreviewEntityScene1
import it.bereadysoftware.assistant.util.playPreviewEntityScene2
import it.bereadysoftware.assistant.util.playPreviewEntityScene3
import it.bereadysoftware.assistant.util.previewEntity1
import it.bereadysoftware.assistant.util.previewEntity2
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistanttheme.getPrimaryButtonColors
import it.bereadysoftware.assistantviews.ExpandableListHeader
import it.bereadysoftware.assistantviews.ListHeader
import it.bereadysoftware.assistantviews.ThemeLazyColumn
import it.bereadysoftware.assistantviews.rememberExpandedStates

@Composable
fun EntityViewList(
    entityLists: Map<String, List<Entity>>,
    entityListsOrder: List<String>,
    entityListFilter: (Entity) -> Boolean,
    onEntityClicked: (String, String) -> Unit,
    onEntityLongClicked: (String) -> Unit,
    isHapticEnabled: Boolean,
    isToastEnabled: Boolean,
) {
    // Remember expanded state of each header
    val expandedStates =
        _root_ide_package_.it.bereadysoftware.assistant.views.rememberExpandedStates(
            entityLists.keys.map {
                it.hashCode()
            },
        )

    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        _root_ide_package_.it.bereadysoftware.assistant.views.ThemeLazyColumn {
            for (header in entityListsOrder) {
                val entities = entityLists[header].orEmpty()
                if (entities.isNotEmpty()) {
                    item {
                        if (entityLists.size > 1) {
                            _root_ide_package_.it.bereadysoftware.assistant.views.ExpandableListHeader(
                                string = header,
                                key = header.hashCode(),
                                expandedStates = expandedStates,
                            )
                        } else {
                            _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(header)
                        }
                    }
                    if (expandedStates[header.hashCode()]!!) {
                        val filtered = entities.filter { entityListFilter(it) }
                        items(filtered, key = { it.entityId }) { entity ->
                            EntityUi(
                                entity,
                                onEntityClicked,
                                isHapticEnabled,
                                isToastEnabled,
                            ) { entityId -> onEntityLongClicked(entityId) }
                        }

                        if (filtered.isEmpty()) {
                            item {
                                Column {
                                    Button(
                                        label = {
                                            Text(
                                                text = stringResource(commonR.string.loading_entities),
                                                textAlign = TextAlign.Center,
                                            )
                                        },
                                        onClick = { /* No op */ },
                                        colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getPrimaryButtonColors(),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
private fun PreviewEntityListView() {
    EntityViewList(
        entityLists = mapOf(
            stringResource(commonR.string.lights) to listOf(
                _root_ide_package_.it.bereadysoftware.assistant.util.previewEntity1,
                _root_ide_package_.it.bereadysoftware.assistant.util.previewEntity2,
            ),
        ),
        entityListsOrder = listOf(stringResource(commonR.string.lights)),
        entityListFilter = { true },
        onEntityClicked = { _, _ -> },
        onEntityLongClicked = { },
        isHapticEnabled = false,
        isToastEnabled = false,
    )
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
private fun PreviewEntityListScenes() {
    EntityViewList(
        entityLists = mapOf(
            stringResource(commonR.string.scenes) to
                listOf(
                    _root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene1,
                    _root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene2,
                    _root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene3,
                ),
        ),
        entityListsOrder = listOf(stringResource(commonR.string.scenes)),
        entityListFilter = { true },
        onEntityClicked = { _, _ -> },
        onEntityLongClicked = { },
        isHapticEnabled = false,
        isToastEnabled = false,
    )
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
private fun PreviewEntityListEmpty() {
    EntityViewList(
        entityLists = mapOf(
            stringResource(commonR.string.scenes) to
                listOf(_root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene1),
        ),
        entityListsOrder = listOf(stringResource(commonR.string.scenes)),
        entityListFilter = { false },
        onEntityClicked = { _, _ -> },
        onEntityLongClicked = { },
        isHapticEnabled = false,
        isToastEnabled = false,
    )
}
