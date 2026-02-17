package com.luisangel.rfc

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform