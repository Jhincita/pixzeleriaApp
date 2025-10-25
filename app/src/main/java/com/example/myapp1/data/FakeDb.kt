package com.example.myapp1.data

import com.example.myapp1.R
import com.example.myapp1.data.model.Product
import com.example.myapp1.data.model.User

object DakeDb {
    val productos = listOf(
        Product(1, "Margarita", "Clásica de mozzarella fresca y albahaca.", 8000, R.drawable.pizzamargherita),
        Product(2, "Pepperoni", "Salsa de tomate, mozzarella y pixeles de pepperoni.", 9000, R.drawable.pepperoni),
        Product(3, "Buffalina", "Con mozzarella de bufala.", 10000, R.drawable.pizzabuffalina)
    )

    val users = listOf(
        User(1, "Jojo", "jojito@jmail.com", "av los gatitos lindos 44", "44.444.666-4", "jojitopass1"),
        User(2, "Pancito", "pancito@jmail.com", "av gato naranjo 5", "5.555.444-4", "pancitopass1")
    )
}