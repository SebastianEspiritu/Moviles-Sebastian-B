package com.espiritu.biblioteca

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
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

fun mostrarTablaMultas(fechaEntrega: LocalDate, diasAtraso: Long, multaPorDia: Double) {
    println()
    println("---------------------------------------------------------")
    println(String.format("%-5s %-15s %-12s %-12s", "DIA", "FECHA", "MULTA DIA", "ACUMULADO"))
    println("---------------------------------------------------------")

    var acumulado = 0.0
    for (dia in 1..diasAtraso) {
        val fecha = fechaEntrega.plusDays(dia)
        acumulado += multaPorDia
        println(
            String.format(
                "%-5d %-15s S/ %-9.2f S/ %-9.2f",
                dia, fecha.format(formatoFecha), multaPorDia, acumulado
            )
        )
    }
    println("---------------------------------------------------------")
    println(String.format("MULTA TOTAL: S/ %.2f", acumulado))
    println("---------------------------------------------------------")
}

fun mainSinIA() {
    val scanner = Scanner(System.`in`)

    println("=========================================")
    println("      SISTEMA DE PRESTAMO DE LIBROS      ")
    println("=========================================")

    print("Titulo del libro: ")
    val titulo = scanner.nextLine()

    val tipoUsuario = leerTipoUsuario(scanner)

    val fechaPrestamo = leerFecha(scanner, "Fecha de prestamo (dd/mm/aaaa): ")
    val fechaEntrega = fechaPrestamo.plusDays(DIAS_PRESTAMO)
    println("--> Fecha de entrega limite: ${fechaEntrega.format(formatoFecha)}")

    val fechaDevolucion = leerFecha(scanner, "Fecha de devolucion (dd/mm/aaaa): ")

    val diasAtraso = ChronoUnit.DAYS.between(fechaEntrega, fechaDevolucion).coerceAtLeast(0)

    println()
    println("=========================================")
    println("           RESUMEN DEL PRESTAMO           ")
    println("=========================================")
    println("Libro: $titulo")
    println("Usuario: $tipoUsuario")
    println("Fecha de prestamo: ${fechaPrestamo.format(formatoFecha)}")
    println("Fecha de entrega limite: ${fechaEntrega.format(formatoFecha)}")
    println("Fecha de devolucion: ${fechaDevolucion.format(formatoFecha)}")

    if (diasAtraso <= 0) {
        println("Estado: Devuelto sin atraso. No hay multa que pagar.")
    } else {
        println("Estado: Devuelto con $diasAtraso dia(s) de atraso.")
        val multaPorDia = calcularMultaPorDia(tipoUsuario)
        mostrarTablaMultas(fechaEntrega, diasAtraso, multaPorDia)
    }
}