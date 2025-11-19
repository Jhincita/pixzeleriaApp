package com.example.myapp1.ui.catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapp1.R
import com.example.myapp1.data.model.Product
import com.example.myapp1.databinding.ItemProductBinding

class ProductAdapter(
    private val onAddToCart: (Product) -> Unit,
    private val onProductClick: (Product) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))

        // Animación al hacer scroll
        val animation = AnimationUtils.loadAnimation(holder.itemView.context, R.anim.slide_in_right)
        holder.itemView.startAnimation(animation)
    }

    inner class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            binding.apply {
                tvProductName.text = product.name
                tvProductDesc.text = product.desc
                tvProductPrice.text = "$${product.price}"
                ivProduct.setImageResource(product.imagen)

                btnAddToCart.setOnClickListener {
                    onAddToCart(product)
                    animateButton()
                }

                root.setOnClickListener {
                    onProductClick(product)
                }
            }
        }

        private fun animateButton() {
            val scaleAnim = AnimationUtils.loadAnimation(itemView.context, R.anim.scale_bounce)
            binding.btnAddToCart.startAnimation(scaleAnim)
        }
    }

    class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }
    }
}