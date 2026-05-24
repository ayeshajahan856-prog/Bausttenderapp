package com.example.bausttenderapp.models

data class TenderRequest(
    val id: String? = null,
    val requesterId: String? = null,
    val itemName: String? = null,
    val quantity: Int? = 0,
    val description: String? = null,
    val university: String? = null,
    val status: String? = "Pending", // Pending, Approved, Rejected
    val date: String? = null
)