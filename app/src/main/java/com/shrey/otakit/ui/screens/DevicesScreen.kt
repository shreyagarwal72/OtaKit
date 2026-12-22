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
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Devices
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
import com.shrey.otakit.ui.m3e.PetalGroupNavigationRow
import com.shrey.otakit.ui.m3e.PetalGroupPosition
import com.shrey.otakit.ui.m3e.SpectraSearchField

@Composable
fun DevicesScreen(
    onOpenDevice: (String) -> Unit = {},
    onAddDevice: () -> Unit = {},
) {
    var query by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Favorites", "Watchlist", "Custom")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ExpressiveHeader(
                title = "Devices",
                subtitle = "Browse catalog & custom models",
            )
        }
        item {
            SpectraSearchField(
                query = query,
                onQueryChange = { query = it },
                placeholder = "Search device or model…",
                modifier = Modifier.padding(horizontal = 16.dp),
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
                filters.forEach { label ->
                    PetalFilterChip(
                        selected = selectedFilter == label,
                        onClick = { selectedFilter = label },
                        label = label,
                    )
                }
            }
        }
        item {
            PetalActionCard(
                title = "Add Custom Device",
                subtitle = "Configure model, region & NV ID",
                icon = Icons.Rounded.Add,
                onClick = onAddDevice,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup {
                    PetalGroupNavigationRow(
                        title = "Sample Device",
                        subtitle = "Tap to view regions, specs & updates",
                        icon = Icons.Rounded.Devices,
                        position = PetalGroupPosition.SINGLE,
                        onClick = { onOpenDevice("sample") },
                    )
                }
            }
        }
    }
}
