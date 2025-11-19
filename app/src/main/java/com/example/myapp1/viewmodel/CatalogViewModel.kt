package com.example.myapp1.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapp1.MyApplication
import com.example.myapp1.data.DakeDb
import com.example.myapp1.data.model.Product

class CatalogViewModel : ViewModel() {

    private val cartRepository = MyApplication.cartRepository

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _cartItemCount = MutableLiveData<Int>()
    val cartItemCount: LiveData<Int> = _cartItemCount

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> = _message

    init {
        loadProducts()
        updateCartCount()
    }

    private fun loadProducts() {
        _products.value = DakeDb.productos
    }

    fun addToCart(product: Product) {
        cartRepository.addItem(
            productId = product.id,
            productName = product.name,
            price = product.price,
            quantity = 1
        )
        updateCartCount()
        _message.value = "${product.name} agregado al carrito"
    }

    private fun updateCartCount() {
        _cartItemCount.value = cartRepository.getCartCount()
    }

    fun refreshCart() {
        updateCartCount()
    }
}