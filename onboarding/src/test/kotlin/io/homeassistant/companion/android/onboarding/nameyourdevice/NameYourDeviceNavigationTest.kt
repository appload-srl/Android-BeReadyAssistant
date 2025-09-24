package it.bereadysoftware.assistant.onboarding.nameyourdevice

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltTestApplication
import io.mockk.every
import io.mockk.mockk
import it.bereadysoftware.assistant.common.R as commonR
import it.bereadysoftware.assistant.onboarding.nameyourdevice.NameYourDeviceNavigationEvent
import it.bereadysoftware.assistant.onboarding.nameyourdevice.NameYourDeviceViewModel
import it.bereadysoftware.assistant.onboarding.nameyourdevice.navigation.HandleNameYourDeviceNavigationEvents
import it.bereadysoftware.assistant.testing.unit.ConsoleLogTree
import it.bereadysoftware.assistant.testing.unit.MainDispatcherJUnit4Rule
import it.bereadysoftware.assistantHiltComponentActivity
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import timber.log.Timber

@RunWith(RobolectricTestRunner::class)
@Config(application = HiltTestApplication::class)
@HiltAndroidTest
class NameYourDeviceNavigationTest {
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<HiltComponentActivity>()

    @get:Rule(order = 2)
    val mainDispatcherRule = MainDispatcherJUnit4Rule()

    @Before
    fun setup() {
        Timber.plant(ConsoleLogTree)
        ConsoleLogTree.verbose = true
    }

    @Test
    fun `Given HandleNameYourDeviceNavigationEvents when viewModel emits DeviceNameSaved then invoke onDeviceNamed with serverId`() = runTest {
        val sharedFlow = MutableSharedFlow<NameYourDeviceNavigationEvent>()
        val viewModel = mockk<NameYourDeviceViewModel> {
            every { navigationEventsFlow } returns sharedFlow
        }

        var serverIdSet: Int? = null

        composeTestRule.setContent {
            HandleNameYourDeviceNavigationEvents(
                viewModel,
                onDeviceNamed = {
                    serverIdSet = it
                },
                onShowSnackbar = { message, _ ->
                    true
                },
                onBackClick = {},
            )
        }

        val event = NameYourDeviceNavigationEvent.DeviceNameSaved(42).apply {
            sharedFlow.emit(this)
        }

        assertEquals(event.serverId, serverIdSet)
    }

    @Test
    fun `Given HandleNameYourDeviceNavigationEvents when viewModel emits Error then invoke onShowSnackbar and onBackClick`() = runTest {
        val sharedFlow = MutableSharedFlow<NameYourDeviceNavigationEvent>()
        val viewModel = mockk<NameYourDeviceViewModel> {
            every { navigationEventsFlow } returns sharedFlow
        }

        var errorMessage: String? = null
        var backPressed = false

        composeTestRule.setContent {
            HandleNameYourDeviceNavigationEvents(
                viewModel,
                onDeviceNamed = {},
                onShowSnackbar = { message, _ ->
                    errorMessage = message
                    true
                },
                onBackClick = {
                    backPressed = true
                },
            )
        }

        sharedFlow.emit(NameYourDeviceNavigationEvent.Error(commonR.string.webview_error))

        assertEquals(
            "There was an error loading Home Assistant, please review the connection settings and try again. We will attempt to try another provided URL when you select Refresh.",
            errorMessage,
        )
        assertTrue(backPressed)
    }
}
