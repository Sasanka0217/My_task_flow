package com.example.mytaskflow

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
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.util.*

class NotificationsFragment : Fragment() {
    
    private lateinit var notificationsRecyclerView: RecyclerView
    private lateinit var filterChipGroup: ChipGroup
    private lateinit var allNotificationsChip: Chip
    private lateinit var unreadChip: Chip
    private lateinit var importantChip: Chip
    private lateinit var tasksChip: Chip
    private lateinit var projectsChip: Chip
    private lateinit var remindersChip: Chip
    private lateinit var markAllReadButton: ImageView
    private lateinit var settingsButton: ImageView
    private lateinit var emptyStateContainer: View
    private lateinit var emptyStateText: TextView
    private lateinit var refreshFab: FloatingActionButton
    
    private lateinit var notificationAdapter: NotificationAdapter
    private val notificationsList = mutableListOf<Notification>()
    private val allNotifications = mutableListOf<Notification>()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_notifications, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        setupRecyclerView()
        setupFilterChips()
        setupClickListeners()
        loadSampleNotifications()
        updateEmptyState()
    }
    
    private fun initializeViews(view: View) {
        notificationsRecyclerView = view.findViewById(R.id.notificationsRecyclerView)
        filterChipGroup = view.findViewById(R.id.filterChipGroup)
        allNotificationsChip = view.findViewById(R.id.allNotificationsChip)
        unreadChip = view.findViewById(R.id.unreadChip)
        importantChip = view.findViewById(R.id.importantChip)
        tasksChip = view.findViewById(R.id.tasksChip)
        projectsChip = view.findViewById(R.id.projectsChip)
        remindersChip = view.findViewById(R.id.remindersChip)
        markAllReadButton = view.findViewById(R.id.markAllReadButton)
        settingsButton = view.findViewById(R.id.settingsButton)
        emptyStateContainer = view.findViewById(R.id.emptyStateContainer)
        emptyStateText = view.findViewById(R.id.emptyStateText)
        refreshFab = view.findViewById(R.id.refreshFab)
    }
    
    private fun setupRecyclerView() {
        notificationAdapter = NotificationAdapter(
            notificationsList,
            onNotificationClick = { notification -> onNotificationClick(notification) },
            onActionClick = { notification, actionType -> onActionClick(notification, actionType) },
            onMarkAsRead = { notification -> markNotificationAsRead(notification) }
        )
        
        notificationsRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = notificationAdapter
        }
    }
    
    private fun setupFilterChips() {
        allNotificationsChip.isChecked = true
        
        val chips = listOf(allNotificationsChip, unreadChip, importantChip, tasksChip, projectsChip, remindersChip)
        
        chips.forEach { chip ->
            chip.setOnClickListener {
                chips.forEach { it.isChecked = false }
                chip.isChecked = true
                applyFilter(chip.text.toString())
            }
        }
    }
    
    private fun setupClickListeners() {
        markAllReadButton.setOnClickListener {
            markAllNotificationsAsRead()
        }
        
        settingsButton.setOnClickListener {
            Toast.makeText(context, "Notification settings coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        refreshFab.setOnClickListener {
            refreshNotifications()
        }
    }
    
    private fun loadSampleNotifications() {
        allNotifications.clear()
        allNotifications.addAll(getSampleNotifications())
        applyFilter("All")
    }
    
    private fun getSampleNotifications(): List<Notification> {
        val now = Date()
        val calendar = Calendar.getInstance()
        
        return listOf(
            Notification(
                id = "1",
                type = NotificationType.TASK_ASSIGNED,
                title = "New Task Assigned",
                message = "You have been assigned to work on 'API Integration' task",
                timestamp = Date(now.time - 5 * 60 * 1000), // 5 minutes ago
                isRead = false,
                isImportant = true,
                actionType = NotificationActionType.VIEW_TASK,
                projectId = "4",
                projectName = "API Integration",
                userId = "user2",
                userName = "Sarah Johnson",
                iconResId = R.drawable.ic_task
            ),
            Notification(
                id = "2",
                type = NotificationType.DEADLINE_REMINDER,
                title = "Deadline Approaching",
                message = "Mobile App Development project deadline is in 2 days",
                timestamp = Date(now.time - 30 * 60 * 1000), // 30 minutes ago
                isRead = false,
                isImportant = true,
                actionType = NotificationActionType.VIEW_PROJECT,
                projectId = "1",
                projectName = "Mobile App Development",
                iconResId = R.drawable.ic_calendar
            ),
            Notification(
                id = "3",
                type = NotificationType.TASK_COMPLETED,
                title = "Task Completed",
                message = "John Smith completed 'UI Design Review' task",
                timestamp = Date(now.time - 2 * 60 * 60 * 1000), // 2 hours ago
                isRead = true,
                isImportant = false,
                projectId = "2",
                projectName = "Website Redesign",
                userId = "user3",
                userName = "John Smith",
                iconResId = R.drawable.ic_check
            ),
            Notification(
                id = "4",
                type = NotificationType.TEAM_INVITATION,
                title = "Team Invitation",
                message = "You have been invited to join 'Product Launch' team",
                timestamp = Date(now.time - 4 * 60 * 60 * 1000), // 4 hours ago
                isRead = false,
                isImportant = false,
                actionType = NotificationActionType.ACCEPT_INVITATION,
                projectId = "6",
                projectName = "Product Launch",
                userId = "user4",
                userName = "Mike Wilson",
                iconResId = R.drawable.ic_people
            ),
            Notification(
                id = "5",
                type = NotificationType.MEETING_REMINDER,
                title = "Meeting Reminder",
                message = "Team standup meeting starts in 15 minutes",
                timestamp = Date(now.time - 6 * 60 * 60 * 1000), // 6 hours ago
                isRead = true,
                isImportant = true,
                actionType = NotificationActionType.JOIN_MEETING,
                projectId = "1",
                projectName = "Mobile App Development",
                iconResId = R.drawable.ic_meeting
            ),
            Notification(
                id = "6",
                type = NotificationType.COMMENT_MENTION,
                title = "Mentioned in Comment",
                message = "Emily mentioned you in a comment on Marketing Campaign",
                timestamp = Date(now.time - 8 * 60 * 60 * 1000), // 8 hours ago
                isRead = false,
                isImportant = false,
                projectId = "3",
                projectName = "Marketing Campaign",
                userId = "user5",
                userName = "Emily Davis",
                iconResId = R.drawable.ic_comment
            ),
            Notification(
                id = "7",
                type = NotificationType.FILE_SHARED,
                title = "File Shared",
                message = "New design mockups have been shared with you",
                timestamp = Date(now.time - 12 * 60 * 60 * 1000), // 12 hours ago
                isRead = true,
                isImportant = false,
                actionType = NotificationActionType.VIEW_FILE,
                projectId = "2",
                projectName = "Website Redesign",
                userId = "user6",
                userName = "Alex Chen",
                iconResId = R.drawable.ic_file
            ),
            Notification(
                id = "8",
                type = NotificationType.MILESTONE_ACHIEVED,
                title = "Milestone Achieved",
                message = "Marketing Campaign reached 50% completion milestone",
                timestamp = Date(now.time - 24 * 60 * 60 * 1000), // 1 day ago
                isRead = true,
                isImportant = false,
                projectId = "3",
                projectName = "Marketing Campaign",
                iconResId = R.drawable.ic_milestone
            ),
            Notification(
                id = "9",
                type = NotificationType.TASK_OVERDUE,
                title = "Task Overdue",
                message = "Database optimization task is overdue by 2 days",
                timestamp = Date(now.time - 2 * 24 * 60 * 60 * 1000), // 2 days ago
                isRead = false,
                isImportant = true,
                actionType = NotificationActionType.MARK_COMPLETE,
                projectId = "4",
                projectName = "API Integration",
                iconResId = R.drawable.ic_warning
            ),
            Notification(
                id = "10",
                type = NotificationType.SYSTEM_UPDATE,
                title = "System Update",
                message = "TaskFlow has been updated with new features and improvements",
                timestamp = Date(now.time - 3 * 24 * 60 * 60 * 1000), // 3 days ago
                isRead = true,
                isImportant = false,
                iconResId = R.drawable.ic_system
            )
        )
    }
    
    private fun applyFilter(filterType: String) {
        notificationsList.clear()
        
        val filteredNotifications = when (filterType) {
            "Unread" -> allNotifications.filter { !it.isRead }
            "Important" -> allNotifications.filter { it.isImportant }
            "Tasks" -> allNotifications.filter { 
                it.type in listOf(NotificationType.TASK_ASSIGNED, NotificationType.TASK_COMPLETED, NotificationType.TASK_OVERDUE) 
            }
            "Projects" -> allNotifications.filter { 
                it.type in listOf(NotificationType.PROJECT_UPDATE, NotificationType.MILESTONE_ACHIEVED) 
            }
            "Reminders" -> allNotifications.filter { 
                it.type in listOf(NotificationType.DEADLINE_REMINDER, NotificationType.MEETING_REMINDER) 
            }
            else -> allNotifications
        }
        
        notificationsList.addAll(filteredNotifications)
        notificationAdapter.notifyDataSetChanged()
        updateEmptyState()
    }
    
    private fun onNotificationClick(notification: Notification) {
        Toast.makeText(context, "Clicked: ${notification.title}", Toast.LENGTH_SHORT).show()
        // Navigate to relevant screen based on notification type
    }
    
    private fun onActionClick(notification: Notification, actionType: NotificationActionType) {
        when (actionType) {
            NotificationActionType.DISMISS -> {
                notificationAdapter.removeNotification(notification)
                allNotifications.removeAll { it.id == notification.id }
                Toast.makeText(context, "Notification dismissed", Toast.LENGTH_SHORT).show()
            }
            NotificationActionType.VIEW_TASK -> {
                Toast.makeText(context, "Opening task...", Toast.LENGTH_SHORT).show()
            }
            NotificationActionType.VIEW_PROJECT -> {
                Toast.makeText(context, "Opening project...", Toast.LENGTH_SHORT).show()
            }
            NotificationActionType.JOIN_MEETING -> {
                Toast.makeText(context, "Joining meeting...", Toast.LENGTH_SHORT).show()
            }
            NotificationActionType.ACCEPT_INVITATION -> {
                Toast.makeText(context, "Invitation accepted!", Toast.LENGTH_SHORT).show()
                notificationAdapter.removeNotification(notification)
                allNotifications.removeAll { it.id == notification.id }
            }
            NotificationActionType.MARK_COMPLETE -> {
                Toast.makeText(context, "Task marked as complete", Toast.LENGTH_SHORT).show()
                notificationAdapter.removeNotification(notification)
                allNotifications.removeAll { it.id == notification.id }
            }
            else -> {
                Toast.makeText(context, "Action: ${actionType.name}", Toast.LENGTH_SHORT).show()
            }
        }
        updateEmptyState()
    }
    
    private fun markNotificationAsRead(notification: Notification) {
        val index = allNotifications.indexOfFirst { it.id == notification.id }
        if (index != -1) {
            allNotifications[index] = notification.copy(isRead = true)
            notificationAdapter.markAsRead(notification)
        }
    }
    
    private fun markAllNotificationsAsRead() {
        allNotifications.forEachIndexed { index, notification ->
            if (!notification.isRead) {
                allNotifications[index] = notification.copy(isRead = true)
            }
        }
        
        notificationsList.forEachIndexed { index, notification ->
            if (!notification.isRead) {
                notificationsList[index] = notification.copy(isRead = true)
            }
        }
        
        notificationAdapter.notifyDataSetChanged()
        Toast.makeText(context, "All notifications marked as read", Toast.LENGTH_SHORT).show()
    }
    
    private fun refreshNotifications() {
        // Simulate adding a new notification
        val newNotification = Notification(
            id = "new_${System.currentTimeMillis()}",
            type = NotificationType.TASK_ASSIGNED,
            title = "New Task Assignment",
            message = "You have been assigned to a new task in Mobile App Development",
            timestamp = Date(),
            isRead = false,
            isImportant = false,
            projectId = "1",
            projectName = "Mobile App Development",
            iconResId = R.drawable.ic_task
        )
        
        allNotifications.add(0, newNotification)
        
        // Reapply current filter
        val selectedChip = filterChipGroup.findViewById<Chip>(filterChipGroup.checkedChipId)
        val filterType = selectedChip?.text?.toString() ?: "All"
        applyFilter(filterType)
        
        Toast.makeText(context, "Notifications refreshed", Toast.LENGTH_SHORT).show()
    }
    
    private fun updateEmptyState() {
        if (notificationsList.isEmpty()) {
            emptyStateContainer.visibility = View.VISIBLE
            notificationsRecyclerView.visibility = View.GONE
            
            val selectedChip = filterChipGroup.findViewById<Chip>(filterChipGroup.checkedChipId)
            val filterType = selectedChip?.text?.toString() ?: "All"
            
            emptyStateText.text = when (filterType) {
                "Unread" -> "No unread notifications"
                "Important" -> "No important notifications"
                "Tasks" -> "No task notifications"
                "Projects" -> "No project notifications"
                "Reminders" -> "No reminder notifications"
                else -> "No notifications yet"
            }
        } else {
            emptyStateContainer.visibility = View.GONE
            notificationsRecyclerView.visibility = View.VISIBLE
        }
    }
}
