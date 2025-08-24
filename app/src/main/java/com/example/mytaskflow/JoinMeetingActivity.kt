package com.example.mytaskflow

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class JoinMeetingActivity : AppCompatActivity() {
    
    private lateinit var backButton: ImageView
    private lateinit var meetingTitleTextView: TextView
    private lateinit var meetingTimeTextView: TextView
    private lateinit var meetingDateTextView: TextView
    private lateinit var meetingTypeTextView: TextView
    private lateinit var meetingLocationTextView: TextView
    private lateinit var meetingAgendaTextView: TextView
    private lateinit var joinMeetingButton: Button
    private lateinit var meetingLinkButton: Button
    private lateinit var addToCalendarButton: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_join_meeting)
        
        initializeViews()
        setupMeetingDetails()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        backButton = findViewById(R.id.backButton)
        meetingTitleTextView = findViewById(R.id.meetingTitleTextView)
        meetingTimeTextView = findViewById(R.id.meetingTimeTextView)
        meetingDateTextView = findViewById(R.id.meetingDateTextView)
        meetingTypeTextView = findViewById(R.id.meetingTypeTextView)
        meetingLocationTextView = findViewById(R.id.meetingLocationTextView)
        meetingAgendaTextView = findViewById(R.id.meetingAgendaTextView)
        joinMeetingButton = findViewById(R.id.joinMeetingButton)
        meetingLinkButton = findViewById(R.id.meetingLinkButton)
        addToCalendarButton = findViewById(R.id.addToCalendarButton)
    }
    
    private fun setupMeetingDetails() {
        // Get meeting details from intent (in a real app, this would come from the database)
        val meetingTitle = intent.getStringExtra("meeting_title") ?: "Team Standup Meeting"
        val meetingTime = intent.getStringExtra("meeting_time") ?: "09:00 AM - 09:30 AM"
        val meetingDate = intent.getStringExtra("meeting_date") ?: "Today"
        val meetingType = intent.getStringExtra("meeting_type") ?: "Daily Standup"
        val meetingLocation = intent.getStringExtra("meeting_location") ?: "Conference Room A"
        val meetingAgenda = intent.getStringExtra("meeting_agenda") ?: "Discuss progress, blockers, and next steps"
        
        meetingTitleTextView.text = meetingTitle
        meetingTimeTextView.text = meetingTime
        meetingDateTextView.text = meetingDate
        meetingTypeTextView.text = meetingType
        meetingLocationTextView.text = meetingLocation
        meetingAgendaTextView.text = meetingAgenda
    }
    
    private fun setupClickListeners() {
        backButton.setOnClickListener {
            finish()
        }
        
        joinMeetingButton.setOnClickListener {
            joinMeeting()
        }
        
        meetingLinkButton.setOnClickListener {
            openMeetingLink()
        }
        
        addToCalendarButton.setOnClickListener {
            addToCalendar()
        }
    }
    
    private fun joinMeeting() {
        joinMeetingButton.isEnabled = false
        joinMeetingButton.text = "Joining..."
        
        // Simulate joining process
        joinMeetingButton.postDelayed({
            joinMeetingButton.text = "Joined Successfully!"
            joinMeetingButton.isEnabled = true
        }, 2000)
    }
    
    private fun openMeetingLink() {
        // In a real app, this would open the meeting link (Zoom, Teams, etc.)
        meetingLinkButton.text = "Opening..."
        meetingLinkButton.postDelayed({
            meetingLinkButton.text = "Meeting Link"
        }, 1500)
    }
    
    private fun addToCalendar() {
        // In a real app, this would add the meeting to the device calendar
        addToCalendarButton.text = "Added to Calendar!"
        addToCalendarButton.postDelayed({
            addToCalendarButton.text = "Add to Calendar"
        }, 2000)
    }
}
