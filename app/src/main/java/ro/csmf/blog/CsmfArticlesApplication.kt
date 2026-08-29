package ro.csmf.blog

import android.app.Application
import android.content.ComponentCallbacks2
import android.util.Log

private const val TAG = "AppLifecycle"

class CsmfArticlesApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "Application#onCreate")
    }

    override fun onTerminate() {
        super.onTerminate()
        Log.d(TAG, "Application#onTerminate")
    }

    override fun onLowMemory() {
        super.onLowMemory()
        Log.d(TAG, "Application#onLowMemory")
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        Log.d(TAG, "Application#onTrimMemory level=${levelName(level)}")
    }

    @Suppress("DEPRECATION")
    private fun levelName(level: Int): String = when (level) {
        ComponentCallbacks2.TRIM_MEMORY_RUNNING_MODERATE -> "RUNNING_MODERATE"
        ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW -> "RUNNING_LOW"
        ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL -> "RUNNING_CRITICAL"
        ComponentCallbacks2.TRIM_MEMORY_UI_HIDDEN -> "UI_HIDDEN"
        ComponentCallbacks2.TRIM_MEMORY_BACKGROUND -> "BACKGROUND"
        ComponentCallbacks2.TRIM_MEMORY_MODERATE -> "MODERATE"
        ComponentCallbacks2.TRIM_MEMORY_COMPLETE -> "COMPLETE"
        else -> level.toString()
    }
}
