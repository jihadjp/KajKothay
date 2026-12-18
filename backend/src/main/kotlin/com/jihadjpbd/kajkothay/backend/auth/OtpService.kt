package com.jihadjpbd.kajkothay.backend.auth

import com.jihadjpbd.kajkothay.backend.exception.KajKothayApiException
import com.jihadjpbd.kajkothay.backend.users.UserRepository
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.Instant
import java.time.temporal.ChronoUnit
import kotlin.random.Random

interface SmsProvider {
    fun sendSms(phone: String, message: String)
}

@Service
class MockSmsProvider : SmsProvider {
    override fun sendSms(phone: String, message: String) {
        println("[MOCK SMS PROVIDER] To: $phone | Message: $message")
    }
}

@Service
class OtpService(
    private val otpTokenRepository: OtpTokenRepository,
    private val userRepository: UserRepository,
    private val smsProvider: SmsProvider,
    @Value("\${otp.expiration-minutes:5}") private val expirationMinutes: Long
) {

    @Transactional
    fun requestOtp(phone: String): OtpResponse {
        val code = (100000 + Random.nextInt(900000)).toString()
        val expiryDate = Instant.now().plus(expirationMinutes, ChronoUnit.MINUTES)

        val otpToken = OtpToken(
            phone = phone,
            code = code,
            expiryDate = expiryDate,
            verified = false
        )
        otpTokenRepository.save(otpToken)

        smsProvider.sendSms(phone, "Your KajKothay OTP code is: $code")

        return OtpResponse(
            phone = phone,
            message = "OTP sent successfully",
            devCode = code
        )
    }

    @Transactional
    fun verifyOtp(phone: String, code: String): Boolean {
        val otpToken = otpTokenRepository.findTopByPhoneAndVerifiedFalseOrderByCreatedAtDesc(phone)
            .orElseThrow { KajKothayApiException("OTP not found or expired") }

        if (otpToken.expiryDate.isBefore(Instant.now())) {
            throw KajKothayApiException("OTP code has expired")
        }

        if (otpToken.code != code) {
            throw KajKothayApiException("Invalid OTP code")
        }

        otpToken.verified = true
        otpTokenRepository.save(otpToken)

        // Mark user verified if registered
        userRepository.findByPhone(phone).ifPresent { user ->
            user.isVerified = true
            userRepository.save(user)
        }

        return true
    }
}
