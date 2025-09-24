package it.bereadysoftware.assistant.onboarding.connection

import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import com.android.tools.screenshot.PreviewTest
import it.bereadysoftware.assistant.common.compose.theme.HAThemeForPreview
import it.bereadysoftware.assistant.compose.HAPreviews
import it.bereadysoftware.assistant.onboarding.connection.ConnectionScreen

class ConnectionScreenshotTest {

    @PreviewTest
    @HAPreviews
    @Composable
    fun `ConnectionScreen loading`() {
        HAThemeForPreview {
            ConnectionScreen(
                url = "https://www.example.com",
                isLoading = true,
                webViewClient = WebViewClient(),
                onBackClick = {},
            )
        }
    }

    @PreviewTest
    @HAPreviews
    @Composable
    fun `ConnectionScreen loaded`() {
        HAThemeForPreview {
            ConnectionScreen(
                url = "https://www.example.com",
                isLoading = false,
                webViewClient = WebViewClient(),
                onBackClick = {},
            )
        }
    }
}
