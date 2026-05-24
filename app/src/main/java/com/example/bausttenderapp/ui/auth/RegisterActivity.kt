package com.example.bausttenderapp.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.bausttenderapp.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class RegisterActivity : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        // UI Elements Initialization (এক্সএমএল অনুযায়ী)
        val spinnerRole = findViewById<Spinner>(R.id.spinnerRole)
        val spinnerUniversity = findViewById<Spinner>(R.id.spinnerUniversity)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)

        // Set up Roles Spinner
        val roles = arrayOf("Requester", "Supplier")
        spinnerRole.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, roles)

        // Set up Universities Spinner
        val universities = arrayOf("BAUST", "KUET", "DU", "BUET")
        spinnerUniversity.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, universities)

        // Register Button Click Listener
        btnRegister.setOnClickListener {
            val name = etFullName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString().trim()
            val confirmPass = etConfirmPassword.text.toString().trim()
            val selectedRole = spinnerRole.selectedItem.toString()
            val university = spinnerUniversity.selectedItem.toString()

            // ভ্যালিডেশন চেক (ভেরিফিকেশন কোড ছাড়া)
            if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "❌ Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass != confirmPass) {
                Toast.makeText(this, "❌ Passwords do not match!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass.length < 6) {
                Toast.makeText(this, "❌ Password must be at least 6 characters!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Firebase Registration
            auth.createUserWithEmailAndPassword(email, pass)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val userId = auth.currentUser?.uid
                        val userMap = mapOf(
                            "uid" to userId,
                            "name" to name,
                            "email" to email,
                            "role" to selectedRole,
                            "university" to university
                        )

                        if (userId != null) {
                            database.getReference("Users").child(userId).setValue(userMap)
                                .addOnSuccessListener {
                                    Toast.makeText(this, "✅ Registration Successful! Please login.", Toast.LENGTH_LONG).show()
                                    finish()
                                }
                                .addOnFailureListener {
                                    Toast.makeText(this, "❌ Database Error: ${it.message}", Toast.LENGTH_SHORT).show()
                                }
                        }
                    } else {
                        Toast.makeText(this, "❌ Auth Error: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
        }

        // Login টেক্সট ক্লিকের লজিক (যা আগের পেজে ফিরিয়ে নিয়ে যাবে)
        findViewById<TextView>(R.id.tvLogin).setOnClickListener { finish() }
    }
}