package com.example.parcial2_nicolasnicolas

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.parcial2_nicolasnicolas.adapter.ProductAdapter
import com.example.parcial2_nicolasnicolas.databinding.ActivityProductListBinding
import com.example.parcial2_nicolasnicolas.viewmodel.ProductViewModel

class ProductListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductListBinding
    private val viewModel: ProductViewModel by viewModels()
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_product_list)
        binding.viewModel = viewModel
        binding.lifecycleOwner = this

        setupRecyclerView()

        viewModel.products.observe(this) { products ->
            adapter.updateProducts(products)
        }

        viewModel.getProducts()
    }

    private fun setupRecyclerView() {
        adapter = ProductAdapter(emptyList())
        binding.productRecyclerView.adapter = adapter
        binding.productRecyclerView.layoutManager = LinearLayoutManager(this)
    }
}
