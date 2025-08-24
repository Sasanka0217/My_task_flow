package com.example.mytaskflow

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.textfield.TextInputEditText

class ProjectsFragment : Fragment() {
    
    private lateinit var searchProjectsEditText: TextInputEditText
    private lateinit var filterButton: ImageView
    private lateinit var createProjectCard: CardView
    private lateinit var importProjectCard: CardView
    private lateinit var templatesCard: CardView
    private lateinit var allProjectsChip: Chip
    private lateinit var developmentChip: Chip
    private lateinit var designChip: Chip
    private lateinit var marketingChip: Chip
    private lateinit var researchChip: Chip
    private lateinit var gridViewButton: ImageView
    private lateinit var listViewButton: ImageView
    private lateinit var projectsRecyclerView: RecyclerView
    
    private lateinit var projectAdapter: ProjectAdapter
    private val projectList = mutableListOf<Project>()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_projects, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        setupClickListeners()
        setupSearchFunctionality()
        setupCategoryChips()
        setupViewToggle()
        setupProjectList()
        loadSampleProjects()
    }
    
    private fun initializeViews(view: View) {
        searchProjectsEditText = view.findViewById(R.id.searchProjectsEditText)
        filterButton = view.findViewById(R.id.filterButton)
        createProjectCard = view.findViewById(R.id.createProjectCard)
        importProjectCard = view.findViewById(R.id.importProjectCard)
        templatesCard = view.findViewById(R.id.templatesCard)
        allProjectsChip = view.findViewById(R.id.allProjectsChip)
        developmentChip = view.findViewById(R.id.developmentChip)
        designChip = view.findViewById(R.id.designChip)
        marketingChip = view.findViewById(R.id.marketingChip)
        researchChip = view.findViewById(R.id.researchChip)
        gridViewButton = view.findViewById(R.id.gridViewButton)
        listViewButton = view.findViewById(R.id.listViewButton)
        projectsRecyclerView = view.findViewById(R.id.projectsRecyclerView)
    }
    
    private fun setupClickListeners() {
        // Quick Actions
        createProjectCard.setOnClickListener {
            val intent = Intent(requireContext(), NewProjectActivity::class.java)
            startActivity(intent)
        }
        
        importProjectCard.setOnClickListener {
            val intent = Intent(requireContext(), ImportProjectActivity::class.java)
            startActivity(intent)
        }
        
        templatesCard.setOnClickListener {
            val intent = Intent(requireContext(), ProjectTemplatesActivity::class.java)
            startActivity(intent)
        }
        
        // Filter Button
        filterButton.setOnClickListener {
            showFilterDialog()
        }
    }
    
    private fun setupSearchFunctionality() {
        searchProjectsEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Implement search functionality here
                val searchQuery = s.toString()
                filterProjects(searchQuery)
            }
            
            override fun afterTextChanged(s: Editable?) {}
        })
    }
    
    private fun setupCategoryChips() {
        val chips = listOf(allProjectsChip, developmentChip, designChip, marketingChip, researchChip)
        
        chips.forEach { chip ->
            chip.setOnClickListener {
                // Reset all chips
                chips.forEach { it.isChecked = false }
                // Select clicked chip
                chip.isChecked = true
                
                // Filter projects by category
                filterProjectsByCategory(chip.text.toString())
            }
        }
    }
    
    private fun setupViewToggle() {
        gridViewButton.setOnClickListener {
            // Switch to grid view
            gridViewButton.setBackgroundResource(R.drawable.circle_background)
            listViewButton.setBackgroundResource(R.drawable.activity_icon_bg_2)
            // Implement grid view logic
        }
        
        listViewButton.setOnClickListener {
            // Switch to list view
            listViewButton.setBackgroundResource(R.drawable.circle_background)
            gridViewButton.setBackgroundResource(R.drawable.activity_icon_bg_2)
            // Implement list view logic
        }
    }
    
    private fun showFilterDialog() {
        // Show advanced filter dialog
        // This could include status, priority, date range, etc.
        Toast.makeText(context, "Filter dialog coming soon!", Toast.LENGTH_SHORT).show()
    }
    
    private fun setupProjectList() {
        projectAdapter = ProjectAdapter(
            projectList,
            onProjectClick = { project -> onProjectClick(project) },
            onEditClick = { project -> onEditClick(project) },
            onMoreClick = { project -> onMoreClick(project) }
        )
        
        projectsRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = projectAdapter
        }
    }
    
    private fun loadSampleProjects() {
        projectList.clear()
        projectList.addAll(getSampleProjects())
        projectAdapter.notifyDataSetChanged()
    }
    
    private fun getSampleProjects(): List<Project> {
        return listOf(
            Project(
                id = "1",
                name = "Mobile App Development",
                description = "Create a modern mobile application with React Native",
                category = "Development",
                priority = "High",
                status = "In Progress",
                progress = 65,
                teamSize = 5,
                budget = "$15K",
                deadline = "Dec 15",
                startDate = "Oct 1",
                tags = listOf("React Native", "Mobile", "UI/UX"),
                iconResId = R.drawable.ic_project_1,
                completedTasks = 12,
                totalTasks = 18,
                daysRemaining = 5
            ),
            Project(
                id = "2",
                name = "Website Redesign",
                description = "Modernize company website with responsive design",
                category = "Design",
                priority = "Medium",
                status = "Planning",
                progress = 25,
                teamSize = 3,
                budget = "$8K",
                deadline = "Jan 20",
                startDate = "Dec 1",
                tags = listOf("Web Design", "Responsive", "Branding"),
                iconResId = R.drawable.ic_project_2,
                completedTasks = 5,
                totalTasks = 20,
                daysRemaining = 45
            ),
            Project(
                id = "3",
                name = "Marketing Campaign",
                description = "Launch Q1 digital marketing campaign",
                category = "Marketing",
                priority = "High",
                status = "In Progress",
                progress = 80,
                teamSize = 4,
                budget = "$12K",
                deadline = "Dec 31",
                startDate = "Nov 1",
                tags = listOf("Digital Marketing", "Social Media", "SEO"),
                iconResId = R.drawable.ic_chart,
                completedTasks = 16,
                totalTasks = 20,
                daysRemaining = 15
            ),
            Project(
                id = "4",
                name = "API Integration",
                description = "Integrate third-party APIs for payment processing",
                category = "Development",
                priority = "Medium",
                status = "On Hold",
                progress = 40,
                teamSize = 2,
                budget = "$6K",
                deadline = "Jan 15",
                startDate = "Nov 15",
                tags = listOf("API", "Backend", "Integration"),
                iconResId = R.drawable.ic_api,
                completedTasks = 8,
                totalTasks = 20,
                daysRemaining = 40
            ),
            Project(
                id = "5",
                name = "User Research Study",
                description = "Conduct comprehensive user research for product improvement",
                category = "Research",
                priority = "Low",
                status = "Completed",
                progress = 100,
                teamSize = 3,
                budget = "$4K",
                deadline = "Dec 10",
                startDate = "Oct 15",
                tags = listOf("Research", "UX", "Analytics"),
                iconResId = R.drawable.ic_chart,
                completedTasks = 15,
                totalTasks = 15,
                daysRemaining = 0
            ),
            Project(
                id = "6",
                name = "Product Launch",
                description = "Launch new SaaS product in the market",
                category = "Business",
                priority = "High",
                status = "In Progress",
                progress = 55,
                teamSize = 8,
                budget = "$25K",
                deadline = "Feb 15",
                startDate = "Dec 1",
                tags = listOf("Product Launch", "SaaS", "Go-to-Market"),
                iconResId = R.drawable.ic_launch,
                completedTasks = 22,
                totalTasks = 40,
                daysRemaining = 65
            )
        )
    }
    
    private fun onProjectClick(project: Project) {
        Toast.makeText(context, "Viewing project: ${project.name}", Toast.LENGTH_SHORT).show()
        // Navigate to project detail activity
    }
    
    private fun onEditClick(project: Project) {
        Toast.makeText(context, "Editing project: ${project.name}", Toast.LENGTH_SHORT).show()
        // Navigate to edit project activity
    }
    
    private fun onMoreClick(project: Project) {
        Toast.makeText(context, "More options for: ${project.name}", Toast.LENGTH_SHORT).show()
        // Show more options dialog
    }
    
    private fun filterProjects(query: String) {
        if (query.isEmpty()) {
            loadSampleProjects()
        } else {
            val filteredProjects = projectList.filter { project ->
                project.name.contains(query, ignoreCase = true) ||
                project.description.contains(query, ignoreCase = true) ||
                project.category.contains(query, ignoreCase = true) ||
                project.tags.any { it.contains(query, ignoreCase = true) }
            }
            projectList.clear()
            projectList.addAll(filteredProjects)
            projectAdapter.notifyDataSetChanged()
        }
    }
    
    private fun filterProjectsByCategory(category: String) {
        if (category == "All Projects") {
            loadSampleProjects()
        } else {
            val filteredProjects = projectList.filter { project ->
                project.category == category
            }
            projectList.clear()
            projectList.addAll(filteredProjects)
            projectAdapter.notifyDataSetChanged()
        }
    }
}
