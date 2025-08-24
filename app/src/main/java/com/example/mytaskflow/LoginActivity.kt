package com.example.mytaskflow

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {
    
    private lateinit var emailInput: TextInputEditText
    private lateinit var passwordInput: TextInputEditText
    private lateinit var loginButton: Button
    private lateinit var signUpLink: TextView
    private lateinit var forgotPasswordLink: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        initializeViews()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        emailInput = findViewById(R.id.emailInput)
        passwordInput = findViewById(R.id.passwordInput)
        loginButton = findViewById(R.id.loginButton)
        signUpLink = findViewById(R.id.signUpLink)
        forgotPasswordLink = findViewById(R.id.forgotPasswordLink)
    }
    
    private fun setupClickListeners() {
        loginButton.setOnClickListener {
            // Simulate login process
            showLoadingAndNavigate()
        }
        
        signUpLink.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }
        
        forgotPasswordLink.setOnClickListener {
            val intent = Intent(this, ResetPasswordActivity::class.java)
            startActivity(intent)
        }
    }
    
    private fun showLoadingAndNavigate() {
        // Show loading animation (you can implement a loading dialog here)
        // For now, we'll directly navigate to main dashboard
        
        // Simulate loading delay
        loginButton.isEnabled = false
        loginButton.text = getString(R.string.loading)
        
        // Navigate to main dashboard after "loading"
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
