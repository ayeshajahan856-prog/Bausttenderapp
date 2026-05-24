package com.example.bausttenderapp.ui.features

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class ReturnRepairActivity : AppCompatActivity() {

    private val pickMedia = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            Toast.makeText(this, "Photo selected: $uri", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "No photo selected", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_return_repair)

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tabReturn = findViewById<TextView>(R.id.tabReturn)
        val tabRepair = findViewById<TextView>(R.id.tabRepair)

        val type = intent.getStringExtra("type") ?: "return"
        updateUI(type, tvTitle, tabReturn, tabRepair)

        tabReturn.setOnClickListener { updateUI("return", tvTitle, tabReturn, tabRepair) }
        tabRepair.setOnClickListener { updateUI("repair", tvTitle, tabReturn, tabRepair) }

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }

        // Upload Logic
        findViewById<View>(R.id.btnUpload).setOnClickListener {
            pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }

        findViewById<Button>(R.id.btnSubmit).setOnClickListener {
            Toast.makeText(this, "Request Submitted Successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun updateUI(type: String, tvTitle: TextView, tabReturn: TextView, tabRepair: TextView) {
        if (type == "repair") {
            tvTitle.text = "Repair Request"
            tabRepair.setBackgroundResource(R.drawable.card_selected_bg)
            tabRepair.setTextColor(0xFF2563EB.toInt())
            tabReturn.setBackgroundResource(R.drawable.card_bg)
            tabReturn.setTextColor(0xFF64748B.toInt())
        } else {
            tvTitle.text = "Return Request"
            tabReturn.setBackgroundResource(R.drawable.card_selected_bg)
            tabReturn.setTextColor(0xFF2563EB.toInt())
            tabRepair.setBackgroundResource(R.drawable.card_bg)
            tabRepair.setTextColor(0xFF64748B.toInt())
        }
    }
}