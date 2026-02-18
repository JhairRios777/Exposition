/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones
class Rectangulo(val base: Double, val altura: Double) {
    fun calcularArea(): Double {
        return base * altura
    }
}
fun main() {
    val rect = Rectangulo(5.0, 3.0)
    println("El área es: ${rect.calcularArea()}")
}