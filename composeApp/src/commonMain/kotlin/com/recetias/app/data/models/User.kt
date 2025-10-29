package com.recetias.app.data.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val email: String,
    val password: String
)