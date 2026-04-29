package com.example.bausttenderapp.ui.admin

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class AdminDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        val comingSoon = { Toast.makeText(this, "Module coming in Final Phase", Toast.LENGTH_SHORT).show() }

        // Primary demo feature
        findViewById<LinearLayout>(R.id.btnApprovals).setOnClickListener {
            startActivity(Intent(this, ApproveRequestActivity::class.java))
        }

        // Others just show Toast
        findViewById<LinearLayout>(R.id.btnPublish).setOnClickListener { comingSoon() }
        findViewById<LinearLayout>(R.id.btnFraud).setOnClickListener { comingSoon() }
        findViewById<LinearLayout>(R.id.btnSellItems).setOnClickListener { comingSoon() }
        findViewById<LinearLayout>(R.id.btnReturns).setOnClickListener { comingSoon() }
        findViewById<LinearLayout>(R.id.btnSuppliers).setOnClickListener { comingSoon() }
        findViewById<TextView>(R.id.btnNotification).setOnClickListener { comingSoon() }
    }
}