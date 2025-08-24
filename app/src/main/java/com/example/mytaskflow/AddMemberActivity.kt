package com.example.mytaskflow

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class AddMemberActivity : AppCompatActivity() {
    
    private lateinit var memberNameEditText: TextInputEditText
    private lateinit var memberEmailEditText: TextInputEditText
    private lateinit var memberRoleDropdown: AutoCompleteTextView
    private lateinit var memberDepartmentDropdown: AutoCompleteTextView
    private lateinit var memberPhoneEditText: TextInputEditText
    private lateinit var memberSkillsEditText: TextInputEditText
    private lateinit var memberBioEditText: TextInputEditText
    private lateinit var addMemberButton: Button
    private lateinit var backButton: ImageView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_member)
        
        initializeViews()
        setupDropdowns()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        memberNameEditText = findViewById(R.id.memberNameEditText)
        memberEmailEditText = findViewById(R.id.memberEmailEditText)
        memberRoleDropdown = findViewById(R.id.memberRoleDropdown)
        memberDepartmentDropdown = findViewById(R.id.memberDepartmentDropdown)
        memberPhoneEditText = findViewById(R.id.memberPhoneEditText)
        memberSkillsEditText = findViewById(R.id.memberSkillsEditText)
        memberBioEditText = findViewById(R.id.memberBioEditText)
        addMemberButton = findViewById(R.id.addMemberButton)
        backButton = findViewById(R.id.backButton)
    }
    
    private fun setupDropdowns() {
        // Member Roles
        val roles = arrayOf("Developer", "Designer", "Project Manager", "Team Lead", "QA Engineer", "DevOps Engineer", "Product Manager", "Business Analyst")
        val roleAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, roles)
        memberRoleDropdown.setAdapter(roleAdapter)
        
        // Departments
        val departments = arrayOf("Engineering", "Design", "Product", "Marketing", "Sales", "HR", "Finance", "Operations")
        val departmentAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, departments)
        memberDepartmentDropdown.setAdapter(departmentAdapter)
    }
    
    private fun setupClickListeners() {
        backButton.setOnClickListener {
            finish()
        }
        
        addMemberButton.setOnClickListener {
            addMember()
        }
    }
    
    private fun addMember() {
        val memberName = memberNameEditText.text.toString().trim()
        val memberEmail = memberEmailEditText.text.toString().trim()
        val memberRole = memberRoleDropdown.text.toString().trim()
        val memberDepartment = memberDepartmentDropdown.text.toString().trim()
        val memberPhone = memberPhoneEditText.text.toString().trim()
        val memberSkills = memberSkillsEditText.text.toString().trim()
        val memberBio = memberBioEditText.text.toString().trim()
        
        // Validate inputs
        if (memberName.isEmpty()) {
            memberNameEditText.error = "Member name is required"
            return
        }
        
        if (memberEmail.isEmpty()) {
            memberEmailEditText.error = "Email is required"
            return
        }
        
        if (memberRole.isEmpty()) {
            memberRoleDropdown.error = "Please select a role"
            return
        }
        
        if (memberDepartment.isEmpty()) {
            memberDepartmentDropdown.error = "Please select a department"
            return
        }
        
        // Simulate member addition
        addMemberButton.isEnabled = false
        addMemberButton.text = "Adding Member..."
        
        // Simulate API call delay
        addMemberButton.postDelayed({
            Toast.makeText(this, "Member '$memberName' added successfully!", Toast.LENGTH_LONG).show()
            finish()
        }, 2000)
    }
}
