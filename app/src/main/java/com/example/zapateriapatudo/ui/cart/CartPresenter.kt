package com.example.zapateriapatudo.ui.cart

import android.content.Context
import com.example.zapateriapatudo.shoestap.data.CartManager

class CartPresenter(
    private val view: CartContract.View,
    private val context: Context
) : CartContract.Presenter {

    override fun loadCart() {
        val items = CartManager.getCart(context)
        if (items.isEmpty()) {
            view.showEmpty()
        } else {
            val total = CartManager.getTotal(context)
            view.showItems(items, total)
        }
    }

    override fun onRemoveClick(index: Int) {
        CartManager.removeItem(context, index)
        view.updateCart()
    }

    override fun onClearClick() {
        CartManager.clearCart(context)
        view.updateCart()
    }
}
