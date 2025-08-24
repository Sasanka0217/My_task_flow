package com.example.mytaskflow

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip

class ProjectAdapter(
    private val projects: List<Project>,
    private val onProjectClick: (Project) -> Unit,
    private val onEditClick: (Project) -> Unit,
    private val onMoreClick: (Project) -> Unit
) : RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder>() {

    class ProjectViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val projectCard: CardView = itemView.findViewById(R.id.projectCard)
        val projectIcon: ImageView = itemView.findViewById(R.id.projectIcon)
        val projectName: TextView = itemView.findViewById(R.id.projectName)
        val projectDescription: TextView = itemView.findViewById(R.id.projectDescription)
        val projectPriority: TextView = itemView.findViewById(R.id.projectPriority)
        val projectStatus: TextView = itemView.findViewById(R.id.projectStatus)
        val progressBar: ProgressBar = itemView.findViewById(R.id.progressBar)
        val progressPercentage: TextView = itemView.findViewById(R.id.progressPercentage)
        val teamSize: TextView = itemView.findViewById(R.id.teamSize)
        val projectBudget: TextView = itemView.findViewById(R.id.projectBudget)
        val deadline: TextView = itemView.findViewById(R.id.deadline)
        val viewProjectButton: Button = itemView.findViewById(R.id.viewProjectButton)
        val editProjectButton: Button = itemView.findViewById(R.id.editProjectButton)
        val moreOptionsButton: Button = itemView.findViewById(R.id.moreOptionsButton)
        val tagsContainer: ViewGroup = itemView.findViewById(R.id.tagsContainer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProjectViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_project, parent, false)
        return ProjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        val project = projects[position]
        
        // Set project icon
        holder.projectIcon.setImageResource(project.iconResId)
        
        // Set project details
        holder.projectName.text = project.name
        holder.projectDescription.text = project.description
        
        // Set priority and status
        holder.projectPriority.text = project.priority
        holder.projectPriority.setBackgroundResource(
            when (project.priority.lowercase()) {
                "high" -> R.drawable.priority_high_bg
                "medium" -> R.drawable.priority_medium_bg
                "low" -> R.drawable.priority_low_bg
                else -> R.drawable.priority_medium_bg
            }
        )
        
        holder.projectStatus.text = project.status
        holder.projectStatus.setBackgroundResource(
            when (project.status.lowercase()) {
                "in progress" -> R.drawable.status_in_progress_bg
                "completed" -> R.drawable.status_completed_bg
                "on hold" -> R.drawable.status_on_hold_bg
                "planning" -> R.drawable.status_planning_bg
                else -> R.drawable.status_in_progress_bg
            }
        )
        
        // Set progress
        holder.progressBar.progress = project.progress
        holder.progressPercentage.text = "${project.progress}%"
        
        // Set metrics
        holder.teamSize.text = project.teamSize.toString()
        holder.projectBudget.text = project.budget
        holder.deadline.text = project.deadline
        
        // Set tags
        holder.tagsContainer.removeAllViews()
        project.tags.take(3).forEach { tag ->
            val chip = Chip(holder.itemView.context)
            chip.text = tag
            chip.setChipBackgroundColorResource(R.color.light_gray)
            chip.setTextColor(holder.itemView.context.getColor(R.color.primary))
            chip.textSize = 10f
            holder.tagsContainer.addView(chip)
        }
        
        // Set click listeners
        holder.projectCard.setOnClickListener { onProjectClick(project) }
        holder.viewProjectButton.setOnClickListener { onProjectClick(project) }
        holder.editProjectButton.setOnClickListener { onEditClick(project) }
        holder.moreOptionsButton.setOnClickListener { onMoreClick(project) }
    }

    override fun getItemCount(): Int = projects.size
}
