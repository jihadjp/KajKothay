package com.jihadjpbd.kajkothay.backend.auth

import com.jihadjpbd.kajkothay.backend.users.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface RefreshTokenRepository : JpaRepository<RefreshToken, Long> {
    fun findByToken(token: String): Optional<RefreshToken>
    fun deleteByUser(user: User): Int
}

@Repository
interface OtpTokenRepository : JpaRepository<OtpToken, Long> {
    fun findTopByPhoneAndVerifiedFalseOrderByCreatedAtDesc(phone: String): Optional<OtpToken>
}
