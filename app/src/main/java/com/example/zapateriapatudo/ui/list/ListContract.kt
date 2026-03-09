package com.example.zapateriapatudo.ui.list

import com.example.zapateriapatudo.data.Item
import com.example.zapateriapatudo.shoestap.data.Item

interface ListContract {

    interface View {
        fun showProducts(items: List<Item>)
        fun navigateToDetail(item: Item)
    }

    interface Presenter {
        fun loadProducts()
        fun onProductClick(item: Item)
    }
}
