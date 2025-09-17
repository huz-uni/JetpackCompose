package com.huz.jetpackcompose

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

@SuppressLint("CustomSplashScreen") // We are using the AndroidX Splash Screen API correctly
class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Handle the splash screen transition.
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        // Keep the splash screen visible for this Activity. Conditions could be added here
        // e.g., splashScreen.setKeepOnScreenCondition { viewModel.isLoading }

        // Navigate to MainActivity after the splash screen is shown.
        // No need to set a layout for this activity as it's just a splash.
        startActivity(Intent(this, MainActivity::class.java))
        finish() // Finish SplashActivity so the user can't navigate back to it.
    }
}
