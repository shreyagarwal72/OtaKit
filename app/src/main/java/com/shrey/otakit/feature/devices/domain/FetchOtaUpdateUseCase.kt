package com.shrey.otakit.feature.devices.domain

import com.shrey.otakit.core.model.OtaRequest
import com.shrey.otakit.core.model.OtaUpdate
import com.shrey.otakit.ota.engine.OtaRepository
import javax.inject.Inject

class FetchOtaUpdateUseCase @Inject constructor(
    private val repository: OtaRepository
) {
    suspend operator fun invoke(request: OtaRequest): Result<List<OtaUpdate>> {
        return repository.fetchOtaUpdate(request)
    }
}

