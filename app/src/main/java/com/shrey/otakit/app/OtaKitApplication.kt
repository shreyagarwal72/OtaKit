package com.shrey.otakit.app

import android.app.Application
import android.content.pm.PackageManager
import android.util.Log
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.shrey.otakit.BuildConfig
import com.shrey.otakit.core.worker.SoftwareUpdateScheduler
import com.google.android.material.color.DynamicColors
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import javax.inject.Inject

@HiltAndroidApp
class OtaKitApplication : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    @Inject
    lateinit var appSettingsPreferences: com.shrey.otakit.core.preferences.AppSettingsPreferences

    companion object {
        private const val TAG = "OtaKitApp"

        @Volatile
        var instance: OtaKitApplication? = null
            private set

        val isGmsAvailable: Boolean by lazy {
            try {
                val app = instance
                if (app != null) {
                    app.packageManager.getPackageInfo("com.google.android.gms", 0)
                    true
                } else {
                    false
                }
            } catch (_: PackageManager.NameNotFoundException) {
                false
            } catch (e: Exception) {
                Log.w(TAG, "Error checking GMS availability", e)
                false
            }
        }
    }

    override val workManagerConfiguration: Configuration by lazy {
        Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()
    }

    override fun onCreate() {
        super.onCreate()
        instance = this

        initLogging()
        setupUncaughtExceptionHandler()

        DynamicColors.applyToActivitiesIfAvailable(this)
        SoftwareUpdateScheduler.enqueuePeriodicCheck(this, appSettingsPreferences.getAppSettings())
    }

    private fun initLogging() {
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        } else {
            Timber.plant(CrashReportingTree())
        }
    }

    private fun setupUncaughtExceptionHandler() {
        val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            try {
                Timber.tag(TAG).e(throwable, "Uncaught exception in thread %s: %s", thread.name, throwable.message)
            } catch (e: Exception) {
                Log.e("OtaKitCrash", "Failed to log uncaught exception via Timber", e)
            } finally {
                defaultHandler?.uncaughtException(thread, throwable)
            }
        }
    }

    /**
     * Timber tree for release builds that records warnings and errors to Android Logcat
     * and prepares structured logs for future crash reporting services.
     */
    private class CrashReportingTree : Timber.Tree() {
        override fun log(priority: Int, tag: String?, message: String, t: Throwable?) {
            if (priority == Log.VERBOSE || priority == Log.DEBUG || priority == Log.INFO) {
                return
            }

            val logTag = tag ?: TAG
            if (t != null) {
                Log.println(priority, logTag, "$message\n${Log.getStackTraceString(t)}")
            } else {
                Log.println(priority, logTag, message)
            }
        }
    }
}

