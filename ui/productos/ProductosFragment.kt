package com.example.suplementosdeportivosjt.ui.productos

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.suplementosdeportivosjt.R
import com.example.suplementosdeportivosjt.data.entities.ProductEntity
import com.example.suplementosdeportivosjt.ui.product.ProductDetailActivity
import com.example.suplementosdeportivosjt.ui.viewmodels.ProductViewModel

class ProductosFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var btnVolverInicio: Button
    private lateinit var viewModel: ProductViewModel
    private lateinit var adapter: ProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_productos, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewProductos)
        btnVolverInicio = view.findViewById(R.id.btnVolverInicio)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = ProductAdapter(emptyList()) { producto ->
            val intent = Intent(requireContext(), ProductDetailActivity::class.java)
            intent.putExtra("productId", producto.id)
            intent.putExtra("productName", producto.nombre)
            intent.putExtra("productPrice", producto.precio)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[ProductViewModel::class.java]
        viewModel.allProducts.observe(viewLifecycleOwner) { productos ->
            adapter.updateList(productos)
        }
        btnVolverInicio.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
    }
}

