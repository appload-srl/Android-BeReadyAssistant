package it.bereadysoftware.assistant.onboarding.nameyourdevice

import androidx.compose.runtime.Composable
import com.android.tools.screenshot.PreviewTest
import it.bereadysoftware.assistant.common.compose.theme.HAThemeForPreview
import it.bereadysoftware.assistant.compose.HAPreviews
import it.bereadysoftware.assistant.onboarding.nameyourdevice.NameYourDeviceScreen

class NameYourDeviceScreenshotTest {
    @PreviewTest
    @HAPreviews
    @Composable
    fun `NameYourDevice empty`() {
        HAThemeForPreview {
            NameYourDeviceScreen(
                onBackClick = {},
                deviceName = "",
                onDeviceNameChange = {},
                saveClickable = false,
                deviceNameEditable = true,
                onSaveClick = {},
                onHelpClick = {},
            )
        }
    }

    @PreviewTest
    @HAPreviews
    @Composable
    fun `NameYourDevice with a name`() {
        HAThemeForPreview {
            NameYourDeviceScreen(
                onBackClick = {},
                deviceName = "Superman",
                onDeviceNameChange = {},
                saveClickable = true,
                deviceNameEditable = true,
                onSaveClick = {},
                onHelpClick = {},
            )
        }
    }
}
