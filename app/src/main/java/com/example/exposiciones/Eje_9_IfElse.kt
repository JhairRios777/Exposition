/**
 *AUTOR: Edson Jhair Rios Coto
 * FECHA: 17/02/2026
 * DESCRIPCION: ejemplos de exposiciones
 * */
package com.example.exposiciones

class mayorEdad {
    fun verificarEdad(edad: Int): String {
        if (edad >= 18) {
            return "Eres mayor de edad"
        } else {
            return "Eres menor de edad"
        }
    }
}