package com.example.bausttenderapp.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R
import com.example.bausttenderapp.ui.admin.AdminDashboardActivity
import com.example.bausttenderapp.ui.requester.RequesterDashboardActivity
import com.example.bausttenderapp.ui.supplier.SupplierDashboardActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class LoginActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnAdminLogin = findViewById<TextView>(R.id.btnAdminLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString().trim()

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Admin Login Check
            if (email == "admin@baust.ac.bd" && pass == "admin123") {
                Toast.makeText(this, "Welcome Admin", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, AdminDashboardActivity::class.java))
                finish()
                return@setOnClickListener
            }

            // Firebase Login
            auth.signInWithEmailAndPassword(email, pass)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val userId = auth.currentUser?.uid
                        if (userId != null) {
                            fetchUserRoleAndNavigate(userId)
                        }
                    } else {
                        Toast.makeText(this, "❌ Login Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
        }

        btnAdminLogin.setOnClickListener {
            etEmail.setText("admin@baust.ac.bd")
            etPassword.setText("admin123")
        }

        tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun fetchUserRoleAndNavigate(userId: String) {
        database.getReference("Users").child(userId).child("role").get()
            .addOnSuccessListener { snapshot ->
                val role = snapshot.value.toString()
                when (role) {
                    "Supplier" -> {
                        startActivity(Intent(this, SupplierDashboardActivity::class.java))
                        finish()
                    }
                    "Requester" -> {
                        startActivity(Intent(this, RequesterDashboardActivity::class.java))
                        finish()
                    }
                    else -> {
                        Toast.makeText(this, "Unknown role: $role", Toast.LENGTH_SHORT).show()
                    }
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "❌ Failed to fetch user data", Toast.LENGTH_SHORT).show()
            }
    }
}