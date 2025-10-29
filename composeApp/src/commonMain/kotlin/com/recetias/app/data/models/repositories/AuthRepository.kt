package com.recetias.app.data.models.repositories

class AuthRepository {

    suspend fun loginUser(email: String, password: String): Boolean {
        println("🔐 Login simulado para: $email")
        return true
    }

    suspend fun registerUser(email: String, password: String): Boolean {
        println("📝 Registro simulado para: $email")
        return true
    }

    fun getCurrentUser(): String? {
        return null
    }

    suspend fun logout() {
        println("🚪 Sesión cerrada")
    }
}