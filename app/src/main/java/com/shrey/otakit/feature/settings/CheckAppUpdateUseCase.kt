package com.shrey.otakit.feature.settings

import com.shrey.otakit.core.model.AppUpdateInfo
import com.shrey.otakit.feature.settings.AppUpdateRepository
import javax.inject.Inject

class CheckAppUpdateUseCase @Inject constructor(
    private val repository: AppUpdateRepository
) {
    suspend operator fun invoke(currentVersion: String): Result<AppUpdateInfo?> {
        return repository.checkForUpdate(currentVersion)
    }
}

