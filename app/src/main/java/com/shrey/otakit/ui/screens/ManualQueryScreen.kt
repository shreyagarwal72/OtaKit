package com.shrey.otakit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shrey.otakit.ui.m3e.ExpressiveHeader
import com.shrey.otakit.ui.m3e.PetalActionCard
import com.shrey.otakit.ui.m3e.PetalGroup
import com.shrey.otakit.ui.m3e.PetalGroupTextFieldRow

@Composable
fun ManualQueryScreen(
    onBack: () -> Unit = {},
    onQuery: (model: String, version: String, region: String) -> Unit = { _, _, _ -> },
) {
    var model by remember { mutableStateOf("") }
    var version by remember { mutableStateOf("") }
    var region by remember { mutableStateOf("IN") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ExpressiveHeader(
                title = "Manual Query",
                subtitle = "Query server directly",
                onBack = onBack,
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup(rowCount = 3) { index, pos ->
                    when (index) {
                        0 -> PetalGroupTextFieldRow(
                            icon = Icons.Rounded.Devices,
                            label = "Device Model",
                            value = model,
                            onValueChange = { model = it },
                            placeholder = "e.g. CPH2585",
                            position = pos,
                        )
                        1 -> PetalGroupTextFieldRow(
                            icon = Icons.Rounded.SystemUpdate,
                            label = "OTA Version",
                            value = version,
                            onValueChange = { version = it },
                            placeholder = "e.g. CPH2585_11.C.01_0010",
                            position = pos,
                        )
                        else -> PetalGroupTextFieldRow(
                            icon = Icons.Rounded.Public,
                            label = "Region",
                            value = region,
                            onValueChange = { region = it },
                            placeholder = "IN / EU / GL / CN",
                            position = pos,
                        )
                    }
                }
            }
        }
        item {
            PetalActionCard(
                onClick = { onQuery(model.trim(), version.trim(), region.trim()) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            ) {
                Text("Run Query", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Fetch latest build info",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
