package com.example.polleriarosita.utils

import com.example.polleriarosita.model.Producto

object Carrito {

    val productos = mutableListOf<Producto>()

    fun agregar(producto: Producto) {
        val existente = productos.find { it.nombre == producto.nombre }

        if (existente != null) {
            existente.cantidad++
        } else {
            productos.add(producto)
        }
    }

    fun eliminar(producto: Producto) {
        val existente = productos.find { it.nombre == producto.nombre }

        if (existente != null) {
            if (existente.cantidad > 1) {
                existente.cantidad--
            } else {
                productos.remove(existente)
            }
        }
    }

    fun total(): Double {
        return productos.sumOf { it.precio * it.cantidad }
    }
    fun limpiar() {
        productos.clear()
    }

}
