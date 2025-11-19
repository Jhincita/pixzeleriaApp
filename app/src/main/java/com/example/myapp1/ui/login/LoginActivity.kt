package com.example.myapp1.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import android.widget.FrameLayout
import com.example.myapp1.R
import com.example.myapp1.databinding.ActivityLoginBinding
import com.example.myapp1.ui.baseactivity.BaseActivity
import com.example.myapp1.ui.catalog.CatalogActivity
import com.example.myapp1.ui.register.RegisterActivity
import com.example.myapp1.viewmodel.AuthViewModel

class LoginActivity : BaseActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setActivityLayout(R.layout.activity_login)

        val container = findViewById<FrameLayout>(R.id.baseContainer)
        binding = ActivityLoginBinding.inflate(layoutInflater, container, true)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()
            authViewModel.login(email, password)
        }

        authViewModel.loginSuccess.observe(this) { success ->
            if (success) {
                startActivity(Intent(this, CatalogActivity::class.java))
                finish()
            } else {
                binding.tvError.text = "Invalid credentials"
            }
        }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
