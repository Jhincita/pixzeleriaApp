package com.example.myapp1.ui.checkout

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapp1.MyApplication
import com.example.myapp1.databinding.ActivityCheckoutBinding

class CheckoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckoutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        loadSummary()
    }

    private fun setupUI() {
        binding.btnConfirmPurchase.setOnClickListener {
            MyApplication.cartRepository.clearCart()
            binding.tvStatus.text = "Compra realizada con éxito"
        }
    }

    private fun loadSummary() {
        val items = MyApplication.cartRepository.getCartItems()
        val total = MyApplication.cartRepository.getCartTotal()

        binding.tvItemCount.text = "Productos: ${items.size}"
        binding.tvTotal.text = "Total: $$total"
    }
}
