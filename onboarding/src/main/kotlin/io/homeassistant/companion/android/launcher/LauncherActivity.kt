package it.bereadysoftware.assistantlauncher

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.produceState
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import it.bereadysoftware.assistant.HAStartDestinationRoute
import it.bereadysoftware.assistant.common.compose.theme.HATheme
import it.bereadysoftware.assistant.compose.HAApp
import it.bereadysoftware.assistant.onboarding.OnboardingRoute
import it.bereadysoftware.assistantfrontend.navigation.FrontendRoute
import kotlinx.coroutines.flow.first

/**
 * Main entry point of the application, it is mostly responsible to hold the whole navigation of the application.
 * It also handles the splash screen display based on a condition exposed by the [LauncherViewModel].
 */
@AndroidEntryPoint
class LauncherActivity : AppCompatActivity() {
    private val viewModel: LauncherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val splashScreen = installSplashScreen()

        splashScreen.setKeepOnScreenCondition {
            viewModel.shouldShowSplashScreen()
        }

        enableEdgeToEdge()

        setContent {
            HATheme {
                val navController = rememberNavController()
                val startDestinationState =
                    produceState<HAStartDestinationRoute?>(null, viewModel) {
                        value = when (viewModel.navigationEventsFlow.first()) {
                            LauncherNavigationEvent.Frontend -> FrontendRoute
                            LauncherNavigationEvent.Onboarding -> OnboardingRoute
                        }
                    }

                HAApp(navController, startDestinationState.value)
            }
        }
    }
}
