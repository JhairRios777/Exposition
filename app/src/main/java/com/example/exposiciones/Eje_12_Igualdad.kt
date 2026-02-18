/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones
class NumeroSecreto {
    private val numeroSecreto = 7
    fun verificarNumero(numero: Int): Boolean {
        return numero == numeroSecreto
    }
}

fun main() {

    val juego = NumeroSecreto()
    println("Ingrese su numero: ")
    val num = readln().toInt()
    println("El numero que usted ingreso: ${juego.verificarNumero(num)}")
    println("El numero correcto es: ${juego.verificarNumero(num)}")
}

