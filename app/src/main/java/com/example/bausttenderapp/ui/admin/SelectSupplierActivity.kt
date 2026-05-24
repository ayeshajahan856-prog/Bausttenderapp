package com.example.bausttenderapp.ui.admin

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class SelectSupplierActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_select_supplier)

        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnSelect1).setOnClickListener {
            Toast.makeText(this, "Supplier Selected Successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}