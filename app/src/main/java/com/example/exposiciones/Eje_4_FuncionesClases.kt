/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones
class Estudiante(val nombre: String?, var nota1: Double, var nota2: Double, var nota3: Double) {
    fun Promedio(): Double {
        return (nota1 + nota2 + nota3) / 3
    }
    fun aprobo(): Boolean {
        return Promedio() >= 60
    }
    fun mostrarInformacion() {
        println("Estudiante: $nombre")
        println("Promedio: ${Promedio()} %")
        println("Aprobo: ${aprobo()}")
    }
}
fun main() {
    println("Ingrese el nombre del estudiante")
    val nombre =readln().toString()
    println("Ingrese las notas:")
    val n1 = readln().toDouble()
    val n2 = readln().toDouble()
    val n3 = readln().toDouble()
    val estudiante = Estudiante(nombre,n1, n2, n3)
    estudiante.mostrarInformacion()
}