package it.bereadysoftware.assistant.android.onboarding.manualserver

import androidx.compose.runtime.Composable
import com.android.tools.screenshot.PreviewTest
import it.bereadysoftware.assistant.android.common.compose.theme.HAThemeForPreview
import it.bereadysoftware.assistant.android.compose.HAPreviews

class ManualServerScreenshotTest {

    @PreviewTest
    @HAPreviews
    @Composable
    fun `ManualServerScreen empty`() {
        HAThemeForPreview {
            ManualServerScreen(
                isServerUrlValid = false,
                onBackClick = {},
                onConnectClick = {},
                onHelpClick = {},
                onServerUrlChange = {},
                serverUrl = "",
            )
        }
    }

    @PreviewTest
    @HAPreviews
    @Composable
    fun `ManualServerScreen with wrong url`() {
        HAThemeForPreview {
            ManualServerScreen(
                isServerUrlValid = false,
                onBackClick = {},
                onConnectClick = {},
                onHelpClick = {},
                onServerUrlChange = {},
                serverUrl = "hello://world.com",
            )
        }
    }

    @PreviewTest
    @HAPreviews
    @Composable
    fun `ManualServerScreen with valid url`() {
        HAThemeForPreview {
            ManualServerScreen(
                isServerUrlValid = true,
                onBackClick = {},
                onConnectClick = {},
                onHelpClick = {},
                onServerUrlChange = {},
                serverUrl = "http://world.com",
            )
        }
    }
}
