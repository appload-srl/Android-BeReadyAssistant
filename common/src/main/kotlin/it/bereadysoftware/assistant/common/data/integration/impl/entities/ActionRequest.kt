package it.bereadysoftware.assistant.common.data.integration.impl.entities

import it.bereadysoftware.assistant.common.util.MapAnySerializer
import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class ActionRequest(
    val domain: String,
    val service: String,
    @Serializable(with = MapAnySerializer::class)
    val serviceData: Map<String, @Polymorphic Any?>,
)
