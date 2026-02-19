package com.example.polleriarosita.model

data class Producto(
    val nombre: String = "",
    val precio: Double = 0.0,
    val descripcion: String = "",
    val imagen: Int = 0,
    var cantidad: Int = 1
)