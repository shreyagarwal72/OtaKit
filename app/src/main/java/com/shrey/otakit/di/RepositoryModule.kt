package com.shrey.otakit.di

import com.shrey.otakit.feature.settings.AppUpdateRepositoryImpl
import com.shrey.otakit.catalog.repository.DeviceRepositoryImpl
import com.shrey.otakit.ota.engine.OtaRepositoryImpl
import com.shrey.otakit.feature.settings.AppUpdateRepository
import com.shrey.otakit.catalog.repository.DeviceRepository
import com.shrey.otakit.ota.engine.OtaRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAppUpdateRepository(
        appUpdateRepositoryImpl: AppUpdateRepositoryImpl
    ): AppUpdateRepository

    @Binds
    @Singleton
    abstract fun bindOtaRepository(
        otaRepositoryImpl: OtaRepositoryImpl
    ): OtaRepository

    @Binds
    @Singleton
    abstract fun bindDeviceRepository(
        deviceRepositoryImpl: DeviceRepositoryImpl
    ): DeviceRepository

    @Binds
    @Singleton
    abstract fun bindDownloadRepository(
        downloadManager: com.shrey.otakit.feature.downloads.data.DownloadManager
    ): com.shrey.otakit.feature.downloads.domain.DownloadRepository

    @Binds
    @Singleton
    abstract fun bindOtaHistoryRepository(
        impl: com.shrey.otakit.feature.history.data.OtaHistoryRepositoryImpl
    ): com.shrey.otakit.feature.history.data.OtaHistoryRepository

    companion object {
        @Provides
        @Singleton
        fun provideOkHttpClient(): OkHttpClient {
            return OkHttpClient.Builder()
                .connectTimeout(15, java.util.concurrent.TimeUnit.SECONDS)
                .readTimeout(15, java.util.concurrent.TimeUnit.SECONDS)
                .writeTimeout(15, java.util.concurrent.TimeUnit.SECONDS)
                .fastFallback(true)
                .retryOnConnectionFailure(true)
                .build()
        }
    }
}

