package it.bereadysoftware.assistant.android.common.data.websocket.impl.entities

import kotlinx.serialization.Serializable

@Serializable
data class ConversationSpeechPlainResponse(val plain: Map<String, String?>? = null)
