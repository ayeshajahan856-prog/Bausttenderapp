package com.example.bausttenderapp.ui.features

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R
import com.example.bausttenderapp.ui.supplier.SubmitBidActivity

class MarketplaceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_marketplace)

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }

        val btnPlaceBid1 = findViewById<Button>(R.id.btnPlaceBid1)
        val btnPlaceBid2 = findViewById<Button>(R.id.btnPlaceBid2)
        val btnPlaceBid3 = findViewById<Button>(R.id.btnPlaceBid3)

        val clickListener = View.OnClickListener {
            startActivity(Intent(this, SubmitBidActivity::class.java))
        }

        btnPlaceBid1.setOnClickListener(clickListener)
        btnPlaceBid2.setOnClickListener(clickListener)
        btnPlaceBid3.setOnClickListener(clickListener)
    }
}