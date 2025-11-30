package com.kraftchenko.kmpgooglemap

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform