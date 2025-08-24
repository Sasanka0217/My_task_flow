package com.example.mytaskflow

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class ResetPasswordActivity : AppCompatActivity() {
    
    private lateinit var emailInput: TextInputEditText
    private lateinit var sendOtpButton: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_password)
        
        initializeViews()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        emailInput = findViewById(R.id.emailInput)
        sendOtpButton = findViewById(R.id.sendOtpButton)
    }
    
    private fun setupClickListeners() {
        sendOtpButton.setOnClickListener {
            // Simulate sending OTP
            showLoadingAndNavigate()
        }
    }
    
    private fun showLoadingAndNavigate() {
        // Show loading animation
        sendOtpButton.isEnabled = false
        sendOtpButton.text = getString(R.string.loading)
        
        // Navigate to OTP verification after "loading"
        val intent = Intent(this, OtpActivity::class.java)
        startActivity(intent)
        finish()
    }
}
