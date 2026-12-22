package com.shrey.otakit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Unarchive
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
import com.shrey.otakit.ui.m3e.PetalInfoCard

@Composable
fun PartitionExtractorScreen(
    onBack: () -> Unit = {},
    onExtract: (url: String) -> Unit = {},
) {
    var payloadUrl by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ExpressiveHeader(
                title = "Partition Extractor",
                subtitle = "Extract boot, init_boot & images",
                onBack = onBack,
            )
        }
        item {
            PetalInfoCard(
                icon = Icons.Rounded.Unarchive,
                title = "Remote or Local Payload",
                subtitle = "Paste a direct OTA URL or select a local payload.bin / ZIP file to extract individual partitions.",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup(rowCount = 1) { _, pos ->
                    PetalGroupTextFieldRow(
                        icon = Icons.Rounded.Unarchive,
                        label = "Payload URL",
                        value = payloadUrl,
                        onValueChange = { payloadUrl = it },
                        placeholder = "https://.../ota.zip",
                        position = pos,
                    )
                }
            }
        }
        item {
            PetalActionCard(
                onClick = { onExtract(payloadUrl.trim()) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            ) {
                Text("Load Partitions", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Inspect manifest and pick images",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
