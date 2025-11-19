package com.example.myapp1.data.model

data class Order(
    val id: Int,
    val userId: Int,
    val items: List<OrderItem>,
    val total: Int,
    val address: String,
    val date: Long,
    val status: OrderStatus
)

data class OrderItem(
    val productId: Int,
    val productName: String,
    val quantity: Int,
    val price: Int
)

enum class OrderStatus {
    PENDING, PREPARING, ON_WAY, DELIVERED, CANCELLED
}