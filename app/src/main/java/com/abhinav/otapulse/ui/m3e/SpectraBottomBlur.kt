// SPDX-License-Identifier: GPL-3.0-or-later
package com.abhinav.otapulse.core.ui.m3e

import android.content.Context
import android.os.PowerManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Progressive edge scrim for content scrolling behind the floating bottom toolbar.
 * Works cleanly on all Android versions (minSdk 29+).
 */
fun Modifier.spectraBottomBlur(
    enabled: Boolean,
    height: Dp,
    maxRadius: Dp = 15.dp,
    scrim: Color = Color.Transparent,
): Modifier = composed {
    val density = LocalDensity.current
    val powerSave = rememberSpectraPowerSave()
    if (!enabled || powerSave || height <= 0.dp) {
        return@composed this
    }
    val heightPx = with(density) { height.toPx() }
    this.drawWithContent {
        drawContent()
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color.Transparent, scrim),
                startY = (size.height - heightPx).coerceAtLeast(0f),
                endY = size.height,
            ),
        )
    }
}

/** True when the phone is in battery saver, where OtaKit skips expensive blur effects. */
@Composable
fun rememberSpectraPowerSave(): Boolean {
    val context = LocalContext.current
    return remember(context) {
        (context.getSystemService(Context.POWER_SERVICE) as? PowerManager)?.isPowerSaveMode == true
    }
}

/**
 * Mirror of [spectraBottomBlur] for the top edge behind translucent headers.
 */
fun Modifier.spectraTopBlur(
    enabled: Boolean,
    height: Dp,
    maxRadius: Dp = 12.dp,
    scrim: Color = Color.Transparent,
): Modifier = composed {
    val density = LocalDensity.current
    val powerSave = rememberSpectraPowerSave()
    if (!enabled || powerSave || height <= 0.dp) {
        return@composed this
    }
    val heightPx = with(density) { height.toPx() }
    this.drawWithContent {
        drawContent()
        if (scrim != Color.Transparent) {
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(scrim, Color.Transparent),
                    startY = 0f,
                    endY = heightPx.coerceAtMost(size.height),
                ),
            )
        }
    }
}
