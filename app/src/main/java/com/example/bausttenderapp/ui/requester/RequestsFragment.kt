package com.example.bausttenderapp.ui.requester

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bausttenderapp.R
import com.example.bausttenderapp.models.TenderRequest
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class RequestsFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MyRequestAdapter
    private val requestList = mutableListOf<TenderRequest>()
    private lateinit var database: DatabaseReference
    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.activity_my_requests, container, false)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance().getReference("Requests")

        // Hide back button in fragment
        view.findViewById<TextView>(R.id.btnBack).visibility = View.GONE

        recyclerView = view.findViewById(R.id.rvMyRequests)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = MyRequestAdapter(requestList)
        recyclerView.adapter = adapter

        fetchMyRequests()

        return view
    }

    private fun fetchMyRequests() {
        val currentUserId = auth.currentUser?.uid ?: return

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
                    requestList.reverse()
                    adapter.notifyDataSetChanged()
                }

                override fun onCancelled(error: DatabaseError) {}
            })
    }
}