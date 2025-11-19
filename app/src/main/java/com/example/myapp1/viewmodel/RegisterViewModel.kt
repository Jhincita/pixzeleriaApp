package com.example.myapp1.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapp1.data.repository.UserRepository
import com.example.myapp1.utils.ValidationHelper

class RegisterViewModel : ViewModel() {

    private val userRepository = UserRepository()
    private val validationHelper = ValidationHelper()

    val nameError = MutableLiveData<String?>()
    val emailError = MutableLiveData<String?>()
    val rutError = MutableLiveData<String?>()
    val addressError = MutableLiveData<String?>()
    val passwordError = MutableLiveData<String?>()
    val confirmPasswordError = MutableLiveData<String?>()

    val registrationSuccess = MutableLiveData<Boolean>()

    val isFormValid: LiveData<Boolean> = MediatorLiveData<Boolean>().apply {
        addSource(nameError) { value = checkFormValidity() }
        addSource(emailError) { value = checkFormValidity() }
        addSource(rutError) { value = checkFormValidity() }
        addSource(addressError) { value = checkFormValidity() }
        addSource(passwordError) { value = checkFormValidity() }
        addSource(confirmPasswordError) { value = checkFormValidity() }
    }

    fun validateName(name: String) {
        nameError.value = validationHelper.validateName(name)
    }

    fun validateEmail(email: String) {
        emailError.value = validationHelper.validateEmail(email)
    }

    fun validateRut(rut: String) {
        rutError.value = validationHelper.validateRut(rut)
    }

    fun validateAddress(address: String) {
        addressError.value = validationHelper.validateAddress(address)
    }

    fun validatePassword(password: String) {
        passwordError.value = validationHelper.validatePassword(password)
    }

    fun validateConfirmPassword(password: String, confirmPassword: String) {
        confirmPasswordError.value = validationHelper.validateConfirmPassword(password, confirmPassword)
    }

    private fun checkFormValidity(): Boolean {
        return nameError.value == null &&
                emailError.value == null &&
                rutError.value == null &&
                addressError.value == null &&
                passwordError.value == null &&
                confirmPasswordError.value == null
    }

    fun register(name: String, email: String, rut: String, address: String, password: String) {
        val success = userRepository.registerUser(name, email, rut, address, password)
        registrationSuccess.value = success
    }
}