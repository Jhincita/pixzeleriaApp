package com.example.myapp1.ui.register

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.myapp1.databinding.ActivityRegisterBinding
import com.example.myapp1.ui.catalog.CatalogActivity
import com.example.myapp1.viewmodel.RegisterViewModel

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private val registerViewModel: RegisterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupValidations()
        setupObservers()
        setupListeners()
    }

    private fun setupValidations() = with(binding) {
        etName.doAfterTextChanged { registerViewModel.validateName(it.toString()) }
        etEmail.doAfterTextChanged { registerViewModel.validateEmail(it.toString()) }
        etRut.doAfterTextChanged { registerViewModel.validateRut(it.toString()) }
        etAddress.doAfterTextChanged { registerViewModel.validateAddress(it.toString()) }
        etPassword.doAfterTextChanged { registerViewModel.validatePassword(it.toString()) }
        etConfirmPassword.doAfterTextChanged {
            registerViewModel.validateConfirmPassword(
                etPassword.text.toString(),
                it.toString()
            )
        }
    }

    private fun setupObservers() {

        fun safeDrawable(id: Int?) =
            if (id == null) null else runCatching { getDrawable(id) }.getOrNull()

        registerViewModel.nameError.observe(this) { error ->
            binding.tilName.error = error
        }

        registerViewModel.emailError.observe(this) { error ->
            binding.tilEmail.error = error
        }

        registerViewModel.rutError.observe(this) { error ->
            binding.tilRut.error = error
        }

        registerViewModel.addressError.observe(this) { error ->
            binding.tilAddress.error = error
        }

        registerViewModel.passwordError.observe(this) { error ->
            binding.tilPassword.error = error
        }

        registerViewModel.confirmPasswordError.observe(this) { error ->
            binding.tilConfirmPassword.error = error
        }

        registerViewModel.isFormValid.observe(this) { isValid ->
            binding.btnRegister.isEnabled = isValid
            binding.btnRegister.alpha = if (isValid) 1f else 0.5f
        }

        registerViewModel.registrationSuccess.observe(this) { success ->
            if (success) {
                startActivity(Intent(this, CatalogActivity::class.java))
                finish()
            }
        }
    }

    private fun setupListeners() = with(binding) {
        btnRegister.setOnClickListener {
            registerViewModel.register(
                name = etName.text.toString(),
                email = etEmail.text.toString(),
                rut = etRut.text.toString(),
                address = etAddress.text.toString(),
                password = etPassword.text.toString()
            )
        }
        tvLogin.setOnClickListener { finish() }
    }
}
