package it.bereadysoftware.assistantcompose

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.android.tools.screenshot.PreviewTest
import it.bereadysoftware.assistant.common.compose.theme.HAThemeForPreview
import it.bereadysoftware.assistant.compose.HAApp
import it.bereadysoftware.assistant.compose.HAPreviews

class HAAppScreenshotTest {

    @PreviewTest
    @HAPreviews
    @Composable
    fun `HAApp no start destination shows loading screen`() {
        HAThemeForPreview {
            HAApp(navController = rememberNavController(), startDestination = null)
        }
    }
}
