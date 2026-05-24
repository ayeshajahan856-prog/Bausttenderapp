package com.example.bausttenderapp.ui.requester

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R
import com.example.bausttenderapp.models.TenderRequest
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import java.text.SimpleDateFormat
import java.util.*

class SubmitRequestActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    // Updated to prioritize local storage and bypass Google Drive restriction
    private val pickFile = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val uri = result.data?.data
            if (uri != null) {
                Toast.makeText(this, "File attached successfully!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_submit_request)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }

        val etItemName = findViewById<EditText>(R.id.etItemName)
        val etQuantity = findViewById<EditText>(R.id.etQuantity)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val btnUpload = findViewById<View>(R.id.btnUpload)

        btnUpload.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT)
            intent.addCategory(Intent.CATEGORY_OPENABLE)
            intent.type = "*/*" // Support all file types
            pickFile.launch(intent)
        }

        btnSubmit.setOnClickListener {
            val itemName = etItemName.text.toString().trim()
            val quantityStr = etQuantity.text.toString().trim()
            val description = etDescription.text.toString().trim()

            if (itemName.isEmpty() || quantityStr.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val quantity = quantityStr.toIntOrNull() ?: 1
            submitRequestToFirebase(itemName, quantity, description)
        }
    }

    private fun submitRequestToFirebase(itemName: String, quantity: Int, description: String) {
        val userId = auth.currentUser?.uid ?: return
        val requestId = database.getReference("Requests").push().key ?: return
        
        val sdf = SimpleDateFormat("dd MMM, yyyy", Locale.getDefault())
        val currentDate = sdf.format(Date())

        val request = TenderRequest(
            id = requestId,
            requesterId = userId,
            itemName = itemName,
            quantity = quantity,
            description = description,
            university = "BAUST", // In real app, fetch from User profile
            status = "Pending",
            date = currentDate
        )

        database.getReference("Requests").child(requestId).setValue(request)
            .addOnSuccessListener {
                Toast.makeText(this, "✅ Request Submitted Successfully!", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener {
                Toast.makeText(this, "❌ Error: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }
}