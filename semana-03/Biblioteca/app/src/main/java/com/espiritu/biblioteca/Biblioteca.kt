package com.espiritu.biblioteca

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Scanner

const val DIAS_PRESTAMO = 4L

val formatoFecha: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

fun leerFecha(scanner: Scanner, mensaje: String): LocalDate {
    while (true) {
        print(mensaje)
        val texto = scanner.nextLine()
        try {
            return LocalDate.parse(texto, formatoFecha)
        } catch (e: Exception) {
            println("Formato invalido. Usa dd/mm/aaaa, ej: 03/08/2026")
        }
    }
}

fun leerTipoUsuario(scanner: Scanner): String {
    while (true) {
        print("Tipo de usuario (Alumno/Profesor): ")
        val tipo = scanner.nextLine().trim()
        if (tipo.equals("Alumno", ignoreCase = true) || tipo.equals("Profesor", ignoreCase = true)) {
            return tipo.replaceFirstChar { it.uppercase() }
        }
        println("Opcion invalida. Escribe 'Alumno' o 'Profesor'.")
    }
}

fun calcularMultaPorDia(tipoUsuario: String): Double {
    return if (tipoUsuario.equals("Profesor", ignoreCase = true)) 3.00 else 1.50
}