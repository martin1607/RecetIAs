package com.recetias.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform