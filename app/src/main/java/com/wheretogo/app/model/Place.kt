package com.wheretogo.app.model

data class Place(
    val id: Int,
    val name: String,
    val description: String,
    val address: String,
    val city: String,
    val category: Category,
    val rating: Float,
    val reviewCount: Int,
    val is24Hours: Boolean,
    val imageUrl: String,
    val phone: String,
    val website: String,
    val workingHours: String
)
