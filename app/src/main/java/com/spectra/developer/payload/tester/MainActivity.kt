package com.spectra.developer.payload.tester

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.spectra.developer.payload.tester.presentation.navigation.AppNavigation
import com.spectra.developer.payload.tester.ui.theme.DeveloperPayloadTesterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DeveloperPayloadTesterTheme {
                AppNavigation()
            }
        }
    }
}
