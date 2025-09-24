package it.bereadysoftware.assistant.android.frontend.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import it.bereadysoftware.assistant.android.HAStartDestinationRoute
import it.bereadysoftware.assistant.android.frontend.FrontendScreen
import kotlinx.serialization.Serializable

@Serializable
internal data object FrontendRoute : HAStartDestinationRoute

internal fun NavController.navigateToFrontend(navOptions: NavOptions? = null) {
    navigate(FrontendRoute, navOptions)
}

internal fun NavGraphBuilder.frontendScreen() {
    composable<FrontendRoute> {
        FrontendScreen()
    }
}
