package com.highestaim.memecreatorcmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform