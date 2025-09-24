package it.bereadysoftware.assistantfrontend

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.android.tools.screenshot.PreviewTest
import it.bereadysoftware.assistant.common.compose.theme.HAThemeForPreview
import it.bereadysoftware.assistant.compose.HAPreviews

class FrontendScreenshotTest {
    @PreviewTest
    @HAPreviews
    @Composable
    fun `FrontendScreen`() {
        HAThemeForPreview {
            it.bereadysoftware.assistant.frontend.FrontendScreen(modifier = Modifier)
        }
    }
}
