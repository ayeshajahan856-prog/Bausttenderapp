package com.example.bausttenderapp.ui.admin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class FraudDetectionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fraud_detection)

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnBlacklist1).setOnClickListener {
            Toast.makeText(this, "Supplier Blacklisted!", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnViewDetails1).setOnClickListener {
            startActivity(Intent(this, BidAnalysisActivity::class.java))
        }
    }
}