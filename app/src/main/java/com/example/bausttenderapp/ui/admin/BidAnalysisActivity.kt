package com.example.bausttenderapp.ui.admin

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class BidAnalysisActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bid_analysis)

        findViewById<View>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}