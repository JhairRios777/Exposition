/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones

class Validador {
    fun iniciarSesion() {
        val claveCorrecta = "123"
        var clave = ""

        while (clave != claveCorrecta) {
            print("Ingrese la contrasena: ")
            clave = readLine()!!
            if (clave != claveCorrecta) {
                println("Contrasena incorrecta")
            }
        }
        println("Acceso permitido")
    }
}