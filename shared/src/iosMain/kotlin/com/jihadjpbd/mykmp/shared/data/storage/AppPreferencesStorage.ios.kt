package com.jihadjpbd.mykmp.shared.data.storage

import platform.Foundation.NSUserDefaults

actual class AppPreferencesStorage actual constructor() {
    private val defaults = NSUserDefaults.standardUserDefaults

    actual fun saveString(key: String, value: String) {
        defaults.setObject(value, forKey = key)
    }

    actual fun getString(key: String): String? {
        return defaults.stringForKey(key)
    }

    actual fun clear() {
        val dict = defaults.dictionaryRepresentation()
        for (key in dict.keys) {
            if (key is String && key.startsWith("app_cache_")) {
                defaults.removeObjectForKey(key)
            }
        }
    }
}
