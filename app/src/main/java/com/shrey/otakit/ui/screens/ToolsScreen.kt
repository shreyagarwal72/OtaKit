package com.shrey.otakit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Unarchive
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shrey.otakit.ui.m3e.ExpressiveHeader
import com.shrey.otakit.ui.m3e.PetalGroup
import com.shrey.otakit.ui.m3e.PetalGroupNavigationRow
import com.shrey.otakit.ui.m3e.PetalSectionLabel

@Composable
fun ToolsScreen(
    onOpenManualQuery: () -> Unit = {},
    onOpenLinkResolver: () -> Unit = {},
    onOpenPartitionExtractor: () -> Unit = {},
    onOpenArbChecker: () -> Unit = {},
    onOpenJsonInspector: () -> Unit = {},
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ExpressiveHeader(
                title = "Tools",
                subtitle = "OTA power utilities",
            )
        }
        item {
            PetalSectionLabel(
                text = "Utilities",
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup(rowCount = 5) { index, pos ->
                    when (index) {
                        0 -> PetalGroupNavigationRow(
                            title = "Manual Query",
                            subtitle = "Query server with custom model & version",
                            icon = Icons.Rounded.Search,
                            position = pos,
                            onClick = onOpenManualQuery,
                        )
                        1 -> PetalGroupNavigationRow(
                            title = "Link Resolver",
                            subtitle = "Resolve & inspect direct OTA URLs",
                            icon = Icons.Rounded.Link,
                            position = pos,
                            onClick = onOpenLinkResolver,
                        )
                        2 -> PetalGroupNavigationRow(
                            title = "Partition Extractor",
                            subtitle = "Extract boot, init_boot & other images",
                            icon = Icons.Rounded.Unarchive,
                            position = pos,
                            onClick = onOpenPartitionExtractor,
                        )
                        3 -> PetalGroupNavigationRow(
                            title = "ARB Checker",
                            subtitle = "Check anti-rollback index before flashing",
                            icon = Icons.Rounded.Security,
                            position = pos,
                            onClick = onOpenArbChecker,
                        )
                        else -> PetalGroupNavigationRow(
                            title = "JSON Inspector",
                            subtitle = "Inspect raw server responses in-app",
                            icon = Icons.Rounded.Code,
                            position = pos,
                            onClick = onOpenJsonInspector,
                        )
                    }
                }
            }
        }
    }
}
