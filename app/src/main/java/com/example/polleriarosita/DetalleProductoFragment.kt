package com.example.polleriarosita

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.polleriarosita.model.Producto
import com.example.polleriarosita.utils.Carrito

class DetalleProductoFragment : Fragment(R.layout.fragment_detalle_producto) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val img = view.findViewById<ImageView>(R.id.imgProducto)
        val nombre = view.findViewById<TextView>(R.id.txtNombre)
        val precio = view.findViewById<TextView>(R.id.txtPrecio)
        val descripcion = view.findViewById<TextView>(R.id.txtDescripcion)
        val btnAgregar = view.findViewById<Button>(R.id.btnAgregarCarrito)

        val args = arguments
        val productoNombre = args?.getString("nombre") ?: ""
        val productoPrecio = args?.getDouble("precio") ?: 0.0
        val productoDesc = args?.getString("descripcion") ?: ""
        val productoImagen = args?.getInt("imagen") ?: 0

        img.setImageResource(productoImagen)
        nombre.text = productoNombre
        precio.text = "S/ $productoPrecio"
        descripcion.text = productoDesc

        btnAgregar.setOnClickListener {
            val producto = Producto(
                productoNombre,
                productoPrecio,
                productoDesc,
                productoImagen
            )

            Carrito.agregar(producto)

            Toast.makeText(
                requireContext(),
                "El producto \"$productoNombre\" se agregó al carrito",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}


