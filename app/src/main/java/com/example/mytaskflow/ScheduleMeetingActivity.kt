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
import com.google.android.material.timepicker.MaterialTimePicker
import com.google.android.material.timepicker.TimeFormat
import java.text.SimpleDateFormat
import java.util.*

class ScheduleMeetingActivity : AppCompatActivity() {
    
    private lateinit var meetingTitleEditText: TextInputEditText
    private lateinit var meetingDescriptionEditText: TextInputEditText
    private lateinit var meetingTypeDropdown: AutoCompleteTextView
    private lateinit var projectDropdown: AutoCompleteTextView
    private lateinit var meetingDateEditText: TextInputEditText
    private lateinit var startTimeEditText: TextInputEditText
    private lateinit var endTimeEditText: TextInputEditText
    private lateinit var locationEditText: TextInputEditText
    private lateinit var agendaEditText: TextInputEditText
    private lateinit var scheduleMeetingButton: Button
    private lateinit var backButton: ImageView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_schedule_meeting)
        
        initializeViews()
        setupDropdowns()
        setupDateTimePickers()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        meetingTitleEditText = findViewById(R.id.meetingTitleEditText)
        meetingDescriptionEditText = findViewById(R.id.meetingDescriptionEditText)
        meetingTypeDropdown = findViewById(R.id.meetingTypeDropdown)
        projectDropdown = findViewById(R.id.projectDropdown)
        meetingDateEditText = findViewById(R.id.meetingDateEditText)
        startTimeEditText = findViewById(R.id.startTimeEditText)
        endTimeEditText = findViewById(R.id.endTimeEditText)
        locationEditText = findViewById(R.id.locationEditText)
        agendaEditText = findViewById(R.id.agendaEditText)
        scheduleMeetingButton = findViewById(R.id.scheduleMeetingButton)
        backButton = findViewById(R.id.backButton)
    }
    
    private fun setupDropdowns() {
        // Meeting Types
        val meetingTypes = arrayOf("Team Standup", "Project Review", "Sprint Planning", "Client Meeting", "Brainstorming", "One-on-One", "All Hands")
        val typeAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, meetingTypes)
        meetingTypeDropdown.setAdapter(typeAdapter)
        
        // Projects
        val projects = arrayOf("Mobile App Development", "Website Redesign", "Marketing Campaign", "Product Research", "UI/UX Improvements", "General")
        val projectAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, projects)
        projectDropdown.setAdapter(projectAdapter)
    }
    
    private fun setupDateTimePickers() {
        meetingDateEditText.setOnClickListener {
            showDatePicker { date ->
                meetingDateEditText.setText(date)
            }
        }
        
        startTimeEditText.setOnClickListener {
            showTimePicker { time ->
                startTimeEditText.setText(time)
            }
        }
        
        endTimeEditText.setOnClickListener {
            showTimePicker { time ->
                endTimeEditText.setText(time)
            }
        }
    }
    
    private fun showDatePicker(onDateSelected: (String) -> Unit) {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Select meeting date")
            .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
            .build()
        
        datePicker.show(supportFragmentManager, "DATE_PICKER")
        
        datePicker.addOnPositiveButtonClickListener { selection ->
            val date = Date(selection)
            val format = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
            onDateSelected(format.format(date))
        }
    }
    
    private fun showTimePicker(onTimeSelected: (String) -> Unit) {
        val timePicker = MaterialTimePicker.Builder()
            .setTimeFormat(TimeFormat.CLOCK_12H)
            .setHour(9)
            .setMinute(0)
            .setTitleText("Select time")
            .build()
        
        timePicker.show(supportFragmentManager, "TIME_PICKER")
        
        timePicker.addOnPositiveButtonClickListener {
            val hour = timePicker.hour
            val minute = timePicker.minute
            val calendar = Calendar.getInstance()
            calendar.set(Calendar.HOUR_OF_DAY, hour)
            calendar.set(Calendar.MINUTE, minute)
            
            val format = SimpleDateFormat("hh:mm a", Locale.getDefault())
            onTimeSelected(format.format(calendar.time))
        }
    }
    
    private fun setupClickListeners() {
        backButton.setOnClickListener {
            finish()
        }
        
        scheduleMeetingButton.setOnClickListener {
            scheduleMeeting()
        }
    }
    
    private fun scheduleMeeting() {
        val meetingTitle = meetingTitleEditText.text.toString().trim()
        val meetingDescription = meetingDescriptionEditText.text.toString().trim()
        val meetingType = meetingTypeDropdown.text.toString().trim()
        val project = projectDropdown.text.toString().trim()
        val meetingDate = meetingDateEditText.text.toString().trim()
        val startTime = startTimeEditText.text.toString().trim()
        val endTime = endTimeEditText.text.toString().trim()
        val location = locationEditText.text.toString().trim()
        val agenda = agendaEditText.text.toString().trim()
        
        // Validate inputs
        if (meetingTitle.isEmpty()) {
            meetingTitleEditText.error = "Meeting title is required"
            return
        }
        
        if (meetingType.isEmpty()) {
            meetingTypeDropdown.error = "Please select a meeting type"
            return
        }
        
        if (meetingDate.isEmpty()) {
            meetingDateEditText.error = "Please select a date"
            return
        }
        
        if (startTime.isEmpty()) {
            startTimeEditText.error = "Please select start time"
            return
        }
        
        if (endTime.isEmpty()) {
            endTimeEditText.error = "Please select end time"
            return
        }
        
        // Simulate meeting scheduling
        scheduleMeetingButton.isEnabled = false
        scheduleMeetingButton.text = "Scheduling Meeting..."
        
        // Simulate API call delay
        scheduleMeetingButton.postDelayed({
            Toast.makeText(this, "Meeting '$meetingTitle' scheduled successfully!", Toast.LENGTH_LONG).show()
            finish()
        }, 2000)
    }
}
