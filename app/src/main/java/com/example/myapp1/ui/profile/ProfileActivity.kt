package com.example.myapp1.ui.profile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp1.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
    }

    private fun setupUI() {
        binding.apply {
            toolbar.title = "Perfil"

            btnLogout.setOnClickListener {
                // TODO: logout logic
            }

            btnEditProfile.setOnClickListener {
                // TODO: edit profile logic
            }
        }
    }
}
