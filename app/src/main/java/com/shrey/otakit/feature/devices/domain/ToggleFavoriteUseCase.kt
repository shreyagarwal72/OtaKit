package com.shrey.otakit.feature.devices.domain

import com.shrey.otakit.catalog.repository.DeviceRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(private val deviceRepository: DeviceRepository) {
    suspend operator fun invoke(deviceName: String) {
        deviceRepository.toggleFavoriteStatus(deviceName)
    }
}

