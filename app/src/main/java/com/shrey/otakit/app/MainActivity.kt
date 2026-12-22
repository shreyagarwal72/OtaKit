package com.shrey.otakit.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.shrey.otakit.ui.m3e.SpectraExpressiveTheme
import com.shrey.otakit.ui.navigation.OtaKitApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var dynamicColor by remember { mutableStateOf(true) }
            var amoledDark by remember { mutableStateOf(false) }

            SpectraExpressiveTheme(
                dynamicColor = dynamicColor,
                useAmoled = amoledDark,
                bloomEnabled = true,
            ) {
                OtaKitApp(
                    dynamicColor = dynamicColor,
                    onDynamicColorChange = { dynamicColor = it },
                    amoledDark = amoledDark,
                    onAmoledDarkChange = { amoledDark = it },
                )
            }
        }
    }

    companion object {
        const val ACTION_OPEN_DOWNLOADS = "com.shrey.otakit.ACTION_OPEN_DOWNLOADS"
    }
}
