package com.example.zapateriapatudo.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.zapateriapatudo.shoestap.R
import com.example.zapateriapatudo.shoestap.data.Item
import com.example.zapateriapatudo.shoestap.databinding.ItemProductBinding

class ProductAdapter(
    private val items: List<Item>,
    private val onClick: (Item) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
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

        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount() = items.size
}
