package it.bereadysoftware.assistant.android.compose

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import it.bereadysoftware.assistant.android.HAStartDestinationRoute
import it.bereadysoftware.assistant.android.frontend.navigation.frontendScreen
import it.bereadysoftware.assistant.android.loading.LoadingScreen
import it.bereadysoftware.assistant.android.loading.navigation.LoadingRoute
import it.bereadysoftware.assistant.android.loading.navigation.loadingScreen
import it.bereadysoftware.assistant.android.onboarding.onboarding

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
