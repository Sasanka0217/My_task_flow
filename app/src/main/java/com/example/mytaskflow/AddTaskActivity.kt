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

class AddTaskActivity : AppCompatActivity() {
    
    private lateinit var taskTitleEditText: TextInputEditText
    private lateinit var taskDescriptionEditText: TextInputEditText
    private lateinit var projectDropdown: AutoCompleteTextView
    private lateinit var priorityDropdown: AutoCompleteTextView
    private lateinit var assigneeDropdown: AutoCompleteTextView
    private lateinit var dueDateEditText: TextInputEditText
    private lateinit var estimatedHoursEditText: TextInputEditText
    private lateinit var taskCategoryDropdown: AutoCompleteTextView
    private lateinit var createTaskButton: Button
    private lateinit var backButton: ImageView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)
        
        initializeViews()
        setupDropdowns()
        setupDatePicker()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        taskTitleEditText = findViewById(R.id.taskTitleEditText)
        taskDescriptionEditText = findViewById(R.id.taskDescriptionEditText)
        projectDropdown = findViewById(R.id.projectDropdown)
        priorityDropdown = findViewById(R.id.priorityDropdown)
        assigneeDropdown = findViewById(R.id.assigneeDropdown)
        dueDateEditText = findViewById(R.id.dueDateEditText)
        estimatedHoursEditText = findViewById(R.id.estimatedHoursEditText)
        taskCategoryDropdown = findViewById(R.id.taskCategoryDropdown)
        createTaskButton = findViewById(R.id.createTaskButton)
        backButton = findViewById(R.id.backButton)
    }
    
    private fun setupDropdowns() {
        // Projects
        val projects = arrayOf("Mobile App Development", "Website Redesign", "Marketing Campaign", "Product Research", "UI/UX Improvements")
        val projectAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, projects)
        projectDropdown.setAdapter(projectAdapter)
        
        // Task Priorities
        val priorities = arrayOf("Urgent", "High", "Medium", "Low")
        val priorityAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, priorities)
        priorityDropdown.setAdapter(priorityAdapter)
        
        // Assignees
        val assignees = arrayOf("John Doe", "Jane Smith", "Mike Johnson", "Sarah Wilson", "David Brown", "Lisa Anderson")
        val assigneeAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, assignees)
        assigneeDropdown.setAdapter(assigneeAdapter)
        
        // Task Categories
        val categories = arrayOf("Development", "Design", "Testing", "Research", "Documentation", "Marketing", "Bug Fix")
        val categoryAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, categories)
        taskCategoryDropdown.setAdapter(categoryAdapter)
    }
    
    private fun setupDatePicker() {
        dueDateEditText.setOnClickListener {
            showDatePicker { date ->
                dueDateEditText.setText(date)
            }
        }
    }
    
    private fun showDatePicker(onDateSelected: (String) -> Unit) {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Select due date")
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
        
        createTaskButton.setOnClickListener {
            createTask()
        }
    }
    
    private fun createTask() {
        val taskTitle = taskTitleEditText.text.toString().trim()
        val taskDescription = taskDescriptionEditText.text.toString().trim()
        val project = projectDropdown.text.toString().trim()
        val priority = priorityDropdown.text.toString().trim()
        val assignee = assigneeDropdown.text.toString().trim()
        val dueDate = dueDateEditText.text.toString().trim()
        val estimatedHours = estimatedHoursEditText.text.toString().trim()
        val category = taskCategoryDropdown.text.toString().trim()
        
        // Validate inputs
        if (taskTitle.isEmpty()) {
            taskTitleEditText.error = "Task title is required"
            return
        }
        
        if (taskDescription.isEmpty()) {
            taskDescriptionEditText.error = "Task description is required"
            return
        }
        
        if (project.isEmpty()) {
            projectDropdown.error = "Please select a project"
            return
        }
        
        if (priority.isEmpty()) {
            priorityDropdown.error = "Please select a priority"
            return
        }
        
        if (assignee.isEmpty()) {
            assigneeDropdown.error = "Please select an assignee"
            return
        }
        
        // Simulate task creation
        createTaskButton.isEnabled = false
        createTaskButton.text = "Creating Task..."
        
        // Simulate API call delay
        createTaskButton.postDelayed({
            Toast.makeText(this, "Task '$taskTitle' created successfully!", Toast.LENGTH_LONG).show()
            finish()
        }, 2000)
    }
}
