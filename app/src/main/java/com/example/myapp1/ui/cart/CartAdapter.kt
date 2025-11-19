package com.example.myapp1.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapp1.data.repository.CartItem
import com.example.myapp1.databinding.ItemCartBinding

class CartAdapter(
    private val onQuantityChanged: (Int, Int) -> Unit,
    private val onRemoveClick: (Int) -> Unit
) : ListAdapter<CartItem, CartAdapter.CartViewHolder>(CartDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CartViewHolder(
        private val binding: ItemCartBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CartItem) {
            binding.apply {
                tvProductName.text = item.productName
                tvProductPrice.text = "$${item.price}"
                tvQuantity.text = item.quantity.toString()
                tvSubtotal.text = "$${item.price * item.quantity}"

                btnIncrease.setOnClickListener {
                    onQuantityChanged(item.productId, item.quantity + 1)
                }

                btnDecrease.setOnClickListener {
                    if (item.quantity > 1) {
                        onQuantityChanged(item.productId, item.quantity - 1)
                    }
                }

                btnRemove.setOnClickListener {
                    onRemoveClick(item.productId)
                }
            }
        }
    }

    class CartDiffCallback : DiffUtil.ItemCallback<CartItem>() {
        override fun areItemsTheSame(oldItem: CartItem, newItem: CartItem): Boolean {
            return oldItem.productId == newItem.productId
        }

        override fun areContentsTheSame(oldItem: CartItem, newItem: CartItem): Boolean {
            return oldItem == newItem
        }
    }
}