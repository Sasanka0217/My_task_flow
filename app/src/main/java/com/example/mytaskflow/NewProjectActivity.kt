package com.example.mytaskflow

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.*

class NewProjectActivity : AppCompatActivity() {
    
    private lateinit var projectNameEditText: TextInputEditText
    private lateinit var projectDescriptionEditText: TextInputEditText
    private lateinit var projectCategoryDropdown: AutoCompleteTextView
    private lateinit var projectPriorityDropdown: AutoCompleteTextView
    private lateinit var startDateEditText: TextInputEditText
    private lateinit var endDateEditText: TextInputEditText
    private lateinit var teamLeaderDropdown: AutoCompleteTextView
    private lateinit var budgetEditText: TextInputEditText
    private lateinit var createProjectButton: Button
    private lateinit var backButton: ImageView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_project)
        
        initializeViews()
        setupDropdowns()
        setupDatePickers()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        projectNameEditText = findViewById(R.id.projectNameEditText)
        projectDescriptionEditText = findViewById(R.id.projectDescriptionEditText)
        projectCategoryDropdown = findViewById(R.id.projectCategoryDropdown)
        projectPriorityDropdown = findViewById(R.id.projectPriorityDropdown)
        startDateEditText = findViewById(R.id.startDateEditText)
        endDateEditText = findViewById(R.id.endDateEditText)
        teamLeaderDropdown = findViewById(R.id.teamLeaderDropdown)
        budgetEditText = findViewById(R.id.budgetEditText)
        createProjectButton = findViewById(R.id.createProjectButton)
        backButton = findViewById(R.id.backButton)
    }
    
    private fun setupDropdowns() {
        // Project Categories
        val categories = arrayOf("Mobile App", "Web Development", "UI/UX Design", "Marketing", "Research", "Other")
        val categoryAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, categories)
        projectCategoryDropdown.setAdapter(categoryAdapter)
        
        // Project Priorities
        val priorities = arrayOf("High", "Medium", "Low")
        val priorityAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, priorities)
        projectPriorityDropdown.setAdapter(priorityAdapter)
        
        // Team Leaders
        val teamLeaders = arrayOf("John Doe", "Jane Smith", "Mike Johnson", "Sarah Wilson", "David Brown")
        val leaderAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, teamLeaders)
        teamLeaderDropdown.setAdapter(leaderAdapter)
    }
    
    private fun setupDatePickers() {
        startDateEditText.setOnClickListener {
            showDatePicker { date ->
                startDateEditText.setText(date)
            }
        }
        
        endDateEditText.setOnClickListener {
            showDatePicker { date ->
                endDateEditText.setText(date)
            }
        }
    }
    
    private fun showDatePicker(onDateSelected: (String) -> Unit) {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Select date")
            .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
            .build()
        
        datePicker.show(supportFragmentManager, "DATE_PICKER")
        
        datePicker.addOnPositiveButtonClickListener { selection ->
            val date = Date(selection)
            val format = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
            onDateSelected(format.format(date))
        }
    }
    
    private fun setupClickListeners() {
        backButton.setOnClickListener {
            finish()
        }
        
        createProjectButton.setOnClickListener {
            createProject()
        }
    }
    
    private fun createProject() {
        val projectName = projectNameEditText.text.toString().trim()
        val projectDescription = projectDescriptionEditText.text.toString().trim()
        val category = projectCategoryDropdown.text.toString().trim()
        val priority = projectPriorityDropdown.text.toString().trim()
        val startDate = startDateEditText.text.toString().trim()
        val endDate = endDateEditText.text.toString().trim()
        val teamLeader = teamLeaderDropdown.text.toString().trim()
        val budget = budgetEditText.text.toString().trim()
        
        // Validate inputs
        if (projectName.isEmpty()) {
            projectNameEditText.error = "Project name is required"
            return
        }
        
        if (projectDescription.isEmpty()) {
            projectDescriptionEditText.error = "Project description is required"
            return
        }
        
        if (category.isEmpty()) {
            projectCategoryDropdown.error = "Please select a category"
            return
        }
        
        if (priority.isEmpty()) {
            projectPriorityDropdown.error = "Please select a priority"
            return
        }
        
        // Simulate project creation
        createProjectButton.isEnabled = false
        createProjectButton.text = "Creating Project..."
        
        // Simulate API call delay
        createProjectButton.postDelayed({
            Toast.makeText(this, "Project '$projectName' created successfully!", Toast.LENGTH_LONG).show()
            finish()
        }, 2000)
    }
}
