/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones

fun main() {
    val evaluador = Evaluador()

    print("Ingrese un numero: ")
    val numero = readLine()!!.toInt()
    val resultado = evaluador.evaluarNumero(numero)
    println(resultado)
}