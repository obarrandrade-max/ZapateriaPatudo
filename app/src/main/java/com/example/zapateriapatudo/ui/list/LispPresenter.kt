package com.example.zapateriapatudo.ui.list

import com.example.zapateriapatudo.shoestap.data.DataSource
import com.example.zapateriapatudo.shoestap.data.Item

class ListPresenter(private val view: ListContract.View) : ListContract.Presenter {

    override fun loadProducts() {
        val items = DataSource.getShoeList()
        view.showProducts(items)
    }

    override fun onProductClick(item: Item) {
        view.navigateToDetail(item)
    }
}
