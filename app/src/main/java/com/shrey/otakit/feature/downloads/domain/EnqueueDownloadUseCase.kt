package com.shrey.otakit.feature.downloads.domain

import com.shrey.otakit.core.model.Device
import com.shrey.otakit.core.model.OtaUpdate
import com.shrey.otakit.core.model.RegionVariant
import com.shrey.otakit.feature.downloads.domain.DownloadRepository
import javax.inject.Inject

class EnqueueDownloadUseCase @Inject constructor(
    private val downloadRepository: DownloadRepository
) {
    operator fun invoke(otaUpdate: OtaUpdate, deviceName: String, regionName: String, isFromHomeUpdate: Boolean = false) {
        downloadRepository.enqueueDownload(
            otaUpdate = otaUpdate,
            deviceName = deviceName,
            regionName = regionName,
            isFromHomeUpdate = isFromHomeUpdate
        )
    }
}

