package com.jihadjpbd.mykmp.shared.data.models

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null
)

@Serializable
data class ApiUserDto(
    val id: Long,
    val phone: String,
    val email: String? = null,
    val fullName: String,
    val isVerified: Boolean,
    val roles: List<String> = emptyList()
)

@Serializable
data class ApiAuthResponse(
    val accessToken: String,
    val refreshToken: String,
    val tokenType: String = "Bearer",
    val user: ApiUserDto
)

@Serializable
data class ApiLoginRequest(
    val phone: String,
    val password: String
)

@Serializable
data class ApiRegisterRequest(
    val phone: String,
    val fullName: String,
    val password: String
)

@Serializable
data class ApiRefreshTokenRequest(
    val refreshToken: String
)

@Serializable
data class ApiOtpRequest(
    val phone: String
)

@Serializable
data class ApiOtpVerifyRequest(
    val phone: String,
    val code: String
)

@Serializable
data class ApiOtpResponse(
    val phone: String,
    val message: String,
    val devCode: String? = null
)

@Serializable
data class ApiUpdateProfileRequest(
    val fullName: String,
    val email: String? = null
)
