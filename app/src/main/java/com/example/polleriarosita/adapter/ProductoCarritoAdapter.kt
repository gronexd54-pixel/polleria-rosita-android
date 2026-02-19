package com.example.polleriarosita.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.polleriarosita.R
import com.example.polleriarosita.model.Producto

class ProductoCarritoAdapter(
    private val lista: List<Producto>,
    private val onEliminarClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoCarritoAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNombre: TextView = itemView.findViewById(R.id.txtNombre)
        val txtPrecio: TextView = itemView.findViewById(R.id.txtPrecio)
        val btnEliminar: Button = itemView.findViewById(R.id.btnEliminar)
        val txtCantidad: TextView = itemView.findViewById(R.id.txtCantidad)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_carrito, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = lista[position]
        holder.txtNombre.text = producto.nombre
        holder.txtPrecio.text = "S/ ${producto.precio}"
        holder.txtCantidad.text = "x${producto.cantidad}"


        holder.btnEliminar.setOnClickListener {
            onEliminarClick(producto)
        }
    }

    override fun getItemCount(): Int = lista.size
}
