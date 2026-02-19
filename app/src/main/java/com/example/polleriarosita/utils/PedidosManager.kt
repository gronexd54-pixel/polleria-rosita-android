package com.example.polleriarosita.utils

import android.content.Context
import com.example.polleriarosita.model.Pedido
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

object PedidosManager {

    private const val PREFS = "pedidos_prefs"
    private const val KEY_PEDIDOS = "lista_pedidos"

    fun guardarPedido(context: Context, pedido: Pedido) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val pedidosJson = prefs.getString(KEY_PEDIDOS, "[]")

        val jsonArray = JSONArray(pedidosJson)

        val jsonPedido = JSONObject()
        jsonPedido.put("productos", JSONArray(pedido.productos))
        jsonPedido.put("total", pedido.total)
        jsonPedido.put("fecha", pedido.fecha)

        jsonArray.put(jsonPedido)

        prefs.edit().putString(KEY_PEDIDOS, jsonArray.toString()).apply()
    }

    fun obtenerPedidos(context: Context): List<Pedido> {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val pedidosJson = prefs.getString(KEY_PEDIDOS, "[]")

        val jsonArray = JSONArray(pedidosJson)
        val lista = mutableListOf<Pedido>()

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)

            val productosJson = obj.getJSONArray("productos")
            val productos = mutableListOf<String>()
            for (j in 0 until productosJson.length()) {
                productos.add(productosJson.getString(j))
            }

            lista.add(
                Pedido(
                    productos,
                    obj.getDouble("total"),
                    obj.getString("fecha")
                )
            )
        }

        return lista
    }

    fun fechaActual(): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }
}
