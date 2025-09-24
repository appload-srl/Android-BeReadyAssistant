package it.bereadysoftware.assistant.onboarding.discovery

import it.bereadysoftware.assistant.common.data.HomeAssistantVersion
import java.net.URL

data class HomeAssistantInstance(val name: String, val url: URL, val version: HomeAssistantVersion)
