package com.example.myapp1.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapp1.MyApplication
import com.example.myapp1.data.repository.CartItem

class CartViewModel : ViewModel() {

    private val cartRepository = MyApplication.cartRepository

    private val _cartItems = MutableLiveData<List<CartItem>>()
    val cartItems: LiveData<List<CartItem>> = _cartItems

    private val _cartTotal = MutableLiveData<Int>()
    val cartTotal: LiveData<Int> = _cartTotal

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> = _message

    init {
        loadCart()
    }

    fun loadCart() {
        _cartItems.value = cartRepository.getCartItems()
        _cartTotal.value = cartRepository.getCartTotal()
    }

    fun updateQuantity(productId: Int, newQuantity: Int) {
        cartRepository.updateQuantity(productId, newQuantity)
        loadCart()
    }

    fun removeItem(productId: Int) {
        cartRepository.removeItem(productId)
        loadCart()
        _message.value = "Producto eliminado"
    }

    fun clearCart() {
        cartRepository.clearCart()
        loadCart()
        _message.value = "Carrito vaciado"
    }

    fun getItemCount(): Int {
        return cartRepository.getCartCount()
    }
}