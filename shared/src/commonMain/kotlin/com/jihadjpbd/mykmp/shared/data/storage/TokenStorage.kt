package com.jihadjpbd.mykmp.shared.data.storage

import com.jihadjpbd.mykmp.shared.data.models.ApiUserDto

class TokenStorage(
    private val secureStorage: SecureTokenStorage = SecureTokenStorage()
) {
    private var currentUser: ApiUserDto? = null

    fun saveTokens(access: String, refresh: String) {
        secureStorage.saveString("access_token", access)
        secureStorage.saveString("refresh_token", refresh)
    }

    fun getAccessToken(): String? = secureStorage.getString("access_token")
    fun getRefreshToken(): String? = secureStorage.getString("refresh_token")

    fun saveUser(user: ApiUserDto) {
        currentUser = user
    }

    fun getUser(): ApiUserDto? = currentUser

    fun clear() {
        secureStorage.clear()
        currentUser = null
    }

    fun isLoggedIn(): Boolean = !getAccessToken().isNullOrBlank()
}
