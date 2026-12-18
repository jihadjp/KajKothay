package com.jihadjpbd.mykmp.shared.repository

import com.jihadjpbd.mykmp.shared.data.models.*
import com.jihadjpbd.mykmp.shared.data.storage.TokenStorage
import com.jihadjpbd.mykmp.shared.network.KtorClient
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class AuthRepository(
    private val tokenStorage: TokenStorage = TokenStorage()
) {
    private val client = KtorClient.client

    suspend fun login(phone: String, pass: String): Result<ApiUserDto> {
        return try {
            val response: ApiResponse<ApiAuthResponse> = client.post("/api/v1/auth/login") {
                setBody(ApiLoginRequest(phone = phone, password = pass))
            }.body()

            if (response.success && response.data != null) {
                tokenStorage.saveTokens(response.data.accessToken, response.data.refreshToken)
                tokenStorage.saveUser(response.data.user)
                Result.success(response.data.user)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(phone: String, name: String, pass: String): Result<ApiUserDto> {
        return try {
            val response: ApiResponse<ApiAuthResponse> = client.post("/api/v1/auth/register") {
                setBody(ApiRegisterRequest(phone = phone, fullName = name, password = pass))
            }.body()

            if (response.success && response.data != null) {
                tokenStorage.saveTokens(response.data.accessToken, response.data.refreshToken)
                tokenStorage.saveUser(response.data.user)
                Result.success(response.data.user)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun requestOtp(phone: String): Result<ApiOtpResponse> {
        return try {
            val response: ApiResponse<ApiOtpResponse> = client.post("/api/v1/auth/otp/request") {
                setBody(ApiOtpRequest(phone = phone))
            }.body()

            if (response.success && response.data != null) {
                Result.success(response.data)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun verifyOtp(phone: String, code: String): Result<Boolean> {
        return try {
            val response: ApiResponse<Boolean> = client.post("/api/v1/auth/otp/verify") {
                setBody(ApiOtpVerifyRequest(phone = phone, code = code))
            }.body()

            if (response.success && response.data == true) {
                Result.success(true)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getCurrentUser(): Result<ApiUserDto> {
        return try {
            val token = tokenStorage.getAccessToken()
                ?: return Result.failure(Exception("Not logged in"))

            val response: ApiResponse<ApiUserDto> = client.get("/api/v1/users/me") {
                header(HttpHeaders.Authorization, "Bearer $token")
            }.body()

            if (response.success && response.data != null) {
                tokenStorage.saveUser(response.data)
                Result.success(response.data)
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getSavedUser(): ApiUserDto? = tokenStorage.getUser()

    fun logout() {
        tokenStorage.clear()
    }
}
