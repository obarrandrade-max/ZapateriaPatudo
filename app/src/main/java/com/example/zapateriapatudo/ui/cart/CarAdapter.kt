package com.example.zapateriapatudo.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.zapateriapatudo.shoestap.R
import com.example.zapateriapatudo.shoestap.data.Item
import com.example.zapateriapatudo.shoestap.databinding.ItemCartBinding

class CartAdapter(
    private val items: List<Item>,
    private val onRemove: (Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemCartBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvName.text = item.nombre
        holder.binding.tvPrice.text = "$${"%.2f".format(item.precio)}"

        Glide.with(holder.itemView.context)
            .load(item.urlImagen)
            .placeholder(R.drawable.ic_launcher_foreground)
            .into(holder.binding.ivProduct)

        holder.binding.btnRemove.setOnClickListener {
            onRemove(position)
        }
    }

    override fun getItemCount() = items.size
}
