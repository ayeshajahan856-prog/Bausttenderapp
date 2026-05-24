package com.example.bausttenderapp.ui.supplier

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R
import com.example.bausttenderapp.models.Bid
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class SubmitBidActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase
    private var tenderId: String? = null
    private var itemName: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_submit_bid)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        tenderId = intent.getStringExtra("TENDER_ID")
        itemName = intent.getStringExtra("ITEM_NAME")

        findViewById<TextView>(R.id.tvTenderTitle).text = "Bidding for: $itemName"
        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        val etPrice = findViewById<EditText>(R.id.etPrice)
        val etMessage = findViewById<EditText>(R.id.etMessage)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitBid)

        btnSubmit.setOnClickListener {
            val price = etPrice.text.toString().trim()
            val message = etMessage.text.toString().trim()

            if (price.isEmpty()) {
                Toast.makeText(this, "Please enter your price", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            submitBidToFirebase(price, message)
        }
    }

    private fun submitBidToFirebase(price: String, message: String) {
        val userId = auth.currentUser?.uid ?: return
        val bidId = database.getReference("Bids").push().key ?: return

        // Fetch supplier name first (simplified for lab)
        val bid = Bid(
            bidId = bidId,
            tenderId = tenderId,
            supplierId = userId,
            supplierName = "Supplier $userId", // In real app, fetch from Users node
            price = price,
            message = message,
            timestamp = System.currentTimeMillis()
        )

        database.getReference("Bids").child(bidId).setValue(bid)
            .addOnSuccessListener {
                Toast.makeText(this, "✅ Bid Submitted Successfully!", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, "❌ Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }
}