package com.example.productcatelouge

// REQUIRED IMPORT STATEMENTS
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import com.example.productcatelouge.R // R file is often required if not automatically resolved

// In DetailActivity.kt
class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Get the data passed from the previous activity
        val name = intent.getStringExtra("PRODUCT_NAME")
        val desc = intent.getStringExtra("PRODUCT_DESC")
        val imageUrl = intent.getStringExtra("PRODUCT_IMAGE")
        val origin = intent.getStringExtra("PRODUCT_ORIGIN")

        // Find the views
        val nameTextView = findViewById<TextView>(R.id.detailName)
        val descTextView = findViewById<TextView>(R.id.detailDescription)
        val originTextView = findViewById<TextView>(R.id.detailOrigin)
        val imageView = findViewById<ImageView>(R.id.detailImage)

        // Set the data to the views
        nameTextView.text = name
        descTextView.text = desc
        originTextView.text = "Origin: $origin"

        // Set the image
        if (imageUrl != null) {
            val imageId = resources.getIdentifier(
                imageUrl, "drawable", packageName
            )
            imageView.setImageResource(imageId)
        }
    }
}