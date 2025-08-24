package com.example.mytaskflow

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class OtpActivity : AppCompatActivity() {
    
    private lateinit var otpInput: TextInputEditText
    private lateinit var verifyButton: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otp)
        
        initializeViews()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        otpInput = findViewById(R.id.otpInput)
        verifyButton = findViewById(R.id.verifyButton)
    }
    
    private fun setupClickListeners() {
        verifyButton.setOnClickListener {
            // Simulate OTP verification
            showLoadingAndNavigate()
        }
    }
    
    private fun showLoadingAndNavigate() {
        // Show loading animation
        verifyButton.isEnabled = false
        verifyButton.text = getString(R.string.loading)
        
        // Navigate to login after "verification"
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
