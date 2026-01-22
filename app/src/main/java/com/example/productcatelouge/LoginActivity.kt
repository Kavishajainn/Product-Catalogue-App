package com.example.productcatelouge

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    // Global variables (lateinit ensures they are initialized before use)
    private lateinit var auth: FirebaseAuth
    private lateinit var usernameEditText: TextInputEditText
    private lateinit var passwordEditText: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        // 1. Firebase Initialize
        auth = FirebaseAuth.getInstance()

        // 2. CHECK: Kya user pehle se login hai? (Session Check)
        val currentUser = auth.currentUser
        if (currentUser != null) {
            // Agar user login hai, toh seedha MainActivity par bhejein
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Login screen ko band kar dein taaki user back na aa sake
            return // Niche ka code (UI initialization) execute karne ki zaroorat nahi hai
        }

        // 3. Views ko Initialize karein
        usernameEditText = findViewById<TextInputEditText>(R.id.editTextUsername)
        passwordEditText = findViewById<TextInputEditText>(R.id.editTextPassword)

        val loginButton = findViewById<Button>(R.id.buttonLogin)
        val registerButton = findViewById<Button>(R.id.buttonRegister)
        val forgotPasswordTextView = findViewById<TextView>(R.id.textViewForgotPassword)

        // 3. Click Listeners
        loginButton.setOnClickListener {
            val email = usernameEditText.text.toString().trim()
            val pass = passwordEditText.text.toString().trim()
            performLogin(email, pass)
        }

        registerButton.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        forgotPasswordTextView.setOnClickListener {
            showForgotPasswordDialog()
        }
    }

    private fun performLogin(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            return
        }

        // Firebase Sign In process
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "Welcome Back!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                    passwordEditText.setText("") // Clear password on error
                }
            }
    }

    private fun showForgotPasswordDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Reset Password")

        val emailInput = TextInputEditText(this).apply {
            hint = "Enter registered email"
            inputType = android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        }

        builder.setView(emailInput)

        builder.setPositiveButton("Send Link") { _, _ ->
            val email = emailInput.text.toString().trim()
            if (email.isNotEmpty()) {
                auth.sendPasswordResetEmail(email).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(this, "Reset link sent!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this, "Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }
        builder.show()
    }
}