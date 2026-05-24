package com.example.bausttenderapp.ui.requester

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.bausttenderapp.R
import com.example.bausttenderapp.models.TenderRequest

class MyRequestAdapter(private val requestList: List<TenderRequest>) :
    RecyclerView.Adapter<MyRequestAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val itemName: TextView = view.findViewById(R.id.tvItemName)
        val date: TextView = view.findViewById(R.id.tvDate)
        val description: TextView = view.findViewById(R.id.tvDescription)
        val status: TextView = view.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_my_request, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val request = requestList[position]
        holder.itemName.text = "${request.itemName} (x${request.quantity})"
        holder.description.text = request.description
        holder.status.text = request.status

        // Status অনুযায়ী কালার পরিবর্তন
        when(request.status) {
            "Approved" -> holder.status.setTextColor(Color.parseColor("#22C55E"))
            "Rejected" -> holder.status.setTextColor(Color.parseColor("#EF4444"))
            else -> holder.status.setTextColor(Color.parseColor("#92400E"))
        }
    }

    override fun getItemCount() = requestList.size
}