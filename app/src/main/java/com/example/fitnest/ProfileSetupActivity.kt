package com.example.fitnest

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class ProfileSetupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_setup)
        
        // Set up gender spinner
        val genderSpinner = findViewById<Spinner>(R.id.spinnerGender)
        val genderAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.gender_options,
            android.R.layout.simple_spinner_item
        )
        genderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        genderSpinner.adapter = genderAdapter
        
        // Set up fitness goal spinner
        val fitnessGoalSpinner = findViewById<Spinner>(R.id.spinnerGoal)
        val fitnessGoalAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.fitness_goals,
            android.R.layout.simple_spinner_item
        )
        fitnessGoalAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        fitnessGoalSpinner.adapter = fitnessGoalAdapter
        
        // Set up activity level spinner
        val activityLevelSpinner = findViewById<Spinner>(R.id.spinnerActivityLevel)
        val activityLevelAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.activity_levels,
            android.R.layout.simple_spinner_item
        )
        activityLevelAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        activityLevelSpinner.adapter = activityLevelAdapter
        
        // Save button
        val saveButton = findViewById<Button>(R.id.btnSave)
        saveButton.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}