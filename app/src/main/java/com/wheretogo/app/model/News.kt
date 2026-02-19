package com.wheretogo.app.model

data class News(
    val id: Int,
    val title: String,
    val description: String,
    val placeId: Int,
    val placeName: String,
    val date: String,
    val imageUrl: String
)
