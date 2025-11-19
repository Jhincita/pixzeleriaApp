package com.example.myapp1.ui.register

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import com.example.myapp1.R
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

    private fun setupValidations() {
        binding.apply {
            etName.doAfterTextChanged { text ->
                registerViewModel.validateName(text.toString())
            }

            etEmail.doAfterTextChanged { text ->
                registerViewModel.validateEmail(text.toString())
            }

            etRut.doAfterTextChanged { text ->
                registerViewModel.validateRut(text.toString())
            }

            etAddress.doAfterTextChanged { text ->
                registerViewModel.validateAddress(text.toString())
            }

            etPassword.doAfterTextChanged { text ->
                registerViewModel.validatePassword(text.toString())
            }

            etConfirmPassword.doAfterTextChanged { text ->
                registerViewModel.validateConfirmPassword(
                    etPassword.text.toString(),
                    text.toString()
                )
            }
        }
    }

    private fun setupObservers() {
        registerViewModel.nameError.observe(this) { error ->
            binding.tilName.apply {
                this.error = error
                setErrorIconDrawable(if (error != null) R.drawable.ic_error else null)
                setStartIconDrawable(if (error == null && binding.etName.text.isNotEmpty())
                    R.drawable.ic_check else R.drawable.ic_person)
            }
        }

        registerViewModel.emailError.observe(this) { error ->
            binding.tilEmail.apply {
                this.error = error
                setErrorIconDrawable(if (error != null) R.drawable.ic_error else null)
                setStartIconDrawable(if (error == null && binding.etEmail.text.isNotEmpty())
                    R.drawable.ic_check else R.drawable.ic_email)
            }
        }

        registerViewModel.rutError.observe(this) { error ->
            binding.tilRut.apply {
                this.error = error
                setErrorIconDrawable(if (error != null) R.drawable.ic_error else null)
                setStartIconDrawable(if (error == null && binding.etRut.text.isNotEmpty())
                    R.drawable.ic_check else R.drawable.ic_card)
            }
        }

        registerViewModel.addressError.observe(this) { error ->
            binding.tilAddress.apply {
                this.error = error
                setErrorIconDrawable(if (error != null) R.drawable.ic_error else null)
                setStartIconDrawable(if (error == null && binding.etAddress.text.isNotEmpty())
                    R.drawable.ic_check else R.drawable.ic_location)
            }
        }

        registerViewModel.passwordError.observe(this) { error ->
            binding.tilPassword.apply {
                this.error = error
                setErrorIconDrawable(if (error != null) R.drawable.ic_error else null)
                setStartIconDrawable(if (error == null && binding.etPassword.text.isNotEmpty())
                    R.drawable.ic_check else R.drawable.ic_lock)
            }
        }

        registerViewModel.confirmPasswordError.observe(this) { error ->
            binding.tilConfirmPassword.apply {
                this.error = error
                setErrorIconDrawable(if (error != null) R.drawable.ic_error else null)
                setStartIconDrawable(if (error == null && binding.etConfirmPassword.text.isNotEmpty())
                    R.drawable.ic_check else R.drawable.ic_lock)
            }
        }

        registerViewModel.isFormValid.observe(this) { isValid ->
            binding.btnRegister.isEnabled = isValid
            binding.btnRegister.alpha = if (isValid) 1.0f else 0.5f
        }

        registerViewModel.registrationSuccess.observe(this) { success ->
            if (success) {
                val intent = Intent(this, CatalogActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun setupListeners() {
        binding.btnRegister.setOnClickListener {
            registerViewModel.register(
                name = binding.etName.text.toString(),
                email = binding.etEmail.text.toString(),
                rut = binding.etRut.text.toString(),
                address = binding.etAddress.text.toString(),
                password = binding.etPassword.text.toString()
            )
        }

        binding.tvLogin.setOnClickListener {
            finish()
        }
    }
}