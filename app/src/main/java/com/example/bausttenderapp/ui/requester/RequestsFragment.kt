package com.example.bausttenderapp.ui.requester

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.bausttenderapp.R

class RequestsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.activity_my_requests, container, false)

        // Remove the back button logic since it's a fragment now, 
        // or just hide it if you want.
        view.findViewById<TextView>(R.id.btnBack).visibility = View.GONE

        return view
    }
}