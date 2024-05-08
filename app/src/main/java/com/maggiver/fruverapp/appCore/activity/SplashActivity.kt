package com.maggiver.fruverapp.appCore.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.ui.platform.LocalContext
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import com.maggiver.fruverapp.appCore.theme.FruverAppTheme
import dagger.hilt.android.AndroidEntryPoint

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var statusLogin: Boolean = false

        WindowCompat.setDecorFitsSystemWindows(window, false)
        installSplashScreen().setKeepOnScreenCondition { false }

        setContent {
            FruverAppTheme {

                val context = LocalContext.current
                Surface() {
                    context.startActivity(Intent(context, MainActivity::class.java))
                    (context as Activity).finish()
                    finish()
                }
            }
        }
    }
}

