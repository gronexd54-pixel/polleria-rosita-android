package com.example.polleriarosita

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.polleriarosita.adapter.ProductoAdapter
import com.example.polleriarosita.model.Producto
import com.example.polleriarosita.utils.Carrito


class MenuFragment : Fragment(R.layout.fragment_menu) {

    lateinit var rvProductos: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvProductos = view.findViewById(R.id.rvProductos)
        rvProductos.layoutManager = LinearLayoutManager(requireContext())

        val listaProductos = listOf(
            Producto(
                "Pollo a la Brasa",
                30.0,
                "Combo ideal para compartir en familia: pollo entero, papas fritas, ensalada y cremas de la casa.\n",
                R.drawable.pollo_brasa),
            Producto(
                "1/2 Pollo",
                15.0,
                "Medio pollo a la brasa, jugoso y bien dorado, preparado con nuestra receta especial. Incluye papas fritas crocantes y ensalada fresca.\n",
                R.drawable.medio_pollo),
            Producto
                ("1/4 Pollo",
                7.5,
                "Cuarto de pollo a la brasa, ideal para una persona. Jugoso por dentro, crocante por fuera, acompañado de papas fritas y ensalada.\n",
                R.drawable.cuarto_pollo),
            Producto(
                "Papas Fritas",
                8.0,
                "Porción de papas fritas doradas y crocantes, perfectas para acompañar cualquier pedido o disfrutarlas solas.\n",
                R.drawable.papas),
            Producto(
                "Salchipapa",
                10.0,
                "Clásica salchipapa preparada con papas fritas doradas y salchichas en rodajas, acompañada de las cremas de la casa.\n",
                R.drawable.salchipapas),
            Producto(
                "Gaseosa 1L Coca Cola",
                5.0,
                "Refrescante bebida helada para acompañar tu pedido.\n",
                R.drawable.gaseosa_coca),
            Producto(
                "Gaseosa 1L Inca Cola",
                5.0,
                "Refrescante bebida helada para acompañar tu pedido.\n",
                R.drawable.gaseosa_inca)
        )

        val adapter = ProductoAdapter(listaProductos) { producto ->
            Carrito.agregar(producto)
            Toast.makeText(
                requireContext(),
                "El producto \"${producto.nombre}\" se agregó al carrito",
                Toast.LENGTH_SHORT
            ).show()
        }


        rvProductos.adapter = adapter
    }
}
