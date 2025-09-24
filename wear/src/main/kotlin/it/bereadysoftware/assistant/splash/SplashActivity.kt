package it.bereadysoftware.assistant.splash

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import it.bereadysoftware.assistanthome.HomeActivity

class SplashActivity : androidx.appcompat.app.AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        val intent = _root_ide_package_.it.bereadysoftware.assistant.home.HomeActivity.Companion.newInstance(this)
        startActivity(intent)
        finish()
    }
}
