package com.example.bausttenderapp.ui.admin

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class PublishTenderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_publish_tender)

        findViewById<android.view.View>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnPublish).setOnClickListener {
            Toast.makeText(this, "Tender Published Successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}