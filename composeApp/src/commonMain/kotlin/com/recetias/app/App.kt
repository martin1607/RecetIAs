package com.recetias.app

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.recetias.app.data.models.FirebaseConfig

@Composable
fun App() {
    LaunchedEffect(Unit) {
        FirebaseConfig.initialize()
    }

    MaterialTheme {
        Text("¡RecetIAs CONECTADO! 🚀")
    }
}