package com.jihadjpbd.mykmp.shared.data.storage

expect class AppPreferencesStorage() {
    fun saveString(key: String, value: String)
    fun getString(key: String): String?
    fun clear()
}
