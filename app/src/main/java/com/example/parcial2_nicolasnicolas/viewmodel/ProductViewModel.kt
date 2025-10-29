package com.example.parcial2_nicolasnicolas.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parcial2_nicolasnicolas.model.Product
import com.example.parcial2_nicolasnicolas.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _addResult = MutableLiveData<Boolean>()
    val addResult: LiveData<Boolean> = _addResult

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    fun addProduct(name: String, price: String, description: String) {
        viewModelScope.launch {
            try {
                val product = Product(name, price.toDouble(), description)
                repository.addProduct(product)
                _addResult.value = true
            } catch (e: Exception) {
                _addResult.value = false
            }
        }
    }

    fun getProducts() {
        viewModelScope.launch {
            try {
                _products.value = repository.getProducts()
            } catch (e: Exception) {
                //  error
            }
        }
    }
}
