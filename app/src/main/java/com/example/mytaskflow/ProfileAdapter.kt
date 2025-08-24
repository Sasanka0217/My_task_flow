package com.example.mytaskflow

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class ProfileAdapter(
    private val profileSections: List<ProfileSection>,
    private val onSectionClick: (ProfileSection) -> Unit,
    private val onActionClick: (ProfileSection, String) -> Unit
) : RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder>() {

    class ProfileViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val sectionCard: CardView = itemView.findViewById(R.id.sectionCard)
        val sectionIcon: ImageView = itemView.findViewById(R.id.sectionIcon)
        val sectionTitle: TextView = itemView.findViewById(R.id.sectionTitle)
        val sectionArrow: ImageView = itemView.findViewById(R.id.sectionArrow)
        val sectionContent: LinearLayout = itemView.findViewById(R.id.sectionContent)
        val sectionDescription: TextView = itemView.findViewById(R.id.sectionDescription)
        val sectionActions: LinearLayout = itemView.findViewById(R.id.sectionActions)
        val primaryActionButton: Button = itemView.findViewById(R.id.primaryActionButton)
        val secondaryActionButton: Button = itemView.findViewById(R.id.secondaryActionButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_profile_section, parent, false)
        return ProfileViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
        val section = profileSections[position]
        
        // Set section icon
        holder.sectionIcon.setImageResource(section.iconResId)
        
        // Set section title
        holder.sectionTitle.text = section.title
        
        // Set section description
        holder.sectionDescription.text = section.description
        
        // Setup section content based on type
        setupSectionContent(holder, section)
        
        // Setup action buttons if available
        setupActionButtons(holder, section)
        
        // Click listeners
        holder.sectionCard.setOnClickListener {
            toggleSectionExpansion(holder, section)
            onSectionClick(section)
        }
    }
    
    private fun setupSectionContent(holder: ProfileViewHolder, section: ProfileSection) {
        holder.sectionContent.removeAllViews()
        
        when (section.type) {
            ProfileSectionType.STATISTICS -> setupStatisticsContent(holder, section)
            ProfileSectionType.SKILLS -> setupSkillsContent(holder, section)
            ProfileSectionType.ACHIEVEMENTS -> setupAchievementsContent(holder, section)
            ProfileSectionType.PREFERENCES -> setupPreferencesContent(holder, section)
            ProfileSectionType.ACTIVITY -> setupActivityContent(holder, section)
            else -> setupDefaultContent(holder, section)
        }
    }
    
    private fun setupStatisticsContent(holder: ProfileViewHolder, section: ProfileSection) {
        val stats = section.data as? UserStatistics
        if (stats != null) {
            // Add statistics grid
            val statsGrid = createStatisticsGrid(holder.itemView.context, stats)
            holder.sectionContent.addView(statsGrid)
        }
    }
    
    private fun setupSkillsContent(holder: ProfileViewHolder, section: ProfileSection) {
        val skills = section.data as? List<String>
        if (skills != null) {
            // Add skills chips
            val skillsContainer = createSkillsContainer(holder.itemView.context, skills)
            holder.sectionContent.addView(skillsContainer)
        }
    }
    
    private fun setupAchievementsContent(holder: ProfileViewHolder, section: ProfileSection) {
        val achievements = section.data as? List<Achievement>
        if (achievements != null) {
            // Add achievements list
            achievements.forEach { achievement ->
                val achievementView = createAchievementView(holder.itemView.context, achievement)
                holder.sectionContent.addView(achievementView)
            }
        }
    }
    
    private fun setupPreferencesContent(holder: ProfileViewHolder, section: ProfileSection) {
        val preferences = section.data as? UserPreferences
        if (preferences != null) {
            // Add preferences toggles
            val preferencesContainer = createPreferencesContainer(holder.itemView.context, preferences)
            holder.sectionContent.addView(preferencesContainer)
        }
    }
    
    private fun setupActivityContent(holder: ProfileViewHolder, section: ProfileSection) {
        val activities = section.data as? List<ActivityItem>
        if (activities != null) {
            // Add activity timeline
            val activityContainer = createActivityContainer(holder.itemView.context, activities)
            holder.sectionContent.addView(activityContainer)
        }
    }
    
    private fun setupDefaultContent(holder: ProfileViewHolder, section: ProfileSection) {
        // Default content setup
        holder.sectionDescription.text = section.description
    }
    
    private fun setupActionButtons(holder: ProfileViewHolder, section: ProfileSection) {
        if (section.actions.isNotEmpty()) {
            holder.sectionActions.visibility = View.VISIBLE
            
            // Only show primary action button
            holder.primaryActionButton.text = section.actions[0]
            holder.primaryActionButton.setOnClickListener {
                onActionClick(section, section.actions[0])
            }
            
            // Hide secondary button
            holder.secondaryActionButton.visibility = View.GONE
        } else {
            holder.sectionActions.visibility = View.GONE
        }
    }
    
    private fun toggleSectionExpansion(holder: ProfileViewHolder, section: ProfileSection) {
        val isExpanded = holder.sectionContent.visibility == View.VISIBLE
        
        if (isExpanded) {
            holder.sectionContent.visibility = View.GONE
            holder.sectionArrow.rotation = 0f
        } else {
            holder.sectionContent.visibility = View.VISIBLE
            holder.sectionArrow.rotation = 180f
        }
    }
    
    // Helper methods for creating content views
    private fun createStatisticsGrid(context: android.content.Context, stats: UserStatistics): View {
        // Implementation for statistics grid
        val container = LinearLayout(context)
        container.orientation = LinearLayout.VERTICAL
        // Add statistics content
        return container
    }
    
    private fun createSkillsContainer(context: android.content.Context, skills: List<String>): View {
        // Implementation for skills container
        val container = LinearLayout(context)
        container.orientation = LinearLayout.HORIZONTAL
        // Add skills content
        return container
    }
    
    private fun createAchievementView(context: android.content.Context, achievement: Achievement): View {
        // Implementation for achievement view
        val container = LinearLayout(context)
        container.orientation = LinearLayout.VERTICAL
        // Add achievement content
        return container
    }
    
    private fun createPreferencesContainer(context: android.content.Context, preferences: UserPreferences): View {
        // Implementation for preferences container
        val container = LinearLayout(context)
        container.orientation = LinearLayout.VERTICAL
        // Add preferences content
        return container
    }
    
    private fun createActivityContainer(context: android.content.Context, activities: List<ActivityItem>): View {
        // Implementation for activity container
        val container = LinearLayout(context)
        container.orientation = LinearLayout.VERTICAL
        // Add activity content
        return container
    }

    override fun getItemCount(): Int = profileSections.size
}

// Data classes for profile sections
data class ProfileSection(
    val id: String,
    val type: ProfileSectionType,
    val title: String,
    val description: String,
    val iconResId: Int,
    val data: Any? = null,
    val actions: List<String> = emptyList(),
    val isExpanded: Boolean = false
)

enum class ProfileSectionType {
    STATISTICS,
    SKILLS,
    ACHIEVEMENTS,
    PREFERENCES,
    ACTIVITY,
    PROJECTS,
    TEAM
}

data class ActivityItem(
    val id: String,
    val type: String,
    val title: String,
    val description: String,
    val timestamp: Date,
    val iconResId: Int
)
