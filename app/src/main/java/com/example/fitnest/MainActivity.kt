package com.example.fitnest

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Set up toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        
        // Set up bottom navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_home
        
        bottomNav.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> true // Already on home screen

                R.id.nav_workouts -> {
                    startActivity(Intent(this, WorkoutActivity::class.java))
                    true
                }

                R.id.nav_diet -> {
                    startActivity(Intent(this, DietActivity::class.java))
                    true
                }
                
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                
                else -> false
            }
        }
        
        // Add track workout button
        val trackWorkoutButton = findViewById<Button>(R.id.trackWorkoutButton)
        trackWorkoutButton.setOnClickListener {
            startActivity(Intent(this, WorkoutActivity::class.java))
        }
    }
}