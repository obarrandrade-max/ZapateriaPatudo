package com.example.zapateriapatudo.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.zapateriapatudo.shoestap.R
import com.example.zapateriapatudo.shoestap.data.Item
import com.example.zapateriapatudo.shoestap.databinding.FragmentDetailBinding

class DetailFragment : Fragment(), DetailContract.View {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var presenter: DetailContract.Presenter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nombre = arguments?.getString(ARG_NAME) ?: ""
        val url = arguments?.getString(ARG_URL) ?: ""
        val precio = arguments?.getDouble(ARG_PRICE) ?: 0.0

        binding.tvName.text = nombre
        binding.tvPrice.text = "$${"%.2f".format(precio)}"

        Glide.with(this)
            .load(url)
            .placeholder(R.drawable.ic_launcher_foreground)
            .into(binding.ivProduct)

        val item = Item(nombre, url, precio)
        presenter = DetailPresenter(this, requireContext(), item)

        binding.btnAdd.setOnClickListener {
            presenter.onAddToCartClick()
        }
    }

    override fun showAddedMessage() {
        Toast.makeText(context, "Producto agregado al carrito", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_NAME = "name"
        private const val ARG_URL = "url"
        private const val ARG_PRICE = "price"

        fun newInstance(nombre: String, url: String, precio: Double) = DetailFragment().apply {
            arguments = Bundle().apply {
                putString(ARG_NAME, nombre)
                putString(ARG_URL, url)
                putDouble(ARG_PRICE, precio)
            }
        }
    }
}
