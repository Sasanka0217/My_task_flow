package com.example.mytaskflow

import java.util.Date

data class UserProfile(
    val id: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String?,
    val role: String,
    val department: String,
    val bio: String?,
    val profilePictureUrl: String?,
    val coverPhotoUrl: String?,
    val dateOfBirth: Date?,
    val hireDate: Date,
    val location: String?,
    val timezone: String,
    val skills: List<String>,
    val languages: List<String>,
    val socialLinks: Map<String, String>,
    val preferences: UserPreferences,
    val statistics: UserStatistics,
    val achievements: List<Achievement>,
    val isOnline: Boolean = false,
    val lastSeen: Date = Date()
)

data class UserPreferences(
    val theme: String = "light",
    val language: String = "en",
    val notifications: NotificationPreferences,
    val privacy: PrivacySettings,
    val accessibility: AccessibilitySettings
)

data class NotificationPreferences(
    val emailNotifications: Boolean = true,
    val pushNotifications: Boolean = true,
    val smsNotifications: Boolean = false,
    val taskReminders: Boolean = true,
    val meetingReminders: Boolean = true,
    val projectUpdates: Boolean = true,
    val teamMessages: Boolean = true,
    val weeklyReports: Boolean = false
)

data class PrivacySettings(
    val profileVisibility: String = "public", // public, team, private
    val showOnlineStatus: Boolean = true,
    val showLastSeen: Boolean = true,
    val allowDirectMessages: Boolean = true,
    val showEmail: Boolean = false,
    val showPhone: Boolean = false
)

data class AccessibilitySettings(
    val fontSize: String = "medium", // small, medium, large
    val highContrast: Boolean = false,
    val screenReader: Boolean = false,
    val reduceMotion: Boolean = false
)

data class UserStatistics(
    val totalProjects: Int = 0,
    val completedProjects: Int = 0,
    val totalTasks: Int = 0,
    val completedTasks: Int = 0,
    val totalHours: Int = 0,
    val averageRating: Float = 0.0f,
    val totalReviews: Int = 0,
    val streakDays: Int = 0,
    val rank: String = "Beginner"
)

data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val iconResId: Int,
    val category: AchievementCategory,
    val dateEarned: Date,
    val isUnlocked: Boolean = true,
    val progress: Int = 100,
    val maxProgress: Int = 100
)

enum class AchievementCategory {
    PROJECTS,
    TASKS,
    COLLABORATION,
    SKILLS,
    TIME_MANAGEMENT,
    LEADERSHIP,
    INNOVATION,
    MENTORSHIP
}

// Extension functions for user profile
fun UserProfile.getFullName(): String = "$firstName $lastName"

fun UserProfile.getInitials(): String = "${firstName.first()}${lastName.first()}"

fun UserProfile.getCompletionRate(): Float {
    return if (statistics.totalProjects > 0) {
        (statistics.completedProjects.toFloat() / statistics.totalProjects) * 100
    } else 0f
}

fun UserProfile.getTaskCompletionRate(): Float {
    return if (statistics.totalTasks > 0) {
        (statistics.completedTasks.toFloat() / statistics.totalTasks) * 100
    } else 0f
}

fun UserProfile.getExperienceYears(): Int {
    val currentDate = Date()
    val diffInMillies = currentDate.time - hireDate.time
    return (diffInMillies / (1000L * 60 * 60 * 24 * 365)).toInt()
}

fun UserProfile.getRankColor(): Int {
    return when (statistics.rank.lowercase()) {
        "beginner" -> R.color.success
        "intermediate" -> R.color.warning
        "advanced" -> R.color.primary
        "expert" -> R.color.accent
        "master" -> R.color.error
        else -> R.color.success
    }
}
