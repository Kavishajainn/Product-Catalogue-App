package com.example.productcatelouge


    // In GraniteProduct.kt
    data class GraniteProduct(
        val id: Int, // A unique ID for the product
        val name: String, // E.g., "Black Galaxy"
        val description: String, // Detailed info about the granite
        val imageUrl: String, // The name of the image file in your 'drawable' folder
        val origin: String // E.g., "India"
    )
