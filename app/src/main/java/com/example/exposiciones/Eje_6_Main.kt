/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones

fun main() {
    val control = ControlFlujo()
    print("Ingrese un numero: ")
    val numero = readLine()!!.toInt()
    control.ejemplo(numero)
}