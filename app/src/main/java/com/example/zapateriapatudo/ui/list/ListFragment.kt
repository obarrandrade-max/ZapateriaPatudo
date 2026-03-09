package com.example.zapateriapatudo.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.zapateriapatudo.shoestap.data.Item
import com.example.zapateriapatudo.shoestap.databinding.FragmentListBinding
import com.example.zapateriapatudo.shoestap.ui.detail.DetailFragment

class ListFragment : Fragment(), ListContract.View {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!
    private lateinit var presenter: ListContract.Presenter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        presenter = ListPresenter(this)
        presenter.loadProducts()
    }

    override fun showProducts(items: List<Item>) {
        binding.recyclerView.adapter = ProductAdapter(items) { item ->
            presenter.onProductClick(item)
        }
    }

    override fun navigateToDetail(item: Item) {
        val fragment = DetailFragment.newInstance(item.nombre, item.urlImagen, item.precio)
        parentFragmentManager.beginTransaction()
            .replace(android.R.id.content, fragment)
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
