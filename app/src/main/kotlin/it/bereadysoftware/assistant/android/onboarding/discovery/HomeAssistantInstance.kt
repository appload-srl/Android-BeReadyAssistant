package it.bereadysoftware.assistant.android.onboarding.discovery

import it.bereadysoftware.assistant.android.common.data.HomeAssistantVersion
import java.net.URL

data class HomeAssistantInstance(val name: String, val url: URL, val version: HomeAssistantVersion)
