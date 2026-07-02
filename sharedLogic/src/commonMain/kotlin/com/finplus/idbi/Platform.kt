package com.finplus.idbi

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform