package it.bereadysoftware.assistant.android.settings.gestures

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import dagger.hilt.android.AndroidEntryPoint
import it.bereadysoftware.assistant.android.settings.addHelpMenuProvider
import it.bereadysoftware.assistant.android.settings.gestures.views.GesturesScreen
import it.bereadysoftware.assistant.android.util.compose.HomeAssistantAppTheme
import kotlin.getValue

@AndroidEntryPoint
class GesturesFragment : Fragment() {

    val viewModel: GesturesViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return ComposeView(requireContext()).apply {
            setContent {
                HomeAssistantAppTheme {
                    GesturesScreen(
                        gestureActions = viewModel.gestureActions,
                        onSetAction = viewModel::setGestureAction,
                        onToolbarTitleChanged = { title ->
                            activity?.title = title
                        },
                    )
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        addHelpMenuProvider("https://companion.home-assistant.io/docs/integrations/gestures")
    }
}
