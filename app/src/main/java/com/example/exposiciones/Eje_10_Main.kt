/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones

fun main() {
    val dia = DiaSemana()
    print("Ingrese un numero del 1 al 7 para determinar el dia de la semana: ")

    val numero = readLine()!!.toInt()

    val resultado = dia.obtenerDia(numero)

    println(resultado)
}