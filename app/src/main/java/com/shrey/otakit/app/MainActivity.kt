package com.shrey.otakit.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.shrey.otakit.ui.m3e.SpectraExpressiveTheme
import com.shrey.otakit.ui.navigation.OtaKitApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpectraExpressiveTheme {
                OtaKitApp()
            }
        }
    }

    companion object {
        const val ACTION_OPEN_DOWNLOADS = "com.shrey.otakit.ACTION_OPEN_DOWNLOADS"
    }
}
