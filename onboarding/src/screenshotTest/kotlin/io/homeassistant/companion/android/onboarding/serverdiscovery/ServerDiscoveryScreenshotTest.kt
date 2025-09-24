package it.bereadysoftware.assistant.onboarding.serverdiscovery

import androidx.compose.runtime.Composable
import com.android.tools.screenshot.PreviewTest
import it.bereadysoftware.assistant.common.compose.theme.HAThemeForPreview
import it.bereadysoftware.assistant.common.data.HomeAssistantVersion
import it.bereadysoftware.assistant.compose.HAPreviews
import it.bereadysoftware.assistant.onboarding.serverdiscovery.NoServerFound
import it.bereadysoftware.assistant.onboarding.serverdiscovery.ServerDiscovered
import it.bereadysoftware.assistant.onboarding.serverdiscovery.ServerDiscoveryScreen
import it.bereadysoftware.assistant.onboarding.serverdiscovery.ServersDiscovered
import it.bereadysoftware.assistant.onboarding.serverdiscovery.Started
import java.net.URL

class ServerDiscoveryScreenshotTest {

    @PreviewTest
    @HAPreviews
    @Composable
    fun `ServerDiscoveryScreen scanning`() {
        HAThemeForPreview {
            ServerDiscoveryScreen(
                discoveryState = Started,
                onConnectClick = {},
                onManualSetupClick = {},
                onHelpClick = {},
                onBackClick = {},
                onDismissOneServerFound = {},
            )
        }
    }

    @PreviewTest
    @HAPreviews
    @Composable
    fun `ServerDiscoveryScreen no server found`() {
        HAThemeForPreview {
            ServerDiscoveryScreen(
                discoveryState = NoServerFound,
                onConnectClick = {},
                onManualSetupClick = {},
                onHelpClick = {},
                onBackClick = {},
                onDismissOneServerFound = {},
            )
        }
    }

    @PreviewTest
    @HAPreviews
    @Composable
    fun `ServerDiscoveryScreen with one server found`() {
        HAThemeForPreview {
            ServerDiscoveryScreen(
                discoveryState = ServerDiscovered(
                    "hello",
                    URL("http://my.homeassistant.io"),
                    HomeAssistantVersion(2042, 1, 42),
                ),
                onConnectClick = {},
                onManualSetupClick = {},
                onHelpClick = {},
                onBackClick = {},
                onDismissOneServerFound = {},
            )
        }
    }

    @PreviewTest
    @HAPreviews
    @Composable
    fun `ServerDiscoveryScreen with multiple servers found`() {
        HAThemeForPreview {
            ServerDiscoveryScreen(
                discoveryState = ServersDiscovered(
                    listOf(
                        ServerDiscovered(
                            "Mr Yellow",
                            URL("http://my.homeassistant.io"),
                            HomeAssistantVersion(2042, 1, 42),
                        ),
                        ServerDiscovered(
                            "Mr Green",
                            URL("http://ohf.org"),
                            HomeAssistantVersion(2042, 1, 42),
                        ),
                    ),
                ),
                onConnectClick = {},
                onManualSetupClick = {},
                onHelpClick = {},
                onBackClick = {},
                onDismissOneServerFound = {},
            )
        }
    }
}
