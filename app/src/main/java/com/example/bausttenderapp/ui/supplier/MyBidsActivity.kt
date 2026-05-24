package com.example.bausttenderapp.ui.supplier

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R

class MyBidsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_bids)

        findViewById<View>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }
}