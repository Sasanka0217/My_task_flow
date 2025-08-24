package com.example.mytaskflow

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.SimpleDateFormat
import java.util.*

class ProfileFragment : Fragment() {
    
    private lateinit var profilePicture: ImageView
    private lateinit var userName: TextView
    private lateinit var userEmail: TextView
    private lateinit var userRole: TextView
    private lateinit var onlineStatus: ImageView
    private lateinit var editProfileButton: ImageView
    private lateinit var settingsButton: ImageView
    private lateinit var logoutButton: ImageView
    private lateinit var profileSectionsRecyclerView: RecyclerView
    private lateinit var refreshFab: FloatingActionButton
    
    private lateinit var profileAdapter: ProfileAdapter
    private lateinit var userProfile: UserProfile
    private val profileSections = mutableListOf<ProfileSection>()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        setupRecyclerView()
        loadUserProfile()
        setupProfileSections()
        setupClickListeners()
    }
    
    private fun initializeViews(view: View) {
        profilePicture = view.findViewById(R.id.profilePicture)
        userName = view.findViewById(R.id.userName)
        userEmail = view.findViewById(R.id.userEmail)
        userRole = view.findViewById(R.id.userRole)
        onlineStatus = view.findViewById(R.id.onlineStatus)
        editProfileButton = view.findViewById(R.id.editProfileButton)
        settingsButton = view.findViewById(R.id.settingsButton)
        logoutButton = view.findViewById(R.id.logoutButton)
        profileSectionsRecyclerView = view.findViewById(R.id.profileSectionsRecyclerView)
        refreshFab = view.findViewById(R.id.refreshFab)
    }
    
    private fun setupRecyclerView() {
        profileAdapter = ProfileAdapter(
            profileSections,
            onSectionClick = { section -> onSectionClick(section) },
            onActionClick = { section, action -> onActionClick(section, action) }
        )
        
        profileSectionsRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = profileAdapter
        }
    }
    
    private fun loadUserProfile() {
        userProfile = getSampleUserProfile()
        updateProfileUI()
    }
    
    private fun getSampleUserProfile(): UserProfile {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.YEAR, -3) // 3 years ago
        
        return UserProfile(
            id = "user_001",
            firstName = "John",
            lastName = "Doe",
            email = "john.doe@taskflow.com",
            phone = "+1 (555) 123-4567",
            role = "Senior Project Manager",
            department = "Engineering",
            bio = "Experienced project manager with expertise in agile methodologies, team leadership, and delivering complex software projects on time and within budget.",
            profilePictureUrl = null,
            coverPhotoUrl = null,
            dateOfBirth = null,
            hireDate = calendar.time,
            location = "San Francisco, CA",
            timezone = "PST",
            skills = listOf("Project Management", "Agile", "Scrum", "Team Leadership", "Risk Management", "Stakeholder Communication", "JIRA", "Confluence", "Microsoft Project"),
            languages = listOf("English", "Spanish"),
            socialLinks = mapOf(
                "LinkedIn" to "linkedin.com/in/johndoe",
                "GitHub" to "github.com/johndoe",
                "Twitter" to "twitter.com/johndoe"
            ),
            preferences = UserPreferences(
                theme = "light",
                language = "en",
                notifications = NotificationPreferences(
                    emailNotifications = true,
                    pushNotifications = true,
                    taskReminders = true,
                    meetingReminders = true,
                    projectUpdates = true,
                    teamMessages = true
                ),
                privacy = PrivacySettings(
                    profileVisibility = "public",
                    showOnlineStatus = true,
                    showLastSeen = true,
                    allowDirectMessages = true
                ),
                accessibility = AccessibilitySettings(
                    fontSize = "medium",
                    highContrast = false,
                    screenReader = false
                )
            ),
            statistics = UserStatistics(
                totalProjects = 24,
                completedProjects = 22,
                totalTasks = 156,
                completedTasks = 148,
                totalHours = 2840,
                averageRating = 4.8f,
                totalReviews = 18,
                streakDays = 45,
                rank = "Expert"
            ),
            achievements = getSampleAchievements(),
            isOnline = true,
            lastSeen = Date()
        )
    }
    
    private fun getSampleAchievements(): List<Achievement> {
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        
        return listOf(
            Achievement(
                id = "ach_001",
                title = "Project Master",
                description = "Successfully completed 20+ projects",
                iconResId = R.drawable.ic_achievement,
                category = AchievementCategory.PROJECTS,
                dateEarned = calendar.time,
                isUnlocked = true
            ),
            Achievement(
                id = "ach_002",
                title = "Task Champion",
                description = "Completed 100+ tasks with high quality",
                iconResId = R.drawable.ic_task,
                category = AchievementCategory.TASKS,
                dateEarned = calendar.time,
                isUnlocked = true
            ),
            Achievement(
                id = "ach_003",
                title = "Team Leader",
                description = "Led 5+ successful project teams",
                iconResId = R.drawable.ic_people,
                category = AchievementCategory.LEADERSHIP,
                dateEarned = calendar.time,
                isUnlocked = true
            ),
            Achievement(
                id = "ach_004",
                title = "Agile Expert",
                description = "Mastered agile methodologies",
                iconResId = R.drawable.ic_agile,
                category = AchievementCategory.SKILLS,
                dateEarned = calendar.time,
                isUnlocked = true
            ),
            Achievement(
                id = "ach_005",
                title = "Innovation Pioneer",
                description = "Implemented 3+ innovative solutions",
                iconResId = R.drawable.ic_innovation,
                category = AchievementCategory.INNOVATION,
                dateEarned = calendar.time,
                isUnlocked = false,
                progress = 2,
                maxProgress = 3
            )
        )
    }
    
    private fun updateProfileUI() {
        userName.text = userProfile.getFullName()
        userEmail.text = userProfile.email
        userRole.text = userProfile.role
        
        // Set online status
        onlineStatus.setImageResource(
            if (userProfile.isOnline) R.drawable.ic_online else R.drawable.ic_offline
        )
        
        // Set profile picture (placeholder for now)
        profilePicture.setImageResource(R.drawable.ic_person_1)
    }
    
    private fun setupProfileSections() {
        profileSections.clear()
        
        // Statistics Section
        profileSections.add(
            ProfileSection(
                id = "stats",
                type = ProfileSectionType.STATISTICS,
                title = "Performance Statistics",
                description = "Your project and task completion metrics",
                iconResId = R.drawable.ic_chart,
                data = userProfile.statistics,
                actions = listOf("View Details")
            )
        )
        
        // Skills Section
        profileSections.add(
            ProfileSection(
                id = "skills",
                type = ProfileSectionType.SKILLS,
                title = "Skills & Expertise",
                description = "Your professional skills and competencies",
                iconResId = R.drawable.ic_skills,
                data = userProfile.skills,
                actions = listOf("Add Skill")
            )
        )
        
        // Achievements Section
        profileSections.add(
            ProfileSection(
                id = "achievements",
                type = ProfileSectionType.ACHIEVEMENTS,
                title = "Achievements & Badges",
                description = "Your earned achievements and progress",
                iconResId = R.drawable.ic_achievement,
                data = userProfile.achievements,
                actions = listOf("View All")
            )
        )
        
        // Preferences Section
        profileSections.add(
            ProfileSection(
                id = "preferences",
                type = ProfileSectionType.PREFERENCES,
                title = "Preferences & Settings",
                description = "Customize your app experience",
                iconResId = R.drawable.ic_settings,
                data = userProfile.preferences,
                actions = listOf("Edit", "Reset")
            )
        )
        
        // Recent Activity Section
        profileSections.add(
            ProfileSection(
                id = "activity",
                type = ProfileSectionType.ACTIVITY,
                title = "Recent Activity",
                description = "Your latest project activities and updates",
                iconResId = R.drawable.ic_activity,
                data = getSampleActivities(),
                actions = listOf("View Timeline", "Filter")
            )
        )
        
        profileAdapter.notifyDataSetChanged()
    }
    
    private fun getSampleActivities(): List<ActivityItem> {
        val calendar = Calendar.getInstance()
        val now = Date()
        
        return listOf(
            ActivityItem(
                id = "act_001",
                type = "task_completed",
                title = "Task Completed",
                description = "Completed 'API Integration Review' task",
                timestamp = now,
                iconResId = R.drawable.ic_check
            ),
            ActivityItem(
                id = "act_002",
                type = "project_update",
                title = "Project Update",
                description = "Updated Mobile App Development project progress to 75%",
                timestamp = Date(now.time - 2 * 60 * 60 * 1000), // 2 hours ago
                iconResId = R.drawable.ic_project_1
            ),
            ActivityItem(
                id = "act_003",
                type = "team_meeting",
                title = "Team Meeting",
                description = "Attended weekly team standup meeting",
                timestamp = Date(now.time - 6 * 60 * 60 * 1000), // 6 hours ago
                iconResId = R.drawable.ic_meeting
            )
        )
    }
    
    private fun setupClickListeners() {
        editProfileButton.setOnClickListener {
            Toast.makeText(context, "Edit Profile coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        settingsButton.setOnClickListener {
            Toast.makeText(context, "Settings coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        logoutButton.setOnClickListener {
            showLogoutDialog()
        }
        
        refreshFab.setOnClickListener {
            refreshProfile()
        }
    }
    
    private fun onSectionClick(section: ProfileSection) {
        Toast.makeText(context, "Clicked: ${section.title}", Toast.LENGTH_SHORT).show()
        // Handle section expansion/collapse
    }
    
    private fun onActionClick(section: ProfileSection, action: String) {
        when (action) {
            "View Details" -> {
                val intent = Intent(requireContext(), PerformanceStatisticsActivity::class.java)
                startActivity(intent)
            }
            "Add Skill" -> {
                val intent = Intent(requireContext(), SkillsManagementActivity::class.java)
                startActivity(intent)
            }
            "View All" -> {
                val intent = Intent(requireContext(), AchievementsActivity::class.java)
                startActivity(intent)
            }
            "Edit" -> {
                Toast.makeText(context, "Editing preferences...", Toast.LENGTH_SHORT).show()
            }
            "Reset" -> {
                Toast.makeText(context, "Resetting preferences...", Toast.LENGTH_SHORT).show()
            }
            "View Timeline" -> {
                Toast.makeText(context, "Viewing activity timeline", Toast.LENGTH_SHORT).show()
            }
            "Filter" -> {
                Toast.makeText(context, "Filtering activities...", Toast.LENGTH_SHORT).show()
            }
            else -> {
                Toast.makeText(context, "Action: $action", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun refreshProfile() {
        Toast.makeText(context, "Profile refreshed", Toast.LENGTH_SHORT).show()
        // Simulate profile refresh
        setupProfileSections()
    }
    
    private fun showLogoutDialog() {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Logout") { _, _ ->
                performLogout()
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
    
    private fun performLogout() {
        Toast.makeText(context, "Logging out...", Toast.LENGTH_SHORT).show()
        
        // Navigate back to login screen
        val intent = Intent(requireContext(), LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        requireActivity().finish()
    }
}
