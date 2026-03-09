package com.example.zapateriapatudo.ui.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zapateriapatudo.shoestap.data.Item
import com.example.zapateriapatudo.shoestap.databinding.FragmentCartBinding

class CartFragment : Fragment(), CartContract.View {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!
    private lateinit var presenter: CartContract.Presenter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presenter = CartPresenter(this, requireContext())

        binding.recyclerView.layoutManager = LinearLayoutManager(context)

        binding.btnClear.setOnClickListener {
            presenter.onClearClick()
        }

        presenter.loadCart()
    }

    override fun showItems(items: List<Item>, total: Double) {
        binding.recyclerView.visibility = View.VISIBLE
        binding.layoutTotal.visibility = View.VISIBLE
        binding.tvEmpty.visibility = View.GONE

        binding.tvTotal.text = "Total: $${"%.2f".format(total)}"
        binding.recyclerView.adapter = CartAdapter(items) { index ->
            presenter.onRemoveClick(index)
        }
    }

    override fun showEmpty() {
        binding.recyclerView.visibility = View.GONE
        binding.layoutTotal.visibility = View.GONE
        binding.tvEmpty.visibility = View.VISIBLE
    }

    override fun updateCart() {
        presenter.loadCart()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
