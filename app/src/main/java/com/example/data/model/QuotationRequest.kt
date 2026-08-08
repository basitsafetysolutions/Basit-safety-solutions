package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotation_requests")
data class QuotationRequest(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val referenceNo: String, // e.g., "BSS-2026-8291"
    val customerName: String,
    val companyName: String,
    val phone: String,
    val whatsapp: String,
    val email: String,
    val city: String,
    val deliveryLocation: String,
    val requirements: String,
    val itemsSummary: String, // Condensed text list of products & quantities
    val status: String = "New", // "New", "In Progress", "Quotation Sent", "Completed"
    val timestamp: Long = System.currentTimeMillis()
)
