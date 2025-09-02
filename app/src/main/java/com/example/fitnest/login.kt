package com.example.fitnest

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        // Login button
        val loginButton = findViewById<Button>(R.id.btnLogin)
        loginButton.setOnClickListener {
            // Navigate to ProfileSetupActivity instead of MainActivity
            startActivity(Intent(this, ProfileSetupActivity::class.java))
            finish()
        }
        
        // Register text button
        val registerTextView = findViewById<TextView>(R.id.tvRegister)
        registerTextView.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
        
        // Forgot password text
        val forgotPasswordTextView = findViewById<TextView>(R.id.tvForgotPassword)
        forgotPasswordTextView.setOnClickListener {
            // In a real app, this would navigate to a forgot password screen
            // For now, it does nothing
        }
    }
}