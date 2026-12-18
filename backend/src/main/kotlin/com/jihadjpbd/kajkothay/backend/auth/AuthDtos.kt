package com.jihadjpbd.kajkothay.backend.auth

import com.jihadjpbd.kajkothay.backend.users.UserProfileDto
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class LoginRequest(
    @field:NotBlank(message = "Phone number is required")
    val phone: String,

    @field:NotBlank(message = "Password is required")
    val password: String
)

data class RegisterRequest(
    @field:NotBlank(message = "Phone number is required")
    @field:Size(min = 10, max = 15, message = "Phone number must be valid")
    val phone: String,

    @field:NotBlank(message = "Full name is required")
    val fullName: String,

    @field:NotBlank(message = "Password is required")
    @field:Size(min = 6, message = "Password must be at least 6 characters")
    val password: String
)

data class AuthResponse(
    val accessToken: String,
    val refreshToken: String,
    val tokenType: String = "Bearer",
    val user: UserProfileDto
)

data class RefreshTokenRequest(
    @field:NotBlank(message = "Refresh token is required")
    val refreshToken: String
)

data class OtpRequest(
    @field:NotBlank(message = "Phone number is required")
    val phone: String
)

data class OtpVerifyRequest(
    @field:NotBlank(message = "Phone number is required")
    val phone: String,

    @field:NotBlank(message = "OTP code is required")
    val code: String
)

data class OtpResponse(
    val phone: String,
    val message: String,
    val devCode: String? = null // For testing/dev mock SMS provider
)
