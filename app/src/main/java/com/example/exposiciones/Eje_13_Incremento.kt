/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones
class Contador {
    var numero: Int = 8
    fun incrementar() {
        numero++
    }
}

fun main(){
    val cont = Contador()
    println("Valor inicial: ${cont.numero}")
    cont.incrementar()
    println("Vaor final: ${cont.numero}")
}
