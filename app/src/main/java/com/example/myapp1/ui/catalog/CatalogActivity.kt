package com.example.myapp1.ui.catalog

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapp1.R
import com.example.myapp1.databinding.ActivityCatalogBinding
import com.example.myapp1.ui.cart.CartActivity
import com.example.myapp1.ui.profile.ProfileActivity
import com.example.myapp1.viewmodel.CatalogViewModel

class CatalogActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCatalogBinding
    private val catalogViewModel: CatalogViewModel by viewModels()
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCatalogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupObservers()
        setupNavigation()
        applyAnimations()
    }

    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(
            onAddToCart = { product ->
                catalogViewModel.addToCart(product)
                showAddedAnimation()
            },
            onProductClick = { product ->
                val intent = Intent(this, ProductDetailActivity::class.java)
                intent.putExtra("PRODUCT_ID", product.id)
                startActivity(intent)
            }
        )

        binding.rvProducts.apply {
            layoutManager = LinearLayoutManager(this@CatalogActivity)
            adapter = productAdapter
        }
    }

    private fun setupObservers() {
        catalogViewModel.products.observe(this) { products ->
            productAdapter.submitList(products)
        }

        catalogViewModel.cartItemCount.observe(this) { count ->
            binding.tvCartBadge.text = count.toString()
            if (count > 0) {
                binding.tvCartBadge.visibility = android.view.View.VISIBLE
            }
        }
    }

    private fun setupNavigation() {
        binding.btnCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        binding.btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun applyAnimations() {
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        binding.rvProducts.startAnimation(fadeIn)
    }

    private fun showAddedAnimation() {
        val scaleAnim = AnimationUtils.loadAnimation(this, R.anim.scale_bounce)
        binding.btnCart.startAnimation(scaleAnim)
    }
}