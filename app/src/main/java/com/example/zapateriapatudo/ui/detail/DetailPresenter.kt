package com.example.zapateriapatudo.ui.detail

import android.content.Context
import com.example.zapateriapatudo.shoestap.data.CartManager
import com.example.zapateriapatudo.shoestap.data.Item

class DetailPresenter(
    private val view: DetailContract.View,
    private val context: Context,
    private val item: Item
) : DetailContract.Presenter {

    override fun onAddToCartClick() {
        CartManager.addItem(context, item)
        view.showAddedMessage()
    }
}
