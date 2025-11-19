package com.example.myapp1.ui.cart

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapp1.R
import com.example.myapp1.databinding.ActivityCartBinding
import com.example.myapp1.ui.checkout.CheckoutActivity
import com.example.myapp1.viewmodel.CartViewModel

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private val cartViewModel: CartViewModel by viewModels()
    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupObservers()
        setupListeners()
        applyAnimations()
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            onQuantityChanged = { productId, newQuantity ->
                cartViewModel.updateQuantity(productId, newQuantity)
            },
            onRemoveClick = { productId ->
                cartViewModel.removeItem(productId)
                animateRemove()
            }
        )

        binding.rvCartItems.apply {
            layoutManager = LinearLayoutManager(this@CartActivity)
            adapter = cartAdapter
        }
    }

    private fun setupObservers() {
        cartViewModel.cartItems.observe(this) { items ->
            cartAdapter.submitList(items)

            if (items.isEmpty()) {
                binding.tvEmptyCart.visibility = android.view.View.VISIBLE
                binding.rvCartItems.visibility = android.view.View.GONE
                binding.layoutTotal.visibility = android.view.View.GONE
            } else {
                binding.tvEmptyCart.visibility = android.view.View.GONE
                binding.rvCartItems.visibility = android.view.View.VISIBLE
                binding.layoutTotal.visibility = android.view.View.VISIBLE
            }
        }

        cartViewModel.cartTotal.observe(this) { total ->
            binding.tvTotal.text = "$$total"
        }

        cartViewModel.message.observe(this) { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupListeners() {
        binding.btnCheckout.setOnClickListener {
            if (cartViewModel.getItemCount() > 0) {
                animateCheckout()
                val intent = Intent(this, CheckoutActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnClearCart.setOnClickListener {
            cartViewModel.clearCart()
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun applyAnimations() {
        val slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up)
        binding.layoutTotal.startAnimation(slideUp)
    }

    private fun animateRemove() {
        val shake = AnimationUtils.loadAnimation(this, R.anim.shake)
        binding.rvCartItems.startAnimation(shake)
    }

    private fun animateCheckout() {
        val scale = AnimationUtils.loadAnimation(this, R.anim.scale_bounce)
        binding.btnCheckout.startAnimation(scale)
    }

    override fun onResume() {
        super.onResume()
        cartViewModel.loadCart()
    }
}