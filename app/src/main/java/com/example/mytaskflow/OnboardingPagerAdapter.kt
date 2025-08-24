package com.example.mytaskflow

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OnboardingPagerAdapter : RecyclerView.Adapter<OnboardingPagerAdapter.OnboardingViewHolder>() {
    
    private val onboardingData = listOf(
        OnboardingItem(
            R.drawable.project1,
            "Welcome to TaskFlow",
            "Streamline your project management with our intuitive tools and powerful features"
        ),
        OnboardingItem(
            R.drawable.project2,
            "Manage Your Projects",
            "Track progress, assign tasks, and collaborate seamlessly with your team members"
        ),
        OnboardingItem(
            R.drawable.project3,
            "Stay Organized",
            "Get started and transform how you manage projects with TaskFlow's modern interface"
        )
    )
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.fragment_onboarding_item, parent, false)
        return OnboardingViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        holder.bind(onboardingData[position])
    }
    
    override fun getItemCount(): Int = onboardingData.size
    
    class OnboardingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.onboardingImage)
        private val titleText: TextView = itemView.findViewById(R.id.onboardingTitle)
        private val descriptionText: TextView = itemView.findViewById(R.id.onboardingDescription)
        
        fun bind(item: OnboardingItem) {
            imageView.setImageResource(item.imageResId)
            titleText.text = item.title
            descriptionText.text = item.description
        }
    }
    
    data class OnboardingItem(
        val imageResId: Int,
        val title: String,
        val description: String
    )
}
