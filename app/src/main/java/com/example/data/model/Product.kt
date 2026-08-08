package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val category: String, // e.g. "Fire Fighting Equipment", "Fire Alarm & Detection Systems", "PPE & Safety Gear", "Road Safety Products", "Industrial Safety Equipment"
    val brand: String,
    val productCode: String,
    val shortDescription: String,
    val fullDescription: String,
    val specifications: String, // Bullet points or pipe separated specs
    val applications: String,
    val availability: String = "In Stock", // "In Stock", "Available on Order", "Limited Stock"
    val certification: String = "CE Certified / ISO Approved",
    val imageUrl: String = "",
    val isFeatured: Boolean = false,
    val price: String = "Request Price" // Never invent fake prices unless explicitly requested, always "Request Price"
)
