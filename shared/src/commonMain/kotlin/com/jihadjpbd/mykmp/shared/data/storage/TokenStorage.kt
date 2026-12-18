package com.jihadjpbd.mykmp.shared.data.storage

import com.jihadjpbd.mykmp.shared.data.models.ApiUserDto

class TokenStorage {
    private var accessToken: String? = null
    private var refreshToken: String? = null
    private var currentUser: ApiUserDto? = null

    fun saveTokens(access: String, refresh: String) {
        accessToken = access
        refreshToken = refresh
    }

    fun getAccessToken(): String? = accessToken
    fun getRefreshToken(): String? = refreshToken

    fun saveUser(user: ApiUserDto) {
        currentUser = user
    }

    fun getUser(): ApiUserDto? = currentUser

    fun clear() {
        accessToken = null
        refreshToken = null
        currentUser = null
    }

    fun isLoggedIn(): Boolean = accessToken != null
}
