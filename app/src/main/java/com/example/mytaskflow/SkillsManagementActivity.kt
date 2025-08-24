package com.example.mytaskflow

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class SkillsManagementActivity : AppCompatActivity() {
    
    private lateinit var backButton: ImageView
    private lateinit var headerTitle: TextView
    private lateinit var skillsRecyclerView: RecyclerView
    private lateinit var addSkillFab: FloatingActionButton
    
    private lateinit var skillsAdapter: SkillsAdapter
    private val skillsList = mutableListOf<String>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_skills_management)
        
        initializeViews()
        setupRecyclerView()
        setupClickListeners()
        loadSkills()
    }
    
    private fun initializeViews() {
        backButton = findViewById(R.id.backButton)
        headerTitle = findViewById(R.id.headerTitle)
        skillsRecyclerView = findViewById(R.id.skillsRecyclerView)
        addSkillFab = findViewById(R.id.addSkillFab)
    }
    
    private fun setupRecyclerView() {
        skillsAdapter = SkillsAdapter(skillsList) { skill ->
            onSkillClick(skill)
        }
        
        skillsRecyclerView.apply {
            layoutManager = GridLayoutManager(this@SkillsManagementActivity, 2)
            adapter = skillsAdapter
        }
    }
    
    private fun setupClickListeners() {
        backButton.setOnClickListener {
            finish()
        }
        
        addSkillFab.setOnClickListener {
            showAddSkillDialog()
        }
    }
    
    private fun loadSkills() {
        headerTitle.text = "Skills & Expertise"
        
        // Load sample skills
        skillsList.clear()
        skillsList.addAll(
            listOf(
                "Project Management",
                "Agile",
                "Scrum",
                "Team Leadership",
                "Risk Management",
                "Stakeholder Communication",
                "JIRA",
                "Confluence",
                "Microsoft Project",
                "Budget Management",
                "Quality Assurance",
                "Strategic Planning"
            )
        )
        skillsAdapter.notifyDataSetChanged()
    }
    
    private fun onSkillClick(skill: String) {
        Toast.makeText(this, "Clicked: $skill", Toast.LENGTH_SHORT).show()
        // Handle skill click (e.g., edit or remove)
    }
    
    private fun showAddSkillDialog() {
        Toast.makeText(this, "Add new skill dialog would open here", Toast.LENGTH_SHORT).show()
        // Implementation for adding new skills would go here
    }
}
