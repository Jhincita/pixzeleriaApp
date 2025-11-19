package com.example.myapp1.data.model

data class CartItem(
    val productId: Int,
    val productName: String,
    val price: Int,
    var quantity: Int
)
