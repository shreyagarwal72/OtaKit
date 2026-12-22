package com.shrey.otakit.core.common

import android.content.Context
import android.content.Intent
import android.net.Uri

object InAppBrowser {
    fun openUrl(context: Context, url: String, title: String? = null) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(intent) }
    }
}
