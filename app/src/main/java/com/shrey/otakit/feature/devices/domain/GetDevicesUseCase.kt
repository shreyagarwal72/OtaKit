package com.shrey.otakit.feature.devices.domain

import com.shrey.otakit.core.model.Device
import com.shrey.otakit.catalog.repository.DeviceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetDevicesUseCase @Inject constructor(private val deviceRepository: DeviceRepository) {
    operator fun invoke(): Flow<List<Device>> = deviceRepository.getDevices()
}

