package com.shrey.otakit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shrey.otakit.ui.m3e.ExpressiveHeader
import com.shrey.otakit.ui.m3e.PetalActionCard
import com.shrey.otakit.ui.m3e.PetalGroup
import com.shrey.otakit.ui.m3e.PetalGroupNavigationRow
import com.shrey.otakit.ui.m3e.PetalSectionLabel
import com.shrey.otakit.ui.m3e.PetalStatusHeroCard

@Composable
fun HomeScreen(
    deviceName: String = "This Device",
    currentBuild: String = "Tap to check for updates",
    onCheckUpdates: () -> Unit = {},
    onOpenWatchlist: () -> Unit = {},
    onOpenDownloads: () -> Unit = {},
    onOpenHistory: () -> Unit = {},
    onOpenArbChecker: () -> Unit = {},
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ExpressiveHeader(
                title = "OtaKit",
                subtitle = "Firmware & OTA updates",
            )
        }
        item {
            PetalStatusHeroCard(
                title = deviceName,
                subtitle = currentBuild,
                statusText = "Ready",
                icon = Icons.Rounded.SystemUpdate,
                statusActive = true,
                actionLabel = "Check",
                onActionClick = onCheckUpdates,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
        item {
            PetalActionCard(
                onClick = onCheckUpdates,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            ) {
                Text("Check for Updates", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Query latest official OTA package",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        item {
            PetalSectionLabel(
                text = "Quick Access",
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup(rowCount = 4) { index, pos ->
                    when (index) {
                        0 -> PetalGroupNavigationRow(
                            title = "Watchlist",
                            subtitle = "Tracked devices & new build alerts",
                            icon = Icons.Rounded.Star,
                            position = pos,
                            onClick = onOpenWatchlist,
                        )
                        1 -> PetalGroupNavigationRow(
                            title = "Downloads",
                            subtitle = "Active queue & completed packages",
                            icon = Icons.Rounded.Download,
                            position = pos,
                            onClick = onOpenDownloads,
                        )
                        2 -> PetalGroupNavigationRow(
                            title = "History",
                            subtitle = "Previously checked & fetched builds",
                            icon = Icons.Rounded.History,
                            position = pos,
                            onClick = onOpenHistory,
                        )
                        else -> PetalGroupNavigationRow(
                            title = "ARB Checker",
                            subtitle = "Verify anti-rollback index safely",
                            icon = Icons.Rounded.Security,
                            position = pos,
                            onClick = onOpenArbChecker,
                        )
                    }
                }
            }
        }
    }
}
