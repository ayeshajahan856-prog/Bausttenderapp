package com.example.bausttenderapp.ui.requester

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class InventoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inventory)

        findViewById<View>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}