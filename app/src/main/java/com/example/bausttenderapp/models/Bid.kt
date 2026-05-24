package com.example.bausttenderapp.models

data class Bid(
    val bidId: String? = null,
    val tenderId: String? = null,
    val supplierId: String? = null,
    val supplierName: String? = null,
    val price: String? = null,
    val message: String? = null,
    val timestamp: Long? = 0
)