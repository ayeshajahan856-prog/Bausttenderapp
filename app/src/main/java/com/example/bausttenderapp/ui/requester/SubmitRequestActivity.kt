package com.example.bausttenderapp.ui.requester

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class SubmitRequestActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_submit_request)

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        // Only Back button works for now, others show "Coming Soon" for Demo
        findViewById<LinearLayout>(R.id.btnUpload).setOnClickListener {
            Toast.makeText(this, "Feature coming soon in Next Phase", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnSubmit).setOnClickListener {
            Toast.makeText(this, "Feature coming soon in Next Phase", Toast.LENGTH_SHORT).show()
        }
    }
}