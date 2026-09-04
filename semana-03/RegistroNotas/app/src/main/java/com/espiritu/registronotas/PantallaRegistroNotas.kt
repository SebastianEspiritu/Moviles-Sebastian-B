package com.espiritu.registronotas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Data class ligera: agrupa nombre y peso de cada curso.
data class Curso(val nombre: String, val peso: Double)

val cursos = listOf(
    Curso("Fundamentos de Programación", 0.20),
    Curso("Programación Orientada a Objetos", 0.25),
    Curso("Programación en Móviles", 0.30),
    Curso("Base de Datos", 0.25)
)

@Composable
fun PantallaRegistroNotas() {
    Column(modifier = Modifier.fillMaxSize()) {
        // Barra superior
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(20.dp)
        ) {
            Text(
                text = "Registro de Notas",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineSmall
            )
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Notas del ciclo",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Desliza para asignar cada nota (0 a 20)",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline
            )
            // aquí irán los sliders de cada curso
        }
    }
}