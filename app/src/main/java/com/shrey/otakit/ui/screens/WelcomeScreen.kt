package com.shrey.otakit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shrey.otakit.ui.m3e.ExpressiveHeader
import com.shrey.otakit.ui.m3e.PetalActionCard
import com.shrey.otakit.ui.m3e.PetalStatusHeroCard

@Composable
fun WelcomeScreen(
    onGetStarted: () -> Unit = {},
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 48.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            ExpressiveHeader(
                title = "Welcome to OtaKit",
                subtitle = "Fast, clean OTA updates with Spectra UI",
            )
        }
        item {
            PetalStatusHeroCard(
                title = "Ready to track updates",
                subtitle = "Check firmware builds, verify ARB, and extract partitions in one place.",
                statusText = "Ready",
                icon = Icons.Rounded.SystemUpdate,
                statusActive = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalActionCard(
                    onClick = onGetStarted,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Get Started", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Open Home dashboard",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
