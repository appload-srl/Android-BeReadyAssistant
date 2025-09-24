package it.bereadysoftware.assistant.android.splash

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import it.bereadysoftware.assistant.android.home.HomeActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        val intent = HomeActivity.newInstance(this)
        startActivity(intent)
        finish()
    }
}
