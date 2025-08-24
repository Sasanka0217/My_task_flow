package com.example.mytaskflow

import java.util.Date

data class Notification(
    val id: String,
    val type: NotificationType,
    val title: String,
    val message: String,
    val timestamp: Date,
    val isRead: Boolean = false,
    val isImportant: Boolean = false,
    val actionType: NotificationActionType? = null,
    val actionData: String? = null,
    val projectId: String? = null,
    val projectName: String? = null,
    val userId: String? = null,
    val userName: String? = null,
    val iconResId: Int
)

enum class NotificationType {
    TASK_ASSIGNED,
    TASK_COMPLETED,
    TASK_OVERDUE,
    PROJECT_UPDATE,
    TEAM_INVITATION,
    DEADLINE_REMINDER,
    MEETING_REMINDER,
    COMMENT_MENTION,
    FILE_SHARED,
    MILESTONE_ACHIEVED,
    SYSTEM_UPDATE,
    SECURITY_ALERT
}

enum class NotificationActionType {
    VIEW_TASK,
    VIEW_PROJECT,
    JOIN_MEETING,
    ACCEPT_INVITATION,
    VIEW_FILE,
    DISMISS,
    MARK_COMPLETE,
    RESCHEDULE
}

// Extension function to get the relative time string
fun Date.getRelativeTimeString(): String {
    val now = Date()
    val diff = now.time - this.time
    
    return when {
        diff < 60 * 1000 -> "Just now"
        diff < 60 * 60 * 1000 -> "${diff / (60 * 1000)} min ago"
        diff < 24 * 60 * 60 * 1000 -> "${diff / (60 * 60 * 1000)} hours ago"
        diff < 7 * 24 * 60 * 60 * 1000 -> "${diff / (24 * 60 * 60 * 1000)} days ago"
        else -> "${diff / (7 * 24 * 60 * 60 * 1000)} weeks ago"
    }
}
