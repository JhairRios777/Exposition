/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones

fun main() {

    val verificador = Rango()

    println("\n--- AND ---")
    println("¿Esta en el rango (10-20)?: ${verificador.estaEnRango(15)}")

    println("\n--- OR ---")
    println("¿Es menor que 10 O mayor que 20?: ${verificador.estaFueraDeRango(25)}")

    println("\n--- NOT ---")
    println("¿NO esta en el rango?: ${verificador.noEstaEnRango(15)}")
}

class Rango {
    fun estaEnRango(numero: Int): Boolean {
        return numero > 10 && numero < 20
    }
    fun estaFueraDeRango(numero: Int): Boolean {
        return numero < 10 || numero > 20
    }
    fun noEstaEnRango(numero: Int): Boolean {
        return !(numero > 10 && numero < 20)
    }
}