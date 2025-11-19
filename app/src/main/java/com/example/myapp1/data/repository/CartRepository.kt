package com.example.myapp1.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.myapp1.data.model.CartItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class CartRepository {

    private lateinit var sharedPreferences: SharedPreferences
    private val gson = Gson()

    fun init(context: Context) {
        sharedPreferences = context.getSharedPreferences("cart_prefs", Context.MODE_PRIVATE)
    }

    fun addItem(productId: Int, productName: String, price: Int, quantity: Int = 1) {
        val items = getCartItems().toMutableList()
        val existingItem = items.find { it.productId == productId }

        if (existingItem != null) {
            existingItem.quantity += quantity
        } else {
            items.add(CartItem(productId, productName, price, quantity))
        }

        saveCartItems(items)
    }

    fun removeItem(productId: Int) {
        val items = getCartItems().toMutableList()
        items.removeAll { it.productId == productId }
        saveCartItems(items)
    }

    fun updateQuantity(productId: Int, quantity: Int) {
        val items = getCartItems().toMutableList()
        val item = items.find { it.productId == productId }

        if (item != null) {
            if (quantity > 0) {
                item.quantity = quantity
            } else {
                items.remove(item)
            }
            saveCartItems(items)
        }
    }

    fun getCartItems(): List<CartItem> {
        val itemsJson = sharedPreferences.getString("cart_items", null)
        return if (itemsJson != null) {
            val type = object : TypeToken<List<CartItem>>() {}.type
            gson.fromJson(itemsJson, type)
        } else {
            emptyList()
        }
    }

    fun getCartTotal(): Int {
        return getCartItems().sumOf { it.price * it.quantity }
    }

    fun getCartCount(): Int {
        return getCartItems().sumOf { it.quantity }
    }

    fun clearCart() {
        sharedPreferences.edit().remove("cart_items").apply()
    }

    private fun saveCartItems(items: List<CartItem>) {
        val itemsJson = gson.toJson(items)
        sharedPreferences.edit().putString("cart_items", itemsJson).apply()
    }
}

data class CartItem(
    val productId: Int,
    val productName: String,
    val price: Int,
    var quantity: Int
)