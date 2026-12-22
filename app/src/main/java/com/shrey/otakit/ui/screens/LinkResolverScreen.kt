package com.shrey.otakit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Link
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
import com.shrey.otakit.ui.m3e.PetalGroupPosition
import com.shrey.otakit.ui.m3e.PetalGroupTextFieldRow

@Composable
fun LinkResolverScreen(
    onBack: () -> Unit = {},
    onResolve: (url: String) -> Unit = {},
) {
    var url by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ExpressiveHeader(
                title = "Link Resolver",
                subtitle = "Inspect direct OTA URLs",
                onBack = onBack,
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup {
                    PetalGroupTextFieldRow(
                        label = "OTA URL",
                        value = url,
                        onValueChange = { url = it },
                        placeholder = "https://...",
                        position = PetalGroupPosition.SINGLE,
                    )
                }
            }
        }
        item {
            PetalActionCard(
                title = "Resolve Link",
                subtitle = "Follow redirects & check headers",
                icon = Icons.Rounded.Link,
                onClick = { onResolve(url.trim()) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
    }
}
