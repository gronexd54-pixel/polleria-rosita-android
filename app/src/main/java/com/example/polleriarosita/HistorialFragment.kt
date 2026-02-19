package com.example.polleriarosita

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.polleriarosita.adapter.HistorialAdapter
import com.example.polleriarosita.utils.PedidosManager

class HistorialFragment : Fragment(R.layout.fragment_historial) {

    lateinit var rvHistorial: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvHistorial = view.findViewById(R.id.rvHistorial)
        rvHistorial.layoutManager = LinearLayoutManager(requireContext())

        val pedidos = PedidosManager.obtenerPedidos(requireContext())

        if (pedidos.isEmpty()) {
            Toast.makeText(requireContext(), "No hay pedidos aún", Toast.LENGTH_SHORT).show()
        }

        rvHistorial.adapter = HistorialAdapter(pedidos)
    }
}
