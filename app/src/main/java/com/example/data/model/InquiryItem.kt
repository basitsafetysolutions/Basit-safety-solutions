package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "inquiry_items")
data class InquiryItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productId: Int,
    val productName: String,
    val productCode: String,
    val brand: String,
    val category: String,
    val quantity: Int = 1
)
