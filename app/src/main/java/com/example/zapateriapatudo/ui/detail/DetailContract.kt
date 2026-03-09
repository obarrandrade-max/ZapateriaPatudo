package com.example.zapateriapatudo.ui.detail

interface DetailContract {

    interface View {
        fun showAddedMessage()
    }

    interface Presenter {
        fun onAddToCartClick()
    }
}
