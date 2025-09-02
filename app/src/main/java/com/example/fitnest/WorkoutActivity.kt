package com.example.fitnest

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class WorkoutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_workout)
        
        // Set up toolbar
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.track_workout)
        
        // Initialize spinner
        val exerciseTypeSpinner = findViewById<Spinner>(R.id.exerciseTypeSpinner)
        val exerciseTypes = arrayOf(
            getString(R.string.select_exercise),
            getString(R.string.running),
            getString(R.string.walking),
            getString(R.string.cycling),
            getString(R.string.swimming),
            getString(R.string.weight_training),
            getString(R.string.yoga),
            getString(R.string.other)
        )
        
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            exerciseTypes
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        exerciseTypeSpinner.adapter = adapter
        
        // Setup bottom navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_workouts
        
        bottomNav.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }
                
                R.id.nav_workouts -> true // Already on workout screen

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
        
        // Setup save button
        val saveButton = findViewById<Button>(R.id.saveButton)
        saveButton.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}