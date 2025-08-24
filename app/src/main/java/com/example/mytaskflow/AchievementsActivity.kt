package com.example.mytaskflow

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class AchievementsActivity : AppCompatActivity() {
    
    private lateinit var backButton: ImageView
    private lateinit var headerTitle: TextView
    private lateinit var achievementsRecyclerView: RecyclerView
    
    private lateinit var achievementsAdapter: AchievementsAdapter
    private val achievementsList = mutableListOf<Achievement>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_achievements)
        
        initializeViews()
        setupRecyclerView()
        setupClickListeners()
        loadAchievements()
    }
    
    private fun initializeViews() {
        backButton = findViewById(R.id.backButton)
        headerTitle = findViewById(R.id.headerTitle)
        achievementsRecyclerView = findViewById(R.id.achievementsRecyclerView)
    }
    
    private fun setupRecyclerView() {
        achievementsAdapter = AchievementsAdapter(achievementsList) { achievement ->
            onAchievementClick(achievement)
        }
        
        achievementsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@AchievementsActivity)
            adapter = achievementsAdapter
        }
    }
    
    private fun setupClickListeners() {
        backButton.setOnClickListener {
            finish()
        }
    }
    
    private fun loadAchievements() {
        headerTitle.text = "Achievements & Badges"
        
        // Load sample achievements
        achievementsList.clear()
        achievementsList.addAll(getSampleAchievements())
        achievementsAdapter.notifyDataSetChanged()
    }
    
    private fun getSampleAchievements(): List<Achievement> {
        val calendar = Calendar.getInstance()
        
        return listOf(
            Achievement(
                id = "ach_001",
                title = "Project Master",
                description = "Successfully completed 20+ projects with excellence",
                iconResId = R.drawable.ic_achievement,
                category = AchievementCategory.PROJECTS,
                dateEarned = calendar.time,
                isUnlocked = true
            ),
            Achievement(
                id = "ach_002",
                title = "Task Champion",
                description = "Completed 100+ tasks with high quality ratings",
                iconResId = R.drawable.ic_task,
                category = AchievementCategory.TASKS,
                dateEarned = calendar.time,
                isUnlocked = true
            ),
            Achievement(
                id = "ach_003",
                title = "Team Leader",
                description = "Led 5+ successful project teams to completion",
                iconResId = R.drawable.ic_people,
                category = AchievementCategory.LEADERSHIP,
                dateEarned = calendar.time,
                isUnlocked = true
            ),
            Achievement(
                id = "ach_004",
                title = "Agile Expert",
                description = "Mastered agile methodologies and best practices",
                iconResId = R.drawable.ic_agile,
                category = AchievementCategory.SKILLS,
                dateEarned = calendar.time,
                isUnlocked = true
            ),
            Achievement(
                id = "ach_005",
                title = "Innovation Pioneer",
                description = "Implemented 3+ innovative solutions (Progress: 2/3)",
                iconResId = R.drawable.ic_innovation,
                category = AchievementCategory.INNOVATION,
                dateEarned = Date(),
                isUnlocked = false,
                progress = 2,
                maxProgress = 3
            ),
            Achievement(
                id = "ach_006",
                title = "Quality Guardian",
                description = "Maintained 95%+ quality standards for 6+ months",
                iconResId = R.drawable.ic_check,
                category = AchievementCategory.COLLABORATION,
                dateEarned = Date(),
                isUnlocked = false,
                progress = 4,
                maxProgress = 6
            ),
            Achievement(
                id = "ach_007",
                title = "Collaboration King",
                description = "Worked with 50+ team members across projects",
                iconResId = R.drawable.ic_people,
                category = AchievementCategory.COLLABORATION,
                dateEarned = calendar.time,
                isUnlocked = true
            ),
            Achievement(
                id = "ach_008",
                title = "Deadline Master",
                description = "Delivered 15+ projects on or ahead of schedule",
                iconResId = R.drawable.ic_calendar,
                category = AchievementCategory.TIME_MANAGEMENT,
                dateEarned = calendar.time,
                isUnlocked = true
            )
        )
    }
    
    private fun onAchievementClick(achievement: Achievement) {
        // Handle achievement click - could show details dialog
    }
}
