package it.bereadysoftware.assistant.home

import android.Manifest
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.core.app.NotificationManagerCompat
import androidx.core.net.toUri
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.wear.protolayout.ActionBuilders
import dagger.hilt.android.AndroidEntryPoint
import it.bereadysoftware.assistant.onboarding.OnboardingActivity
import it.bereadysoftware.assistanthome.views.DEEPLINK_PREFIX_SET_CAMERA_TILE
import it.bereadysoftware.assistanthome.views.DEEPLINK_PREFIX_SET_SHORTCUT_TILE
import it.bereadysoftware.assistanthome.views.DEEPLINK_PREFIX_SET_TEMPLATE_TILE
import it.bereadysoftware.assistanthome.views.DEEPLINK_PREFIX_SET_THERMOSTAT_TILE
import it.bereadysoftware.assistanthome.views.LoadHomePage
import it.bereadysoftware.assistantsensors.SensorReceiver
import it.bereadysoftware.assistantsensors.SensorWorker
import it.bereadysoftware.assistanttiles.OpenTileSettingsActivity
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeActivity :
    ComponentActivity(),
    HomeView {

    @Inject
    lateinit var presenter: HomePresenter

    private val mainViewModel by viewModels<MainViewModel>()

    private var entityUpdateJob: Job? = null

    private val permissionRequest = registerForActivityResult(ActivityResultContracts.RequestPermission()) {
        mainViewModel.refreshNotificationPermission()
    }

    companion object {
        private const val EXTRA_FROM_ONBOARDING = "from_onboarding"
        private const val LAUNCH_MODE = "launch_mode"

        fun newInstance(context: Context, fromOnboarding: Boolean = false): Intent {
            return Intent(context, HomeActivity::class.java).apply {
                putExtra(EXTRA_FROM_ONBOARDING, fromOnboarding)
            }
        }

        fun getLaunchAction(packageName: String, tileId: Int): ActionBuilders.LaunchAction {
            val androidActivity = ActionBuilders.AndroidActivity.Builder()
                .setPackageName(packageName)
                .setClassName(
                    HomeActivity::class.java.name,
                )
                .addKeyToExtraMapping(
                    LAUNCH_MODE,
                    ActionBuilders.AndroidStringExtra.Builder().setValue(
                        _root_ide_package_.it.bereadysoftware.assistant.tiles.OpenTileSettingsActivity.Companion.CONFIG_THERMOSTAT_TILE,
                    )
                        .build(),
                )
                .addKeyToExtraMapping(
                    _root_ide_package_.it.bereadysoftware.assistant.tiles.OpenTileSettingsActivity.Companion.TILE_ID_KEY,
                    ActionBuilders.AndroidIntExtra.Builder().setValue(tileId).build(),
                )
                .build()

            val launchAction = ActionBuilders.LaunchAction.Builder()
                .setAndroidActivity(androidActivity)
                .build()

            return launchAction
        }

        fun getCameraTileSettingsIntent(context: Context, tileId: Int) = Intent(
            Intent.ACTION_VIEW,
            "${_root_ide_package_.it.bereadysoftware.assistant.home.views.DEEPLINK_PREFIX_SET_CAMERA_TILE}/$tileId".toUri(),
            context,
            HomeActivity::class.java,
        )

        fun getThermostatTileSettingsIntent(context: Context, tileId: Int) = Intent(
            Intent.ACTION_VIEW,
            "${_root_ide_package_.it.bereadysoftware.assistant.home.views.DEEPLINK_PREFIX_SET_THERMOSTAT_TILE}/$tileId".toUri(),
            context,
            HomeActivity::class.java,
        )

        fun getShortcutsTileSettingsIntent(context: Context, tileId: Int) = Intent(
            Intent.ACTION_VIEW,
            "${_root_ide_package_.it.bereadysoftware.assistant.home.views.DEEPLINK_PREFIX_SET_SHORTCUT_TILE}/$tileId".toUri(),
            context,
            HomeActivity::class.java,
        )

        fun getTemplateTileSettingsIntent(context: Context, tileId: Int) = Intent(
            Intent.ACTION_VIEW,
            "${_root_ide_package_.it.bereadysoftware.assistant.home.views.DEEPLINK_PREFIX_SET_TEMPLATE_TILE}/$tileId".toUri(),
            context,
            HomeActivity::class.java,
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Get rid of me!
        presenter.init(this)

        if (intent.getStringExtra(LAUNCH_MODE) ==
            _root_ide_package_.it.bereadysoftware.assistant.tiles.OpenTileSettingsActivity.Companion.CONFIG_THERMOSTAT_TILE
        ) {
            startActivity(
                _root_ide_package_.it.bereadysoftware.assistant.tiles.OpenTileSettingsActivity.Companion.newInstance(
                    this@HomeActivity,
                    _root_ide_package_.it.bereadysoftware.assistant.tiles.OpenTileSettingsActivity.Companion.CONFIG_THERMOSTAT_TILE,
                    intent.getIntExtra(
                        _root_ide_package_.it.bereadysoftware.assistant.tiles.OpenTileSettingsActivity.Companion.TILE_ID_KEY,
                        0,
                    ),
                ),
            )
            finish()
            return
        }

        presenter.onViewReady()
        setContent {
            _root_ide_package_.it.bereadysoftware.assistant.home.views.LoadHomePage(mainViewModel)
        }

        mainViewModel.init(presenter)

        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
                launch {
                    mainViewModel.supportedEntities.collect {
                        if (entityUpdateJob?.isActive == true) entityUpdateJob?.cancel()
                        entityUpdateJob = launch { mainViewModel.entityUpdates() }
                    }
                }
                launch { mainViewModel.entityRegistryUpdates() }
                if (!mainViewModel.isFavoritesOnly) {
                    launch { mainViewModel.areaUpdates() }
                    launch { mainViewModel.deviceUpdates() }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        _root_ide_package_.it.bereadysoftware.assistant.sensors.SensorWorker.Companion.start(this)

        mainViewModel.initAllSensors()

        lifecycleScope.launch {
            if (mainViewModel.loadingState.value == MainViewModel.LoadingState.READY) {
                mainViewModel.updateUI()
            }
        }
        if (
            intent.getBooleanExtra(EXTRA_FROM_ONBOARDING, false) &&
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !NotificationManagerCompat.from(this@HomeActivity).areNotificationsEnabled()
        ) {
            permissionRequest.launch(Manifest.permission.POST_NOTIFICATIONS)
            intent.removeExtra(EXTRA_FROM_ONBOARDING)
        }
    }

    override fun onPause() {
        super.onPause()
        _root_ide_package_.it.bereadysoftware.assistant.sensors.SensorReceiver.Companion.updateAllSensors(this)
    }

    override fun onDestroy() {
        presenter.onFinish()
        super.onDestroy()
    }

    override fun displayOnBoarding() {
        val intent = _root_ide_package_.it.bereadysoftware.assistant.onboarding.OnboardingActivity.Companion.newInstance(
            this,
        )
        startActivity(intent)
        finish()
    }
}
