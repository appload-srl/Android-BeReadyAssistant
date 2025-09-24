package it.bereadysoftware.assistant.complications.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.FilledIconButton
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.IconButtonDefaults
import androidx.wear.compose.material3.SwitchButton
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.touchTargetAwareSize
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
import androidx.wear.tooling.preview.devices.WearDevices
import com.mikepenz.iconics.compose.Image
import it.bereadysoftware.assistant.common.R
import it.bereadysoftware.assistant.util.getIcon
import it.bereadysoftware.assistant.util.simplifiedEntity
import it.bereadysoftware.assistantcomplications.ComplicationConfigViewModel
import it.bereadysoftware.assistantdata.SimplifiedEntity
import it.bereadysoftware.assistanttheme.WearAppTheme
import it.bereadysoftware.assistanttheme.getFilledTonalButtonColors
import it.bereadysoftware.assistanttheme.getSwitchButtonColors
import it.bereadysoftware.assistanttheme.wearColorScheme
import it.bereadysoftware.assistantviews.ChooseEntityView
import it.bereadysoftware.assistantviews.ListHeader
import it.bereadysoftware.assistantviews.ThemeLazyColumn

private const val SCREEN_MAIN = "main"
private const val SCREEN_CHOOSE_ENTITY = "choose_entity"

@Composable
fun LoadConfigView(
    complicationConfigViewModel: it.bereadysoftware.assistant.complications.ComplicationConfigViewModel,
    onAcceptClicked: () -> Unit,
) {
    _root_ide_package_.it.bereadysoftware.assistant.theme.WearAppTheme {
        val swipeDismissableNavController = rememberSwipeDismissableNavController()
        SwipeDismissableNavHost(
            navController = swipeDismissableNavController,
            startDestination = SCREEN_MAIN,
        ) {
            composable(SCREEN_MAIN) {
                MainConfigView(
                    entity = complicationConfigViewModel.selectedEntity,
                    showTitle = complicationConfigViewModel.entityShowTitle,
                    showUnit = complicationConfigViewModel.entityShowUnit,
                    loadingState = complicationConfigViewModel.loadingState,
                    onChooseEntityClicked = {
                        swipeDismissableNavController.navigate(SCREEN_CHOOSE_ENTITY)
                    },
                    onShowTitleClicked = complicationConfigViewModel::setShowTitle,
                    onShowUnitClicked = complicationConfigViewModel::setShowUnit,
                    onAcceptClicked = onAcceptClicked,
                )
            }
            composable(SCREEN_CHOOSE_ENTITY) {
                _root_ide_package_.it.bereadysoftware.assistant.views.ChooseEntityView(
                    entitiesByDomainOrder = complicationConfigViewModel.entitiesByDomainOrder,
                    entitiesByDomain = complicationConfigViewModel.entitiesByDomain,
                    favoriteEntityIds = complicationConfigViewModel.favoriteEntityIds,
                    onNoneClicked = {},
                    onEntitySelected = { entity ->
                        complicationConfigViewModel.setEntity(entity)
                        swipeDismissableNavController.navigateUp()
                    },
                    allowNone = false,
                )
            }
        }
    }
}

@Composable
fun MainConfigView(
    entity: it.bereadysoftware.assistant.data.SimplifiedEntity?,
    showTitle: Boolean,
    showUnit: Boolean,
    loadingState: it.bereadysoftware.assistant.complications.ComplicationConfigViewModel.LoadingState,
    onChooseEntityClicked: () -> Unit,
    onShowTitleClicked: (Boolean) -> Unit,
    onShowUnitClicked: (Boolean) -> Unit,
    onAcceptClicked: () -> Unit,
) {
    _root_ide_package_.it.bereadysoftware.assistant.views.ThemeLazyColumn {
        item {
            _root_ide_package_.it.bereadysoftware.assistant.views.ListHeader(
                id = R.string.complication_entity_state_label,
            )
        }
        if (loadingState !=
            _root_ide_package_.it.bereadysoftware.assistant.complications.ComplicationConfigViewModel.LoadingState.ERROR
        ) {
            val loaded =
                loadingState ==
                    _root_ide_package_.it.bereadysoftware.assistant.complications.ComplicationConfigViewModel.LoadingState.READY
            item {
                val iconBitmap = _root_ide_package_.it.bereadysoftware.assistant.util.getIcon(
                    entity?.icon,
                    entity?.domain ?: "light",
                    LocalContext.current,
                )
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    icon = {
                        Image(
                            asset = iconBitmap,
                            colorFilter = ColorFilter.tint(
                                _root_ide_package_.it.bereadysoftware.assistant.theme.wearColorScheme.onSurface,
                            ),
                        )
                    },
                    colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getFilledTonalButtonColors(),
                    label = { Text(stringResource(id = R.string.choose_entity)) },
                    secondaryLabel = {
                        Text(
                            if (loaded) {
                                entity?.friendlyName ?: ""
                            } else {
                                stringResource(R.string.loading)
                            },
                        )
                    },
                    enabled = loaded,
                    onClick = onChooseEntityClicked,
                )
            }
            item {
                val isChecked = !loaded || showTitle
                SwitchButton(
                    checked = isChecked,
                    onCheckedChange = onShowTitleClicked,
                    label = { Text(stringResource(R.string.show_entity_title)) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = loaded && entity != null,
                    colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getSwitchButtonColors(),
                )
            }
            item {
                val isChecked = !loaded || showUnit
                SwitchButton(
                    checked = isChecked,
                    onCheckedChange = onShowUnitClicked,
                    label = { Text(stringResource(R.string.show_unit_title)) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = loaded && entity != null,
                    colors = _root_ide_package_.it.bereadysoftware.assistant.theme.getSwitchButtonColors(),
                )
            }

            item {
                FilledIconButton(
                    modifier = Modifier.padding(top = 8.dp)
                        .touchTargetAwareSize(IconButtonDefaults.SmallButtonSize),
                    onClick = { onAcceptClicked() },
                    enabled = loaded && entity != null,
                ) {
                    Icon(
                        Icons.Filled.Check,
                        contentDescription = stringResource(id = R.string.save),
                        modifier = Modifier.size(IconButtonDefaults.iconSizeFor(IconButtonDefaults.SmallButtonSize)),
                    )
                }
            }
        } else {
            item {
                Text(text = stringResource(R.string.error_connection_failed))
            }
        }
    }
}

@Preview(device = WearDevices.LARGE_ROUND)
@Composable
fun PreviewMainConfigView() {
    MainConfigView(
        entity = _root_ide_package_.it.bereadysoftware.assistant.util.simplifiedEntity,
        showTitle = true,
        showUnit = false,
        loadingState = _root_ide_package_.it.bereadysoftware.assistant.complications.ComplicationConfigViewModel.LoadingState.READY,
        onChooseEntityClicked = {},
        onShowTitleClicked = {},
        onShowUnitClicked = {},
        onAcceptClicked = {},
    )
}
