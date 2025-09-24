package it.bereadysoftware.assistant.tiles

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import dagger.hilt.android.AndroidEntryPoint
import it.bereadysoftware.assistant.common.data.prefs.WearPrefsRepositoryImpl
import it.bereadysoftware.assistanthome.HomeActivity
import javax.inject.Inject
import kotlinx.coroutines.launch

@AndroidEntryPoint
class OpenTileSettingsActivity : androidx.appcompat.app.AppCompatActivity() {

    @Inject
    lateinit var wearPrefsRepository: WearPrefsRepositoryImpl

    companion object {

        const val TILE_ID_KEY = "tile_id"
        private const val TILE_ID_CLOCKWORK = "com.google.android.clockwork.EXTRA_PROVIDER_CONFIG_TILE_ID"
        const val CONFIG_CAMERA_TILE = "ConfigCameraTile"
        const val CONFIG_SHORTCUT_TILE = "ConfigShortcutsTile"
        const val CONFIG_TEMPLATE_TILE = "ConfigTemplateTile"
        const val CONFIG_THERMOSTAT_TILE = "ConfigThermostatTile"

        fun newInstance(context: ComponentActivity, action: String, tileId: Int): Intent {
            return Intent(
                context,
                OpenTileSettingsActivity::class.java,
            )
                .setAction(action)
                .putExtra(TILE_ID_KEY, tileId)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val extras = intent.extras
        val tileId = when {
            extras?.containsKey(TILE_ID_CLOCKWORK) == true -> extras.getInt(TILE_ID_CLOCKWORK)
            extras?.containsKey(TILE_ID_KEY) == true -> extras.getInt(TILE_ID_KEY)
            else -> null
        }
        tileId?.takeIf { it != 0 }?.let {
            val settingsIntent = when (intent.action) {
                CONFIG_CAMERA_TILE ->
                    _root_ide_package_.it.bereadysoftware.assistant.home.HomeActivity.Companion.getCameraTileSettingsIntent(
                        context = this,
                        tileId = it,
                    )
                CONFIG_SHORTCUT_TILE -> {
                    lifecycleScope.launch {
                        wearPrefsRepository.getTileShortcutsAndSaveTileId(tileId)
                    }
                    _root_ide_package_.it.bereadysoftware.assistant.home.HomeActivity.Companion.getShortcutsTileSettingsIntent(
                        context = this,
                        tileId = it,
                    )
                }
                CONFIG_TEMPLATE_TILE -> {
                    lifecycleScope.launch {
                        wearPrefsRepository.getTemplateTileAndSaveTileId(tileId)
                    }
                    _root_ide_package_.it.bereadysoftware.assistant.home.HomeActivity.Companion.getTemplateTileSettingsIntent(
                        context = this,
                        tileId = it,
                    )
                }
                CONFIG_THERMOSTAT_TILE ->
                    _root_ide_package_.it.bereadysoftware.assistant.home.HomeActivity.Companion.getThermostatTileSettingsIntent(
                        context = this,
                        tileId = it,
                    )
                else -> null
            }
            settingsIntent?.let { startActivity(settingsIntent) }
        }
        finish()
    }
}
