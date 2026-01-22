package com.example.productcatelouge

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etName = findViewById<TextInputEditText>(R.id.etEditName)
        val etPhone = findViewById<TextInputEditText>(R.id.etEditPhone)
        val etLocation = findViewById<TextInputEditText>(R.id.etEditLocation)
        val etDOB = findViewById<TextInputEditText>(R.id.etEditDOB)
        val etGender = findViewById<TextInputEditText>(R.id.etEditGender)
        val btnSave = findViewById<Button>(R.id.btnSaveProfile)

        // 1. Purana data load karein (agar pehle save kiya ho)
        val sharedPref = getSharedPreferences("UserProfile", Context.MODE_PRIVATE)
        etName.setText(sharedPref.getString("name", ""))
        etPhone.setText(sharedPref.getString("phone", ""))
        etLocation.setText(sharedPref.getString("location", ""))
        etDOB.setText(sharedPref.getString("dob", ""))
        etGender.setText(sharedPref.getString("gender", ""))

        // 2. Save Button Logic
        btnSave.setOnClickListener {
            val name = etName.text.toString()
            val phone = etPhone.text.toString()
            val loc = etLocation.text.toString()
            val dob = etDOB.text.toString()
            val gender = etGender.text.toString()

            if (name.isNotEmpty() && phone.length >= 10) {
                val editor = sharedPref.edit()
                editor.putString("name", name)
                editor.putString("phone", phone)
                editor.putString("location", loc)
                editor.putString("dob", dob)
                editor.putString("gender", gender)
                editor.apply()

                Toast.makeText(this, "Profile Updated Successfully!", Toast.LENGTH_SHORT).show()
                finish() // Wapas ProfileActivity par bhejein
            } else {
                Toast.makeText(this, "Please enter valid details", Toast.LENGTH_SHORT).show()
            }
        }
    }
}