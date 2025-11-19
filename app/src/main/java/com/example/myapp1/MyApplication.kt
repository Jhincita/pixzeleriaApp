package com.example.myapp1

import android.app.Application
import com.example.myapp1.data.repository.CartRepository
import com.example.myapp1.data.repository.UserRepository

class MyApplication : Application() {

    companion object {
        lateinit var userRepository: UserRepository
        lateinit var cartRepository: CartRepository
    }

    override fun onCreate() {
        super.onCreate()

        userRepository = UserRepository()
        userRepository.init(this)

        cartRepository = CartRepository()
        cartRepository.init(this)
    }
}