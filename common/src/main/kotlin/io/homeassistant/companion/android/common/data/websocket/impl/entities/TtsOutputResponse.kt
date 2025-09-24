package it.bereadysoftware.assistant.common.data.websocket.impl.entities

import kotlinx.serialization.Serializable

@Serializable
data class TtsOutputResponse(val mediaId: String, val mimeType: String, val url: String)
