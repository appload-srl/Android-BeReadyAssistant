package it.bereadysoftware.assistant.android.frontend

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.android.tools.screenshot.PreviewTest
import it.bereadysoftware.assistant.android.common.compose.theme.HAThemeForPreview
import it.bereadysoftware.assistant.android.compose.HAPreviews

class FrontendScreenshotTest {
    @PreviewTest
    @HAPreviews
    @Composable
    fun `FrontendScreen`() {
        HAThemeForPreview {
            FrontendScreen(modifier = Modifier)
        }
    }
}
