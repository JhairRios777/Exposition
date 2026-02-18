/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones

import kotlin.math.sqrt

fun main() {
    println("--- ECUACION CUADRÁTICAS ---")

    print("Ingrese el valor de a: ")
    val a = readLine()?.toDouble() ?: 0.0

    print("Ingrese el valor de b: ")
    val b = readLine()?.toDouble() ?: 0.0

    print("Ingrese el valor de c: ")
    val c = readLine()?.toDouble() ?: 0.0

    if (a == 0.0) {
        println(" a no puede ser cero en una ecuación cuadrática.")
    } else {

        val discriminante = (b * b) - (4 * a * c)

        if (discriminante < 0) {
            println("La ecuación no tiene soluciones reales: $discriminante)")
        } else {
            val x1 = (-b + sqrt(discriminante)) / (2 * a)
            val x2 = (-b - sqrt(discriminante)) / (2 * a)

            println("\nResultados:")
            println("x1 = $x1")
            println("x2 = $x2")
        }
    }
}