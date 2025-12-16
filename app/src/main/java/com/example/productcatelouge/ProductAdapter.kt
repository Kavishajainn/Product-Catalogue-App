// In ProductAdapter.kt
package com.example.productcatelouge

import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.example.productcatelouge.GraniteProduct
class ProductAdapter(
    private val products: List<GraniteProduct>,
    private val clickListener: (GraniteProduct) -> Unit // Function to handle clicks
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    // 1. ViewHolder: Holds the views (like the ImageView and TextView)
    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.productName)
        val imageView: ImageView = itemView.findViewById(R.id.productImage)
    }

    // 2. Creates the view holder (inflates the item_granite_product.xml)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_granite_product, parent, false)
        return ProductViewHolder(view)
    }

    // 3. Binds data to the views
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]
        holder.nameTextView.text = product.name

        // Set up the image (uses a resource ID based on the string name)
        val imageId = holder.itemView.context.resources.getIdentifier(
            product.imageUrl, "drawable", holder.itemView.context.packageName
        )
        holder.imageView.setImageResource(imageId)

        // Set up the click listener for the whole item
        holder.itemView.setOnClickListener {
            clickListener(product)
        }
    }

    // 4. Returns the total number of items
    override fun getItemCount() = products.size
}