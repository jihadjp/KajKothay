package com.jihadjpbd.mykmp.shared.data.storage

import android.content.Context
import kotlin.getValue

actual class AppPreferencesStorage actual constructor() {
    companion object {
        var applicationContext: Context? = null
    }

    private val prefs by lazy {
        applicationContext?.getSharedPreferences("app_public_cache", Context.MODE_PRIVATE)
    }

    private val fallback = mutableMapOf<String, String>()

    actual fun saveString(key: String, value: String) {
        val p = prefs
        if (p != null) {
            p.edit().putString(key, value).apply()
        } else {
            fallback[key] = value
        }
    }

    actual fun getString(key: String): String? {
        val p = prefs
        return if (p != null) p.getString(key, null) else fallback[key]
    }

    actual fun clear() {
        prefs?.edit()?.clear()?.apply()
        fallback.clear()
    }
}
