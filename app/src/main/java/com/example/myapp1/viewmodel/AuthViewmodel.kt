package com.example.myapp1.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.util.Patterns.EMAIL_ADDRESS as emailAuth

class AuthViewModel : ViewModel() {
    val loginSuccess = MutableLiveData<Boolean>()
    val registerSuccess = MutableLiveData<Boolean>()

    val registerError = MutableLiveData<String>()  // para manejar detalles de errores


    // login
    fun login(email: String, password: String) {
        // ARREGLAR PROCESO DE AUTH, AGREGAR. editar.
        if(email.isEmpty() || password.isEmpty()){
            loginSuccess.value = false
            return
        }
        loginSuccess.value = email.isNotEmpty() && password.isNotEmpty()
    }

    //register
    fun register(name: String, email: String, password: String, confirmPassword: String){
        if(name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty())
        {
            registerError.value="Todos los campos son obligatorios."
            registerSuccess.value= false
            return
        }
        if(password != confirmPassword){
            registerError.value="Las contraseñas no coinciden."
            registerSuccess.value= false
            return
        }
        if(!emailAuth.matcher(email).matches()){
            registerError.value="El email no es válido."
            registerSuccess.value = false
            return
        }

        registerSuccess.value = true
//        if((password == confirmPassword) && name.isNotEmpty() && email.isNotEmpty())
//        {
//
//        }

    }
}