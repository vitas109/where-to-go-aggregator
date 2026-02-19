package com.wheretogo.app.model

data class Review(
    val id: Int,
    val placeId: Int,
    val userName: String,
    val rating: Float,
    val comment: String,
    val date: String
)
