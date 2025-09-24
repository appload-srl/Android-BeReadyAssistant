package it.bereadysoftware.assistant.android.onboarding

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.navOptions
import androidx.navigation.navigation
import it.bereadysoftware.assistant.android.HAStartDestinationRoute
import it.bereadysoftware.assistant.android.compose.navigateToUri
import it.bereadysoftware.assistant.android.onboarding.connection.navigation.ConnectionRoute
import it.bereadysoftware.assistant.android.onboarding.connection.navigation.connectionScreen
import it.bereadysoftware.assistant.android.onboarding.connection.navigation.navigateToConnection
import it.bereadysoftware.assistant.android.onboarding.manualserver.navigation.manualServerScreen
import it.bereadysoftware.assistant.android.onboarding.manualserver.navigation.navigateToManualServer
import it.bereadysoftware.assistant.android.onboarding.nameyourdevice.navigation.nameYourDeviceScreen
import it.bereadysoftware.assistant.android.onboarding.nameyourdevice.navigation.navigateToNameYourDevice
import it.bereadysoftware.assistant.android.onboarding.serverdiscovery.navigation.navigateToServerDiscovery
import it.bereadysoftware.assistant.android.onboarding.serverdiscovery.navigation.serverDiscoveryScreen
import it.bereadysoftware.assistant.android.onboarding.welcome.navigation.WelcomeRoute
import it.bereadysoftware.assistant.android.onboarding.welcome.navigation.welcomeScreen
import kotlinx.serialization.Serializable

@Serializable
internal data object OnboardingRoute : HAStartDestinationRoute

internal fun NavController.navigateToOnboarding(navOptions: NavOptions? = null) {
    navigate(OnboardingRoute, navOptions)
}

/**
 * Adds the onboarding graph to the [NavGraphBuilder]. It is dedicated to onboarding and can be accessed by using the
 * route [OnboardingRoute], the start destination of this graph is [WelcomeRoute].
 *
 * TODO update docs when the rest of the graph is ready.
 */
internal fun NavGraphBuilder.onboarding(
    navController: NavController,
    onShowSnackbar: suspend (message: String, action: String?) -> Boolean,
) {
    navigation<OnboardingRoute>(startDestination = WelcomeRoute) {
        welcomeScreen(
            onConnectClick = navController::navigateToServerDiscovery,
            onLearnMoreClick = {
                // TODO validate the URL to use
                navController.navigateToUri("https://www.home-assistant.io")
            },
        )
        serverDiscoveryScreen(
            onConnectClick = {
                navController.navigateToConnection(it.toString())
            },
            onBackClick = navController::popBackStack,
            onManualSetupClick = navController::navigateToManualServer,
            onHelpClick = {
                // TODO validate the URL to use
                navController.navigateToUri("https://www.home-assistant.io/installation/")
            },
        )
        manualServerScreen(
            onBackClick = navController::popBackStack,
            onConnectTo = {
                navController.navigateToConnection(it.toString())
            },
            onHelpClick = {
                // TODO validate the URL to use
                navController.navigateToUri("https://www.home-assistant.io/installation/")
            },
        )
        connectionScreen(
            onAuthenticated = { url, authCode ->
                navController.navigateToNameYourDevice(
                    url = url,
                    authCode = authCode,
                    navOptions {
                        // We don't want to come back to the connection screen if we navigate to the name your device screen
                        popUpTo<ConnectionRoute> {
                            inclusive = true
                        }
                    },
                )
            },
            onShowSnackbar = onShowSnackbar,
            onBackClick = navController::popBackStack,
            onOpenExternalLink = {
                navController.navigateToUri(it.toString())
            },
        )
        nameYourDeviceScreen(
            onBackClick = navController::popBackStack,
            onDeviceNamed = { serverId ->
                // TODO if external URL or cloud URL available go to Location otherwise go to local first
            },
            onShowSnackbar = onShowSnackbar,
            onHelpClick = {
                // TODO validate the URL to use
                navController.navigateToUri("https://www.home-assistant.io/installation/")
            },
        )
    }
}
