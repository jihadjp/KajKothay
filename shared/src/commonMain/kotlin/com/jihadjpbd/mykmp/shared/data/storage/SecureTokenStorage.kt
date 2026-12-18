package com.jihadjpbd.mykmp.shared.data.storage

expect class SecureTokenStorage() {
    fun saveString(key: String, value: String)
    fun getString(key: String): String?
    fun clear()
}
