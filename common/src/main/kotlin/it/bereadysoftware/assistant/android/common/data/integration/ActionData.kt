package it.bereadysoftware.assistant.android.common.data.integration

import it.bereadysoftware.assistant.android.common.util.AnySerializer
import kotlinx.serialization.Serializable

@Serializable
data class ActionData(
    val name: String? = null,
    val description: String,
    @Serializable(with = AnySerializer::class)
    val target: Any? = false,
    val fields: Map<String, ActionFields>,
)
