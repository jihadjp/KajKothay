package com.jihadjpbd.kajkothay.backend.users

import jakarta.persistence.*

enum class RoleName {
    ROLE_USER,
    ROLE_ADMIN
}

@Entity
@Table(name = "roles")
class Role(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Enumerated(EnumType.STRING)
    @Column(length = 50, nullable = false, unique = true)
    val name: RoleName = RoleName.ROLE_USER
)
