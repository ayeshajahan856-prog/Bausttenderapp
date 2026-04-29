package com.example.bausttenderapp.ui.admin

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class ApproveRequestActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_approve_request)

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        val comingSoon = { Toast.makeText(this, "Admin Approval logic coming soon", Toast.LENGTH_SHORT).show() }

        findViewById<Button>(R.id.btnApprove1).setOnClickListener { comingSoon() }
        findViewById<Button>(R.id.btnReject1).setOnClickListener { comingSoon() }
        findViewById<Button>(R.id.btnApprove2).setOnClickListener { comingSoon() }
        findViewById<Button>(R.id.btnReject2).setOnClickListener { comingSoon() }
    }
}