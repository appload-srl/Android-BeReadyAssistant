package it.bereadysoftware.assistantlaunch.link

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.android.tools.screenshot.PreviewTest
import it.bereadysoftware.assistant.launch.link.LinkActivityScreen

class LinkActivityScreenshotTest {

    @PreviewTest
    @Preview
    @Composable
    fun `LinkActivity default screen`() {
        LinkActivityScreen()
    }
}
