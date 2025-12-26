package com.devlokos.rickandmortycmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform