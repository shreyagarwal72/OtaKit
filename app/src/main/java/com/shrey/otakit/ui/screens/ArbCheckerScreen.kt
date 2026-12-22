package com.shrey.otakit.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Security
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
import com.shrey.otakit.ui.m3e.PetalStatusHeroCard

@Composable
fun ArbCheckerScreen(
    onBack: () -> Unit = {},
    onCheck: (model: String) -> Unit = {},
) {
    var model by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 112.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            ExpressiveHeader(
                title = "ARB Checker",
                subtitle = "Anti-rollback index verification",
                onBack = onBack,
            )
        }
        item {
            PetalStatusHeroCard(
                title = "No check run yet",
                subtitle = "Enter a device model or OTA URL to check ARB index",
                active = false,
                icon = Icons.Rounded.Security,
                onClick = { onCheck(model.trim()) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
        item {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                PetalGroup {
                    PetalGroupTextFieldRow(
                        label = "Model or URL",
                        value = model,
                        onValueChange = { model = it },
                        placeholder = "e.g. CPH2585",
                        position = PetalGroupPosition.SINGLE,
                    )
                }
            }
        }
        item {
            PetalActionCard(
                title = "Check ARB",
                subtitle = "Compare rollback protection index",
                icon = Icons.Rounded.Security,
                onClick = { onCheck(model.trim()) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
            )
        }
    }
}
