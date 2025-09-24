package it.bereadysoftware.assistant.android.compose

import androidx.compose.ui.platform.AndroidUriHandler
import androidx.navigation.NavController

fun NavController.navigateToUri(uri: String) {
    AndroidUriHandler(context).openUri(uri)
}
