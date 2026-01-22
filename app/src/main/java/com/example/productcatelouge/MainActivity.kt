package com.example.productcatelouge

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    // Global variables define karein taaki use karna asan ho
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Firebase Initialize aur Session Check
        auth = FirebaseAuth.getInstance()

        // Agar user login nahi hai, toh use wapas LoginActivity par bhej dein
        if (auth.currentUser == null) {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
            return
        }

        // 2. Profile Navigation logic
        val ivProfile = findViewById<ImageView>(R.id.ivProfile)
        ivProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

        // 3. Professional Data List (Aapke 5 parameters ke saath consistent)
        val graniteList = listOf(
            GraniteProduct(1, "Black Galaxy", "Premium quality golden specks", "black_galaxy", "India"),
            GraniteProduct(2, "Tan Brown", "Classic brown and black texture", "tan_brown", "India"),
            GraniteProduct(3, "Kashmir White", "Elegant white and grey mix", "kashmir_white", "India"),
            GraniteProduct(4, "Jhansi Red", "Strong and classic Indian red", "jhansi_red", "India"),
            GraniteProduct(5, "Crystal Yellow", "Shiny yellow base granite", "crystal_yellow", "India"),
            GraniteProduct(6, "Steel Grey", "Modern and durable grey stone", "steel_grey", "India")
        )




        // 4. RecyclerView Grid Setup
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        // Professional Look: 2 columns ka grid layout
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // 5. Adapter Initialization
        // Click listener ke andar hum Toast ke saath Detail Activity ki space bhi rakh rahe hain
        recyclerView.adapter = ProductAdapter(graniteList) { product ->
         //   Toast.makeText(this, "${product.name} (${product.origin})", Toast.LENGTH_SHORT).show()

            // Future feature: Detail Screen par jaane ke liye

            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("PRODUCT_NAME", product.name)
            intent.putExtra("PRODUCT_DESC", product.description)
            intent.putExtra("PRODUCT_IMAGE", product.imageUrl)
            intent.putExtra("PRODUCT_ORIGIN", product.origin)
            startActivity(intent)

        }
    }
}