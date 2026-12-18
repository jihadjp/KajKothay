package com.jihadjpbd.kajkothay.backend.auth

import com.jihadjpbd.kajkothay.backend.users.User
import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "refresh_tokens")
class RefreshToken(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    val user: User,

    @Column(nullable = false, unique = true)
    val token: String,

    @Column(name = "expiry_date", nullable = false)
    val expiryDate: Instant,

    @Column(nullable = false)
    var revoked: Boolean = false,

    @Column(name = "created_at", updatable = false)
    val createdAt: Instant = Instant.now()
)
