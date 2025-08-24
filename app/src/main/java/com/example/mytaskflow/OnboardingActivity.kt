package com.example.mytaskflow

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

class OnboardingActivity : AppCompatActivity() {
    
    private lateinit var viewPager: ViewPager2
    private lateinit var skipButton: Button
    private lateinit var nextButton: Button
    private lateinit var previousButton: Button
    private lateinit var getStartedButton: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)
        
        initializeViews()
        setupViewPager()
        setupButtons()
    }
    
    private fun initializeViews() {
        viewPager = findViewById(R.id.viewPager)
        skipButton = findViewById(R.id.skipButton)
        nextButton = findViewById(R.id.nextButton)
        previousButton = findViewById(R.id.previousButton)
        getStartedButton = findViewById(R.id.getStartedButton)
    }
    
    private fun setupViewPager() {
        val adapter = OnboardingPagerAdapter()
        viewPager.adapter = adapter
        
        // Listen to page changes to update button visibility
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateButtonVisibility(position)
            }
        })
    }
    
    private fun setupButtons() {
        skipButton.setOnClickListener {
            navigateToLogin()
        }
        
        nextButton.setOnClickListener {
            if (viewPager.currentItem < 2) {
                viewPager.currentItem += 1
            }
        }
        
        previousButton.setOnClickListener {
            if (viewPager.currentItem > 0) {
                viewPager.currentItem -= 1
            }
        }
        
        getStartedButton.setOnClickListener {
            navigateToLogin()
        }
    }
    
    private fun updateButtonVisibility(position: Int) {
        when (position) {
            0 -> {
                // First screen: Skip + Next
                previousButton.visibility = View.GONE
                nextButton.visibility = View.VISIBLE
                getStartedButton.visibility = View.GONE
                skipButton.visibility = View.VISIBLE
            }
            1 -> {
                // Second screen: Previous + Skip + Next
                previousButton.visibility = View.VISIBLE
                nextButton.visibility = View.VISIBLE
                getStartedButton.visibility = View.GONE
                skipButton.visibility = View.VISIBLE
            }
            2 -> {
                // Third screen: Previous + Get Started + Skip
                previousButton.visibility = View.VISIBLE
                nextButton.visibility = View.GONE
                getStartedButton.visibility = View.VISIBLE
                skipButton.visibility = View.VISIBLE
            }
        }
    }
    
    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
