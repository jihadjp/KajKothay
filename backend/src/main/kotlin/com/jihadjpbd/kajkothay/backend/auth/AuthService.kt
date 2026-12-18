package com.jihadjpbd.kajkothay.backend.auth

import com.jihadjpbd.kajkothay.backend.exception.KajKothayApiException
import com.jihadjpbd.kajkothay.backend.security.JwtTokenProvider
import com.jihadjpbd.kajkothay.backend.users.*
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.Instant
import java.util.UUID

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val roleRepository: RoleRepository,
    private val refreshTokenRepository: RefreshTokenRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtTokenProvider: JwtTokenProvider,
    private val authenticationManager: AuthenticationManager,
    @Value("\${jwt.refresh-token-expiration-ms:604800000}") private val refreshTokenExpirationMs: Long
) {

    @Transactional
    fun register(request: RegisterRequest): AuthResponse {
        if (userRepository.existsByPhone(request.phone)) {
            throw KajKothayApiException("Phone number already registered")
        }

        val userRole = roleRepository.findByName(RoleName.ROLE_USER)
            .orElseGet { roleRepository.save(Role(name = RoleName.ROLE_USER)) }

        val user = User(
            phone = request.phone,
            passwordHash = passwordEncoder.encode(request.password),
            fullName = request.fullName,
            roles = mutableSetOf(userRole)
        )

        val savedUser = userRepository.save(user)
        val accessToken = jwtTokenProvider.generateAccessTokenForUser(
            userId = savedUser.id,
            phone = savedUser.phone,
            roles = savedUser.roles.map { it.name.name }
        )
        val refreshToken = createRefreshToken(savedUser)

        return AuthResponse(
            accessToken = accessToken,
            refreshToken = refreshToken.token,
            user = savedUser.toDto()
        )
    }

    @Transactional
    fun login(request: LoginRequest): AuthResponse {
        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.phone, request.password)
        )

        val user = userRepository.findByPhone(request.phone)
            .orElseThrow { KajKothayApiException("User not found") }

        val accessToken = jwtTokenProvider.generateAccessToken(authentication)
        val refreshToken = createRefreshToken(user)

        return AuthResponse(
            accessToken = accessToken,
            refreshToken = refreshToken.token,
            user = user.toDto()
        )
    }

    @Transactional
    fun refreshToken(request: RefreshTokenRequest): AuthResponse {
        val tokenStr = request.refreshToken
        val refreshToken = refreshTokenRepository.findByToken(tokenStr)
            .orElseThrow { KajKothayApiException("Refresh token not found") }

        if (refreshToken.revoked || refreshToken.expiryDate.isBefore(Instant.now())) {
            refreshTokenRepository.delete(refreshToken)
            throw KajKothayApiException("Refresh token expired or revoked")
        }

        val user = refreshToken.user
        val newAccessToken = jwtTokenProvider.generateAccessTokenForUser(
            userId = user.id,
            phone = user.phone,
            roles = user.roles.map { it.name.name }
        )

        // Rotate refresh token
        refreshTokenRepository.delete(refreshToken)
        val newRefreshToken = createRefreshToken(user)

        return AuthResponse(
            accessToken = newAccessToken,
            refreshToken = newRefreshToken.token,
            user = user.toDto()
        )
    }

    @Transactional
    fun logout(userPhone: String) {
        userRepository.findByPhone(userPhone).ifPresent { user ->
            refreshTokenRepository.deleteByUser(user)
        }
    }

    private fun createRefreshToken(user: User): RefreshToken {
        val refreshToken = RefreshToken(
            user = user,
            token = UUID.randomUUID().toString(),
            expiryDate = Instant.now().plusMillis(refreshTokenExpirationMs)
        )
        return refreshTokenRepository.save(refreshToken)
    }
}
