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

        // Set Default Fragment
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
            .replace(R.id.nav_host_fragment, fragment)
            .commit()
    }
}