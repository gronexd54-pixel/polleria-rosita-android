package com.example.polleriarosita.adapter

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.polleriarosita.DetalleProductoFragment
import com.example.polleriarosita.R
import com.example.polleriarosita.model.Producto

class ProductoAdapter(
    private val lista: List<Producto>,
    private val onAgregarClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val img: ImageView = itemView.findViewById(R.id.imgProducto)
        val nombre: TextView = itemView.findViewById(R.id.txtNombre)
        val precio: TextView = itemView.findViewById(R.id.txtPrecio)
        val btnAgregar: Button = itemView.findViewById(R.id.btnAgregar)
        val btnDetalle : Button = itemView.findViewById(R.id.btnDetalle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = lista[position]
        holder.nombre.text = producto.nombre
        holder.precio.text = "S/ ${producto.precio}"
        holder.img.setImageResource(producto.imagen)

        holder.btnDetalle.setOnClickListener {

            val fragment = DetalleProductoFragment()
            val bundle = Bundle().apply {
                putString("nombre", producto.nombre)
                putDouble("precio", producto.precio)
                putString("descripcion", producto.descripcion)
                putInt("imagen", producto.imagen)
            }
            fragment.arguments = bundle

            (holder.itemView.context as AppCompatActivity)
                .supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit()
        }


        holder.btnAgregar.setOnClickListener {
            onAgregarClick(producto)

        }
    }

    override fun getItemCount(): Int = lista.size
}
