package it.bereadysoftware.assistant.common.data.websocket.impl.entities

import it.bereadysoftware.assistant.common.data.integration.ActionData
import kotlinx.serialization.Serializable

@Serializable
data class DomainResponse(val domain: String, val services: Map<String, ActionData>)
