package it.bereadysoftware.assistant.android.common.data.websocket.impl.entities

import it.bereadysoftware.assistant.android.common.data.integration.Entity
import kotlinx.serialization.Serializable

@Serializable
data class StateChangedEvent(val entityId: String, val oldState: Entity? = null, val newState: Entity? = null)
