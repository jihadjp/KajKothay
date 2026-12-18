package com.jihadjpbd.kajkothay.backend.users

import com.jihadjpbd.kajkothay.backend.exception.ResourceNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(
    private val userRepository: UserRepository
) {

    @Transactional(readOnly = true)
    fun getUserProfile(userId: Long): UserProfileDto {
        val user = userRepository.findById(userId)
            .orElseThrow { ResourceNotFoundException("User", "id", userId) }

        return user.toDto()
    }

    @Transactional
    fun updateProfile(userId: Long, request: UpdateProfileRequest): UserProfileDto {
        val user = userRepository.findById(userId)
            .orElseThrow { ResourceNotFoundException("User", "id", userId) }

        user.fullName = request.fullName
        if (request.email != null) {
            user.email = request.email
        }
        val updatedUser = userRepository.save(user)
        return updatedUser.toDto()
    }
}

fun User.toDto(): UserProfileDto {
    return UserProfileDto(
        id = this.id,
        phone = this.phone,
        email = this.email,
        fullName = this.fullName,
        isVerified = this.isVerified,
        roles = this.roles.map { it.name.name }
    )
}
