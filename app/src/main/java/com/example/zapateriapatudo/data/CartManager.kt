package com.example.zapateriapatudo.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object CartManager {

    private const val PREFS_NAME = "cart_prefs"
    private const val KEY_CART = "cart"

    fun addItem(context: Context, item: Item) {
        val cart = getCart(context).toMutableList()
        cart.add(item)
        saveCart(context, cart)
    }

    fun removeItem(context: Context, index: Int) {
        val cart = getCart(context).toMutableList()
        if (index in cart.indices) {
            cart.removeAt(index)
            saveCart(context, cart)
        }
    }

    fun clearCart(context: Context) {
        saveCart(context, emptyList())
    }

    fun getCart(context: Context): List<Item> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_CART, null) ?: return emptyList()
        val type = object : TypeToken<List<Item>>() {}.type
        return Gson().fromJson(json, type)
    }

    fun getTotal(context: Context): Double {
        return getCart(context).sumOf { it.precio }
    }

    private fun saveCart(context: Context, cart: List<Item>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = Gson().toJson(cart)
        prefs.edit().putString(KEY_CART, json).apply()
    }
}
