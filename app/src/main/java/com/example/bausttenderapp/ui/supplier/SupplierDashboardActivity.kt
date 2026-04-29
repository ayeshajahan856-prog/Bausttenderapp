package com.example.bausttenderapp.ui.supplier

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class SupplierDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_supplier_dashboard)

        val comingSoon = { Toast.makeText(this, "Module coming in Final Phase", Toast.LENGTH_SHORT).show() }

        // Primary demo feature
        findViewById<LinearLayout>(R.id.btnTenders).setOnClickListener {
            startActivity(Intent(this, SubmitBidActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.btnMyBids).setOnClickListener { comingSoon() }
        findViewById<LinearLayout>(R.id.btnRepairs).setOnClickListener { comingSoon() }
    }
}