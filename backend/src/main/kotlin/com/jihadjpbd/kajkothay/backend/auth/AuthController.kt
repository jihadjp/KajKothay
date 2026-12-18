package com.jihadjpbd.kajkothay.backend.auth

import com.jihadjpbd.kajkothay.backend.common.ApiResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentication", description = "Authentication and OTP management APIs")
class AuthController(
    private val authService: AuthService,
    private val otpService: OtpService
) {

    @PostMapping("/register")
    @Operation(summary = "Register new user")
    fun register(@Valid @RequestBody request: RegisterRequest): ApiResponse<AuthResponse> {
        val response = authService.register(request)
        return ApiResponse.success(response, "User registered successfully")
    }

    @PostMapping("/login")
    @Operation(summary = "User login")
    fun login(@Valid @RequestBody request: LoginRequest): ApiResponse<AuthResponse> {
        val response = authService.login(request)
        return ApiResponse.success(response, "Login successful")
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh access token")
    fun refreshToken(@Valid @RequestBody request: RefreshTokenRequest): ApiResponse<AuthResponse> {
        val response = authService.refreshToken(request)
        return ApiResponse.success(response, "Token refreshed successfully")
    }

    @PostMapping("/logout")
    @Operation(summary = "User logout")
    fun logout(): ApiResponse<Unit> {
        val authentication = SecurityContextHolder.getContext().authentication
        if (authentication != null && authentication.name != null) {
            authService.logout(authentication.name)
        }
        return ApiResponse.success(Unit, "Logged out successfully")
    }

    @PostMapping("/otp/request")
    @Operation(summary = "Request OTP for phone verification")
    fun requestOtp(@Valid @RequestBody request: OtpRequest): ApiResponse<OtpResponse> {
        val response = otpService.requestOtp(request.phone)
        return ApiResponse.success(response)
    }

    @PostMapping("/otp/verify")
    @Operation(summary = "Verify OTP code")
    fun verifyOtp(@Valid @RequestBody request: OtpVerifyRequest): ApiResponse<Boolean> {
        val verified = otpService.verifyOtp(request.phone, request.code)
        return ApiResponse.success(verified, "OTP verified successfully")
    }
}
