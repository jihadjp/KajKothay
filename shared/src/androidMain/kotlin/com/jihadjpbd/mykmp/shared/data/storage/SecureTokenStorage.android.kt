package com.jihadjpbd.mykmp.shared.data.storage

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import kotlin.getValue

actual class SecureTokenStorage actual constructor() {
    companion object {
        var applicationContext: Context? = null
    }

    private val prefs by lazy {
        val ctx = applicationContext
        if (ctx != null) {
            try {
                val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)
                EncryptedSharedPreferences.create(
                    "secure_token_prefs",
                    masterKeyAlias,
                    ctx,
                    EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                    EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
                )
            } catch (e: Exception) {
                ctx.getSharedPreferences("secure_token_fallback_prefs", Context.MODE_PRIVATE)
            }
        } else null
    }

    private val inMemoryFallback = mutableMapOf<String, String>()

    actual fun saveString(key: String, value: String) {
        val p = prefs
        if (p != null) {
            try {
                p.edit().putString(key, value).apply()
            } catch (e: Exception) {
                inMemoryFallback[key] = value
            }
        } else {
            inMemoryFallback[key] = value
        }
    }

    actual fun getString(key: String): String? {
        val p = prefs
        return if (p != null) {
            try {
                p.getString(key, null)
            } catch (e: Exception) {
                inMemoryFallback[key]
            }
        } else {
            inMemoryFallback[key]
        }
    }

    actual fun clear() {
        prefs?.edit()?.clear()?.apply()
        inMemoryFallback.clear()
    }
}
