package it.bereadysoftware.assistant.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.ButtonDefaults
import androidx.wear.compose.material3.Text
import androidx.wear.tooling.preview.devices.WearDevices
import com.mikepenz.iconics.compose.Image
import com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial
import it.bereadysoftware.assistant.common.R as commonR
import it.bereadysoftware.assistant.common.data.integration.Entity
import it.bereadysoftware.assistant.common.data.integration.getIcon
import it.bereadysoftware.assistant.common.util.capitalize
import it.bereadysoftware.assistant.util.playPreviewEntityScene1
import it.bereadysoftware.assistant.util.playPreviewEntityScene2
import it.bereadysoftware.assistant.util.stringForDomain
import it.bereadysoftware.assistantdata.SimplifiedEntity
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistanttheme.getFilledTonalButtonColors
import java.util.Locale
import kotlin.collections.get

@Composable
fun ChooseEntityView(
    entitiesByDomainOrder: SnapshotStateList<String>,
    entitiesByDomain: SnapshotStateMap<String, SnapshotStateList<Entity>>,
    favoriteEntityIds: State<List<String>>,
    onNoneClicked: () -> Unit,
    onEntitySelected: (entity: it.bereadysoftware.assistant.data.SimplifiedEntity) -> Unit,
    allowNone: Boolean = true,
) {
    // Remember expanded state of each header
    val expandedStates = rememberExpandedStates(entitiesByDomainOrder)
    var expandedFavorites: Boolean by rememberSaveable { mutableStateOf(false) }

    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        ThemeLazyColumn {
            item {
                ListHeader(id = commonR.string.choose_entity)
            }
            if (allowNone) {
                item {
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        icon = { Image(asset = CommunityMaterial.Icon.cmd_delete) },
                        label = { Text(stringResource(id = commonR.string.none)) },
                        onClick = onNoneClicked,
                        colors = ButtonDefaults.buttonColors(
                            contentColor = Color.Black,
                        ),
                    )
                }
            }

            if (favoriteEntityIds.value.isNotEmpty()) {
                item {
                    ExpandableListHeader(
                        string = stringResource(commonR.string.favorites),
                        expanded = expandedFavorites,
                        onExpandChanged = { expandedFavorites = it },
                    )
                }
                if (expandedFavorites) {
                    items(favoriteEntityIds.value.size) { index ->
                        val favoriteEntityID = favoriteEntityIds.value[index].split(",")[0]
                        entitiesByDomain.flatMap { (_, values) -> values }
                            .firstOrNull { it.entityId == favoriteEntityID }
                            ?.let {
                                ChooseEntityChip(
                                    entity = it,
                                    onEntitySelected = onEntitySelected,
                                )
                            }
                    }
                }
            }

            for (domain in entitiesByDomainOrder) {
                val entities = entitiesByDomain[domain]
                if (!entities.isNullOrEmpty()) {
                    item {
                        ExpandableListHeader(
                            string = _root_ide_package_.it.bereadysoftware.assistant.util.stringForDomain(
                                domain,
                                LocalContext.current,
                            )
                                ?: domain.replace('_', ' ').capitalize(Locale.getDefault()),
                            key = domain,
                            expandedStates = expandedStates,
                        )
                    }
                    if (expandedStates[domain] == true) {
                        items(entities, key = { it.entityId }) { entity ->
                            ChooseEntityChip(
                                entity = entity,
                                onEntitySelected = onEntitySelected,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChooseEntityChip(
    entity: Entity,
    onEntitySelected: (entity: it.bereadysoftware.assistant.data.SimplifiedEntity) -> Unit,
) {
    val attributes = entity.attributes as Map<*, *>
    val iconBitmap = entity.getIcon(LocalContext.current)
    Button(
        modifier = Modifier
            .fillMaxWidth(),
        icon = {
            Image(
                asset = iconBitmap,
                colorFilter = ColorFilter.tint(Color.White),
            )
        },
        label = {
            Text(
                text = attributes["friendly_name"].toString(),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        },
        onClick = {
            onEntitySelected(
                _root_ide_package_.it.bereadysoftware.assistant.data.SimplifiedEntity(
                    entity.entityId,
                    attributes["friendly_name"] as String? ?: entity.entityId,
                    attributes["icon"] as String? ?: "",
                ),
            )
        },
        colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
    )
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
fun ChooseEntityViewEmptyPreview() {
    ChooseEntityView(
        entitiesByDomainOrder = remember {
            mutableStateListOf()
        },
        entitiesByDomain = remember {
            mutableStateMapOf()
        },
        favoriteEntityIds = remember { mutableStateOf(listOf()) },
        onNoneClicked = {},
        onEntitySelected = {},
        allowNone = true,
    )
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
fun ChooseEntityViewWithDataPreview() {
    ChooseEntityView(
        entitiesByDomainOrder = remember {
            mutableStateListOf(
                _root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene1.entityId,
                _root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene2.entityId,
            )
        },
        entitiesByDomain = remember {
            mutableStateMapOf(
                Pair(
                    _root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene1.entityId,
                    mutableStateListOf(_root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene1),
                ),
                Pair(
                    _root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene2.entityId,
                    mutableStateListOf(_root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene2),
                ),
            )
        },
        favoriteEntityIds = remember {
            mutableStateOf(
                listOf(_root_ide_package_.it.bereadysoftware.assistant.util.playPreviewEntityScene1.entityId),
            )
        },
        onNoneClicked = {},
        onEntitySelected = {},
        allowNone = false,
    )
}
