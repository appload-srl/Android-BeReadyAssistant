package it.bereadysoftware.assistant.launch.link

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.annotation.VisibleForTesting
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import dagger.hilt.android.AndroidEntryPoint
import it.bereadysoftware.assistant.BaseActivity
import it.bereadysoftware.assistant.common.data.servers.ServerManager
import it.bereadysoftware.assistant.common.util.FailFast
import it.bereadysoftware.assistant.launch.LaunchActivity
import it.bereadysoftware.assistant.settings.server.ServerChooserFragment
import it.bereadysoftware.assistant.util.compose.HomeAssistantAppTheme
import it.bereadysoftware.assistant.webview.WebViewActivity
import it.bereadysoftware.assistant.R
import javax.inject.Inject
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LinkActivity : BaseActivity() {

    companion object {
        private const val EXTRA_URI = "EXTRA_URI"

        fun newInstance(context: Context, uri: Uri): Intent {
            return Intent(context, LinkActivity::class.java).apply {
                putExtra(EXTRA_URI, uri.toString())
            }
        }
    }

    @Inject
    lateinit var serverManager: ServerManager

    @Inject
    lateinit var linkHandler: LinkHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // We display the Icon of the app since this screen might be displayed when the user has to choose a server
        // before proceeding with the link.
        setContent {
            LinkActivityScreen()
        }

        val dataUri = intent?.takeIf { it.action == Intent.ACTION_VIEW }?.data

        if (dataUri == null) {
            FailFast.fail { "Missing data in caller Intent" }
        } else {
            lifecycleScope.launch {
                when (val destination = linkHandler.handleLink(dataUri)) {
                    LinkDestination.NoDestination -> finish()
                    is LinkDestination.Onboarding -> {
                        startActivity(LaunchActivity.Companion.newInstance(this@LinkActivity, destination.serverUrl))
                        finish()
                    }

                    is LinkDestination.Webview -> {
                        navigateTo(destination.path)
                    }
                }
            }
        }
    }

    private fun navigateTo(path: String) {
        if (serverManager.defaultServers.size > 1) {
            openServerChooser(path)
        } else {
            startActivity(WebViewActivity.Companion.newInstance(context = this, path = path))
            finish()
        }
    }

    private fun openServerChooser(path: String) {
        supportFragmentManager.setFragmentResultListener(ServerChooserFragment.Companion.RESULT_KEY, this) {
                _,
                bundle,
            ->
            if (bundle.containsKey(ServerChooserFragment.Companion.RESULT_SERVER)) {
                startActivity(
                    WebViewActivity.Companion.newInstance(
                        context = this,
                        path = path,
                        serverId = bundle.getInt(ServerChooserFragment.Companion.RESULT_SERVER),
                    ),
                )
                finish()
            }
            supportFragmentManager.clearFragmentResultListener(ServerChooserFragment.Companion.RESULT_KEY)
        }
        ServerChooserFragment().apply {
            // To avoid being stuck on an empty screen by mistake we make the dialog not cancelable.
            // The counterpart is that it forces the user to select a server.
            isCancelable = false
        }.show(supportFragmentManager, ServerChooserFragment.Companion.TAG)
    }
}

@Composable
@VisibleForTesting
fun LinkActivityScreen() {
    HomeAssistantAppTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                imageVector = ImageVector.vectorResource(R.drawable.app_icon_launch),
                contentDescription = null,
                modifier = Modifier.size(112.dp).align(Alignment.Center),
            )
        }
    }
}

@Preview
@Composable
private fun LinkActivityScreenPreview() {
    LinkActivityScreen()
}
