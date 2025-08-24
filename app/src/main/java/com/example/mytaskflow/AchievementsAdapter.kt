package com.example.mytaskflow

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.*

class AchievementsAdapter(
    private val achievements: List<Achievement>,
    private val onAchievementClick: (Achievement) -> Unit
) : RecyclerView.Adapter<AchievementsAdapter.AchievementViewHolder>() {

    class AchievementViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val achievementCard: CardView = itemView.findViewById(R.id.achievementCard)
        val achievementIcon: ImageView = itemView.findViewById(R.id.achievementIcon)
        val achievementTitle: TextView = itemView.findViewById(R.id.achievementTitle)
        val achievementDescription: TextView = itemView.findViewById(R.id.achievementDescription)
        val achievementDate: TextView = itemView.findViewById(R.id.achievementDate)
        val achievementProgress: ProgressBar = itemView.findViewById(R.id.achievementProgress)
        val progressText: TextView = itemView.findViewById(R.id.progressText)
        val categoryBadge: TextView = itemView.findViewById(R.id.categoryBadge)
        val statusBadge: TextView = itemView.findViewById(R.id.statusBadge)
        val lockIcon: ImageView = itemView.findViewById(R.id.lockIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AchievementViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_achievement, parent, false)
        return AchievementViewHolder(view)
    }

    override fun onBindViewHolder(holder: AchievementViewHolder, position: Int) {
        val achievement = achievements[position]
        val context = holder.itemView.context
        
        // Basic info
        holder.achievementTitle.text = achievement.title
        holder.achievementDescription.text = achievement.description
        holder.achievementIcon.setImageResource(achievement.iconResId)
        
        // Category badge
        holder.categoryBadge.text = achievement.category.name.lowercase()
            .replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.ROOT) else it.toString() }
        
        // Handle unlocked vs locked achievements
        if (achievement.isUnlocked) {
            holder.achievementCard.alpha = 1.0f
            holder.lockIcon.visibility = View.GONE
            holder.statusBadge.visibility = View.VISIBLE
            holder.statusBadge.text = "Unlocked"
            holder.statusBadge.setBackgroundResource(R.drawable.achievement_status_bg)
            
            // Show date earned
            achievement.dateEarned?.let { date ->
                val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                holder.achievementDate.text = "Earned: ${dateFormat.format(date)}"
                holder.achievementDate.visibility = View.VISIBLE
            } ?: run {
                holder.achievementDate.visibility = View.GONE
            }
            
            // Hide progress for unlocked achievements
            holder.achievementProgress.visibility = View.GONE
            holder.progressText.visibility = View.GONE
            
        } else {
            // Locked achievement
            holder.achievementCard.alpha = 0.7f
            holder.lockIcon.visibility = View.VISIBLE
            holder.statusBadge.visibility = View.VISIBLE
            holder.statusBadge.text = "Locked"
            holder.statusBadge.setBackgroundResource(R.drawable.lock_icon_bg)
            holder.achievementDate.visibility = View.GONE
            
            // Show progress if available
            if (achievement.maxProgress > 0) {
                holder.achievementProgress.visibility = View.VISIBLE
                holder.progressText.visibility = View.VISIBLE
                
                holder.achievementProgress.max = achievement.maxProgress
                holder.achievementProgress.progress = achievement.progress
                holder.progressText.text = "${achievement.progress}/${achievement.maxProgress}"
            } else {
                holder.achievementProgress.visibility = View.GONE
                holder.progressText.visibility = View.GONE
            }
        }
        
        // Set category-specific colors
        when (achievement.category) {
            AchievementCategory.PROJECTS -> {
                holder.categoryBadge.setBackgroundResource(R.drawable.primary_button_bg)
            }
            AchievementCategory.TASKS -> {
                holder.categoryBadge.setBackgroundResource(R.drawable.secondary_button_bg)
            }
            AchievementCategory.LEADERSHIP -> {
                holder.categoryBadge.setBackgroundResource(R.drawable.accent_gradient_bg)
            }
            AchievementCategory.SKILLS -> {
                holder.categoryBadge.setBackgroundResource(R.drawable.tag_background)
            }
            else -> {
                holder.categoryBadge.setBackgroundResource(R.drawable.category_badge_bg)
            }
        }
        
        // Click listener
        holder.achievementCard.setOnClickListener {
            onAchievementClick(achievement)
        }
    }

    override fun getItemCount(): Int = achievements.size
}
