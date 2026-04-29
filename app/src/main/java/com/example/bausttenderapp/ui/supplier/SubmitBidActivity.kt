package com.example.bausttenderapp.ui.supplier

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class SubmitBidActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_submit_bid)

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnSubmitBid).setOnClickListener {
            Toast.makeText(this, "Bid submission logic coming soon", Toast.LENGTH_SHORT).show()
        }
    }
}