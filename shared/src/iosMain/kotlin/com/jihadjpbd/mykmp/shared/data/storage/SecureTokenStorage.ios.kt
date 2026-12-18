package com.jihadjpbd.mykmp.shared.data.storage

import platform.Foundation.NSUserDefaults

actual class SecureTokenStorage actual constructor() {
    private val defaults = NSUserDefaults.standardUserDefaults

    actual fun saveString(key: String, value: String) {
        try {
            defaults.setObject(value, forKey = key)
        } catch (e: Exception) {
            // Handle storage failure
        }
    }

    actual fun getString(key: String): String? {
        return try {
            defaults.stringForKey(key)
        } catch (e: Exception) {
            null
        }
    }

    actual fun clear() {
        try {
            val dictionary = defaults.dictionaryRepresentation()
            for (key in dictionary.keys) {
                if (key is String) {
                    defaults.removeObjectForKey(key)
                }
            }
        } catch (e: Exception) {
            // Handle clear failure
        }
    }
}
