package it.bereadysoftware.assistant.controls

import it.bereadysoftware.assistant.common.data.websocket.impl.entities.AreaRegistryResponse

data class HaControlInfo(
    val systemId: String,
    val entityId: String,
    val serverId: Int,
    val serverName: String? = null,
    val area: AreaRegistryResponse? = null,
    val authRequired: Boolean = false,
    val baseUrl: String? = null,
    val splitMultiServerIntoStructure: Boolean = false,
)
