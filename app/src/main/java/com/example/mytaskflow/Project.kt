package com.example.mytaskflow

data class Project(
    val id: String,
    val name: String,
    val description: String,
    val category: String,
    val priority: String,
    val status: String,
    val progress: Int,
    val teamSize: Int,
    val budget: String,
    val deadline: String,
    val startDate: String,
    val tags: List<String>,
    val iconResId: Int,
    val completedTasks: Int,
    val totalTasks: Int,
    val daysRemaining: Int
)
