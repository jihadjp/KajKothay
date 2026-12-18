package com.jihadjpbd.kajkothay.backend.auth

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "otp_tokens")
class OtpToken(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false, length = 20)
    val phone: String,

    @Column(nullable = false, length = 10)
    val code: String,

    @Column(name = "expiry_date", nullable = false)
    val expiryDate: Instant,

    @Column(nullable = false)
    var verified: Boolean = false,

    @Column(name = "created_at", updatable = false)
    val createdAt: Instant = Instant.now()
)
