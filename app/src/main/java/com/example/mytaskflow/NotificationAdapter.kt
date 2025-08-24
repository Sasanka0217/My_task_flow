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

class NotificationAdapter(
    private val notifications: MutableList<Notification>,
    private val onNotificationClick: (Notification) -> Unit,
    private val onActionClick: (Notification, NotificationActionType) -> Unit,
    private val onMarkAsRead: (Notification) -> Unit
) : RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder>() {

    class NotificationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val notificationCard: CardView = itemView.findViewById(R.id.notificationCard)
        val notificationIcon: ImageView = itemView.findViewById(R.id.notificationIcon)
        val importantBadge: ImageView = itemView.findViewById(R.id.importantBadge)
        val notificationTitle: TextView = itemView.findViewById(R.id.notificationTitle)
        val notificationTime: TextView = itemView.findViewById(R.id.notificationTime)
        val notificationMessage: TextView = itemView.findViewById(R.id.notificationMessage)
        val projectTagContainer: LinearLayout = itemView.findViewById(R.id.projectTagContainer)
        val projectName: TextView = itemView.findViewById(R.id.projectName)
        val unreadIndicator: View = itemView.findViewById(R.id.unreadIndicator)
        val actionButtonsContainer: LinearLayout = itemView.findViewById(R.id.actionButtonsContainer)
        val primaryActionButton: Button = itemView.findViewById(R.id.primaryActionButton)
        val secondaryActionButton: Button = itemView.findViewById(R.id.secondaryActionButton)
        val expandableDetails: LinearLayout = itemView.findViewById(R.id.expandableDetails)
        val notificationDetails: TextView = itemView.findViewById(R.id.notificationDetails)
        val userInfoContainer: LinearLayout = itemView.findViewById(R.id.userInfoContainer)
        val userName: TextView = itemView.findViewById(R.id.userName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notification, parent, false)
        return NotificationViewHolder(view)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        val notification = notifications[position]
        
        // Set basic notification info
        holder.notificationTitle.text = notification.title
        holder.notificationMessage.text = notification.message
        holder.notificationTime.text = notification.timestamp.getRelativeTimeString()
        holder.notificationIcon.setImageResource(notification.iconResId)
        
        // Set notification type specific icon background
        holder.notificationIcon.setBackgroundResource(
            when (notification.type) {
                NotificationType.TASK_ASSIGNED, NotificationType.TASK_COMPLETED -> R.drawable.task_notification_bg
                NotificationType.PROJECT_UPDATE, NotificationType.MILESTONE_ACHIEVED -> R.drawable.project_notification_bg
                NotificationType.TEAM_INVITATION -> R.drawable.team_notification_bg
                NotificationType.DEADLINE_REMINDER, NotificationType.MEETING_REMINDER -> R.drawable.reminder_notification_bg
                NotificationType.COMMENT_MENTION -> R.drawable.comment_notification_bg
                NotificationType.FILE_SHARED -> R.drawable.file_notification_bg
                NotificationType.SYSTEM_UPDATE -> R.drawable.system_notification_bg
                NotificationType.SECURITY_ALERT -> R.drawable.security_notification_bg
                NotificationType.TASK_OVERDUE -> R.drawable.urgent_notification_bg
                else -> R.drawable.notification_icon_bg
            }
        )
        
        // Show/hide important badge
        holder.importantBadge.visibility = if (notification.isImportant) View.VISIBLE else View.GONE
        
        // Show/hide unread indicator
        holder.unreadIndicator.visibility = if (!notification.isRead) View.VISIBLE else View.GONE
        
        // Set card background based on read status
        holder.notificationCard.setBackgroundResource(
            if (notification.isRead) R.drawable.notification_read_bg else R.drawable.notification_unread_bg
        )
        
        // Show project tag if available
        if (notification.projectName != null) {
            holder.projectTagContainer.visibility = View.VISIBLE
            holder.projectName.text = notification.projectName
        } else {
            holder.projectTagContainer.visibility = View.GONE
        }
        
        // Show user info if available
        if (notification.userName != null) {
            holder.userInfoContainer.visibility = View.VISIBLE
            holder.userName.text = notification.userName
        } else {
            holder.userInfoContainer.visibility = View.GONE
        }
        
        // Setup action buttons
        setupActionButtons(holder, notification)
        
        // Setup expandable details
        setupExpandableDetails(holder, notification)
        
        // Click listeners
        holder.notificationCard.setOnClickListener {
            if (!notification.isRead) {
                onMarkAsRead(notification)
            }
            toggleExpandableDetails(holder)
            onNotificationClick(notification)
        }
    }
    
    private fun setupActionButtons(holder: NotificationViewHolder, notification: Notification) {
        when (notification.type) {
            NotificationType.TASK_ASSIGNED -> {
                holder.actionButtonsContainer.visibility = View.VISIBLE
                holder.primaryActionButton.text = "View Task"
                holder.secondaryActionButton.text = "Dismiss"
                
                holder.primaryActionButton.setOnClickListener {
                    onActionClick(notification, NotificationActionType.VIEW_TASK)
                }
            }
            
            NotificationType.TEAM_INVITATION -> {
                holder.actionButtonsContainer.visibility = View.VISIBLE
                holder.primaryActionButton.text = "Accept"
                holder.secondaryActionButton.text = "Decline"
                
                holder.primaryActionButton.setOnClickListener {
                    onActionClick(notification, NotificationActionType.ACCEPT_INVITATION)
                }
            }
            
            NotificationType.MEETING_REMINDER -> {
                holder.actionButtonsContainer.visibility = View.VISIBLE
                holder.primaryActionButton.text = "Join Meeting"
                holder.secondaryActionButton.text = "Reschedule"
                
                holder.primaryActionButton.setOnClickListener {
                    onActionClick(notification, NotificationActionType.JOIN_MEETING)
                }
                holder.secondaryActionButton.setOnClickListener {
                    onActionClick(notification, NotificationActionType.RESCHEDULE)
                }
            }
            
            NotificationType.FILE_SHARED -> {
                holder.actionButtonsContainer.visibility = View.VISIBLE
                holder.primaryActionButton.text = "View File"
                holder.secondaryActionButton.text = "Download"
                
                holder.primaryActionButton.setOnClickListener {
                    onActionClick(notification, NotificationActionType.VIEW_FILE)
                }
            }
            
            NotificationType.TASK_OVERDUE -> {
                holder.actionButtonsContainer.visibility = View.VISIBLE
                holder.primaryActionButton.text = "Mark Complete"
                holder.secondaryActionButton.text = "Extend Deadline"
                
                holder.primaryActionButton.setOnClickListener {
                    onActionClick(notification, NotificationActionType.MARK_COMPLETE)
                }
            }
            
            else -> {
                holder.actionButtonsContainer.visibility = View.GONE
            }
        }
        
        // Always setup dismiss action for secondary button if no specific action
        if (holder.secondaryActionButton.text == "Dismiss") {
            holder.secondaryActionButton.setOnClickListener {
                onActionClick(notification, NotificationActionType.DISMISS)
            }
        }
    }
    
    private fun setupExpandableDetails(holder: NotificationViewHolder, notification: Notification) {
        val details = when (notification.type) {
            NotificationType.TASK_ASSIGNED -> 
                "Task details: You have been assigned to work on this task. Please review the requirements and update your progress regularly."
            
            NotificationType.PROJECT_UPDATE -> 
                "Project progress has been updated. Check the latest milestones and deliverables to stay aligned with the team."
            
            NotificationType.DEADLINE_REMINDER -> 
                "Important deadline approaching. Please ensure all tasks are completed on time to avoid project delays."
            
            NotificationType.TEAM_INVITATION -> 
                "You have been invited to join a project team. Accept the invitation to access project resources and collaborate with team members."
            
            NotificationType.MEETING_REMINDER -> 
                "Upcoming meeting reminder. Please prepare your updates and review the agenda before joining."
            
            NotificationType.FILE_SHARED -> 
                "A new file has been shared with you. Review the document and provide feedback if required."
            
            else -> notification.message
        }
        
        holder.notificationDetails.text = details
    }
    
    private fun toggleExpandableDetails(holder: NotificationViewHolder) {
        val isExpanded = holder.expandableDetails.visibility == View.VISIBLE
        holder.expandableDetails.visibility = if (isExpanded) View.GONE else View.VISIBLE
    }
    
    fun markAsRead(notification: Notification) {
        val index = notifications.indexOfFirst { it.id == notification.id }
        if (index != -1) {
            notifications[index] = notification.copy(isRead = true)
            notifyItemChanged(index)
        }
    }
    
    fun removeNotification(notification: Notification) {
        val index = notifications.indexOfFirst { it.id == notification.id }
        if (index != -1) {
            notifications.removeAt(index)
            notifyItemRemoved(index)
        }
    }
    
    fun addNotification(notification: Notification) {
        notifications.add(0, notification)
        notifyItemInserted(0)
    }

    override fun getItemCount(): Int = notifications.size
}
