package com.example.myapp1.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {
    val loginSuccess = MutableLiveData<Boolean>()

    fun login(email: String, password: String) {
        // ARREGLAR PROCESO DE AUTH, AGREGAR. editar.
        loginSuccess.value = email.isNotEmpty() && password.isNotEmpty()
    }
}