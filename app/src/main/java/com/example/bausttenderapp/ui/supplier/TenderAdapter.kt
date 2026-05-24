package com.example.bausttenderapp.ui.supplier

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.bausttenderapp.R
import com.example.bausttenderapp.models.TenderRequest

class TenderAdapter(private val tenderList: List<TenderRequest>) :
    RecyclerView.Adapter<TenderAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val itemName: TextView = view.findViewById(R.id.tvItemName)
        val description: TextView = view.findViewById(R.id.tvDescription)
        val btnBid: Button = view.findViewById(R.id.btnBidNow)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tender, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val tender = tenderList[position]
        holder.itemName.text = "${tender.itemName} (x${tender.quantity})"
        holder.description.text = tender.description

        holder.btnBid.setOnClickListener {
            val intent = Intent(holder.itemView.context, SubmitBidActivity::class.java)
            intent.putExtra("TENDER_ID", tender.id)
            intent.putExtra("ITEM_NAME", tender.itemName)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = tenderList.size
}