package com.example.polleriarosita.ui.cart


import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.polleriarosita.R
import com.example.polleriarosita.adapter.ProductoCarritoAdapter
import com.example.polleriarosita.model.Pedido
import com.example.polleriarosita.utils.Carrito
import com.example.polleriarosita.utils.PedidosManager

class CarritoFragment : Fragment(R.layout.fragment_cart) {

    lateinit var btnConfirmar: Button
    lateinit var rvCarrito: RecyclerView
    lateinit var txtTotal: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        btnConfirmar = view.findViewById(R.id.btnConfirmar)
        rvCarrito = view.findViewById(R.id.rvCarrito)
        txtTotal = view.findViewById(R.id.txtTotal)

        rvCarrito.layoutManager = LinearLayoutManager(requireContext())

        rvCarrito.adapter = ProductoCarritoAdapter(Carrito.productos) { producto ->

            Carrito.eliminar(producto)

            Toast.makeText(
                requireContext(),
                "El producto \"${producto.nombre}\" ha sido eliminado",
                Toast.LENGTH_SHORT
            ).show()

            rvCarrito.adapter?.notifyDataSetChanged()
            actualizarTotal()
        }

        btnConfirmar.setOnClickListener {

            if (Carrito.productos.isEmpty()) {
                Toast.makeText(requireContext(), "El carrito está vacío", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val nombresProductos = Carrito.productos.map { it.nombre }

            val pedido = Pedido(
                productos = nombresProductos,
                total = Carrito.total(),
                fecha = PedidosManager.fechaActual()
            )

            PedidosManager.guardarPedido(requireContext(), pedido)

            Toast.makeText(requireContext(), "Pedido guardado correctamente", Toast.LENGTH_SHORT).show()

            Carrito.limpiar()
            rvCarrito.adapter?.notifyDataSetChanged()
            actualizarTotal()
        }
    }

    private fun actualizarTotal() {
        txtTotal.text = "Total: S/ ${Carrito.total()}"
    }
    override fun onResume() {
        super.onResume()
        rvCarrito.adapter?.notifyDataSetChanged()
        actualizarTotal()
    }
}
