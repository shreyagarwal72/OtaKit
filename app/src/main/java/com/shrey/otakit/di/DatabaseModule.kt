package com.shrey.otakit.di

import android.content.Context
import androidx.room.Room
import com.shrey.otakit.core.database.AppDatabase
import com.shrey.otakit.feature.history.data.local.OtaHistoryDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "otakit_database"
        )
            .fallbackToDestructiveMigration(dropAllTables = true)
            .fallbackToDestructiveMigrationOnDowngrade(dropAllTables = true)
            .build()
    }

    @Provides
    @Singleton
    fun provideOtaHistoryDao(appDatabase: AppDatabase): OtaHistoryDao {
        return appDatabase.otaHistoryDao()
    }
}

