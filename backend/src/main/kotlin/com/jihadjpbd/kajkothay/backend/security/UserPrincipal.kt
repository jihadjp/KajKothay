package com.jihadjpbd.kajkothay.backend.security

import com.fasterxml.jackson.annotation.JsonIgnore
import com.jihadjpbd.kajkothay.backend.users.User
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

class UserPrincipal(
    val id: Long,
    val phone: String,
    val fullName: String,
    @JsonIgnore
    val passHash: String,
    private val authorities: Collection<GrantedAuthority>
) : UserDetails {

    companion object {
        fun create(user: User): UserPrincipal {
            val authorities = user.roles.map { role ->
                SimpleGrantedAuthority(role.name.name)
            }

            return UserPrincipal(
                id = user.id,
                phone = user.phone,
                fullName = user.fullName,
                passHash = user.passwordHash,
                authorities = authorities
            )
        }
    }

    override fun getAuthorities(): Collection<GrantedAuthority> = authorities

    override fun getPassword(): String = passHash

    override fun getUsername(): String = phone

    override fun isAccountNonExpired(): Boolean = true

    override fun isAccountNonLocked(): Boolean = true

    override fun isCredentialsNonExpired(): Boolean = true

    override fun isEnabled(): Boolean = true
}
