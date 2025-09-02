package com.example.fitnest

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Register button
        val registerButton = findViewById<Button>(R.id.btnRegister)
        registerButton.setOnClickListener {
            startActivity(Intent(this, ProfileSetupActivity::class.java))
            finish()
        }
        
        // Login text button
        val loginTextView = findViewById<TextView>(R.id.tvLoginHere)
        loginTextView.setOnClickListener {
            startActivity(Intent(this, login::class.java))
            finish()
        }
    }
}