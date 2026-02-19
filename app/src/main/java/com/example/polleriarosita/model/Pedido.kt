package com.example.polleriarosita.model

data class Pedido(
    val productos: List<String>,
    val total: Double =0.0,
    val fecha: String = ""
)
