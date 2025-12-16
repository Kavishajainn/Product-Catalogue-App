// In MainActivity.kt

// 1. **PACKAGE NAME** must be the very first line after comments.
package com.example.productcatelouge

// 2. **IMPORT STATEMENTS** must come next.
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager

// Import your custom files (ensure they are in the same package)
import com.example.productcatelouge.GraniteProduct
import com.example.productcatelouge.ProductAdapter
// Import DetailActivity. This will only work if you have created the file.


// 3. **CLASS DEFINITION** comes last.
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Prepare sample data
        val productList = createSampleData()

        // 2. Find the RecyclerView
        // findViewById requires the view ID R.id.recyclerView which must be in activity_main.xml
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        // 3. Configure the layout manager
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 4. Set the adapter
        val adapter = ProductAdapter(productList) { product ->
            navigateToDetail(product)
        }
        recyclerView.adapter = adapter
    }

    // Helper function to generate sample data
    private fun createSampleData(): List<GraniteProduct> {
        return listOf(
            GraniteProduct(1, "Black Galaxy", "A dark, stunning granite with gold and silver flecks. Ideal for kitchen countertops.", "black_galaxy", "India"),
            GraniteProduct(2, "Kashmir White", "A light, durable granite with a mix of cream, grey, and burgundy spots. Popular for bathrooms.", "kashmir_white", "India"),
            GraniteProduct(3, "Blue Pearl", "A sparkling blue-grey granite from Norway, known for its large pearlescent crystals.", "blue_pearl", "Norway")
        )
    }

    // Helper function to start the detail activity
    private fun navigateToDetail(product: GraniteProduct) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("PRODUCT_ID", product.id)
            putExtra("PRODUCT_NAME", product.name)
            putExtra("PRODUCT_DESC", product.description)
            putExtra("PRODUCT_IMAGE", product.imageUrl)
            putExtra("PRODUCT_ORIGIN", product.origin)
        }
        startActivity(intent)
    }
}