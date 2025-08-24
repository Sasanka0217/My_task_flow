package com.example.mytaskflow

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class SkillsAdapter(
    private val skills: List<String>,
    private val onSkillClick: (String) -> Unit
) : RecyclerView.Adapter<SkillsAdapter.SkillViewHolder>() {

    class SkillViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val skillCard: CardView = itemView.findViewById(R.id.skillCard)
        val skillName: TextView = itemView.findViewById(R.id.skillName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SkillViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_skill, parent, false)
        return SkillViewHolder(view)
    }

    override fun onBindViewHolder(holder: SkillViewHolder, position: Int) {
        val skill = skills[position]
        
        holder.skillName.text = skill
        
        holder.skillCard.setOnClickListener {
            onSkillClick(skill)
        }
    }

    override fun getItemCount(): Int = skills.size
}
