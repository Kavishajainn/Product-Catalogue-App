package com.example.productcatelouge

import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView

class ProductAdapter(
    private val products: List<GraniteProduct>,
    private val clickListener: (GraniteProduct) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.productName)
        val imageView: ImageView = itemView.findViewById(R.id.productImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_granite_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.nameTextView.text = product.name

        // Image load karne ka logic
        val context = holder.itemView.context
        val imageId = context.resources.getIdentifier(
            product.imageUrl, "drawable", context.packageName
        )

        if (imageId != 0) {
            holder.imageView.setImageResource(imageId)
        } else {
            // Agar image nahi mili toh default icon (optional)
            holder.imageView.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        holder.itemView.setOnClickListener { clickListener(product) }
    }

    override fun getItemCount() = products.size
}