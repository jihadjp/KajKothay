package com.jihadjpbd.kajkothay.backend.users

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class UserProfileDto(
    val id: Long,
    val phone: String,
    val email: String?,
    val fullName: String,
    val isVerified: Boolean,
    val roles: List<String>
)

data class UpdateProfileRequest(
    @field:NotBlank(message = "Full name cannot be blank")
    @field:Size(min = 2, max = 100, message = "Full name must be between 2 and 100 characters")
    val fullName: String,

    @field:Email(message = "Invalid email format")
    val email: String? = null
)
