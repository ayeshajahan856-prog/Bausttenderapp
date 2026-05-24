package com.example.bausttenderapp.ui.admin

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R
import com.example.bausttenderapp.ui.features.NotificationActivity
import com.example.bausttenderapp.ui.features.MarketplaceActivity
import com.example.bausttenderapp.ui.features.ReturnRepairActivity

class AdminDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        findViewById<LinearLayout>(R.id.btnApprovals).setOnClickListener {
            startActivity(Intent(this, ApproveRequestActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.btnPublish).setOnClickListener {
            startActivity(Intent(this, PublishTenderActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.btnFraud).setOnClickListener {
            startActivity(Intent(this, FraudDetectionActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.btnSellItems).setOnClickListener {
            startActivity(Intent(this, MarketplaceActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.btnReturns).setOnClickListener {
            val intent = Intent(this, ReturnRepairActivity::class.java)
            intent.putExtra("type", "return")
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.btnSuppliers).setOnClickListener {
            startActivity(Intent(this, SelectSupplierActivity::class.java))
        }

        findViewById<View>(R.id.btnNotification).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        findViewById<View>(R.id.btnBack).setOnClickListener {
            onBackPressed()
        }
    }

    override fun onBackPressed() {
        startActivity(Intent(this, com.example.bausttenderapp.ui.auth.LoginActivity::class.java))
        finish()
    }
}