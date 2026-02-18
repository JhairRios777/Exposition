/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones
class Persona(val nombre:String, val edad:Int) {
    val mensaje = "Hola, mi nombre es " + nombre + " y tengo $edad anios."
}
fun main() {
    val persona = Persona("Jhair",28)
    println(persona.mensaje)
}