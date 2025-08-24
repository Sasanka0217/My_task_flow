package com.example.mytaskflow

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.textfield.TextInputEditText

class ImportProjectActivity : AppCompatActivity() {

    private lateinit var backButton: ImageView
    private lateinit var projectNameEditText: TextInputEditText
    private lateinit var projectDescriptionEditText: TextInputEditText
    private lateinit var importSourceDropdown: AutoCompleteTextView
    private lateinit var fileSelectionCard: CardView
    private lateinit var selectedFileText: TextView
    private lateinit var browseFileButton: Button
    private lateinit var urlImportCard: CardView
    private lateinit var projectUrlEditText: TextInputEditText
    private lateinit var importOptionsCard: CardView
    private lateinit var includeTeamMembersCheckbox: CheckBox
    private lateinit var includeTasksCheckbox: CheckBox
    private lateinit var includeFilesCheckbox: CheckBox
    private lateinit var createBackupCheckbox: CheckBox
    private lateinit var importProjectButton: Button
    
    private var selectedFileUri: Uri? = null
    private val FILE_PICKER_REQUEST_CODE = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_import_project)

        initializeViews()
        setupDropdowns()
        setupClickListeners()
        setupImportOptions()
    }

    private fun initializeViews() {
        backButton = findViewById(R.id.backButton)
        projectNameEditText = findViewById(R.id.projectNameEditText)
        projectDescriptionEditText = findViewById(R.id.projectDescriptionEditText)
        importSourceDropdown = findViewById(R.id.importSourceDropdown)
        fileSelectionCard = findViewById(R.id.fileSelectionCard)
        selectedFileText = findViewById(R.id.selectedFileText)
        browseFileButton = findViewById(R.id.browseFileButton)
        urlImportCard = findViewById(R.id.urlImportCard)
        projectUrlEditText = findViewById(R.id.projectUrlEditText)
        importOptionsCard = findViewById(R.id.importOptionsCard)
        includeTeamMembersCheckbox = findViewById(R.id.includeTeamMembersCheckbox)
        includeTasksCheckbox = findViewById(R.id.includeTasksCheckbox)
        includeFilesCheckbox = findViewById(R.id.includeFilesCheckbox)
        createBackupCheckbox = findViewById(R.id.createBackupCheckbox)
        importProjectButton = findViewById(R.id.importProjectButton)
    }

    private fun setupDropdowns() {
        // Import Sources
        val importSources = arrayOf(
            "Local File (.json, .xml, .csv)",
            "GitHub Repository",
            "Trello Board",
            "Asana Project",
            "Monday.com Board",
            "Notion Database",
            "Excel Spreadsheet",
            "Google Sheets",
            "Jira Project"
        )
        val importSourceAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, importSources)
        importSourceDropdown.setAdapter(importSourceAdapter)
    }

    private fun setupClickListeners() {
        backButton.setOnClickListener {
            finish()
        }

        browseFileButton.setOnClickListener {
            openFilePicker()
        }

        importSourceDropdown.setOnItemClickListener { _, _, position, _ ->
            when (position) {
                0 -> {
                    // Local File
                    fileSelectionCard.visibility = android.view.View.VISIBLE
                    urlImportCard.visibility = android.view.View.GONE
                }
                1, 2, 3, 4, 5, 7, 8 -> {
                    // URL-based imports
                    fileSelectionCard.visibility = android.view.View.GONE
                    urlImportCard.visibility = android.view.View.VISIBLE
                    updateUrlHint(position)
                }
                6 -> {
                    // Excel - both file and URL
                    fileSelectionCard.visibility = android.view.View.VISIBLE
                    urlImportCard.visibility = android.view.View.VISIBLE
                    projectUrlEditText.hint = "Excel file URL (optional)"
                }
            }
        }

        importProjectButton.setOnClickListener {
            importProject()
        }
    }

    private fun setupImportOptions() {
        // Set default options
        includeTeamMembersCheckbox.isChecked = true
        includeTasksCheckbox.isChecked = true
        includeFilesCheckbox.isChecked = false
        createBackupCheckbox.isChecked = true
    }

    private fun updateUrlHint(position: Int) {
        val hint = when (position) {
            1 -> "GitHub repository URL (e.g., https://github.com/user/repo)"
            2 -> "Trello board URL"
            3 -> "Asana project URL"
            4 -> "Monday.com board URL"
            5 -> "Notion database URL"
            7 -> "Google Sheets URL"
            8 -> "Jira project URL"
            else -> "Project URL"
        }
        projectUrlEditText.hint = hint
    }

    private fun openFilePicker() {
        val intent = Intent(Intent.ACTION_GET_CONTENT)
        intent.type = "*/*"
        intent.putExtra(Intent.EXTRA_MIME_TYPES, arrayOf(
            "application/json",
            "text/xml",
            "text/csv",
            "application/vnd.ms-excel",
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        ))
        startActivityForResult(intent, FILE_PICKER_REQUEST_CODE)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        
        if (requestCode == FILE_PICKER_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            data?.data?.let { uri ->
                selectedFileUri = uri
                val fileName = getFileName(uri)
                selectedFileText.text = fileName
                selectedFileText.visibility = android.view.View.VISIBLE
            }
        }
    }

    private fun getFileName(uri: Uri): String {
        val cursor = contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            val nameIndex = it.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
            if (it.moveToFirst() && nameIndex >= 0) {
                return it.getString(nameIndex)
            }
        }
        return "Selected file"
    }

    private fun importProject() {
        val projectName = projectNameEditText.text.toString().trim()
        val projectDescription = projectDescriptionEditText.text.toString().trim()
        val importSource = importSourceDropdown.text.toString().trim()
        val projectUrl = projectUrlEditText.text.toString().trim()

        // Validate inputs
        if (projectName.isEmpty()) {
            projectNameEditText.error = "Project name is required"
            return
        }

        if (importSource.isEmpty()) {
            importSourceDropdown.error = "Please select an import source"
            return
        }

        // Check if file or URL is provided based on import source
        if (importSource.contains("Local File") && selectedFileUri == null) {
            Toast.makeText(this, "Please select a file to import", Toast.LENGTH_SHORT).show()
            return
        }

        if (!importSource.contains("Local File") && projectUrl.isEmpty()) {
            projectUrlEditText.error = "Project URL is required"
            return
        }

        // Start import process
        importProjectButton.isEnabled = false
        importProjectButton.text = "Importing Project..."

        // Simulate import process
        importProjectButton.postDelayed({
            showImportSuccess(projectName)
        }, 3000)
    }

    private fun showImportSuccess(projectName: String) {
        Toast.makeText(this, "Project '$projectName' imported successfully!", Toast.LENGTH_LONG).show()
        
        // Navigate back to projects fragment
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("navigate_to", "projects")
        startActivity(intent)
        finish()
    }
}
