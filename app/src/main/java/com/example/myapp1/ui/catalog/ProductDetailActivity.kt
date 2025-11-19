package com.example.myapp1.ui.catalog

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp1.databinding.ActivityProductDetailBinding

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        loadProduct()
    }

    private fun setupUI() {
        binding.toolbar.title = "Detalle del Producto"
    }

    private fun loadProduct() {
        val name = intent.getStringExtra("product_name") ?: "Producto"
        val price = intent.getIntExtra("product_price", 0)
        val desc = intent.getStringExtra("product_description") ?: ""

        binding.tvName.text = name
        binding.tvPrice.text = "$$price"
        binding.tvDescription.text = desc

        binding.btnAddToCart.setOnClickListener {
            // TODO: add to cart logic
        }
    }
}
