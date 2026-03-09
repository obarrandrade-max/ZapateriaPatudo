package com.example.zapateriapatudo.ui.cart

import com.example.zapateriapatudo.shoestap.data.Item

interface CartContract {

    interface View {
        fun showItems(items: List<Item>, total: Double)
        fun showEmpty()
        fun updateCart()
    }

    interface Presenter {
        fun loadCart()
        fun onRemoveClick(index: Int)
        fun onClearClick()
    }
}
