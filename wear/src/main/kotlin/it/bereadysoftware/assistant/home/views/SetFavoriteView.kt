package it.bereadysoftware.assistant.home.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.wear.compose.foundation.lazy.items
import androidx.wear.compose.material3.SwitchButton
import androidx.wear.compose.material3.Text
import com.mikepenz.iconics.compose.Image
import it.bereadysoftware.assistant.common.R as commonR
import it.bereadysoftware.assistant.common.data.integration.Entity
import it.bereadysoftware.assistant.common.data.integration.getIcon
import it.bereadysoftware.assistanthome.MainViewModel
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistanttheme.getSwitchButtonColors
import it.bereadysoftware.assistanttheme.wearColorScheme
import it.bereadysoftware.assistantviews.ExpandableListHeader
import it.bereadysoftware.assistantviews.ListHeader
import it.bereadysoftware.assistantviews.ThemeLazyColumn
import it.bereadysoftware.assistantviews.rememberExpandedStates
import kotlin.collections.get

@Composable
fun SetFavoritesView(
    mainViewModel: it.bereadysoftware.assistant.home.MainViewModel,
    favoriteEntityIds: List<String>,
    onFavoriteSelected: (entityId: String, isSelected: Boolean) -> Unit,
) {
    // Remember expanded state of each header
    val expandedStates =
        _root_ide_package_.it.bereadysoftware.assistant.views.rememberExpandedStates(mainViewModel.supportedDomains())

    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        _root_ide_package_.it.bereadysoftware.assistant.views.ThemeLazyColumn {
            item {
                _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(id = commonR.string.set_favorite)
            }
            for (domain in mainViewModel.entitiesByDomainOrder) {
                val entities = mainViewModel.entitiesByDomain[domain].orEmpty()
                if (entities.isNotEmpty()) {
                    item {
                        _root_ide_package_.it.bereadysoftware.assistant.views.ExpandableListHeader(
                            string = mainViewModel.stringForDomain(domain)!!,
                            key = domain,
                            expandedStates = expandedStates,
                        )
                    }
                    if (expandedStates[domain] == true) {
                        items(entities, key = { it.entityId }) { entity ->
                            FavoriteToggleChip(
                                entity = entity,
                                favoriteEntityIds = favoriteEntityIds,
                                onFavoriteSelected = onFavoriteSelected,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FavoriteToggleChip(
    entity: Entity,
    favoriteEntityIds: List<String>,
    onFavoriteSelected: (entityId: String, isSelected: Boolean) -> Unit,
) {
    val attributes = entity.attributes as Map<*, *>
    val iconBitmap = entity.getIcon(LocalContext.current)

    val entityId = entity.entityId
    val checked = favoriteEntityIds.contains(entityId)
    SwitchButton(
        checked = checked,
        onCheckedChange = {
            onFavoriteSelected(entityId, it)
        },
        modifier = Modifier
            .fillMaxWidth(),
        icon = {
            Image(
                asset = iconBitmap,
                colorFilter = ColorFilter.tint(
                    _root_ide_package_.it.bereadysoftware.assistant.theme.wearColorScheme.onSurface,
                ),
            )
        },
        label = {
            Text(
                text = attributes["friendly_name"].toString(),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        },
        colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getSwitchButtonColors(),
    )
}
