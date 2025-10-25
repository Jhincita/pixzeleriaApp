package com.example.myapp1.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp1.databinding.ActivityLoginBinding
import com.example.myapp1.ui.catalog.CatalogActivity
import com.example.myapp1.viewmodel.AuthViewModel

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()
            authViewModel.login(email, password)
        }

        authViewModel.loginSuccess.observe(this) { success ->
            if (success) {
                val intent = Intent(this, CatalogActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                binding.tvError.text = "Invalid credentials"
            }
        }

        binding.tvRegister.setOnClickListener {
            // Navigate to RegisterActivity
        }
    }
}
