package com.example.bausttenderapp.ui.supplier

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R
import com.example.bausttenderapp.ui.features.MarketplaceActivity
import com.example.bausttenderapp.ui.features.NotificationActivity
import com.example.bausttenderapp.ui.features.ReturnRepairActivity

class SupplierDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_supplier_dashboard)

        // Notification
        findViewById<View>(R.id.btnNotification).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        // Action Buttons
        findViewById<LinearLayout>(R.id.btnTenders).setOnClickListener {
            startActivity(Intent(this, MarketplaceActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.btnMyBids).setOnClickListener {
            startActivity(Intent(this, MyBidsActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.btnRepairs).setOnClickListener {
            startActivity(Intent(this, ReturnRepairActivity::class.java))
        }
    }
}