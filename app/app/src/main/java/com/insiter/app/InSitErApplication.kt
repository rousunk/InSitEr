package com.insiter.app

import android.app.Application
import android.content.Intent
import kotlin.system.exitProcess

class InSitErApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            try {
                val prefs = getSharedPreferences("crash_guard", MODE_PRIVATE)
                val now = System.currentTimeMillis()
                val last = prefs.getLong("last_crash", 0L)
                prefs.edit().putLong("last_crash", now).apply()
                // Avoid a crash loop if the error screen itself keeps failing.
                if (now - last > 5000) {
                    val intent = Intent(this, CrashActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                        putExtra(
                            CrashActivity.EXTRA_ERROR_TEXT,
                            error.stackTraceToString().take(4000)
                        )
                    }
                    startActivity(intent)
                }
            } catch (_: Throwable) {
                // Fall through to closing the app.
            }
            try {
                previous?.uncaughtException(thread, error)
            } finally {
                exitProcess(1)
            }
        }
    }
}
