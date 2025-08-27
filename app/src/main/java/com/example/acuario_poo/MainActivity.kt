package com.example.acuario_poo

fun main() {
    println("=== LABORATORIO POO ===")
    println("Ejecutando en consola pura")
    println("Sin emulador Android")

    // Prueba de la clase Acuario
    val miAcuario = Acuario()
    miAcuario.imprimirTamano()
}

class Acuario(var largo: Int = 100, var ancho: Int = 20, var alto: Int = 40) {
    fun imprimirTamano() {
        println("Acuario: $ancho x $largo x $alto cm")
    }
}