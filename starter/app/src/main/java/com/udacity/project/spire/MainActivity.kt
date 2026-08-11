package com.udacity.project.spire

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.udacity.project.spire.databinding.ActivityMainBinding

/**
 * Main activity that hosts navigation and manages the app's UI.
 *
 * TODO #46: Implement Navigation Component setup
 *
 * This activity demonstrates:
 * 1. ViewBinding for type-safe view access
 * 2. Navigation Component for fragment navigation
 * 3. BottomNavigationView for tab navigation
 * 4. AppBarConfiguration for top-level destinations
 * 5. Dynamic UI updates based on navigation state
 *
 * KEY CONCEPTS:
 * - NavController: Manages fragment navigation
 * - AppBarConfiguration: Defines top-level destinations (no up button)
 * - BottomNavigationView: Tab bar for switching between top-level screens
 * - OnDestinationChangedListener: React to navigation events
 */
class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding

    /**
     * Top-level destinations (show bottom nav, no up button).
     * These are the main tabs: Buildings, Countries, My Visits, Statistics.
     */
    private val topLevelDestinations = setOf(
        R.id.buildingsFragment,
        R.id.myVisitsFragment,
        R.id.statisticsFragment
    )

    /**
     * TODO #46a: Implement navController property
     *
     * Get the NavController from NavHostFragment.
     *
     * HINTS:
     * - Use supportFragmentManager.findFragmentById(R.id.nav_host_fragment)
     * - Cast to NavHostFragment
     * - Access navController property
     * - Use 'by lazy' for lazy initialization
     */
    private val navController: NavController by lazy {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navHostFragment.navController
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Configure AppBarConfiguration and Navigation
        appBarConfiguration = AppBarConfiguration(topLevelDestinations)
        setupActionBarWithNavController(navController, appBarConfiguration)
        binding.bottomNavigation.setupWithNavController(navController)
        setupBottomNavVisibility()
    }

    /**
     * TODO #46c: Implement setupBottomNavVisibility()
     *
     * Show/hide bottom navigation based on current destination.
     * Update toolbar title dynamically.
     *
     * STEPS:
     * 1. Add OnDestinationChangedListener to navController
     * 2. Check if destination.id is in topLevelDestinations
     * 3. Set binding.bottomNavigation.visibility (VISIBLE or GONE)
     * 4. Update binding.collapsingToolbar.title based on destination
     *
     * HINTS:
     * - Use when expression to map destination IDs to titles
     * - Bottom nav should only show on top-level destinations
     * - Detail screens should hide bottom nav
     */
    private fun setupBottomNavVisibility() {
        navController.addOnDestinationChangedListener { _, destination, _ ->
            // Show bottom nav only on top-level destinations
            val isTopLevel = destination.id in topLevelDestinations
            binding.bottomNavigation.visibility = if (isTopLevel) View.VISIBLE else View.GONE
            
            // Update toolbar title based on destination
            binding.collapsingToolbar.title = when (destination.id) {
                R.id.buildingsFragment -> "Buildings"
                R.id.myVisitsFragment -> "My Visits"
                R.id.statisticsFragment -> "Statistics"
                R.id.buildingDetailFragment -> "Building Details"
                else -> "Spire"
            }
        }
    }

    /**
     * TODO #46d: Implement onSupportNavigateUp()
     *
     * Handle up button clicks in the toolbar.
     *
     * HINTS:
     * - Use findNavController(R.id.nav_host_fragment)
     * - Call navController.navigateUp(appBarConfiguration)
     * - Chain with || super.onSupportNavigateUp() as fallback
     */
    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}