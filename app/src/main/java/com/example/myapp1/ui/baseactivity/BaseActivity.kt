package com.example.myapp1.ui.baseactivity

import android.content.Intent
import android.os.Bundle
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp1.R
import com.example.myapp1.databinding.ActivityBaseBinding
import com.example.myapp1.ui.catalog.CatalogActivity
import com.example.myapp1.ui.profile.ProfileActivity
import com.example.myapp1.ui.settings.SettingsActivity
import com.example.myapp1.ui.login.LoginActivity

open class BaseActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBaseBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBaseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Bottom navigation listener
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    if (this !is LoginActivity) {
                        startActivity(Intent(this, LoginActivity::class.java))
                    }
                    true
                }
                R.id.nav_profile -> {
                    if (this !is ProfileActivity) {
                        startActivity(Intent(this, ProfileActivity::class.java))
                    }
                    true
                }
                R.id.nav_settings -> {
                    if (this !is SettingsActivity) {
                        startActivity(Intent(this, SettingsActivity::class.java))
                    }
                    true
                }
                else -> false
            }
        }
    }

    // Allows child activities to inject their layout into the FrameLayout
    fun setActivityLayout(layoutId: Int) {
        val container: FrameLayout = binding.baseContainer
        layoutInflater.inflate(layoutId, container, true)
    }
}
