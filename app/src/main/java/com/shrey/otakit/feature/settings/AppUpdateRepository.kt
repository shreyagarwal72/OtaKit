package com.shrey.otakit.feature.settings

import com.shrey.otakit.core.model.AppUpdateInfo

interface AppUpdateRepository {
    suspend fun checkForUpdate(currentVersion: String): Result<AppUpdateInfo?>
    suspend fun fetchChangelog(versionTag: String): Result<String?>
}

