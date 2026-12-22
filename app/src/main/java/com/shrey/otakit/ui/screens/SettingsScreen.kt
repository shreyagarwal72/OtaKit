package com.shrey.otakit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shrey.otakit.ui.m3e.ExpressiveHeader
import com.shrey.otakit.ui.m3e.PetalGroup
import com.shrey.otakit.ui.m3e.PetalGroupNavigationRow
import com.shrey.otakit.ui.m3e.PetalGroupToggleRow
import com.shrey.otakit.ui.m3e.PetalSectionLabel
import com.shrey.otakit.ui.m3e.PetalStatusHeroCard
import com.shrey.otakit.ui.m3e.SpectraSignatureFooter

@Composable
fun SettingsScreen(
    dynamicColor: Boolean = true,
    onDynamicColorChange: (Boolean) -> Unit = {},
    amoledDark: Boolean = false,
    onAmoledDarkChange: (Boolean) -> Unit = {},
    autoCheck: Boolean = true,
    onAutoCheckChange: (Boolean) -> Unit = {},
    onCheckAppUpdate: () -> Unit = {},
    onOpenLibraries: () -> Unit = {},
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ExpressiveHeader(
                title = "Settings",
                subtitle = "Appearance, updates & about",
            )
        }
        item {
            PetalStatusHeroCard(
                title = "OtaKit",
                subtitle = "Check for app updates",
                statusText = "Latest",
                icon = Icons.Rounded.SystemUpdate,
                statusActive = true,
                actionLabel = "Check",
                onActionClick = onCheckAppUpdate,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
        item {
            PetalSectionLabel(
                text = "Appearance",
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup(rowCount = 2) { index, pos ->
                    if (index == 0) {
                        PetalGroupToggleRow(
                            icon = Icons.Rounded.Palette,
                            title = "Dynamic Color",
                            subtitle = "Match system wallpaper palette",
                            checked = dynamicColor,
                            onCheckedChange = onDynamicColorChange,
                            position = pos,
                        )
                    } else {
                        PetalGroupToggleRow(
                            icon = Icons.Rounded.DarkMode,
                            title = "AMOLED Black",
                            subtitle = "Pure black backgrounds in dark mode",
                            checked = amoledDark,
                            onCheckedChange = onAmoledDarkChange,
                            position = pos,
                        )
                    }
                }
            }
        }
        item {
            PetalSectionLabel(
                text = "Updates & Downloads",
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup(rowCount = 2) { index, pos ->
                    if (index == 0) {
                        PetalGroupToggleRow(
                            icon = Icons.Rounded.Notifications,
                            title = "Auto-check updates",
                            subtitle = "Notify when new builds appear",
                            checked = autoCheck,
                            onCheckedChange = onAutoCheckChange,
                            position = pos,
                        )
                    } else {
                        PetalGroupNavigationRow(
                            title = "Download Settings",
                            subtitle = "Storage & MD5 verification",
                            icon = Icons.Rounded.Download,
                            position = pos,
                            onClick = {},
                        )
                    }
                }
            }
        }
        item {
            PetalSectionLabel(
                text = "About",
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup(rowCount = 2) { index, pos ->
                    if (index == 0) {
                        PetalGroupNavigationRow(
                            title = "OtaKit by Shrey",
                            subtitle = "Built with pure Spectra M3E UI",
                            icon = Icons.Rounded.Info,
                            position = pos,
                            onClick = onCheckAppUpdate,
                        )
                    } else {
                        PetalGroupNavigationRow(
                            title = "Open-Source Libraries",
                            subtitle = "Licenses & attributions",
                            icon = Icons.Rounded.Code,
                            position = pos,
                            onClick = onOpenLibraries,
                        )
                    }
                }
            }
        }
        item {
            SpectraSignatureFooter(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
        }
    }
}
