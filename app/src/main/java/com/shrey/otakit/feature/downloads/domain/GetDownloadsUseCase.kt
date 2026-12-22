package com.shrey.otakit.feature.downloads.domain

import com.shrey.otakit.core.model.DownloadInfo
import com.shrey.otakit.feature.downloads.domain.DownloadRepository
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

class GetDownloadsUseCase @Inject constructor(private val downloadRepository: DownloadRepository) {
    operator fun invoke(): StateFlow<List<DownloadInfo>> {
        return downloadRepository.allDownloads
    }
}

