package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "company_info")
data class CompanyInfo(
    @PrimaryKey val id: Int = 1,
    val name: String = "Basit Safety Solutions",
    val tagline: String = "Your Trusted Fire & Safety Partner",
    val phone: String = "03218444798",
    val whatsapp: String = "03218444798",
    val website: String = "www.basitsafetysolutions.com",
    val location: String = "Lahore, Pakistan",
    val brandMessage: String = "Protecting Lives • Securing Workplaces • Building Trust"
)
