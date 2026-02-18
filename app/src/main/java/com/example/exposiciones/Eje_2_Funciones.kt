/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones
val varglobal = "variable global"
fun main() {
    print("Ingrese el numero 1: ")
    val num1:Int = readln().toInt()
    print("Ingrese el numero 2: ")
    val num2:Int = readln().toInt()
    print("Escoja la operacion que desea realizar: ")
    val operador:String = readln().toString()

    suma(num1,num2)
    resta(num1,num2)
    multiplicacion(num1,num2)
    division(num1,num2)
    println(varglobal)
}
fun suma(val1:Int, val2:Int) {
    println("$val1 + $val2 = ${val1+val2}")
}
fun resta(val1:Int, val2:Int) {
    println("$val1 - $val2 = ${val1-val2}")
}
fun multiplicacion(val1:Int, val2:Int) {
    println("$val1 x $val2 = ${val1*val2}")
}
fun division(val1:Int, val2:Int) {
    println("$val1 / $val2 = ${val1/val2}")
}