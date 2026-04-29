package com.example.bausttenderapp.ui.requester

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.bausttenderapp.R

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val comingSoon = { Toast.makeText(requireContext(), "Feature coming soon", Toast.LENGTH_SHORT).show() }

        // Notification
        view.findViewById<TextView>(R.id.btnNotification).setOnClickListener { comingSoon() }

        // Functional for demo
        view.findViewById<LinearLayout>(R.id.btnNewRequest).setOnClickListener {
            startActivity(Intent(requireContext(), SubmitRequestActivity::class.java))
        }

        view.findViewById<LinearLayout>(R.id.btnMyRequests).setOnClickListener {
            (activity as? RequesterDashboardActivity)?.switchToTab(R.id.nav_requests)
        }

        view.findViewById<LinearLayout>(R.id.btnInventory).setOnClickListener {
            (activity as? RequesterDashboardActivity)?.switchToTab(R.id.nav_inventory)
        }

        // Bypassed for now
        view.findViewById<LinearLayout>(R.id.btnReturn).setOnClickListener { comingSoon() }
        view.findViewById<LinearLayout>(R.id.btnRepair).setOnClickListener { comingSoon() }

        return view
    }
}