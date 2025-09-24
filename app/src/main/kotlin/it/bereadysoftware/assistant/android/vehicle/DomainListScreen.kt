package it.bereadysoftware.assistant.android.vehicle

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.car.app.CarContext
import androidx.car.app.model.Action
import androidx.car.app.model.ActionStrip
import androidx.car.app.model.GridTemplate
import androidx.car.app.model.Template
import androidx.lifecycle.lifecycleScope
import it.bereadysoftware.assistant.android.BuildConfig
import it.bereadysoftware.assistant.android.common.R
import it.bereadysoftware.assistant.android.common.data.integration.Entity
import it.bereadysoftware.assistant.android.common.data.integration.domain
import it.bereadysoftware.assistant.android.common.data.prefs.PrefsRepository
import it.bereadysoftware.assistant.android.common.data.servers.ServerManager
import it.bereadysoftware.assistant.android.common.data.websocket.impl.entities.EntityRegistryResponse
import it.bereadysoftware.assistant.android.common.util.isAutomotive
import it.bereadysoftware.assistant.android.util.vehicle.SUPPORTED_DOMAINS
import it.bereadysoftware.assistant.android.util.vehicle.getDomainList
import it.bereadysoftware.assistant.android.util.vehicle.nativeModeAction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@RequiresApi(Build.VERSION_CODES.O)
class DomainListScreen(
    carContext: CarContext,
    val serverManager: ServerManager,
    private val serverId: StateFlow<Int>,
    private val allEntities: Flow<Map<String, Entity>>,
    private val prefsRepository: PrefsRepository,
    private val entityRegistry: List<EntityRegistryResponse>?,
) : BaseVehicleScreen(carContext) {

    private val domains = mutableSetOf<String>()
    private var domainsAdded = false

    override fun onDrivingOptimizedChanged(newState: Boolean) {
        invalidate()
    }

    init {
        lifecycleScope.launch {
            allEntities.collect { entities ->
                val newDomains = entities.values
                    .map { it.domain }
                    .distinct()
                    .filter { it in SUPPORTED_DOMAINS }
                    .toSet()
                val invalidate = newDomains.size != domains.size || newDomains != domains || !domainsAdded
                domains.clear()
                domains.addAll(newDomains)
                domainsAdded = true
                if (invalidate) invalidate()
            }
        }
    }

    override fun onGetTemplate(): Template {
        val isAutomotive = carContext.isAutomotive()
        val domainList = getDomainList(
            domains,
            carContext,
            screenManager,
            serverManager,
            serverId,
            prefsRepository,
            allEntities,
            entityRegistry,
            lifecycleScope,
        )

        return GridTemplate.Builder().apply {
            setTitle(carContext.getString(R.string.all_entities))
            setHeaderAction(Action.BACK)
            if (isAutomotive && !isDrivingOptimized && BuildConfig.FLAVOR != "full") {
                setActionStrip(ActionStrip.Builder().addAction(nativeModeAction(carContext)).build())
            }
            val domainBuild = domainList.build()
            if (!domainsAdded) {
                setLoading(true)
            } else {
                setLoading(false)
                setSingleList(domainBuild)
            }
        }.build()
    }
}
