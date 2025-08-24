package com.example.mytaskflow

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        
        setupQuickActionListeners(view)
        
        return view
    }
    
    private fun setupQuickActionListeners(view: View) {
        // New Project Quick Action
        val newProjectCard = view.findViewById<View>(R.id.newProjectCard)
        newProjectCard?.setOnClickListener {
            val intent = Intent(requireContext(), NewProjectActivity::class.java)
            startActivity(intent)
        }
        
        // Add Task Quick Action
        val addTaskCard = view.findViewById<View>(R.id.addTaskCard)
        addTaskCard?.setOnClickListener {
            val intent = Intent(requireContext(), AddTaskActivity::class.java)
            startActivity(intent)
        }
        
        // Schedule Meeting Quick Action
        val scheduleMeetingCard = view.findViewById<View>(R.id.scheduleMeetingCard)
        scheduleMeetingCard?.setOnClickListener {
            val intent = Intent(requireContext(), ScheduleMeetingActivity::class.java)
            startActivity(intent)
        }
        
        // Join Meeting Button
        val joinMeetingButton = view.findViewById<Button>(R.id.joinMeetingButton)
        joinMeetingButton?.setOnClickListener {
            val intent = Intent(requireContext(), JoinMeetingActivity::class.java)
            // Pass meeting details (in a real app, this would come from the database)
            intent.putExtra("meeting_title", "Team Standup Meeting")
            intent.putExtra("meeting_time", "09:00 AM - 09:30 AM")
            intent.putExtra("meeting_date", "Today")
            intent.putExtra("meeting_type", "Daily Standup")
            intent.putExtra("meeting_location", "Conference Room A")
            intent.putExtra("meeting_agenda", "Discuss progress, blockers, and next steps")
            startActivity(intent)
        }
        
        // Schedule Meeting Button (in upcoming meetings section)
        val scheduleMeetingButton = view.findViewById<Button>(R.id.scheduleMeetingButton)
        scheduleMeetingButton?.setOnClickListener {
            val intent = Intent(requireContext(), ScheduleMeetingActivity::class.java)
            startActivity(intent)
        }
        
        // Add Member Button (LinearLayout)
        val addMemberButton = view.findViewById<View>(R.id.addMemberButton)
        addMemberButton?.setOnClickListener {
            val intent = Intent(requireContext(), AddMemberActivity::class.java)
            startActivity(intent)
        }
    }
}