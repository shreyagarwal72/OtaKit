package com.shrey.otakit.feature.downloads.domain

import com.shrey.otakit.feature.downloads.domain.DownloadRepository
import java.io.File
import javax.inject.Inject

class DeleteFileUseCase @Inject constructor(
    private val downloadRepository: DownloadRepository
) {
    operator fun invoke(file: File): Boolean {
        return downloadRepository.deleteFile(file)
    }
}

