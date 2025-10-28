package com.example.suplementosdeportivosjt.ui.productos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.suplementosdeportivosjt.R
import com.example.suplementosdeportivosjt.data.entities.ProductEntity

class ProductAdapter(
    private var items: List<ProductEntity>,
    private val onClick: (ProductEntity) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductVH>() {

    inner class ProductVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvProductName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvProductPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductVH(view)
    }

    override fun onBindViewHolder(holder: ProductVH, position: Int) {
        val product = items[position]
        holder.tvName.text = product.nombre
        holder.tvPrice.text = "$${product.precio}"
        holder.itemView.setOnClickListener { onClick(product) }
    }

    override fun getItemCount(): Int = items.size

    fun updateList(newItems: List<ProductEntity>) {
        items = newItems
        notifyDataSetChanged()
    }
}
