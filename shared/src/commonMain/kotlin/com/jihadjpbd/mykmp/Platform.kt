package com.jihadjpbd.mykmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
