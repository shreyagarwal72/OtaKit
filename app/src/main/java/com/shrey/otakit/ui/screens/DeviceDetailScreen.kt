package com.shrey.otakit.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shrey.otakit.ui.m3e.ExpressiveHeader
import com.shrey.otakit.ui.m3e.PetalActionCard
import com.shrey.otakit.ui.m3e.PetalFilterChip
import com.shrey.otakit.ui.m3e.PetalGroup
import com.shrey.otakit.ui.m3e.PetalGroupPosition
import com.shrey.otakit.ui.m3e.PetalGroupStatRow
import com.shrey.otakit.ui.m3e.PetalStatusHeroCard

@Composable
fun DeviceDetailScreen(
    deviceId: String,
    onBack: () -> Unit = {},
    onCheckUpdate: () -> Unit = {},
) {
    var selectedRegion by remember { mutableStateOf("IN") }
    val regions = listOf("IN", "EU", "GL", "CN")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ExpressiveHeader(
                title = deviceId,
                subtitle = "Device details & regions",
                onBack = onBack,
            )
        }
        item {
            PetalStatusHeroCard(
                title = deviceId,
                subtitle = "Selected region: $selectedRegion",
                active = true,
                icon = Icons.Rounded.Devices,
                onClick = onCheckUpdate,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                regions.forEach { region ->
                    PetalFilterChip(
                        selected = selectedRegion == region,
                        onClick = { selectedRegion = region },
                        label = region,
                    )
                }
            }
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup {
                    PetalGroupStatRow(
                        label = "Model",
                        value = deviceId,
                        position = PetalGroupPosition.FIRST,
                    )
                    PetalGroupStatRow(
                        label = "Region",
                        value = selectedRegion,
                        position = PetalGroupPosition.LAST,
                    )
                }
            }
        }
        item {
            PetalActionCard(
                title = "Check Latest Build",
                subtitle = "Query OTA server for $selectedRegion",
                icon = Icons.Rounded.Refresh,
                onClick = onCheckUpdate,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
    }
}
