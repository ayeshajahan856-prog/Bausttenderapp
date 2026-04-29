package com.example.bausttenderapp.ui.requester

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.bausttenderapp.R

class RequesterDashboardActivity : AppCompatActivity() {

    private lateinit var navHome: LinearLayout
    private lateinit var navRequests: LinearLayout
    private lateinit var navInventory: LinearLayout

    private lateinit var tvHome: TextView
    private lateinit var tvRequests: TextView
    private lateinit var tvInventory: TextView

    private lateinit var indicatorHome: View
    private lateinit var indicatorRequests: View
    private lateinit var indicatorInventory: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_requester_dashboard)

        // Initialize Views
        navHome = findViewById(R.id.nav_home)
        navRequests = findViewById(R.id.nav_requests)
        navInventory = findViewById(R.id.nav_inventory)

        tvHome = findViewById(R.id.tv_home)
        tvRequests = findViewById(R.id.tv_requests)
        tvInventory = findViewById(R.id.tv_inventory)

        indicatorHome = findViewById(R.id.indicator_home)
        indicatorRequests = findViewById(R.id.indicator_requests)
        indicatorInventory = findViewById(R.id.indicator_inventory)

        // Set Default Fragment
        if (savedInstanceState == null) {
            switchToTab(R.id.nav_home)
        }

        // Click Listeners
        navHome.setOnClickListener { switchToTab(R.id.nav_home) }
        navRequests.setOnClickListener { switchToTab(R.id.nav_requests) }
        navInventory.setOnClickListener { switchToTab(R.id.nav_inventory) }
    }

    fun switchToTab(id: Int) {
        // Reset all tabs
        resetTabs()

        when (id) {
            R.id.nav_home -> {
                loadFragment(HomeFragment())
                tvHome.setTextColor(Color.WHITE)
                indicatorHome.visibility = View.VISIBLE
            }
            R.id.nav_requests -> {
                loadFragment(RequestsFragment())
                tvRequests.setTextColor(Color.WHITE)
                indicatorRequests.visibility = View.VISIBLE
            }
            R.id.nav_inventory -> {
                loadFragment(InventoryFragment())
                tvInventory.setTextColor(Color.WHITE)
                indicatorInventory.visibility = View.VISIBLE
            }
        }
    }

    private fun resetTabs() {
        // Reset Text Colors
        val inactiveColor = Color.parseColor("#94A3B8")
        tvHome.setTextColor(inactiveColor)
        tvRequests.setTextColor(inactiveColor)
        tvInventory.setTextColor(inactiveColor)

        // Reset Indicators
        indicatorHome.visibility = View.INVISIBLE
        indicatorRequests.visibility = View.INVISIBLE
        indicatorInventory.visibility = View.INVISIBLE
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
            .replace(R.id.nav_host_fragment, fragment)
            .commit()
    }
}