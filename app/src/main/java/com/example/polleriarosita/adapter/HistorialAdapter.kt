package com.example.polleriarosita.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.polleriarosita.R
import com.example.polleriarosita.model.Pedido

class HistorialAdapter(
    private val lista: List<Pedido>
) : RecyclerView.Adapter<HistorialAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtFecha: TextView = view.findViewById(R.id.txtFecha)
        val txtProductos: TextView = view.findViewById(R.id.txtProductos)
        val txtTotal: TextView = view.findViewById(R.id.txtTotal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pedido, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pedido = lista[position]

        holder.txtFecha.text = pedido.fecha
        holder.txtProductos.text = pedido.productos.joinToString(", ")
        holder.txtTotal.text = "Total: S/ ${pedido.total}"
    }

    override fun getItemCount(): Int = lista.size
}
