package com.maggiver.conquistadorespentecostales.appCore.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.ui.platform.LocalContext
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import com.maggiver.conquistadorespentecostales.appCore.theme.CongresoDTO26Theme

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var statusLogin: Boolean = false

        WindowCompat.setDecorFitsSystemWindows(window, false)
        installSplashScreen().setKeepOnScreenCondition { false }

        setContent {
            CongresoDTO26Theme {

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

