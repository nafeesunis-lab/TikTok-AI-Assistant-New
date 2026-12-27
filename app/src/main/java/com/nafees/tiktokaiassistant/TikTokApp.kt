package com.nafees.tiktokaiassistant

import android.app.Application
import com.nafees.tiktokaiassistant.util.ThemeManager

class TikTokApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // App khulte hi saved theme apply kar do.
        ThemeManager.applySavedTheme(this)
    }
}
