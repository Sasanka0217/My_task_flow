package com.example.mytaskflow

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class ProjectTemplatesActivity : AppCompatActivity() {

    private lateinit var backButton: ImageView
    
    // Development Templates
    private lateinit var webDevelopmentCard: CardView
    private lateinit var mobileAppCard: CardView
    private lateinit var apiDevelopmentCard: CardView
    
    // Design Templates
    private lateinit var uiUxDesignCard: CardView
    private lateinit var brandingCard: CardView
    private lateinit var websiteDesignCard: CardView
    
    // Marketing Templates
    private lateinit var digitalMarketingCard: CardView
    private lateinit var contentCreationCard: CardView
    private lateinit var socialMediaCard: CardView
    
    // Business Templates
    private lateinit var productLaunchCard: CardView
    private lateinit var eventPlanningCard: CardView
    private lateinit var consultingCard: CardView
    
    // Research Templates
    private lateinit var marketResearchCard: CardView
    private lateinit var academicResearchCard: CardView
    private lateinit var userResearchCard: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_project_templates)

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        backButton = findViewById(R.id.backButton)
        
        // Development Templates
        webDevelopmentCard = findViewById(R.id.webDevelopmentCard)
        mobileAppCard = findViewById(R.id.mobileAppCard)
        apiDevelopmentCard = findViewById(R.id.apiDevelopmentCard)
        
        // Design Templates
        uiUxDesignCard = findViewById(R.id.uiUxDesignCard)
        brandingCard = findViewById(R.id.brandingCard)
        websiteDesignCard = findViewById(R.id.websiteDesignCard)
        
        // Marketing Templates
        digitalMarketingCard = findViewById(R.id.digitalMarketingCard)
        contentCreationCard = findViewById(R.id.contentCreationCard)
        socialMediaCard = findViewById(R.id.socialMediaCard)
        
        // Business Templates
        productLaunchCard = findViewById(R.id.productLaunchCard)
        eventPlanningCard = findViewById(R.id.eventPlanningCard)
        consultingCard = findViewById(R.id.consultingCard)
        
        // Research Templates
        marketResearchCard = findViewById(R.id.marketResearchCard)
        academicResearchCard = findViewById(R.id.academicResearchCard)
        userResearchCard = findViewById(R.id.userResearchCard)
    }

    private fun setupClickListeners() {
        backButton.setOnClickListener {
            finish()
        }

        // Development Templates
        webDevelopmentCard.setOnClickListener {
            createProjectFromTemplate("Web Development", "web_development")
        }
        
        mobileAppCard.setOnClickListener {
            createProjectFromTemplate("Mobile App Development", "mobile_app")
        }
        
        apiDevelopmentCard.setOnClickListener {
            createProjectFromTemplate("API Development", "api_development")
        }

        // Design Templates
        uiUxDesignCard.setOnClickListener {
            createProjectFromTemplate("UI/UX Design", "ui_ux_design")
        }
        
        brandingCard.setOnClickListener {
            createProjectFromTemplate("Brand Identity", "branding")
        }
        
        websiteDesignCard.setOnClickListener {
            createProjectFromTemplate("Website Design", "website_design")
        }

        // Marketing Templates
        digitalMarketingCard.setOnClickListener {
            createProjectFromTemplate("Digital Marketing Campaign", "digital_marketing")
        }
        
        contentCreationCard.setOnClickListener {
            createProjectFromTemplate("Content Creation", "content_creation")
        }
        
        socialMediaCard.setOnClickListener {
            createProjectFromTemplate("Social Media Campaign", "social_media")
        }

        // Business Templates
        productLaunchCard.setOnClickListener {
            createProjectFromTemplate("Product Launch", "product_launch")
        }
        
        eventPlanningCard.setOnClickListener {
            createProjectFromTemplate("Event Planning", "event_planning")
        }
        
        consultingCard.setOnClickListener {
            createProjectFromTemplate("Consulting Project", "consulting")
        }

        // Research Templates
        marketResearchCard.setOnClickListener {
            createProjectFromTemplate("Market Research", "market_research")
        }
        
        academicResearchCard.setOnClickListener {
            createProjectFromTemplate("Academic Research", "academic_research")
        }
        
        userResearchCard.setOnClickListener {
            createProjectFromTemplate("User Research", "user_research")
        }
    }

    private fun createProjectFromTemplate(templateName: String, templateId: String) {
        val intent = Intent(this, NewProjectActivity::class.java)
        intent.putExtra("template_name", templateName)
        intent.putExtra("template_id", templateId)
        intent.putExtra("from_template", true)
        startActivity(intent)
        finish()
    }
}
