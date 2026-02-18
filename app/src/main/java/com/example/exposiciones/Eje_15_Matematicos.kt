/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones

fun main(){
    val op = Operaciones()

    println("Suma: ${op.suma(8,8)}")
    println("resta: ${op.resta(8,8)}")
    println("multiplicacion: ${op.multiplicacion(8,8)}")
    println("division: ${op.division(8,8)}")
    println("division2: ${op.division2(8.0,7.0)}")
    println("multiplo: ${op.multiplo(8,4, 7)}")
    println("multiplo2: ${op.multiplo2(1,8, 8)}")
}

class Operaciones {

    fun suma(a: Int, b: Int): Int {
        return a + b
    }

    fun resta(a: Int, b: Int): Int {
        return a - b
    }

    fun multiplicacion(a: Int, b: Int): Int {
        return a * b
    }

    fun division(a: Int, b: Int): Int {
        return a / b
    }

    fun division2(a: Double, b: Double): Double {
        return a / b
    }

    fun multiplo(a: Int, b: Int, c: Int): Int {
        return a + b * c
    }

    fun multiplo2(a: Int, b: Int, c: Int): Int {
        return a - b / c
    }
}