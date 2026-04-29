package com.example.bausttenderapp.ui.requester

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.bausttenderapp.R

class InventoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.activity_inventory, container, false)

        view.findViewById<TextView>(R.id.btnBack).visibility = View.GONE

        val comingSoon = { Toast.makeText(requireContext(), "Coming soon", Toast.LENGTH_SHORT).show() }

        // Simplify click listeners for demo
        view.findViewById<android.view.View>(R.id.btnRepair1)?.setOnClickListener { comingSoon() }
        view.findViewById<android.view.View>(R.id.btnReturn1)?.setOnClickListener { comingSoon() }

        return view
    }
}