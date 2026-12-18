package com.jihadjpbd.kajkothay.backend.users

import com.jihadjpbd.kajkothay.backend.common.ApiResponse
import com.jihadjpbd.kajkothay.backend.security.UserPrincipal
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Users", description = "User management APIs")
class UserController(
    private val userService: UserService
) {

    @GetMapping("/me")
    @Operation(summary = "Get current user profile")
    fun getCurrentUser(
        @AuthenticationPrincipal currentUser: UserPrincipal
    ): ApiResponse<UserProfileDto> {
        val profile = userService.getUserProfile(currentUser.id)
        return ApiResponse.success(profile)
    }

    @PutMapping("/me")
    @Operation(summary = "Update current user profile")
    fun updateCurrentUser(
        @AuthenticationPrincipal currentUser: UserPrincipal,
        @Valid @RequestBody request: UpdateProfileRequest
    ): ApiResponse<UserProfileDto> {
        val updatedProfile = userService.updateProfile(currentUser.id, request)
        return ApiResponse.success(updatedProfile, "Profile updated successfully")
    }
}
