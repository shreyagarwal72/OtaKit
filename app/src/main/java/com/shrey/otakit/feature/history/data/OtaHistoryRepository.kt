package com.shrey.otakit.feature.history.data

import com.shrey.otakit.core.model.OtaHistoryEntry
import kotlinx.coroutines.flow.Flow

interface OtaHistoryRepository {
    fun getAllHistory(): Flow<List<OtaHistoryEntry>>
    fun getHistoryForDevice(deviceName: String): Flow<List<OtaHistoryEntry>>
    suspend fun logOtaUpdate(entry: OtaHistoryEntry)
    suspend fun updateArbStatus(entry: OtaHistoryEntry, arbStatus: String)
    suspend fun deleteHistoryEntry(entry: OtaHistoryEntry)
    suspend fun restoreHistoryEntry(entry: OtaHistoryEntry)
    suspend fun clearHistoryForDevice(deviceName: String)
    suspend fun clearAllHistory()
}

