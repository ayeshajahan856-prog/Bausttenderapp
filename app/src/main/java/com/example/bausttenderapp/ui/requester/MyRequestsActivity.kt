package com.example.bausttenderapp.ui.requester

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class MyRequestsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_requests)

        findViewById<TextView>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}