package com.example.bausttenderapp.ui.requester

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.bausttenderapp.R
import com.example.bausttenderapp.ui.features.NotificationActivity
import com.example.bausttenderapp.ui.features.ReturnRepairActivity

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // Notification
        view.findViewById<View>(R.id.btnNotification)?.setOnClickListener {
            startActivity(Intent(requireContext(), NotificationActivity::class.java))
        }

        // Quick Actions
        view.findViewById<View>(R.id.btnNewRequest)?.setOnClickListener {
            startActivity(Intent(requireContext(), SubmitRequestActivity::class.java))
        }

        view.findViewById<View>(R.id.btnMyRequests)?.setOnClickListener {
            startActivity(Intent(requireContext(), MyRequestsActivity::class.java))
        }

        view.findViewById<View>(R.id.btnInventory)?.setOnClickListener {
            startActivity(Intent(requireContext(), InventoryActivity::class.java))
        }

        return view
    }
}