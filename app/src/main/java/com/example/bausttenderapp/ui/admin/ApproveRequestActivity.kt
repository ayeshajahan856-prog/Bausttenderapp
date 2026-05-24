package com.example.bausttenderapp.ui.admin

import android.content.Intent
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

        findViewById<Button>(R.id.btnApprove1).setOnClickListener {
            Toast.makeText(this, "Request Approved!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, PublishTenderActivity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnReject1).setOnClickListener {
            Toast.makeText(this, "Request Rejected!", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnApprove2).setOnClickListener {
            Toast.makeText(this, "Request Approved!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, PublishTenderActivity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnReject2).setOnClickListener {
            Toast.makeText(this, "Request Rejected!", Toast.LENGTH_SHORT).show()
        }
    }
}