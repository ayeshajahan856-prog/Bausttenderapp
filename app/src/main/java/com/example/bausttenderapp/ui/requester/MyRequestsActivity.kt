package com.example.bausttenderapp.ui.requester

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bausttenderapp.R
import com.example.bausttenderapp.models.TenderRequest
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class MyRequestsActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MyRequestAdapter
    private val requestList = mutableListOf<TenderRequest>()
    private lateinit var database: DatabaseReference
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_requests)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance().getReference("Requests")

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }

        recyclerView = findViewById(R.id.rvMyRequests)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = MyRequestAdapter(requestList)
        recyclerView.adapter = adapter

        fetchMyRequests()
    }

    private fun fetchMyRequests() {
        val currentUserId = auth.currentUser?.uid ?: return

        // Filtering data based on requesterId
        database.orderByChild("requesterId").equalTo(currentUserId)
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    requestList.clear()
                    for (data in snapshot.children) {
                        val request = data.getValue(TenderRequest::class.java)
                        if (request != null) {
                            requestList.add(request)
                        }
                    }
                    requestList.reverse() // Newest first
                    adapter.notifyDataSetChanged()
                }

                override fun onCancelled(error: DatabaseError) {}
            })
    }
}