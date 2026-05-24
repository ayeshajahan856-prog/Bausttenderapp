package com.example.bausttenderapp.ui.requester

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.bausttenderapp.R
import com.example.bausttenderapp.ui.features.ReturnRepairActivity

class InventoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.activity_inventory, container, false)

        view.findViewById<TextView>(R.id.btnBack).visibility = View.GONE

        val openReturnRepair = { type: String ->
            val intent = Intent(requireContext(), ReturnRepairActivity::class.java)
            intent.putExtra("type", type)
            startActivity(intent)
        }

        view.findViewById<Button>(R.id.btnRepair1)?.setOnClickListener { openReturnRepair("repair") }
        view.findViewById<Button>(R.id.btnReturn1)?.setOnClickListener { openReturnRepair("return") }
        view.findViewById<Button>(R.id.btnRepair2)?.setOnClickListener { openReturnRepair("repair") }
        view.findViewById<Button>(R.id.btnReturn2)?.setOnClickListener { openReturnRepair("return") }

        return view
    }
}