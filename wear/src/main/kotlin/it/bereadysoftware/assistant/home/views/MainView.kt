package it.bereadysoftware.assistant.home.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.CircularProgressIndicator
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.ButtonDefaults
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.Text
import com.mikepenz.iconics.compose.Image
import com.mikepenz.iconics.typeface.library.community.material.CommunityMaterial
import it.bereadysoftware.assistant.common.R as commonR
import it.bereadysoftware.assistant.common.data.integration.Entity
import it.bereadysoftware.assistant.common.util.STATE_UNKNOWN
import it.bereadysoftware.assistant.util.getIcon
import it.bereadysoftware.assistant.util.onEntityClickedFeedback
import it.bereadysoftware.assistanthome.MainViewModel
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistanttheme.getFilledTonalButtonColors
import it.bereadysoftware.assistanttheme.getPrimaryButtonColors
import it.bereadysoftware.assistanttheme.wearColorScheme
import it.bereadysoftware.assistantviews.ExpandableListHeader
import it.bereadysoftware.assistantviews.ListHeader
import it.bereadysoftware.assistantviews.ThemeLazyColumn

@Composable
fun MainView(
    mainViewModel: it.bereadysoftware.assistant.home.MainViewModel,
    favoriteEntityIds: List<String>,
    onEntityClicked: (String, String) -> Unit,
    onEntityLongClicked: (String) -> Unit,
    onRetryLoadEntitiesClicked: () -> Unit,
    onSettingsClicked: () -> Unit,
    onNavigationClicked: (
        entityLists: Map<String, List<Entity>>,
        listOrder: List<String>,
        filter: (Entity) -> Boolean,
    ) -> Unit,
    isHapticEnabled: Boolean,
    isToastEnabled: Boolean,
) {
    var expandedFavorites: Boolean by rememberSaveable { mutableStateOf(true) }

    val haptic = LocalHapticFeedback.current
    val context = LocalContext.current

    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        _root_ide_package_.it.bereadysoftware.assistant.views.ThemeLazyColumn {
            if (favoriteEntityIds.isNotEmpty()) {
                item {
                    _root_ide_package_.it.bereadysoftware.assistant.views.ExpandableListHeader(
                        string = stringResource(commonR.string.favorites),
                        expanded = expandedFavorites,
                        onExpandChanged = { expandedFavorites = it },
                    )
                }
                if (expandedFavorites) {
                    items(favoriteEntityIds.size) { index ->
                        val favoriteEntityID = favoriteEntityIds[index].split(",")[0]
                        if (mainViewModel.entities.isEmpty()) {
                            // when we don't have the state of the entity, create a Chip from cache as we don't have the state yet
                            val cached =
                                mainViewModel.favoriteCaches.find { it.id == favoriteEntityID }
                            Button(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                icon = {
                                    Image(
                                        asset = _root_ide_package_.it.bereadysoftware.assistant.util.getIcon(
                                            cached?.icon,
                                            favoriteEntityID.split(".")[0],
                                            context,
                                        ),
                                        colorFilter = ColorFilter.tint(
                                            _root_ide_package_.it.bereadysoftware.assistant.theme.wearColorScheme.onSurface,
                                        ),
                                    )
                                },
                                label = {
                                    Text(
                                        text = cached?.friendlyName ?: favoriteEntityID,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                },
                                onClick = {
                                    onEntityClicked(favoriteEntityID, STATE_UNKNOWN)
                                    _root_ide_package_.it.bereadysoftware.assistant.util.onEntityClickedFeedback(
                                        isToastEnabled,
                                        isHapticEnabled,
                                        context,
                                        favoriteEntityID,
                                        haptic,
                                    )
                                },
                                colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
                            )
                        } else {
                            mainViewModel.entities.values.toList()
                                .firstOrNull { it.entityId == favoriteEntityID }
                                ?.let {
                                    EntityUi(
                                        mainViewModel.entities[favoriteEntityID]!!,
                                        onEntityClicked,
                                        isHapticEnabled,
                                        isToastEnabled,
                                    ) { entityId -> onEntityLongClicked(entityId) }
                                }
                        }
                    }
                }
            }

            if (!mainViewModel.isFavoritesOnly) {
                when (mainViewModel.loadingState.value) {
                    _root_ide_package_.it.bereadysoftware.assistant.home.MainViewModel.LoadingState.LOADING -> {
                        if (favoriteEntityIds.isEmpty()) {
                            // Add a Spacer to prevent settings being pushed to the screen center
                            item { Spacer(modifier = Modifier.fillMaxWidth()) }
                        }
                        item {
                            val minHeight =
                                if (favoriteEntityIds.isEmpty()) {
                                    LocalConfiguration.current.screenHeightDp - 64
                                } else {
                                    0
                                }
                            Column(
                                modifier = Modifier
                                    .heightIn(min = minHeight.dp)
                                    .fillMaxSize()
                                    .padding(vertical = if (favoriteEntityIds.isEmpty()) 0.dp else 32.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                            ) {
                                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(
                                    id = commonR.string.loading,
                                )
                                CircularProgressIndicator()
                            }
                        }
                    }

                    _root_ide_package_.it.bereadysoftware.assistant.home.MainViewModel.LoadingState.ERROR -> {
                        item {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                            ) {
                                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(
                                    id = commonR.string.error_loading_entities,
                                )
                                Button(
                                    label = {
                                        Text(
                                            text = stringResource(commonR.string.retry),
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.fillMaxWidth(),
                                        )
                                    },
                                    onClick = onRetryLoadEntitiesClicked,
                                    colors = ButtonDefaults.buttonColors(),
                                )
                                Spacer(modifier = Modifier.height(32.dp))
                            }
                        }
                    }

                    _root_ide_package_.it.bereadysoftware.assistant.home.MainViewModel.LoadingState.READY -> {
                        if (mainViewModel.entities.isEmpty()) {
                            item {
                                Column(
                                    modifier = Modifier.fillMaxSize(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center,
                                ) {
                                    Text(
                                        text = stringResource(commonR.string.no_supported_entities),
                                        textAlign = TextAlign.Center,
                                        style = MaterialTheme.typography.titleMedium,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 32.dp),
                                    )
                                    Text(
                                        text = stringResource(commonR.string.no_supported_entities_summary),
                                        textAlign = TextAlign.Center,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 8.dp),
                                    )
                                }
                            }
                        }

                        if (
                            mainViewModel.entitiesByArea.values.any {
                                it.isNotEmpty() &&
                                    it.any { entity ->
                                        mainViewModel.getCategoryForEntity(entity.entityId) == null &&
                                            mainViewModel.getHiddenByForEntity(entity.entityId) == null
                                    }
                            }
                        ) {
                            item {
                                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(
                                    id = commonR.string.areas,
                                )
                            }
                            for (id in mainViewModel.entitiesByAreaOrder) {
                                val entities = mainViewModel.entitiesByArea[id]
                                val entitiesToShow = entities?.filter {
                                    mainViewModel.getCategoryForEntity(it.entityId) == null &&
                                        mainViewModel.getHiddenByForEntity(it.entityId) == null
                                }
                                if (!entitiesToShow.isNullOrEmpty()) {
                                    val area = mainViewModel.areas.first { it.areaId == id }
                                    item {
                                        Button(
                                            modifier = Modifier.fillMaxWidth(),
                                            label = { Text(area.name) },
                                            onClick = {
                                                onNavigationClicked(
                                                    mapOf(area.name to entities),
                                                    listOf(area.name),
                                                ) {
                                                    mainViewModel.getCategoryForEntity(it.entityId) == null &&
                                                        mainViewModel.getHiddenByForEntity(
                                                            it.entityId,
                                                        ) == null
                                                }
                                            },
                                            colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getPrimaryButtonColors(),
                                        )
                                    }
                                }
                            }
                        }

                        val domainEntitiesFilter: (entity: Entity) -> Boolean =
                            {
                                mainViewModel.getAreaForEntity(it.entityId) == null &&
                                    mainViewModel.getCategoryForEntity(it.entityId) == null &&
                                    mainViewModel.getHiddenByForEntity(it.entityId) == null
                            }
                        if (mainViewModel.entities.values.any(domainEntitiesFilter)) {
                            item {
                                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(
                                    id = commonR.string.more_entities,
                                )
                            }
                        }
                        // Buttons for each existing category
                        for (domain in mainViewModel.entitiesByDomainOrder) {
                            val domainEntities = mainViewModel.entitiesByDomain[domain]!!
                            val domainEntitiesToShow =
                                domainEntities.filter(domainEntitiesFilter)
                            if (domainEntitiesToShow.isNotEmpty()) {
                                item {
                                    Button(
                                        modifier = Modifier.fillMaxWidth(),
                                        icon = {
                                            _root_ide_package_.it.bereadysoftware.assistant.util.getIcon(
                                                "",
                                                domain,
                                                context,
                                            ).let { Image(asset = it) }
                                        },
                                        label = { Text(mainViewModel.stringForDomain(domain)!!) },
                                        onClick = {
                                            onNavigationClicked(
                                                mapOf(
                                                    mainViewModel.stringForDomain(domain)!! to domainEntities,
                                                ),
                                                listOf(mainViewModel.stringForDomain(domain)!!),
                                                domainEntitiesFilter,
                                            )
                                        },
                                        colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getPrimaryButtonColors(),
                                    )
                                }
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(32.dp))
                        }
                        // All entities regardless of area
                        if (mainViewModel.entities.isNotEmpty()) {
                            item {
                                Button(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    icon = {
                                        Image(
                                            asset = CommunityMaterial.Icon.cmd_animation,
                                            colorFilter = ColorFilter.tint(Color.White),
                                        )
                                    },
                                    label = {
                                        Text(text = stringResource(commonR.string.all_entities))
                                    },
                                    onClick = {
                                        onNavigationClicked(
                                            mainViewModel.entitiesByDomain.mapKeys {
                                                mainViewModel.stringForDomain(
                                                    it.key,
                                                )!!
                                            },
                                            mainViewModel.entitiesByDomain.keys.map {
                                                mainViewModel.stringForDomain(
                                                    it,
                                                )!!
                                            }.sorted(),
                                        ) { true }
                                    },
                                    colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
                                )
                            }
                        }
                    }
                }
            }

            if (mainViewModel.isFavoritesOnly) {
                item {
                    Spacer(Modifier.padding(32.dp))
                }
            }

            // Settings
            item {
                Button(
                    modifier = Modifier
                        .fillMaxWidth(),
                    icon = {
                        Image(
                            asset = CommunityMaterial.Icon.cmd_cog,
                            colorFilter = ColorFilter.tint(Color.White),
                        )
                    },
                    label = { Text(stringResource(commonR.string.settings)) },
                    onClick = onSettingsClicked,
                    colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
                )
            }
        }
    }
}
