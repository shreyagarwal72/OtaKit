package com.shrey.otakit.feature.downloads.domain

import com.shrey.otakit.core.model.Device
import com.shrey.otakit.core.model.OtaUpdate
import com.shrey.otakit.core.model.RegionVariant
import com.shrey.otakit.feature.downloads.domain.DownloadRepository
import java.io.File
import javax.inject.Inject

class GetTargetFileUseCase @Inject constructor(
    private val downloadRepository: DownloadRepository
) {
    operator fun invoke(otaUpdate: OtaUpdate, device: Device, variant: RegionVariant): File {
        return downloadRepository.getTargetFile(
            otaUpdate = otaUpdate,
            deviceName = device.name,
            regionName = variant.displayName
        )
    }
}

