package it.bereadysoftware.assistant.compose

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import it.bereadysoftware.assistant.HAStartDestinationRoute
import it.bereadysoftware.assistant.onboarding.onboarding
import it.bereadysoftware.assistantfrontend.navigation.frontendScreen
import it.bereadysoftware.assistantloading.LoadingScreen
import it.bereadysoftware.assistantloading.navigation.LoadingRoute
import it.bereadysoftware.assistantloading.navigation.loadingScreen

/**
 * Navigation host for the main application.
 *
 * This composable function sets up the navigation graph for the whole app.
 * The [NavHost] start destination is always [LoadingRoute] until something triggers a navigation
 * to a different destination.
 *
 * @param navController The [NavHostController] for managing navigation.
 * @param startDestination The initial destination of the navigation graph. If it is null [LoadingScreen]
 *                         is displayed.
 * @param onShowSnackbar A suspending function to display a snackbar.
 *                       It takes a [message] and an optional [action] label.
 *                       Returns `true` if the action was performed (if an action was provided),
 *                       `false` otherwise (e.g., dismissed).
 */
@Composable
internal fun HANavHost(
    navController: NavHostController,
    startDestination: HAStartDestinationRoute?,
    onShowSnackbar: suspend (message: String, action: String?) -> Boolean,
) {
    startDestination?.let {
        NavHost(
            navController = navController,
            startDestination = startDestination,
        ) {
            loadingScreen()
            onboarding(
                navController,
                onShowSnackbar = onShowSnackbar,
            )
            frontendScreen()
        }
    } ?: LoadingScreen()
}
