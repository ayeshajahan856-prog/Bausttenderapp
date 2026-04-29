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

        val spinnerRole = findViewById<Spinner>(R.id.spinnerRole)
        val spinnerUniversity = findViewById<Spinner>(R.id.spinnerUniversity)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)

        val roles = arrayOf("Requester", "Supplier")
        spinnerRole.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, roles)

        val universities = arrayOf("BAUST", "KUET", "DU", "BUET")
        spinnerUniversity.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, universities)

        btnRegister.setOnClickListener {
            val name = etFullName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString().trim()
            val confirmPass = etConfirmPassword.text.toString().trim()
            val selectedRole = spinnerRole.selectedItem.toString()
            val university = spinnerUniversity.selectedItem.toString()

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "❌ Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass != confirmPass) {
                Toast.makeText(this, "❌ Passwords do not match!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Firebase Registration
            auth.createUserWithEmailAndPassword(email, pass)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val userId = auth.currentUser?.uid
                        val userMap = mapOf(
                            "name" to name,
                            "email" to email,
                            "role" to selectedRole,
                            "university" to university
                        )

                        if (userId != null) {
                            database.getReference("Users").child(userId).setValue(userMap)
                                .addOnSuccessListener {
                                    Toast.makeText(this, "✅ Registered as $selectedRole!", Toast.LENGTH_SHORT).show()
                                    startActivity(Intent(this, LoginActivity::class.java))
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

        findViewById<TextView>(R.id.tvLogin).setOnClickListener { finish() }
    }
}