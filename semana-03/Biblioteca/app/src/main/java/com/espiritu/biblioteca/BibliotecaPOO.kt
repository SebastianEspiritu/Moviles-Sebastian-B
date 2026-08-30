package com.espiritu.biblioteca

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Scanner

// 1. Clase Libro
class Libro(val titulo: String)

// 2. Clase Usuario (encapsula el tipo y su multa por dia)
class Usuario(val tipo: String) {
    fun multaPorDia(): Double {
        return if (tipo.equals("Profesor", ignoreCase = true)) 3.00 else 1.50
    }
}

// 3. Clase Prestamo (encapsula todo el calculo del prestamo)
class Prestamo(
    val libro: Libro,
    val usuario: Usuario,
    val fechaPrestamo: LocalDate,
    val diasPrestamo: Long = 3L // CONFIRMAR CON EL PROFESOR
) {
    val fechaEntrega: LocalDate = fechaPrestamo.plusDays(diasPrestamo)
    var fechaDevolucion: LocalDate? = null
        private set

    fun registrarDevolucion(fecha: LocalDate) {
        fechaDevolucion = fecha
    }

    fun diasAtraso(): Long {
        val devolucion = fechaDevolucion ?: return 0
        return ChronoUnit.DAYS.between(fechaEntrega, devolucion).coerceAtLeast(0)
    }

    fun multaTotal(): Double {
        return diasAtraso() * usuario.multaPorDia()
    }

    fun mostrarResumen(formato: DateTimeFormatter) {
        println()
        println("=========================================")
        println("           RESUMEN DEL PRESTAMO           ")
        println("=========================================")
        println("Libro: ${libro.titulo}")
        println("Usuario: ${usuario.tipo}")
        println("Fecha de prestamo: ${fechaPrestamo.format(formato)}")
        println("Fecha de entrega limite: ${fechaEntrega.format(formato)}")
        println("Fecha de devolucion: ${fechaDevolucion?.format(formato)}")

        val atraso = diasAtraso()
        if (atraso <= 0) {
            println("Estado: Devuelto sin atraso. No hay multa que pagar.")
        } else {
            println("Estado: Devuelto con $atraso dia(s) de atraso.")
            mostrarTablaMultas(formato)
        }
    }

    private fun mostrarTablaMultas(formato: DateTimeFormatter) {
        println()
        println("---------------------------------------------------------")
        println(String.format("%-5s %-15s %-12s %-12s", "DIA", "FECHA", "MULTA DIA", "ACUMULADO"))
        println("---------------------------------------------------------")

        var acumulado = 0.0
        val multaPorDia = usuario.multaPorDia()
        for (dia in 1..diasAtraso()) {
            val fecha = fechaEntrega.plusDays(dia)
            acumulado += multaPorDia
            println(
                String.format(
                    "%-5d %-15s S/ %-9.2f S/ %-9.2f",
                    dia, fecha.format(formato), multaPorDia, acumulado
                )
            )
        }
        println("---------------------------------------------------------")
        println(String.format("MULTA TOTAL: S/ %.2f", acumulado))
        println("---------------------------------------------------------")
    }
}

// 4. Funciones auxiliares de entrada por consola
val formatoFechaPOO: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

fun leerFechaPOO(scanner: Scanner, mensaje: String): LocalDate {
    while (true) {
        print(mensaje)
        val texto = scanner.nextLine()
        try {
            return LocalDate.parse(texto, formatoFechaPOO)
        } catch (e: Exception) {
            println("Formato invalido. Usa dd/mm/aaaa, ej: 03/08/2026")
        }
    }
}

fun leerTipoUsuarioPOO(scanner: Scanner): String {
    while (true) {
        print("Tipo de usuario (Alumno/Profesor): ")
        val tipo = scanner.nextLine().trim()
        if (tipo.equals("Alumno", ignoreCase = true) || tipo.equals("Profesor", ignoreCase = true)) {
            return tipo.replaceFirstChar { it.uppercase() }
        }
        println("Opcion invalida. Escribe 'Alumno' o 'Profesor'.")
    }
}

// 5. Punto de entrada
fun main() {
    val scanner = Scanner(System.`in`)

    println("=========================================")
    println("      SISTEMA DE PRESTAMO DE LIBROS      ")
    println("             (Version POO)                ")
    println("=========================================")

    print("Titulo del libro: ")
    val titulo = scanner.nextLine()
    val libro = Libro(titulo)

    val tipoUsuario = leerTipoUsuarioPOO(scanner)
    val usuario = Usuario(tipoUsuario)

    val fechaPrestamo = leerFechaPOO(scanner, "Fecha de prestamo (dd/mm/aaaa): ")
    val prestamo = Prestamo(libro, usuario, fechaPrestamo)
    println("--> Fecha de entrega limite: ${prestamo.fechaEntrega.format(formatoFechaPOO)}")

    val fechaDevolucion = leerFechaPOO(scanner, "Fecha de devolucion (dd/mm/aaaa): ")
    prestamo.registrarDevolucion(fechaDevolucion)

    prestamo.mostrarResumen(formatoFechaPOO)
}